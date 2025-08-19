package X;

import X.C0D9L;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.common.api.IECCommonService;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerMarketingService;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.hybrid.ab.HybridSettingKey;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.monitor.IMonitorService;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.core.utils.WebEventUtil;
import com.bytedance.android.ec.core.vmsdk.VmSdkSetting;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.BuyNowPreloadParams;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ECBoltParam;
import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import com.bytedance.android.ec.model.order.ECOrderTrackerData;
import com.bytedance.android.ec.model.order.ILogClickBuyButtonCallback;
import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.ec.model.order.ProductDetailPageParams;
import com.bytedance.android.ec.model.order.ProductPurchaseInfo;
import com.bytedance.android.ec.model.order.UltimateBuySingleSkuParams;
import com.bytedance.android.ec.model.response.anchorv3.GroupInfo;
import com.bytedance.android.ec.model.response.anchorv3.InnerFlowSchema;
import com.bytedance.android.ec.model.response.anchorv3.OrderStatus;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductButtonStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.response.anchorv3.ShortVideoSchema;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO;
import com.bytedance.android.shopping.anchorv3.utils.ECSimpleSkuOrderUrlUtils;
import com.bytedance.android.shopping.anchorv3.utils.purchaseV2.Business;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.data.api.ChainPoint;
import com.bytedance.android.shopping.data.api.IChainMonitor;
import com.bytedance.android.shopping.data.api.IECBuyNowService;
import com.bytedance.android.shopping.data.api.IECSkuYataService;
import com.bytedance.android.shopping.verify.AuthUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0D9L, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D9L {
    public static final C0D9L LIZ = new C0D9L();

    /* JADX WARN: Removed duplicated region for block: B:135:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03c8 A[Catch: all -> 0x03d5, TryCatch #3 {all -> 0x03d5, blocks: (B:208:0x0380, B:209:0x03c4, B:211:0x03c8, B:212:0x03cc), top: B:500:0x0380 }] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x077e A[PHI: r37
      0x077e: PHI (r37v4 java.lang.String) = (r37v0 java.lang.String), (r37v5 java.lang.String) binds: [B:406:0x077c, B:404:0x0778] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0784 A[PHI: r37
      0x0784: PHI (r37v3 java.lang.String) = (r37v0 java.lang.String), (r37v4 java.lang.String) binds: [B:406:0x077c, B:408:0x0782] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:493:0x094e A[PHI: r37 r38
      0x094e: PHI (r37v1 java.lang.String) = (r37v3 java.lang.String), (r37v4 java.lang.String) binds: [B:410:0x0786, B:408:0x0782] A[DONT_GENERATE, DONT_INLINE]
      0x094e: PHI (r38v0 java.lang.String) = (r38v2 java.lang.String), (r38v3 java.lang.String) binds: [B:410:0x0786, B:408:0x0782] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(final androidx.fragment.app.FragmentActivity r90, final com.bytedance.android.ec.model.order.ECOrderTrackerData r91, final com.bytedance.android.ec.model.order.ProductPurchaseInfo r92, final com.bytedance.android.ec.model.order.ProductDetailPageParams r93, java.lang.Boolean r94, final com.bytedance.android.btm.api.model.BtmModel r95, com.bytedance.android.ec.model.order.ILogClickBuyButtonCallback r96, kotlin.jvm.functions.Function1 r97, final com.bytedance.android.ec.model.BuyNowPreloadParams r98, java.lang.String r99) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0D9L.LJFF(androidx.fragment.app.FragmentActivity, com.bytedance.android.ec.model.order.ECOrderTrackerData, com.bytedance.android.ec.model.order.ProductPurchaseInfo, com.bytedance.android.ec.model.order.ProductDetailPageParams, java.lang.Boolean, com.bytedance.android.btm.api.model.BtmModel, com.bytedance.android.ec.model.order.ILogClickBuyButtonCallback, kotlin.jvm.functions.Function1, com.bytedance.android.ec.model.BuyNowPreloadParams, java.lang.String):void");
    }

    public static boolean LIZLLL(PromotionProductStruct promotionProductStruct) {
        int iIntValue;
        Integer orderStatus;
        PromotionProductExtraStruct extraInfo = promotionProductStruct.getExtraInfo();
        if (extraInfo == null || !Intrinsics.areEqual(extraInfo.isVirtualProduct(), Boolean.TRUE)) {
            return false;
        }
        PromotionProductButtonStruct promotionProductButtonStructLJ = C0D9W.LJ(promotionProductStruct);
        if (promotionProductButtonStructLJ != null && (orderStatus = promotionProductButtonStructLJ.getOrderStatus()) != null) {
            iIntValue = orderStatus.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue <= OrderStatus.UN_BUY.getSTATUS()) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(int i, PromotionProductStruct promotionProductStruct) {
        PromotionProductButtonStruct promotionProductButtonStructLJ;
        if (i != 3) {
            return false;
        }
        PromotionProductExtraStruct extraInfo = promotionProductStruct.getExtraInfo();
        if (extraInfo != null && Intrinsics.areEqual(extraInfo.isVirtualProduct(), Boolean.TRUE)) {
            PromotionProductExtraStruct extraInfo2 = promotionProductStruct.getExtraInfo();
            if (extraInfo2 == null || !Intrinsics.areEqual(extraInfo2.isVirtualProduct(), Boolean.TRUE) || (promotionProductButtonStructLJ = C0D9W.LJ(promotionProductStruct)) == null) {
                return false;
            }
            Integer orderStatus = promotionProductButtonStructLJ.getOrderStatus();
            int status = OrderStatus.UN_BUY.getSTATUS();
            if (orderStatus == null || orderStatus.intValue() != status) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(android.content.Context r6, com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r7, java.lang.String r8) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "product"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct r0 = r7.getBaseInfo()
            if (r0 == 0) goto Ld1
            boolean r1 = r0.isInsuranceProduct()
            r0 = 1
            if (r1 != r0) goto Ld1
            boolean r0 = kotlin.text.StringsKt.isBlank(r8)
            if (r0 == 0) goto L28
            r0 = 2131853979(0x7f11829b, float:1.934162E38)
            com.bytedance.common.utility.UIUtils.displayToast(r6, r0)
        L28:
            java.lang.String r0 = "ecom_entrance_form"
            java.lang.String r1 = "follow_status"
            java.lang.String r2 = "ad_id"
            java.lang.String r3 = "creative_id"
            java.lang.String r4 = "is_other_channel"
            java.lang.String r5 = "ecom_group_type"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1, r2, r3, r4, r5}
            java.util.Set r5 = kotlin.collections.SetsKt__SetsKt.setOf(r0)
            X.0Cta r0 = X.C332270Cta.LIZ
            r0.getClass()
            android.app.Activity r1 = X.C332270Cta.LIZ(r6)
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            r2 = 0
            if (r0 == 0) goto L98
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            if (r1 == 0) goto L98
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1)
            java.lang.Class<X.0DGR> r0 = X.C0DGR.class
            androidx.lifecycle.ViewModel r0 = r1.get(r0)
            X.0DGR r0 = (X.C0DGR) r0
            java.lang.Object r1 = r0.a
            boolean r0 = r1 instanceof X.C321120Cbb
            if (r0 != 0) goto L61
            r1 = r2
        L61:
            X.0Cbb r1 = (X.C321120Cbb) r1
            if (r1 == 0) goto L98
            java.util.HashMap<java.lang.String, java.lang.String> r6 = r1.LIZ
            if (r6 == 0) goto La7
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.util.Set r0 = r6.entrySet()
            java.util.Iterator r3 = r0.iterator()
        L76:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L9a
            java.lang.Object r2 = r3.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r0 = r2.getKey()
            boolean r0 = r5.contains(r0)
            if (r0 == 0) goto L76
            java.lang.Object r1 = r2.getKey()
            java.lang.Object r0 = r2.getValue()
            r4.put(r1, r0)
            goto L76
        L98:
            r6 = r2
            goto La7
        L9a:
            java.util.Map r2 = kotlin.collections.MapsKt.toMutableMap(r4)
            if (r2 == 0) goto La7
            java.lang.String r1 = "new_source_type"
            java.lang.String r0 = "product_detail"
            r2.put(r1, r0)
        La7:
            java.lang.String r3 = ""
            if (r2 == 0) goto Lc7
            java.lang.String r0 = "author_id"
            java.lang.Object r1 = kotlin.collections.MapsKt.getValue(r6, r0)
            if (r1 != 0) goto Lb4
            r1 = r3
        Lb4:
            java.lang.String r0 = "ecom_author_id"
            r2.put(r0, r1)
            java.lang.String r0 = "group_id"
            java.lang.Object r1 = kotlin.collections.MapsKt.getValue(r6, r0)
            if (r1 != 0) goto Lc2
            r1 = r3
        Lc2:
            java.lang.String r0 = "ecom_group_id"
            r2.put(r0, r1)
        Lc7:
            com.bytedance.android.ec.core.utils.ECUrlUtil r0 = com.bytedance.android.ec.core.utils.ECUrlUtil.INSTANCE
            java.lang.String r0 = r0.appendOrReplaceParamsToOrderSchema(r8, r2)
            if (r0 == 0) goto Ld0
            return r0
        Ld0:
            return r3
        Ld1:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0D9L.LIZ(android.content.Context, com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct, java.lang.String):java.lang.String");
    }

    public static void LIZIZ(PromotionProductStruct promotionProductStruct, Activity activity, ECOrderTrackerData eCOrderTrackerData, ProductPurchaseInfo productPurchaseInfo, ProductDetailPageParams productDetailPageParams, String str, BtmModel btmModel, IChainMonitor iChainMonitor) {
        boolean z;
        boolean z2;
        boolean z3;
        Long lValueOf;
        String v3EventsAdditions;
        String requestAdditions;
        String strCreateJumpSourceBtmToken;
        int iLJIILJJIL;
        InnerFlowSchema innerflowSchema;
        ShortVideoSchema orderSchema;
        String url;
        IOrderSchema iOrderSchemaConvertToOrderSchema;
        JSONObject jSONObjectOrNull;
        String strOptString;
        String promotionLogId;
        IECBuyNowService buyNowService;
        InnerFlowSchema innerflowSchema2;
        ShortVideoSchema orderSchema2;
        Map<String, String> extra;
        String str2;
        String promotionLogId2;
        IECSkuYataService skuYataService;
        String promotionId;
        String[] selectSkuKeys;
        Long lValueOf2;
        String pageType;
        float f;
        IMonitorService iMonitorService;
        IECUserTrackerMarketingService marketingService;
        IVideoFloatWindowAdapter liveWindowService;
        GroupInfo groupInfo;
        String strOptString2;
        String passThroughEventData;
        JSONObject jSONObjectLJIJI;
        if (iChainMonitor != null) {
            iChainMonitor.addPoint(ChainPoint.CREATE_SCHEMA_START, Long.valueOf(System.currentTimeMillis()));
        }
        ActivityVO activityVOLIZJ = C339470DCk.LIZJ(promotionProductStruct);
        if (activityVOLIZJ.getActivityType() == 6 && productPurchaseInfo.isUserJoinActivity()) {
            z = true;
        } else {
            z = false;
        }
        String strLJIIL = C0D9W.LJIIL(promotionProductStruct, activityVOLIZJ.getActivityType(), z);
        if (strLJIIL != null && strLJIIL.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2 && Intrinsics.areEqual(str, "product_flow_page")) {
            ECProcessMonitor.LIZ.getClass();
            C0D0J c0d0jLIZLLL = ECProcessMonitor.LIZLLL("ec_product_flow_page");
            StringBuilder sb = StringBuilderCache.get();
            if (productPurchaseInfo != null && (passThroughEventData = productPurchaseInfo.getPassThroughEventData()) != null && (jSONObjectLJIJI = C337620D5h.LJIJI(passThroughEventData)) != null) {
                strOptString2 = jSONObjectLJIJI.optString("module_label");
            } else {
                strOptString2 = null;
            }
            sb.append(strOptString2);
            sb.append("_buyNow");
            C0D0J.LJIIIZ(c0d0jLIZLLL, -2, StringBuilderCache.release(sb), 28);
        }
        if (strLJIIL != null) {
            String finalOrderUrl = ECSimpleSkuOrderUrlUtils.LIZLLL(strLJIIL, activity, eCOrderTrackerData, productPurchaseInfo, productDetailPageParams);
            JSONObject jSONObjectLIZ = ECSimpleSkuOrderUrlUtils.LIZ(eCOrderTrackerData, promotionProductStruct, productPurchaseInfo.getPassThroughEventData());
            String strReplaceOrAppendUriParameter = strLJIIL;
            boolean z4 = z;
            JSONObject jSONObjectLIZIZ = ECSimpleSkuOrderUrlUtils.LIZIZ(strLJIIL, eCOrderTrackerData, promotionProductStruct, z, productPurchaseInfo.getPassThroughEventData(), productDetailPageParams);
            JSONObject jSONObjectLIZJ = ECSimpleSkuOrderUrlUtils.LIZJ();
            if (Uri.parse(strReplaceOrAppendUriParameter).getQueryParameter("rifle_mega_object") != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            ECUrlUtil eCUrlUtil = ECUrlUtil.INSTANCE;
            String strReplaceOrAppendUriParameter2 = eCUrlUtil.replaceOrAppendUriParameter(eCUrlUtil.replaceOrAppendUriParameter(strReplaceOrAppendUriParameter, "entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ)), "log_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ));
            if (jSONObjectLIZJ != null) {
                strReplaceOrAppendUriParameter = eCUrlUtil.replaceOrAppendUriParameter(strReplaceOrAppendUriParameter2, "cj_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZJ));
            }
            ECAdLogExtra adLogExtra = eCOrderTrackerData.getAdLogExtra();
            ECBoltParam boltParam = eCOrderTrackerData.getBoltParam();
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ);
            if (z4 && (groupInfo = activityVOLIZJ.getGroupInfo()) != null) {
                lValueOf = Long.valueOf(groupInfo.getGroupId());
            } else {
                lValueOf = null;
            }
            String strLIZ = C0D0H.LIZ(strReplaceOrAppendUriParameter, adLogExtra, boltParam, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, lValueOf, z3);
            if (productDetailPageParams != null) {
                v3EventsAdditions = productDetailPageParams.getV3EventsAdditions();
            } else {
                v3EventsAdditions = null;
            }
            String strAppendScreenOrientationParamsFromV3EventAdditions = WebEventUtil.appendScreenOrientationParamsFromV3EventAdditions(strLIZ, "log_data", v3EventsAdditions);
            if (strAppendScreenOrientationParamsFromV3EventAdditions != null) {
                strLIZ = strAppendScreenOrientationParamsFromV3EventAdditions;
            }
            LIZ.getClass();
            String strLIZ2 = LIZ(activity, promotionProductStruct, strLIZ);
            if (productDetailPageParams != null) {
                requestAdditions = productDetailPageParams.getRequestAdditions();
            } else {
                requestAdditions = null;
            }
            String strLJIIJ = C0D9W.LJIIJ(requestAdditions);
            String str3 = "";
            if (strLJIIJ == null) {
                strLJIIJ = "";
            }
            String strReplaceOrAppend = eCUrlUtil.replaceOrAppend(strLIZ2, "marketing_channel", strLJIIJ);
            ECSdk eCSdk = ECSdk.INSTANCE;
            IAdapterService iAdapterService = (IAdapterService) eCSdk.getService(IAdapterService.class);
            if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
                liveWindowService.stopShowFloatInNextLifecycle();
            }
            C335400Cyd.LIZ.getClass();
            C0D9O c0d9o = new C0D9O();
            c0d9o.a = finalOrderUrl;
            c0d9o.b = strReplaceOrAppend;
            c0d9o.c = "detail";
            c0d9o.post(null, null);
            IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) eCSdk.getService(IECUserTrackerService.class);
            if (iECUserTrackerService != null && (marketingService = iECUserTrackerService.getMarketingService()) != null) {
                marketingService.postAction("product_detail_click_purchase", PostActionType.DO, "product_detail");
            }
            if (HybridSettingKey.getAB_ORDER_SCHEMA_OPTIMIZE() != 1 || finalOrderUrl.length() <= 0) {
                finalOrderUrl = strReplaceOrAppend;
            }
            if (Intrinsics.areEqual(productPurchaseInfo.getNewSourceType(), "product_flow_page") && (iMonitorService = (IMonitorService) eCSdk.getService(IMonitorService.class)) != null) {
                iMonitorService.monitor(activity, "inflow_feed_place_order", finalOrderUrl, null, VmSdkSetting.getECOM_VMSDK_RESOURCES_CONFIG().getEcomVmsdkVerifyVideo());
            }
            if (Intrinsics.areEqual(str, "product_flow_page")) {
                ECProcessMonitor.LIZ.getClass();
                ECProcessMonitor.LIZLLL("ec_product_flow_page").LJI();
            }
            if (btmModel == null || (strCreateJumpSourceBtmToken = BtmSDK.INSTANCE.createJumpSourceBtmToken(btmModel)) == null) {
                strCreateJumpSourceBtmToken = "";
            } else {
                Uri.Builder builderBuildUpon = Uri.parse(finalOrderUrl).buildUpon();
                builderBuildUpon.appendQueryParameter("source_btm_token", strCreateJumpSourceBtmToken);
                finalOrderUrl = builderBuildUpon.toString();
                Intrinsics.checkNotNullExpressionValue(finalOrderUrl, "toString(...)");
            }
            if (ECSettingKeys.getEC_INNER_FEED_AUTO_COUPON_OPT_AB() == 1) {
                finalOrderUrl = C5804027z.LIZ(finalOrderUrl, "iesec_auto_coupon_opt_ab", ProfileManager.VERSION);
            }
            IEShoppingService iEShoppingService = (IEShoppingService) eCSdk.getService(IEShoppingService.class);
            if (iEShoppingService != null && (skuYataService = iEShoppingService.getSkuYataService()) != null) {
                PromotionProductBaseStruct baseInfo = promotionProductStruct.getBaseInfo();
                if (baseInfo == null || (promotionId = baseInfo.getPromotionId()) == null) {
                    promotionId = "";
                }
                SkuRestoreState skuRestoreState = productPurchaseInfo.getSkuRestoreState();
                if (skuRestoreState != null) {
                    selectSkuKeys = skuRestoreState.getSelectSkuKeys();
                } else {
                    selectSkuKeys = null;
                }
                SkuRestoreState skuRestoreState2 = productPurchaseInfo.getSkuRestoreState();
                if (skuRestoreState2 != null) {
                    lValueOf2 = Long.valueOf(skuRestoreState2.getProductCount());
                } else {
                    lValueOf2 = null;
                }
                if (productDetailPageParams != null) {
                    pageType = productDetailPageParams.getPageType();
                } else {
                    pageType = null;
                }
                if (Intrinsics.areEqual(pageType, "half_screen") && (productDetailPageParams == null || !Intrinsics.areEqual(productDetailPageParams.isFindSimilarCarry(), Boolean.TRUE))) {
                    f = 0.0f;
                } else {
                    f = 0.5f;
                }
                String strGenerateForUltimateSingleSkuParams$default = IECSkuYataService.DefaultImpls.generateForUltimateSingleSkuParams$default(skuYataService, finalOrderUrl, new UltimateBuySingleSkuParams(null, promotionId, 301, selectSkuKeys, lValueOf2, null, null, null, null, null, Float.valueOf(f), 993, null), (Function0) null, 4, (Object) null);
                if (strGenerateForUltimateSingleSkuParams$default != null) {
                    finalOrderUrl = strGenerateForUltimateSingleSkuParams$default;
                }
            }
            if (C339210DBk.LIZ()) {
                if (iChainMonitor != null) {
                    iChainMonitor.addPoint(ChainPoint.CREATE_SCHEMA_END, Long.valueOf(System.currentTimeMillis()));
                }
                if (productDetailPageParams != null && (promotionLogId2 = productDetailPageParams.getPromotionLogId()) != null) {
                    str3 = promotionLogId2;
                }
                C0D6V.LIZ(activity, finalOrderUrl, str3);
                return;
            }
            PromotionProductExtraStruct extraInfo = promotionProductStruct.getExtraInfo();
            if (extraInfo != null && (extra = extraInfo.getExtra()) != null && (str2 = extra.get("ultimate_buy_ab")) != null) {
                iLJIILJJIL = C337620D5h.LJIILJJIL(str2, 0);
            } else {
                iLJIILJJIL = 0;
            }
            Intrinsics.checkNotNullParameter(finalOrderUrl, "finalOrderUrl");
            Intrinsics.checkNotNullParameter(activity, "activity");
            PromotionProductStruct promotion = productPurchaseInfo.getPromotion();
            if (!z4 ? promotion == null || (innerflowSchema = promotion.getInnerflowSchema()) == null || (orderSchema = innerflowSchema.getOrderSchema()) == null || (url = orderSchema.getUrl()) == null : promotion == null || (innerflowSchema2 = promotion.getInnerflowSchema()) == null || (orderSchema2 = innerflowSchema2.getOrderSchema()) == null || (url = orderSchema2.getGroupBuyUrl()) == null) {
                url = "";
            }
            if (url.length() == 0) {
                iOrderSchemaConvertToOrderSchema = null;
                ILogger.DefaultImpls.w$default(ECLogService.INSTANCE.tag("ECVideoPurchaseAdapter"), "newServerOrderUrl is empty", null, 2, null);
                C339170DBg.LIZLLL(null, finalOrderUrl, url);
            } else {
                iOrderSchemaConvertToOrderSchema = null;
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                C0D9Q c0d9q = new C0D9Q();
                c0d9q.LIZIZ = strCreateJumpSourceBtmToken;
                c0d9q.LIZJ = string;
                c0d9q.LIZ = String.valueOf(System.currentTimeMillis());
                IECCommonService iECCommonService = (IECCommonService) eCSdk.getService(IECCommonService.class);
                if (iECCommonService != null) {
                    iOrderSchemaConvertToOrderSchema = iECCommonService.convertToOrderSchema(url, new EntranceInfoScene("product_flow", Business.VIDEO_SUBMIT_ORDER.getValue()));
                }
                String str4 = c0d9q.LIZIZ;
                if (str4 != null && iOrderSchemaConvertToOrderSchema != null) {
                    iOrderSchemaConvertToOrderSchema.replaceOrAppendParam("source_btm_token", str4);
                }
                String str5 = c0d9q.LIZ;
                if (str5 != null && iOrderSchemaConvertToOrderSchema != null) {
                    iOrderSchemaConvertToOrderSchema.replaceOrAppendParam("page_init_timestamp", str5);
                }
                String str6 = c0d9q.LIZJ;
                if (str6 != null && iOrderSchemaConvertToOrderSchema != null) {
                    iOrderSchemaConvertToOrderSchema.replaceOrAppendParam("sku_session_id", str6);
                }
                if (iLJIILJJIL > 0 && !C339210DBk.LJ()) {
                    try {
                        String strLIZ3 = AnonymousClass0289.LIZ(url);
                        if (strLIZ3 != null && (jSONObjectOrNull = ECHybridGsonUtilKt.toJSONObjectOrNull(strLIZ3)) != null && (strOptString = jSONObjectOrNull.optString("entrance_info")) != null && strOptString.length() != 0 && iOrderSchemaConvertToOrderSchema != null) {
                            iOrderSchemaConvertToOrderSchema.LJI(strOptString, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"api.sku.entrance_info", "track.client.entrance_info"}));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.ut.pur.ecv6", "businskuordur", "java/lang/Exception", ProfileManager.VERSION);
                        ECExceptionMonitor.ensureNotReachHere(e, "json_format_error");
                    }
                }
                C339170DBg.LIZLLL(iOrderSchemaConvertToOrderSchema, finalOrderUrl, url);
            }
            if (C339210DBk.LJI()) {
                Object shopSetting = Boolean.FALSE;
                try {
                    if (OptSettingManager.autoAnalysisChangedConfig()) {
                        Object obj = ExperimentEntityUtiilKt.setting("ec_video_purchase_schema_refactor_single_sku", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                        if (obj == null) {
                            Intrinsics.throwNpe();
                        }
                        shopSetting = OptSettingManager.getShopSetting("ec_video_purchase_schema_refactor_single_sku", obj, shopSetting);
                    } else {
                        Object obj2 = ExperimentEntityUtiilKt.setting("ec_video_purchase_schema_refactor_single_sku", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                        if (obj2 == null) {
                            Intrinsics.throwNpe();
                        }
                        shopSetting = obj2;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.co.anc.ecv", "getEC_VIDEO_PURCHASE_SCHEMA_REFACTOR_SINGLE_SKU", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (((Boolean) shopSetting).booleanValue() && iOrderSchemaConvertToOrderSchema != null && iOrderSchemaConvertToOrderSchema.isNativeBuyNow() && TextUtils.equals(iOrderSchemaConvertToOrderSchema.getQueryParam("new_source_type"), "product_flow_page")) {
                    if (iChainMonitor != null) {
                        iChainMonitor.addPoint(ChainPoint.CREATE_SCHEMA_END, Long.valueOf(System.currentTimeMillis()));
                        iChainMonitor.checkSchema(iOrderSchemaConvertToOrderSchema);
                    }
                    ECLogService.INSTANCE.tag("ECVideoPurchaseAbility").i("videoSingleSkuBuy");
                    IEShoppingService iEShoppingService2 = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
                    if (iEShoppingService2 == null || (buyNowService = iEShoppingService2.getBuyNowService()) == null) {
                        return;
                    }
                    buyNowService.openBuyNowPage(activity, iOrderSchemaConvertToOrderSchema);
                    return;
                }
            }
            if (iChainMonitor != null) {
                iChainMonitor.addPoint(ChainPoint.CREATE_SCHEMA_END, Long.valueOf(System.currentTimeMillis()));
            }
            if (productDetailPageParams != null && (promotionLogId = productDetailPageParams.getPromotionLogId()) != null) {
                str3 = promotionLogId;
            }
            C0D6V.LIZ(activity, finalOrderUrl, str3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJ(C0D9L c0d9l, final FragmentActivity activity, final ECOrderTrackerData trackerData, final ProductPurchaseInfo purchaseInfo, ProductDetailPageParams productDetailPageParams, BtmItemBuilder btmItemBuilder, BtmModel btmModel, ILogClickBuyButtonCallback iLogClickBuyButtonCallback, Function1 function1, String str, int i) {
        long jIntValue;
        PromotionProductBaseStruct baseInfo;
        Integer promotionSource;
        final String str2 = str;
        final Function1 function12 = function1;
        final ILogClickBuyButtonCallback iLogClickBuyButtonCallback2 = iLogClickBuyButtonCallback;
        final BtmModel btmModel2 = btmModel;
        final BtmItemBuilder btmItemBuilder2 = btmItemBuilder;
        final ProductDetailPageParams productDetailPageParams2 = productDetailPageParams;
        final BuyNowPreloadParams buyNowPreloadParams = null;
        Object[] objArr = 0;
        if ((i & 8) != 0) {
            productDetailPageParams2 = null;
        }
        if ((i & 16) != 0) {
            btmItemBuilder2 = null;
        }
        if ((i & 32) != 0) {
            btmModel2 = null;
        }
        if ((i & 64) != 0) {
            iLogClickBuyButtonCallback2 = null;
        }
        if ((i & 128) != 0) {
            function12 = null;
        }
        if ((i & 1024) != 0) {
            str2 = null;
        }
        c0d9l.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(trackerData, "trackerData");
        Intrinsics.checkNotNullParameter(purchaseInfo, "purchaseInfo");
        if (C336090Czk.LIZ()) {
            AuthUtils authUtils = AuthUtils.LIZ;
            PromotionProductStruct promotion = purchaseInfo.getPromotion();
            if (promotion != null && (baseInfo = promotion.getBaseInfo()) != null && (promotionSource = baseInfo.getPromotionSource()) != null) {
                jIntValue = promotionSource.intValue();
            } else {
                jIntValue = 0;
            }
            final Object[] objArr2 = objArr == true ? 1 : 0;
            Function2<Boolean, Boolean, Unit> function2 = new Function2<Boolean, Boolean, Unit>() { // from class: com.bytedance.android.shopping.anchorv3.utils.purchase.ECPurchaseJumpHelper$onClickBuyBtn$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2) throws JSONException {
                    boolean zBooleanValue = bool.booleanValue();
                    bool2.booleanValue();
                    if (zBooleanValue) {
                        C0D9L c0d9l2 = C0D9L.LIZ;
                        FragmentActivity fragmentActivity = activity;
                        ECOrderTrackerData eCOrderTrackerData = trackerData;
                        ProductPurchaseInfo productPurchaseInfo = purchaseInfo;
                        ProductDetailPageParams productDetailPageParams3 = productDetailPageParams2;
                        Boolean bool3 = Boolean.TRUE;
                        BtmModel btmModel3 = btmModel2;
                        ILogClickBuyButtonCallback iLogClickBuyButtonCallback3 = iLogClickBuyButtonCallback2;
                        Function1<SkuProductDetailInfo, Unit> function13 = function12;
                        BuyNowPreloadParams buyNowPreloadParams2 = buyNowPreloadParams;
                        String str3 = str2;
                        c0d9l2.getClass();
                        C0D9L.LJFF(fragmentActivity, eCOrderTrackerData, productPurchaseInfo, productDetailPageParams3, bool3, btmModel3, iLogClickBuyButtonCallback3, function13, buyNowPreloadParams2, str3);
                    }
                    return Unit.INSTANCE;
                }
            };
            authUtils.getClass();
            AuthUtils.LIZ(activity, jIntValue, null, function2);
            return;
        }
        LJFF(activity, trackerData, purchaseInfo, productDetailPageParams2, null, btmModel2, iLogClickBuyButtonCallback2, function12, null, str2);
    }
}
