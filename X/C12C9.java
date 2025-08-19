package X;

import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.12C9, reason: invalid class name */
/* loaded from: classes35.dex */
public /* synthetic */ class C12C9 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IXPlayApiForLive.IQueueState.values().length];
        try {
            iArr[IXPlayApiForLive.IQueueState.ERROR.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.hos11.clo1.IXPlayApiForLive$IQueueState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IXPlayApiForLive.IQueueState.INQUEUE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.hos11.clo1.IXPlayApiForLive$IQueueState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IXPlayApiForLive.IQueueState.DEQUEUE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.g.hos11.clo1.IXPlayApiForLive$IQueueState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IXPlayApiForLive.IQueueState.RANKING.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.g.hos11.clo1.IXPlayApiForLive$IQueueState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IXPlayApiForLive.IQueueState.READY.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.g.hos11.clo1.IXPlayApiForLive$IQueueState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IXPlayApiForLive.IQueueState.EXPIRE.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.g.hos11.clo1.IXPlayApiForLive$IQueueState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
