package X;

import com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudConstant$ResultType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0zQY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1899750zQY {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AwemeCloudConstant$ResultType.values().length];
        try {
            iArr[AwemeCloudConstant$ResultType.Success.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.cp.ha.clo3.CallContainerApiHandler$handleApi$cloudRequestListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AwemeCloudConstant$ResultType.NotLogin.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.se.cp.ha.clo3.CallContainerApiHandler$handleApi$cloudRequestListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AwemeCloudConstant$ResultType.RequestTimeout.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.bd.ap.m.se.cp.ha.clo3.CallContainerApiHandler$handleApi$cloudRequestListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AwemeCloudConstant$ResultType.NetworkError.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.bd.ap.m.se.cp.ha.clo3.CallContainerApiHandler$handleApi$cloudRequestListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AwemeCloudConstant$ResultType.LoginFail.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.bd.ap.m.se.cp.ha.clo3.CallContainerApiHandler$handleApi$cloudRequestListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AwemeCloudConstant$ResultType.RefreshSidFail.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.bd.ap.m.se.cp.ha.clo3.CallContainerApiHandler$handleApi$cloudRequestListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
