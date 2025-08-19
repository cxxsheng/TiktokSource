package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.yoga.YogaMeasureMode;

/* renamed from: X.0E3R, reason: invalid class name */
/* loaded from: classes53.dex */
public /* synthetic */ class C0E3R {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[YogaMeasureMode.values().length];
        try {
            iArr[YogaMeasureMode.AT_MOST.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.slicecard.viewmanager.ShopPriceViewManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[YogaMeasureMode.EXACTLY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.sto.slicecard.viewmanager.ShopPriceViewManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
