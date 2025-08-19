package X;

import com.bytedance.android.shopping.anchorv4.voavhs.shop.AnchorV4ShopAndStoreView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0CgO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public /* synthetic */ class C324090CgO {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AnchorV4ShopAndStoreView.StarType.values().length];
        try {
            iArr[AnchorV4ShopAndStoreView.StarType.FULL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.sho1.AnchorV4ShopAndStoreView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AnchorV4ShopAndStoreView.StarType.HALF.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.anc1.vo.sho1.AnchorV4ShopAndStoreView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AnchorV4ShopAndStoreView.StarType.BLANK.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.sh.anc1.vo.sho1.AnchorV4ShopAndStoreView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
