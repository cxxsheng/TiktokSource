package X;

import com.bytedance.android.live.initialize.IWTORepeatableTask;
import com.bytedance.android.live.initialize.WTOExecutePeriod;
import com.bytedance.android.live.initialize.WTOPriorityType;
import com.bytedance.android.live.initialize.WTOSceneType;
import com.bytedance.android.live.initialize.WTOThreadType;
import com.bytedance.android.live.initialize.WTOThreadWorkType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IEK, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IEK implements IWTORepeatableTask {
    public final String LIZ;
    public final Map<String, String> LIZIZ;
    public final Object LIZJ;

    @Override // com.bytedance.android.live.initialize.IWTOTask
    public final String taskBusinessInfo() {
        return "WTO-LiveLoggerReportTask";
    }

    @Override // com.bytedance.android.live.initialize.IWTOTask
    public final int taskID() {
        return 1031;
    }

    @Override // com.bytedance.android.live.initialize.IWTOTask
    public final WTOExecutePeriod taskExecutePeriod() {
        return WTOExecutePeriod.COMMON.INSTANCE;
    }

    @Override // com.bytedance.android.live.initialize.IWTOTask
    public final WTOPriorityType taskPriorityType() {
        return WTOPriorityType.SCHEDULE;
    }

    @Override // com.bytedance.android.live.initialize.IWTORepeatableTask
    public final WTOSceneType taskSceneType() {
        return WTOSceneType.COMMON;
    }

    @Override // com.bytedance.android.live.initialize.IWTOTask
    public final WTOThreadType taskThreadType() {
        return WTOThreadType.WorkerThread;
    }

    @Override // com.bytedance.android.live.initialize.IWTORepeatableTask
    public final WTOThreadWorkType taskThreadWorkType() {
        return WTOThreadWorkType.CPU_FIXED;
    }

    @Override // com.bytedance.android.live.initialize.IWTOTask
    public final boolean cancelable() {
        return IWTORepeatableTask.DefaultImpls.cancelable(this);
    }

    @Override // com.bytedance.android.live.initialize.IWTOTask
    public final boolean isEffective() {
        return IWTORepeatableTask.DefaultImpls.isEffective(this);
    }

    @Override // com.bytedance.android.live.initialize.IWTOTask
    public final List<Integer> taskCategoryList() {
        return new ArrayList();
    }

    @Override // com.bytedance.android.live.initialize.IWTOTask
    public final void run() {
        C2359291HGy.LIZLLL().sendLogWithPrefixCheck(this.LIZ, true, true, this.LIZIZ, this.LIZJ);
    }

    public C1IEK(Object args, String eventName, Map map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(args, "args");
        this.LIZ = eventName;
        this.LIZIZ = map;
        this.LIZJ = args;
    }
}
