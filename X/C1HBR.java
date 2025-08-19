package X;

import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1HBR, reason: invalid class name */
/* loaded from: classes48.dex */
public /* synthetic */ class C1HBR {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BdpTask.Stage.values().length];
        try {
            iArr[BdpTask.Stage.DELAY_FIN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.bdp14.BdpPoolImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BdpTask.Stage.QUEUE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.app.ba.bdp14.BdpPoolImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
