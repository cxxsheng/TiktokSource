package X;

import com.bytedance.android.gamecp.base.gamedetail.BetaApplyStage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.11lm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public /* synthetic */ class C19638711lm {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BetaApplyStage.values().length];
        try {
            iArr[BetaApplyStage.NOT_SIGNED_UP.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.tit.bet.sig2.TitleBetaApplySignupButtonWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BetaApplyStage.SIGN_UP_FINISH.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.gam2.com3.tit.bet.sig2.TitleBetaApplySignupButtonWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BetaApplyStage.UN_SUPPORT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.g.bu.gam2.com3.tit.bet.sig2.TitleBetaApplySignupButtonWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
