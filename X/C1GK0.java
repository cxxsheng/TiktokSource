package X;

import com.bytedance.android.live.core.launch.AbsTask;
import com.bytedance.android.live.initialize.IWTOSingleTask;
import com.bytedance.android.live.initialize.WTOExecutePeriod;
import com.bytedance.android.live.initialize.WTOPriorityType;
import com.bytedance.android.live.initialize.WTOThreadType;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GK0, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GK0 implements IWTOSingleTask {
    public final AbsTask LIZ;
    public final WTOExecutePeriod LIZIZ;
    public final WTOPriorityType LIZJ;
    public final WTOThreadType LIZLLL;
    public final List<Integer> LJ;

    @Override // com.bytedance.android.live.initialize.IWTOSingleTask
    public final List<Integer> taskDependencies() {
        return this.LJ;
    }

    @Override // com.bytedance.android.live.initialize.IWTOTask
    public final WTOExecutePeriod taskExecutePeriod() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.live.initialize.IWTOTask
    public final WTOPriorityType taskPriorityType() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.live.initialize.IWTOTask
    public final WTOThreadType taskThreadType() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.live.initialize.IWTOTask
    public final boolean cancelable() {
        return IWTOSingleTask.DefaultImpls.cancelable(this);
    }

    @Override // com.bytedance.android.live.initialize.IWTOTask
    public final boolean isEffective() {
        return IWTOSingleTask.DefaultImpls.isEffective(this);
    }

    @Override // com.bytedance.android.live.initialize.IWTOTask
    public final void run() {
        this.LIZ.start();
    }

    @Override // com.bytedance.android.live.initialize.IWTOTask
    public final List<Integer> taskCategoryList() {
        return new ArrayList();
    }

    @Override // com.bytedance.android.live.initialize.IWTOTask
    public final int taskID() {
        return this.LIZ.getTaskId();
    }

    @Override // com.bytedance.android.live.initialize.IWTOTask
    public final String taskBusinessInfo() throws Exception {
        String taskBusinessInfo = this.LIZ.getTaskBusinessInfo();
        Intrinsics.checkNotNullExpressionValue(taskBusinessInfo, "getTaskBusinessInfo(...)");
        return taskBusinessInfo;
    }

    public C1GK0(AbsTask task, WTOExecutePeriod.LAUNCH period, WTOPriorityType priorityType, WTOThreadType threadType) {
        List<Integer> dependencies = CollectionsKt__CollectionsKt.emptyList();
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(period, "period");
        Intrinsics.checkNotNullParameter(priorityType, "priorityType");
        Intrinsics.checkNotNullParameter(threadType, "threadType");
        Intrinsics.checkNotNullParameter(dependencies, "dependencies");
        this.LIZ = task;
        this.LIZIZ = period;
        this.LIZJ = priorityType;
        this.LIZLLL = threadType;
        this.LJ = dependencies;
    }
}
