package X;

import com.bytedance.android.livesdk.livecommerce.promotion.card.widget.ECLargePriceAutoLocateLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.08fJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public /* synthetic */ class C2215008fJ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ECLargePriceAutoLocateLayout.AutoLocateMode.values().length];
        try {
            iArr[ECLargePriceAutoLocateLayout.AutoLocateMode.HIDE_MODE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car.w.ECLargePriceAutoLocateLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ECLargePriceAutoLocateLayout.AutoLocateMode.REVERSE_MODE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.liv.pro17.car.w.ECLargePriceAutoLocateLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
