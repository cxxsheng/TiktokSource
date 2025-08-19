package X;

import com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1C6I, reason: invalid class name */
/* loaded from: classes43.dex */
public /* synthetic */ class C1C6I {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SocketRequest.StateType.values().length];
        try {
            iArr[SocketRequest.StateType.ON_OPEN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.cp.ha.clo3.CreateCloudSocketTaskSyncApiHandler$handleApi$result$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SocketRequest.StateType.ON_MESSAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.se.cp.ha.clo3.CreateCloudSocketTaskSyncApiHandler$handleApi$result$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SocketRequest.StateType.ON_CLOSING.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.bd.ap.m.se.cp.ha.clo3.CreateCloudSocketTaskSyncApiHandler$handleApi$result$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SocketRequest.StateType.ON_CLOSED.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.bd.ap.m.se.cp.ha.clo3.CreateCloudSocketTaskSyncApiHandler$handleApi$result$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SocketRequest.StateType.ON_FAIL.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.bd.ap.m.se.cp.ha.clo3.CreateCloudSocketTaskSyncApiHandler$handleApi$result$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
