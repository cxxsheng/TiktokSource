package X;

import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1HBS, reason: invalid class name */
/* loaded from: classes48.dex */
public /* synthetic */ class C1HBS {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BdpTask.TaskType.values().length];
        try {
            iArr[BdpTask.TaskType.OWN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.bdp14.BdpPoolExecutor$priorityPoolQueue$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BdpTask.TaskType.CPU.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.app.ba.bdp14.BdpPoolExecutor$priorityPoolQueue$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
