package cn.ever.cloud.android.services.task;

import cn.ever.cloud.android.services.task.entity.TaskGroup;
import cn.ever.cloud.android.services.task.entity.TaskItem;
import cn.ever.cloud.android.services.task.entity.TaskParam;
import cn.ever.cloud.android.services.task.entity.TaskState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.TreeMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TaskRepository {
    public final TreeMap<Long, TaskItem> store = new TreeMap<>();
    public final TreeMap<KindGroupKeyPair, List<Long>> groupKeyToId = new TreeMap<>();
    public final TreeMap<Long, TaskGroup> groups = new TreeMap<>();

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TaskState.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[TaskState.Running.ordinal()] = 1;
            iArr[TaskState.Failed.ordinal()] = 2;
            iArr[TaskState.Pause.ordinal()] = 3;
        }
    }

    public static final class GroupItemsPair {
        public final TaskGroup group;
        public final List<TaskItem> items;

        public final TaskGroup getGroup() {
            return this.group;
        }

        public final List<TaskItem> getItems() {
            return this.items;
        }

        public GroupItemsPair(TaskGroup group, List<TaskItem> items) {
            Intrinsics.checkNotNullParameter(group, "group");
            Intrinsics.checkNotNullParameter(items, "items");
            this.group = group;
            this.items = items;
        }
    }

    public static final class KindGroupKeyPair implements Comparable<KindGroupKeyPair> {
        public final String groupKey;
        public final int kind;

        public final String getGroupKey() {
            return this.groupKey;
        }

        public final int getKind() {
            return this.kind;
        }

        @Override // java.lang.Comparable
        public int compareTo(KindGroupKeyPair other) {
            Intrinsics.checkNotNullParameter(other, "other");
            int iCompare = Intrinsics.compare(this.kind, other.kind);
            if (iCompare == 0) {
                return this.groupKey.compareTo(other.groupKey);
            }
            return iCompare;
        }

        public KindGroupKeyPair(int i, String groupKey) {
            Intrinsics.checkNotNullParameter(groupKey, "groupKey");
            this.kind = i;
            this.groupKey = groupKey;
        }
    }

    public final synchronized List<TaskItem> getAll() {
        return new ArrayList(this.store.values());
    }

    public final synchronized TaskItem get(long j) {
        return this.store.get(Long.valueOf(j));
    }

    public final synchronized boolean insertIfAbsent(TaskItem taskItem) {
        boolean z;
        Intrinsics.checkNotNullParameter(taskItem, "taskItem");
        if (get(taskItem.getId()) == null) {
            insert(taskItem);
            z = true;
        } else {
            z = false;
        }
        return z;
    }

    public final synchronized GroupItemsPair getItemsForGroup(long j) {
        GroupItemsPair groupItemsPair;
        TaskGroup taskGroup = this.groups.get(Long.valueOf(j));
        if (taskGroup != null) {
            ArrayList<Long> taskItems = taskGroup.getTaskItems();
            ArrayList arrayList = new ArrayList();
            Iterator<Long> it = taskItems.iterator();
            while (it.hasNext()) {
                TaskItem taskItem = this.store.get(Long.valueOf(it.next().longValue()));
                if (taskItem != null) {
                    arrayList.add(taskItem);
                }
            }
            groupItemsPair = new GroupItemsPair(taskGroup, arrayList);
        } else {
            groupItemsPair = null;
        }
        return groupItemsPair;
    }

    public final synchronized TaskItem insert(TaskItem taskItem) {
        Intrinsics.checkNotNullParameter(taskItem, "taskItem");
        Long groupId = taskItem.getGroupId();
        String groupKey = taskItem.getGroupKey();
        if (groupId != null && groupKey != null && groupKey.length() != 0) {
            TreeMap<KindGroupKeyPair, List<Long>> treeMap = this.groupKeyToId;
            KindGroupKeyPair kindGroupKeyPair = new KindGroupKeyPair(taskItem.getKind(), groupKey);
            List<Long> arrayList = treeMap.get(kindGroupKeyPair);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                treeMap.put(kindGroupKeyPair, arrayList);
            }
            List<Long> list = arrayList;
            if (!list.contains(groupId)) {
                list.add(groupId);
            }
            TaskGroup taskGroupPut = this.groups.get(groupId);
            if (taskGroupPut != null || (taskGroupPut = this.groups.put(groupId, new TaskGroup(groupId.longValue(), groupKey, taskItem.getKind(), CollectionsKt__CollectionsKt.mutableListOf(Long.valueOf(taskItem.getId())), new TaskParam()))) != null) {
                taskGroupPut.attachTask(taskItem.getId());
            }
        }
        return this.store.put(Long.valueOf(taskItem.getId()), taskItem);
    }

    public final synchronized boolean update(long j, Function1<? super TaskItem, TaskItem> updateFn) {
        boolean z;
        Intrinsics.checkNotNullParameter(updateFn, "updateFn");
        TaskItem taskItem = this.store.get(Long.valueOf(j));
        z = false;
        if (taskItem != null) {
            TaskItem taskItemInvoke = updateFn.invoke(taskItem);
            if (taskItemInvoke != taskItem) {
                if (taskItemInvoke != null) {
                    this.store.put(Long.valueOf(j), taskItemInvoke);
                    z = true;
                }
            } else {
                z = true;
            }
        }
        return z;
    }

    public final synchronized TaskGroup getLatestAliveGroup(int i, String groupKey) {
        Intrinsics.checkNotNullParameter(groupKey, "groupKey");
        List<Long> list = this.groupKeyToId.get(new KindGroupKeyPair(i, groupKey));
        if (list == null) {
            return null;
        }
        ListIterator<Long> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            GroupItemsPair itemsForGroup = getItemsForGroup(listIterator.previous().longValue());
            if (itemsForGroup != null) {
                List<TaskItem> items = itemsForGroup.getItems();
                if (!(items instanceof Collection) || !items.isEmpty()) {
                    Iterator<T> it = items.iterator();
                    while (it.hasNext()) {
                        int i2 = WhenMappings.$EnumSwitchMapping$0[((TaskItem) it.next()).getState().ordinal()];
                        if (i2 == 1 || i2 == 2 || i2 == 3) {
                            return itemsForGroup.getGroup();
                        }
                    }
                }
            }
        }
        return null;
    }

    public final synchronized List<TaskGroup> getLatestGroups(int i, String groupKey) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(groupKey, "groupKey");
        List<Long> list = this.groupKeyToId.get(new KindGroupKeyPair(i, groupKey));
        if (list != null) {
            arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                TaskGroup taskGroup = this.groups.get(Long.valueOf(((Number) it.next()).longValue()));
                if (taskGroup != null) {
                    arrayList.add(taskGroup);
                }
            }
        } else {
            arrayList = null;
        }
        return arrayList;
    }
}
