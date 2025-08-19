package X;

import com.bytedance.android.ec.model.response.BottomBannerType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.01fj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public /* synthetic */ class C434001fj {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BottomBannerType.values().length];
        try {
            iArr[BottomBannerType.TryOn.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car6.com3.PromotionCardImageComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
