package X;

import com.bytedance.android.livesdk.livecommerce.network.response.PromotionHeaderTabStyleType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1010, reason: invalid class name */
/* loaded from: classes33.dex */
public /* synthetic */ class AnonymousClass1010 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PromotionHeaderTabStyleType.values().length];
        try {
            iArr[PromotionHeaderTabStyleType.NO_BORDER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro23.vie1.LivePromotionListViewModel$onSuccessCallback$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PromotionHeaderTabStyleType.ROUND_RECT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.liv.pro23.vie1.LivePromotionListViewModel$onSuccessCallback$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PromotionHeaderTabStyleType.DESIGN_UPGRADE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.liv.pro23.vie1.LivePromotionListViewModel$onSuccessCallback$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
