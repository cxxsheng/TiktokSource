package cn.ever.cloud.android.entity;

import cn.ever.cloud.android.services.task.entity.TaskState;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TaskItemKt {

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TaskState.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[TaskState.Waiting.ordinal()] = 1;
            iArr[TaskState.Running.ordinal()] = 2;
            iArr[TaskState.Pause.ordinal()] = 3;
            iArr[TaskState.Succeeded.ordinal()] = 4;
            iArr[TaskState.Failed.ordinal()] = 5;
            iArr[TaskState.Deleted.ordinal()] = 6;
        }
    }

    public static final int toState(TaskState toState) {
        Intrinsics.checkNotNullParameter(toState, "$this$toState");
        switch (WhenMappings.$EnumSwitchMapping$0[toState.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 5;
            case 5:
                return 4;
            case 6:
                return 3;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
