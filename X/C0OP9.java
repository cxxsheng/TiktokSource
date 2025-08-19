package X;

import android.os.SystemClock;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.PromotionBenefitLabel;
import com.bytedance.android.ec.model.promotion.ECUIPromotionV2;
import com.bytedance.android.ec.model.response.BizExtendParam;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.model.response.Product;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OP9, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OP9 {
    @JvmStatic
    public static final ECUIPromotionV2 LIZ(C0OPG c0opg, String str) throws JSONException {
        ECHotAtmosphere eCHotAtmosphereLJ;
        int iIntValue;
        int iIntValue2;
        String productId;
        String channelId;
        Integer channelType;
        String detailUrl;
        String shopId;
        String string;
        int iIntValue3;
        String leafCategory;
        ECUrlModel detailCover;
        List<PromotionBenefitLabel> listLIZ;
        String strLJIIIIZZ;
        String bizIdentity;
        C0OOM c0oomLIZ;
        C623160OPn c623160OPnLIZJ;
        C623220OPt c623220OPtLIZIZ;
        C0ONH c0onhLIZIZ;
        String strLIZIZ;
        List<C623180OPp> listLIZ2;
        List<C623180OPp> listLIZ3;
        List<ECRitTag> listLIZLLL;
        Integer dynamicRecommendIndex;
        Long itemType;
        boolean z;
        int i;
        String checkCallback = null;
        if (c0opg == null) {
            return null;
        }
        ECUIPromotionV2 eCUIPromotionV2 = new ECUIPromotionV2(SystemClock.elapsedRealtime());
        eCUIPromotionV2.setImage(c0opg.LJFF());
        C0ONV c0onvLJFF = c0opg.LJFF();
        if (c0onvLJFF != null) {
            eCHotAtmosphereLJ = c0onvLJFF.LJ();
        } else {
            eCHotAtmosphereLJ = null;
        }
        eCUIPromotionV2.setHotAtmosphere(eCHotAtmosphereLJ);
        eCUIPromotionV2.setPrice(c0opg.LJII());
        eCUIPromotionV2.setTitle(c0opg.LJIIL());
        eCUIPromotionV2.setBenefits(c0opg.LIZ());
        eCUIPromotionV2.setPurchase(c0opg.LJIIIZ());
        eCUIPromotionV2.setBlank(c0opg.LIZJ());
        eCUIPromotionV2.setExtend(c0opg.LJ());
        eCUIPromotionV2.setProduct(c0opg.LJIIIIZZ());
        String promotionId = c0opg.getPromotionId();
        String str2 = "";
        if (promotionId == null) {
            promotionId = "";
        }
        eCUIPromotionV2.setPromotionId(promotionId);
        eCUIPromotionV2.setStatus(c0opg.getStatus());
        Integer numLJI = c0opg.LJI();
        boolean z2 = false;
        if (numLJI != null) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = 0;
        }
        eCUIPromotionV2.setIronIndex(iIntValue);
        Integer numLJIIJ = c0opg.LJIIJ();
        if (numLJIIJ != null) {
            iIntValue2 = numLJIIJ.intValue();
        } else {
            iIntValue2 = 0;
        }
        eCUIPromotionV2.setRealIndex(iIntValue2);
        eCUIPromotionV2.setBizExtendParam(c0opg.LIZIZ());
        Map<String, String> mapLIZLLL = c0opg.LIZLLL();
        if (mapLIZLLL != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(mapLIZLLL);
            eCUIPromotionV2.setEventParams(linkedHashMap);
            eCUIPromotionV2.setHasDiscountPrice(mapLIZLLL.get("avl_discount"));
            if (mapLIZLLL.get("combination_id") != null) {
                z = true;
            } else {
                z = false;
            }
            eCUIPromotionV2.setShowCombination(z);
            eCUIPromotionV2.setRealPrice(mapLIZLLL.get("real_price"));
            eCUIPromotionV2.setSingleSku(Intrinsics.areEqual(mapLIZLLL.get("with_sku"), "0"));
            String str3 = mapLIZLLL.get("live_product_type");
            if (Intrinsics.areEqual(str3, "buynow_all")) {
                i = 1;
            } else if (Intrinsics.areEqual(str3, "buynow_part")) {
                i = 2;
            } else {
                i = 0;
            }
            eCUIPromotionV2.setFlashType(i);
            eCUIPromotionV2.setInsuranceProduct(Intrinsics.areEqual(mapLIZLLL.get("insurance_commodity_flag"), ProfileManager.VERSION));
        }
        eCUIPromotionV2.processEventParams();
        eCUIPromotionV2.setStandardEventTrack(c0opg.LJIIJJI());
        eCUIPromotionV2.setTrack(c0opg.LJIILIIL());
        Product productLJIIIIZZ = c0opg.LJIIIIZZ();
        if (productLJIIIIZZ == null || (productId = productLJIIIIZZ.getProductId()) == null) {
            productId = "";
        }
        eCUIPromotionV2.setProductId(productId);
        Product productLJIIIIZZ2 = c0opg.LJIIIIZZ();
        if (productLJIIIIZZ2 != null) {
            channelId = productLJIIIIZZ2.getChannelId();
        } else {
            channelId = null;
        }
        eCUIPromotionV2.setChannelId(channelId);
        Product productLJIIIIZZ3 = c0opg.LJIIIIZZ();
        if (productLJIIIIZZ3 != null) {
            channelType = productLJIIIIZZ3.getChannelType();
        } else {
            channelType = null;
        }
        eCUIPromotionV2.setChannelType(channelType);
        Product productLJIIIIZZ4 = c0opg.LJIIIIZZ();
        if (productLJIIIIZZ4 != null) {
            detailUrl = productLJIIIIZZ4.getDetailUrl();
        } else {
            detailUrl = null;
        }
        eCUIPromotionV2.setScheme(detailUrl);
        Product productLJIIIIZZ5 = c0opg.LJIIIIZZ();
        if (productLJIIIIZZ5 == null || (shopId = productLJIIIIZZ5.getShopId()) == null) {
            shopId = "";
        }
        eCUIPromotionV2.setShopId(shopId);
        Product productLJIIIIZZ6 = c0opg.LJIIIIZZ();
        if (productLJIIIIZZ6 != null && (itemType = productLJIIIIZZ6.getItemType()) != null) {
            string = itemType.toString();
        } else {
            string = null;
        }
        eCUIPromotionV2.setEventItemType(string);
        BizExtendParam bizExtendParamLIZIZ = c0opg.LIZIZ();
        if (bizExtendParamLIZIZ != null && (dynamicRecommendIndex = bizExtendParamLIZIZ.getDynamicRecommendIndex()) != null) {
            iIntValue3 = dynamicRecommendIndex.intValue();
        } else {
            iIntValue3 = 0;
        }
        eCUIPromotionV2.setDynamicRecommendIndex(iIntValue3);
        BizExtendParam bizExtendParamLIZIZ2 = c0opg.LIZIZ();
        if (bizExtendParamLIZIZ2 != null) {
            leafCategory = bizExtendParamLIZIZ2.getLeafCategory();
        } else {
            leafCategory = null;
        }
        eCUIPromotionV2.setLeafCategory(leafCategory);
        BizExtendParam bizExtendParamLIZIZ3 = c0opg.LIZIZ();
        if (bizExtendParamLIZIZ3 != null) {
            detailCover = bizExtendParamLIZIZ3.getDetailCover();
        } else {
            detailCover = null;
        }
        eCUIPromotionV2.setDetailCover(detailCover);
        eCUIPromotionV2.setLogid(str);
        try {
            JSONObject jSONObject = new JSONObject();
            C0OV6 c0ov6LIZLLL = ControllerCenter.LIZLLL(null, null);
            jSONObject.put("ecom_scene_id", C0OTZ.LIZIZ());
            jSONObject.put("anchor_id", c0ov6LIZLLL.LJJJJI());
            jSONObject.put("room_id", c0ov6LIZLLL.LJJJJJL());
            jSONObject.put("show_dou_campaign", 0);
            eCUIPromotionV2.setExtraTransmissibleLogParams(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ut.ecp14", "con1pro11v2", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
        eCUIPromotionV2.setEventLabel(LiveAudienceAvatarConfig.DEFAULT);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        C622930OOq c622930OOqLJIIL = c0opg.LJIIL();
        if (c622930OOqLJIIL != null && (listLIZLLL = c622930OOqLJIIL.LIZLLL()) != null) {
            linkedHashMap2.put("live_room_product_title_before", listLIZLLL);
        }
        C0OQ5 c0oq5LIZ = c0opg.LIZ();
        if (c0oq5LIZ != null && (listLIZ3 = c0oq5LIZ.LIZ()) != null) {
            Iterator<T> it = listLIZ3.iterator();
            while (it.hasNext()) {
                List<C622860OOj> listLIZ4 = ((C623180OPp) it.next()).LIZ();
                if (listLIZ4 != null) {
                    for (C622860OOj c622860OOj : listLIZ4) {
                        List<ECRitTag> listLJI = c622860OOj.LJI();
                        if (listLJI != null) {
                            linkedHashMap2.put("live_room_good_list_user_right", listLJI);
                        }
                        List<ECRitTag> listLIZLLL2 = c622860OOj.LIZLLL();
                        if (listLIZLLL2 != null) {
                            linkedHashMap2.put("live_info_under_title", listLIZLLL2);
                        }
                    }
                }
            }
        }
        eCUIPromotionV2.setRitTag(linkedHashMap2);
        C0OQ5 c0oq5LIZ2 = c0opg.LIZ();
        if (c0oq5LIZ2 != null && (listLIZ2 = c0oq5LIZ2.LIZ()) != null) {
            Iterator<T> it2 = listLIZ2.iterator();
            loop2: while (it2.hasNext()) {
                List<C622860OOj> listLIZ5 = ((C623180OPp) it2.next()).LIZ();
                if (listLIZ5 != null) {
                    Iterator<T> it3 = listLIZ5.iterator();
                    while (it3.hasNext()) {
                        listLIZ = ((C622860OOj) it3.next()).LIZ();
                        if (listLIZ != null) {
                            break loop2;
                        }
                    }
                }
            }
            listLIZ = null;
        } else {
            listLIZ = null;
        }
        eCUIPromotionV2.setBenefitLabels(listLIZ);
        C0OOL c0oolLJIIIZ = c0opg.LJIIIZ();
        if (c0oolLJIIIZ != null && (c0onhLIZIZ = c0oolLJIIIZ.LIZIZ()) != null && (strLIZIZ = c0onhLIZIZ.LIZIZ()) != null) {
            str2 = strLIZIZ;
        }
        eCUIPromotionV2.setCurrentLabel(str2);
        C623060OPd c623060OPdLJII = c0opg.LJII();
        if (c623060OPdLJII != null && (c623160OPnLIZJ = c623060OPdLJII.LIZJ()) != null && (c623220OPtLIZIZ = c623160OPnLIZJ.LIZIZ()) != null) {
            strLJIIIIZZ = C0OP7.LJIIIIZZ(c623220OPtLIZIZ.LIZIZ());
        } else {
            strLJIIIIZZ = null;
        }
        eCUIPromotionV2.setCostPrice(String.valueOf(strLJIIIIZZ));
        C0OOL c0oolLJIIIZ2 = c0opg.LJIIIZ();
        if (c0oolLJIIIZ2 != null && (c0oomLIZ = c0oolLJIIIZ2.LIZ()) != null && c0oomLIZ.LIZ() != null) {
            z2 = true;
        }
        eCUIPromotionV2.setCanAddShopCart(z2);
        Product productLJIIIIZZ7 = c0opg.LJIIIIZZ();
        if (productLJIIIIZZ7 != null) {
            bizIdentity = productLJIIIIZZ7.getBizIdentity();
        } else {
            bizIdentity = null;
        }
        eCUIPromotionV2.setBizIdentity(bizIdentity);
        BizExtendParam bizExtendParamLIZIZ4 = c0opg.LIZIZ();
        if (bizExtendParamLIZIZ4 != null) {
            checkCallback = bizExtendParamLIZIZ4.getCheckCallback();
        }
        eCUIPromotionV2.setCheckCallback(checkCallback);
        return eCUIPromotionV2;
    }
}
