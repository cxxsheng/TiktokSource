package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.business.twostep.bean.TwoStepAuthWayType;

/* renamed from: X.0VMv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C800820VMv {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TwoStepAuthWayType.values().length];
        try {
            iArr[TwoStepAuthWayType.WX_OAUTH_VERIFY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.tw.be.TwoStepAuthByThirdPartyData$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TwoStepAuthWayType.QQ_OAUTH_VERIFY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ac.bu.tw.be.TwoStepAuthByThirdPartyData$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TwoStepAuthWayType.TT_OAUTH_VERIFY.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ac.bu.tw.be.TwoStepAuthByThirdPartyData$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TwoStepAuthWayType.WEIBO_OAUTH_VERIFY.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ac.bu.tw.be.TwoStepAuthByThirdPartyData$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
