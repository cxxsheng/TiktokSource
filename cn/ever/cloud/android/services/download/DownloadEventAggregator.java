package cn.ever.cloud.android.services.download;

import cn.ever.cloud.android.services.task.entity.ItemProgress;
import cn.ever.cloud.android.services.task.entity.TaskGroup;
import cn.ever.cloud.android.services.task.entity.TaskGroupEvent;
import cn.ever.cloud.android.services.task.entity.TaskGroupEventAggregator;
import cn.ever.cloud.android.services.task.entity.TaskItem;
import cn.ever.cloud.android.services.task.entity.TaskState;
import cn.ever.cloud.android.services.upload.FailedItem;
import cn.ever.cloud.utils.LogHelper;
import cn.ever.cloud.utils.error.EpError;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DownloadEventAggregator implements TaskGroupEventAggregator<DownloadGroupEvent> {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TaskState.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[TaskState.Running.ordinal()] = 1;
            iArr[TaskState.Failed.ordinal()] = 2;
            iArr[TaskState.Pause.ordinal()] = 3;
            iArr[TaskState.Deleted.ordinal()] = 4;
            iArr[TaskState.Succeeded.ordinal()] = 5;
        }
    }

    @Override // cn.ever.cloud.android.services.task.entity.TaskGroupEventAggregator
    public ItemProgress aggregateProgress(List<TaskItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return TaskGroupEventAggregator.DefaultImpls.aggregateProgress(this, items);
    }

    @Override // cn.ever.cloud.android.services.task.entity.TaskGroupEventAggregator
    public /* bridge */ /* synthetic */ TaskGroupEvent aggregateGroupEvent(TaskGroup taskGroup, List list) {
        return aggregateGroupEvent(taskGroup, (List<TaskItem>) list);
    }

    @Override // cn.ever.cloud.android.services.task.entity.TaskGroupEventAggregator
    public DownloadGroupEvent aggregateGroupEvent(TaskGroup taskGroup, List<TaskItem> items) {
        boolean z;
        TaskState taskState;
        DownloadCompleteExtra downloadCompleteExtra;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(taskGroup, "taskGroup");
        Intrinsics.checkNotNullParameter(items, "items");
        long id = taskGroup.getId();
        ItemProgress itemProgressAggregateProgress = aggregateProgress(items);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int i = 0;
        for (TaskItem taskItem : items) {
            Long groupId = taskItem.getGroupId();
            if (groupId != null && groupId.longValue() == id) {
                int i2 = WhenMappings.$EnumSwitchMapping$0[taskItem.getState().ordinal()];
                if (i2 != 1) {
                    String humanMessage = null;
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 != 4) {
                                if (i2 == 5) {
                                    Object obj = taskItem.getParams().getInner().get(DownloadCompleteExtra.class);
                                    if (obj != null && (downloadCompleteExtra = (DownloadCompleteExtra) obj) != null) {
                                        arrayList4.add(downloadCompleteExtra.getPath());
                                    } else {
                                        LogHelper.INSTANCE.e("DownloadGroupEventAggregator", "cannot get DownloadCompleteExtra from item.param");
                                    }
                                }
                            } else {
                                i++;
                                LogHelper.INSTANCE.e("DownloadGroupEventAggregator", "consider item deleted as abnormal state, deleted items should not reach here.");
                            }
                        } else {
                            arrayList3.add(taskItem.getItemKey());
                        }
                    } else {
                        String itemKey = taskItem.getItemKey();
                        EpError error = taskItem.getError();
                        if (error != null) {
                            numValueOf = Integer.valueOf(error.getCode());
                        } else {
                            numValueOf = null;
                        }
                        EpError error2 = taskItem.getError();
                        if (error2 != null) {
                            humanMessage = error2.getHumanMessage();
                        }
                        arrayList2.add(new FailedItem(itemKey, numValueOf, humanMessage));
                    }
                } else {
                    arrayList.add(taskItem.getItemKey());
                }
            } else {
                LogHelper logHelper = LogHelper.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("param: taskGroup.id=");
                sb.append(id);
                sb.append(", found item.groupId=");
                sb.append(taskItem.getGroupId());
                logHelper.e("DownloadGroupEventAggregator", StringBuilderCache.release(sb));
            }
        }
        if (arrayList4.size() + arrayList2.size() + i + arrayList3.size() == items.size()) {
            z = true;
        } else {
            z = false;
        }
        if (items.isEmpty()) {
            taskState = TaskState.Succeeded;
        } else if (!z) {
            taskState = TaskState.Running;
        } else if (arrayList4.size() == items.size()) {
            taskState = TaskState.Succeeded;
        } else if (!arrayList3.isEmpty()) {
            taskState = TaskState.Pause;
        } else if (!arrayList2.isEmpty()) {
            taskState = TaskState.Failed;
        } else {
            LogHelper.INSTANCE.e("DownloadGroupEventAggregator", "unreachable state");
            taskState = TaskState.Failed;
        }
        return new DownloadGroupEvent(id, taskGroup.getKey(), itemProgressAggregateProgress, taskGroup.getKind(), taskState, items.size(), arrayList4.size(), arrayList, arrayList2, arrayList3, arrayList4);
    }
}
