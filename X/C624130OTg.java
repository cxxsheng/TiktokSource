package X;

import com.bytedance.android.ec.model.response.PriceDescriptionType;
import com.bytedance.android.ec.model.response.PromotionPriceType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0OTg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public /* synthetic */ class C624130OTg {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[PriceDescriptionType.values().length];
        try {
            iArr[PriceDescriptionType.TEXT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car6.com3.PromotionCardPriceComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PriceDescriptionType.REGULAR_PRICE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.liv.pro17.car6.com3.PromotionCardPriceComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PriceDescriptionType.EXCLUSIVE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.liv.pro17.car6.com3.PromotionCardPriceComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[PromotionPriceType.values().length];
        try {
            iArr2[PromotionPriceType.SHOW_PRICE.ordinal()] = 1;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.liv.pro17.car6.com3.PromotionCardPriceComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[PromotionPriceType.COUNT_DOWN.ordinal()] = 2;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.li.liv.pro17.car6.com3.PromotionCardPriceComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[PromotionPriceType.SHOW_TEXT.ordinal()] = 3;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.li.liv.pro17.car6.com3.PromotionCardPriceComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
