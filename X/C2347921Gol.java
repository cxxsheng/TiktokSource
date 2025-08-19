package X;

import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.buynow.data.remote.BuyNowAppInfos;
import com.bytedance.android.shopping.buynow.data.remote.BuyNowSubBTypes;

/* renamed from: X.1Gol, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2347921Gol {
    public static final int LIZ = C337620D5h.LJIILJJIL(ECAppInfoService.INSTANCE.getAppId(), 1128);

    public static int LIZ() {
        C2347931Gom c2347931Gom = BuyNowAppInfos.Companion;
        int i = LIZ;
        c2347931Gom.getClass();
        for (BuyNowAppInfos buyNowAppInfos : BuyNowAppInfos.values()) {
            if (buyNowAppInfos.getAid() == i) {
                return buyNowAppInfos.getBType();
            }
        }
        return 2;
    }

    public static int LIZIZ(boolean z) {
        BuyNowSubBTypes.Companion.getClass();
        if (z) {
            return C337620D5h.LJIILJJIL(ECAppInfoService.INSTANCE.getAppId(), 1128);
        }
        return BuyNowSubBTypes.H5.getType();
    }
}
