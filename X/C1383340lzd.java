package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.payment.TrialTimeType;

/* renamed from: X.0lzd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1383340lzd {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TrialTimeType.values().length];
        try {
            iArr[TrialTimeType.RECOMMEND.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pay.pre.BottomBtnPresenter$showReeditCloseFeatEnsureDialog$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TrialTimeType.CUSTOM.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.pay.pre.BottomBtnPresenter$showReeditCloseFeatEnsureDialog$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
