package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.payment.trackevent.CeRePurChaseButtonStatus;

/* renamed from: X.0UNd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C775420UNd {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CeRePurChaseButtonStatus.values().length];
        try {
            iArr[CeRePurChaseButtonStatus.PRICE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.rep17.bot.IAPRePurchaseBtnPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CeRePurChaseButtonStatus.CONFIRM.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pay.rep17.bot.IAPRePurchaseBtnPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
