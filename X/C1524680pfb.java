package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.service.security.LynxSecurityErrorCode;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0pfb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1524680pfb {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LynxSecurityErrorCode.values().length];
        try {
            iArr[LynxSecurityErrorCode.LynxSecurityErrorCodeErrorSign.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.ar.str.pro4.cli.LynxSignVerifyStrategyProvider$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LynxSecurityErrorCode.LynxSecurityErrorCodePKNotFound.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.ar.str.pro4.cli.LynxSignVerifyStrategyProvider$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LynxSecurityErrorCode.LynxSecurityErrorCodeUnSigned.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.ar.str.pro4.cli.LynxSignVerifyStrategyProvider$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
