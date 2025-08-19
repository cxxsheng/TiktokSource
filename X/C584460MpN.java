package X;

import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.shopping.mall.homepage.card.ECMallLoginGuideCard;
import com.facebook.imagepipeline.common.Priority;
import java.util.HashMap;

/* renamed from: X.0MpN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C584460MpN {
    public static void LIZ(String str) {
        InterfaceC589740Mxt iHybridHostFrescoService;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (iHybridHostFrescoService = iHybridHostServiceObtainECHostService.getIHybridHostFrescoService()) != null) {
            String strLJIIJJI = C589700Mxp.LJIIJJI(str);
            if (strLJIIJJI == null) {
                strLJIIJJI = ECMallLoginGuideCard.f7167t.getValue();
            }
            iHybridHostFrescoService.LJFF(strLJIIJJI, Priority.IMMEDIATE, "ec_na_mall", "ec_mall_login_guide_card", new HashMap<>(), true, "ec_mall_image_cache", null, null);
        }
    }
}
