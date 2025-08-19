package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.bussiness.txlogin.LoginFailErrorType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.12BK, reason: invalid class name */
/* loaded from: classes35.dex */
public /* synthetic */ class C12BK {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LoginFailErrorType.values().length];
        try {
            iArr[LoginFailErrorType.MINOR_BLOCK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.di.TxLoginDialog$onPageResume$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LoginFailErrorType.NO_REAL_NAME.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.g.cl.di.TxLoginDialog$onPageResume$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
