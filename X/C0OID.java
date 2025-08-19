package X;

import com.bytedance.android.livesdk.livecommerce.promotion.card.Decision;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0OID, reason: invalid class name */
/* loaded from: classes7.dex */
public /* synthetic */ class C0OID {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Decision.values().length];
        try {
            iArr[Decision.PROMOTION_CARD_CLOSE_STYLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pla14.car.ExplainPlaybackCardPresenter$createLivePromotionCard$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
