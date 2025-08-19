package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.openplatform.auth.ui.AuthVerifyCodePanel;

/* renamed from: X.1AAe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2179171AAe {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AuthVerifyCodePanel.Companion.ConfirmButtonState.values().length];
        try {
            iArr[AuthVerifyCodePanel.Companion.ConfirmButtonState.INPUT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.aut.ui.AuthVerifyCodePanel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AuthVerifyCodePanel.Companion.ConfirmButtonState.VERIFY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.aut.ui.AuthVerifyCodePanel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AuthVerifyCodePanel.Companion.ConfirmButtonState.DONE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.o.aut.ui.AuthVerifyCodePanel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
