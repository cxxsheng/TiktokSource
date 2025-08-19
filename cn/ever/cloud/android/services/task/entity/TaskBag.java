package cn.ever.cloud.android.services.task.entity;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes6.dex */
public final class TaskBag implements Iterable<TaskItem>, KMappedMarker {
    public List<TaskItem> completed;
    public List<TaskItem> failed;
    public List<TaskItem> paused;
    public List<TaskItem> running;
    public List<TaskItem> waiting;

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TaskState.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[TaskState.Running.ordinal()] = 1;
            iArr[TaskState.Waiting.ordinal()] = 2;
            iArr[TaskState.Succeeded.ordinal()] = 3;
            iArr[TaskState.Failed.ordinal()] = 4;
            iArr[TaskState.Pause.ordinal()] = 5;
        }
    }

    public final List<TaskItem> getCompleted() {
        return this.completed;
    }

    public final List<TaskItem> getFailed() {
        return this.failed;
    }

    public final List<TaskItem> getPaused() {
        return this.paused;
    }

    public final List<TaskItem> getRunning() {
        return this.running;
    }

    public final List<TaskItem> getWaiting() {
        return this.waiting;
    }

    @Override // java.lang.Iterable
    public Iterator<TaskItem> iterator() {
        return SequencesKt___SequencesKt.plus(SequencesKt___SequencesKt.plus(SequencesKt___SequencesKt.plus(SequencesKt___SequencesKt.plus(CollectionsKt___CollectionsKt.asSequence(this.running), (Iterable) this.waiting), (Iterable) this.completed), (Iterable) this.failed), (Iterable) this.paused).iterator();
    }

    public TaskBag(Collection<TaskItem> taskItems) {
        Intrinsics.checkNotNullParameter(taskItems, "taskItems");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        for (TaskItem taskItem : taskItems) {
            int i = WhenMappings.$EnumSwitchMapping$0[taskItem.getState().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                arrayList5.add(taskItem);
                            }
                        } else {
                            arrayList4.add(taskItem);
                        }
                    } else {
                        arrayList3.add(taskItem);
                    }
                } else {
                    arrayList2.add(taskItem);
                }
            } else {
                arrayList.add(taskItem);
            }
        }
        this.running = arrayList;
        this.waiting = arrayList2;
        this.completed = arrayList3;
        this.failed = arrayList4;
        this.paused = arrayList5;
    }

    public final void merge(TaskBag other) {
        Intrinsics.checkNotNullParameter(other, "other");
        List<TaskItem> list = this.running;
        List<TaskItem> list2 = this.waiting;
        List<TaskItem> list3 = this.completed;
        List<TaskItem> list4 = this.failed;
        List<TaskItem> list5 = this.paused;
        if (TypeIntrinsics.isMutableList(list) && TypeIntrinsics.isMutableList(list2) && TypeIntrinsics.isMutableList(list3) && TypeIntrinsics.isMutableList(list4) && TypeIntrinsics.isMutableList(list5)) {
            list.addAll(other.running);
            list2.addAll(other.waiting);
            list3.addAll(other.completed);
            list4.addAll(other.failed);
            list5.addAll(other.paused);
            return;
        }
        throw new IllegalStateException("function merge cannot apply TaskBag with ImMutableList.");
    }

    public final TaskBag taskBagForKind(int i) {
        List<TaskItem> list = this.running;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((TaskItem) obj).getKind() == i) {
                arrayList.add(obj);
            }
        }
        List<TaskItem> list2 = this.waiting;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (((TaskItem) obj2).getKind() == i) {
                arrayList2.add(obj2);
            }
        }
        List<TaskItem> list3 = this.completed;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list3) {
            if (((TaskItem) obj3).getKind() == i) {
                arrayList3.add(obj3);
            }
        }
        List<TaskItem> list4 = this.failed;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : list4) {
            if (((TaskItem) obj4).getKind() == i) {
                arrayList4.add(obj4);
            }
        }
        List<TaskItem> list5 = this.paused;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj5 : list5) {
            if (((TaskItem) obj5).getKind() == i) {
                arrayList5.add(obj5);
            }
        }
        return new TaskBag(arrayList, arrayList2, arrayList3, arrayList4, arrayList5);
    }

    public TaskBag(List<TaskItem> running, List<TaskItem> waiting, List<TaskItem> completed, List<TaskItem> failed, List<TaskItem> paused) {
        Intrinsics.checkNotNullParameter(running, "running");
        Intrinsics.checkNotNullParameter(waiting, "waiting");
        Intrinsics.checkNotNullParameter(completed, "completed");
        Intrinsics.checkNotNullParameter(failed, "failed");
        Intrinsics.checkNotNullParameter(paused, "paused");
        this.running = running;
        this.waiting = waiting;
        this.completed = completed;
        this.failed = failed;
        this.paused = paused;
    }
}
