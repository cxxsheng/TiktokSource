package X;

import android.text.TextUtils;
import com.bytedance.android.ec.common.api.IECCommonService;
import com.bytedance.android.ec.common.api.ILiveCommerceService;
import com.bytedance.android.ec.model.promotion.ECUICampaign;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECPromotionCampaign;
import com.bytedance.android.ec.sdk.ECSdk;
import java.util.List;

/* renamed from: X.0OI9, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OI9 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(List list, ECUIPromotion eCUIPromotion, long j) {
        IECCommonService iECCommonService;
        ECUICampaign eCUICampaignConvertCampaign;
        if (eCUIPromotion == null) {
            return;
        }
        long j2 = j / 1000;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ECPromotionCampaign eCPromotionCampaign = (ECPromotionCampaign) list.get(i);
                ECSdk eCSdk = ECSdk.INSTANCE;
                ILiveCommerceService iLiveCommerceService = (ILiveCommerceService) eCSdk.getService(ILiveCommerceService.class);
                if (iLiveCommerceService != null && iLiveCommerceService.checkCampaign(eCPromotionCampaign, j2) && (iECCommonService = (IECCommonService) eCSdk.getService(IECCommonService.class)) != null && (eCUICampaignConvertCampaign = iECCommonService.convertCampaign(eCPromotionCampaign, j2)) != null && TextUtils.equals(eCUIPromotion.getPromotionId(), eCPromotionCampaign.promotionId)) {
                    eCUIPromotion.setCampaign(eCUICampaignConvertCampaign);
                }
            }
        }
    }
}
