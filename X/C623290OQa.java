package X;

import com.bytedance.android.ec.model.response.PromotionBenefitType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0OQa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public /* synthetic */ class C623290OQa {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PromotionBenefitType.values().length];
        try {
            iArr[PromotionBenefitType.ELASTIC_TITLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car6.inf7.PromotionCardInfoLineContainer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PromotionBenefitType.TAG.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.liv.pro17.car6.inf7.PromotionCardInfoLineContainer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PromotionBenefitType.BENEFIT_LABEL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.liv.pro17.car6.inf7.PromotionCardInfoLineContainer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PromotionBenefitType.PROGRESS_BAR.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.liv.pro17.car6.inf7.PromotionCardInfoLineContainer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PromotionBenefitType.CUSTOM_TAG.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.li.liv.pro17.car6.inf7.PromotionCardInfoLineContainer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PromotionBenefitType.TAG_PLATFORM.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.li.liv.pro17.car6.inf7.PromotionCardInfoLineContainer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
