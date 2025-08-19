package X;

import Y.ACallableS401S0100000_14;
import android.text.TextUtils;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.strategy.IStrategyService;
import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.jump.model.PageParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.promotion.ECUIActivity;
import com.bytedance.android.ec.model.promotion.ECUIAskExplainInfo;
import com.bytedance.android.ec.model.response.ECCombination;
import com.bytedance.android.ec.model.response.RoomInfo;
import com.bytedance.android.ec.model.response.StandardEventTrack;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.largemode.ECLiveLargeModeConfigHelper;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.LivePromotionPageRoomInfo;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* renamed from: X.0OLy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C622230OLy {
    public final String LIZ;
    public final AbsBaseParams LIZIZ;
    public boolean LIZJ;
    public final C622160OLr LIZLLL;
    public final C622160OLr LJ;

    public final Map<String, String> LJFF() {
        LJI();
        return LJ();
    }

    public final Map<String, String> LJ() {
        Map<String, String> map = this.LJ.LIZ;
        Map<String, String> map2 = this.LIZLLL.LIZ;
        C622160OLr c622160OLr = new C622160OLr();
        c622160OLr.LIZLLL(map2);
        c622160OLr.LIZLLL(map);
        Map<String, String> map3 = c622160OLr.LIZ;
        Intrinsics.checkNotNullExpressionValue(map3, "build(...)");
        return map3;
    }

    public final void LJI() {
        Map<String, String> reportParams;
        Map<String, String> ecomLiveParamsEventParams;
        String enterMethod;
        String enterFromMerge;
        String sourcePage;
        String actionType;
        String roomId;
        String authorId;
        String requestId;
        String followStatus;
        String strInvoke;
        String groupId;
        String str;
        String displayRoomId;
        String displayAnchorId;
        String displaySecAnchorId;
        String displayFollowStatus;
        int iIntValue;
        C0OP6 c0op6;
        String str2;
        int i;
        String str3;
        String str4;
        String str5;
        int i2;
        String str6;
        String trackParamsJSONStr;
        ECCombination combination;
        String combinationId;
        String str7;
        long activityId;
        String str8;
        C0OP6 c0op62;
        Map<String, String> extraEventParams;
        String enterFromMerge2;
        C0OP6 c0op63;
        int flashType;
        IStrategyService strategyService;
        Function0<Integer> instantType;
        Function0<RoomInfo> roomInfo;
        RoomInfo roomInfoInvoke;
        List<Long> ecomLinkmicRoomIds;
        Map<String, String> reportParams2;
        Function0<String> screenType;
        JSONObject passThroughLogData;
        String liveTrackerParams;
        JSONObject jSONObjectOrNull;
        if (this.LIZJ) {
            return;
        }
        this.LIZJ = true;
        LiveRoomParams liveRoomParams = (LiveRoomParams) this.LIZIZ.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
        C622160OLr c622160OLr = this.LIZLLL;
        String enterMethod2 = null;
        if (liveRoomParams != null) {
            reportParams = liveRoomParams.getReportParams();
        } else {
            reportParams = null;
        }
        c622160OLr.LIZLLL(reportParams);
        if (liveRoomParams != null && (liveTrackerParams = liveRoomParams.getLiveTrackerParams()) != null && (jSONObjectOrNull = AnchorV3ParamKt.toJSONObjectOrNull(liveTrackerParams)) != null) {
            Iterator<String> itKeys = jSONObjectOrNull.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                this.LIZLLL.LIZJ(next, jSONObjectOrNull.optString(next));
            }
        }
        ((HashMap) this.LIZLLL.LIZ).remove("live_tracker_params");
        C622160OLr c622160OLr2 = this.LIZLLL;
        if (liveRoomParams != null) {
            ecomLiveParamsEventParams = liveRoomParams.getEcomLiveParamsEventParams();
        } else {
            ecomLiveParamsEventParams = null;
        }
        c622160OLr2.LIZLLL(ecomLiveParamsEventParams);
        if (liveRoomParams != null && (passThroughLogData = liveRoomParams.getPassThroughLogData()) != null) {
            Iterator<String> itKeys2 = passThroughLogData.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                this.LIZLLL.LIZJ(next2, passThroughLogData.optString(next2));
            }
        }
        this.LIZLLL.LIZLLL(Collections.unmodifiableMap(C622150OLq.LIZIZ.LIZ));
        this.LIZLLL.LIZJ("EVENT_ORIGIN_FEATURE", "TEMAI");
        this.LIZLLL.LIZJ("enter_from", "live");
        this.LIZLLL.LIZJ("ecom_group_type", "live");
        this.LIZLLL.LIZJ("_param_live_platform", "live");
        C622160OLr c622160OLr3 = this.LIZLLL;
        if (liveRoomParams != null) {
            enterMethod = liveRoomParams.getEnterMethod();
        } else {
            enterMethod = null;
        }
        c622160OLr3.LIZJ("enter_method", enterMethod);
        C622160OLr c622160OLr4 = this.LIZLLL;
        if (liveRoomParams != null) {
            enterFromMerge = liveRoomParams.getEnterFromMerge();
        } else {
            enterFromMerge = null;
        }
        c622160OLr4.LIZJ("enter_from_merge", enterFromMerge);
        C622160OLr c622160OLr5 = this.LIZLLL;
        if (liveRoomParams != null) {
            sourcePage = liveRoomParams.getSourcePage();
        } else {
            sourcePage = null;
        }
        c622160OLr5.LIZJ("source_page", sourcePage);
        C622160OLr c622160OLr6 = this.LIZLLL;
        if (liveRoomParams != null) {
            actionType = liveRoomParams.getActionType();
        } else {
            actionType = null;
        }
        c622160OLr6.LIZJ("action_type", actionType);
        C622160OLr c622160OLr7 = this.LIZLLL;
        if (liveRoomParams != null) {
            roomId = liveRoomParams.getRoomId();
        } else {
            roomId = null;
        }
        c622160OLr7.LIZJ("room_id", roomId);
        C622160OLr c622160OLr8 = this.LIZLLL;
        if (liveRoomParams != null) {
            authorId = liveRoomParams.getAuthorId();
        } else {
            authorId = null;
        }
        c622160OLr8.LIZJ("anchor_id", authorId);
        C622160OLr c622160OLr9 = this.LIZLLL;
        if (liveRoomParams != null) {
            requestId = liveRoomParams.getRequestId();
        } else {
            requestId = null;
        }
        c622160OLr9.LIZJ("request_id", requestId);
        C622160OLr c622160OLr10 = this.LIZLLL;
        if (liveRoomParams != null) {
            followStatus = liveRoomParams.getFollowStatus();
        } else {
            followStatus = null;
        }
        c622160OLr10.LIZJ("follow_status", followStatus);
        C622160OLr c622160OLr11 = this.LIZLLL;
        if (liveRoomParams != null && (screenType = liveRoomParams.getScreenType()) != null) {
            strInvoke = screenType.invoke();
        } else {
            strInvoke = null;
        }
        c622160OLr11.LIZJ("screen_type", strInvoke);
        C622160OLr c622160OLr12 = this.LIZLLL;
        if (liveRoomParams != null) {
            groupId = liveRoomParams.getGroupId();
        } else {
            groupId = null;
        }
        c622160OLr12.LIZJ("group_id", groupId);
        C622160OLr c622160OLr13 = this.LIZLLL;
        if (liveRoomParams != null && (reportParams2 = liveRoomParams.getReportParams()) != null) {
            str = reportParams2.get("group_type");
        } else {
            str = null;
        }
        c622160OLr13.LIZJ("ecom_group_type", str);
        this.LIZLLL.LIZJ("enter_from", "live");
        C622160OLr c622160OLr14 = this.LIZLLL;
        if (liveRoomParams != null) {
            displayRoomId = liveRoomParams.getDisplayRoomId();
        } else {
            displayRoomId = null;
        }
        c622160OLr14.LIZJ("display_room_id", displayRoomId);
        C622160OLr c622160OLr15 = this.LIZLLL;
        if (liveRoomParams != null) {
            displayAnchorId = liveRoomParams.getDisplayAnchorId();
        } else {
            displayAnchorId = null;
        }
        c622160OLr15.LIZJ("display_anchor_id", displayAnchorId);
        C622160OLr c622160OLr16 = this.LIZLLL;
        if (liveRoomParams != null) {
            displaySecAnchorId = liveRoomParams.getDisplaySecAnchorId();
        } else {
            displaySecAnchorId = null;
        }
        c622160OLr16.LIZJ("display_sec_anchor_id", displaySecAnchorId);
        C622160OLr c622160OLr17 = this.LIZLLL;
        if (liveRoomParams != null) {
            displayFollowStatus = liveRoomParams.getDisplayFollowStatus();
        } else {
            displayFollowStatus = null;
        }
        c622160OLr17.LIZJ("display_follow_status", displayFollowStatus);
        if (liveRoomParams != null && (roomInfo = liveRoomParams.getRoomInfo()) != null && (roomInfoInvoke = roomInfo.invoke()) != null && (ecomLinkmicRoomIds = roomInfoInvoke.getEcomLinkmicRoomIds()) != null) {
            this.LIZLLL.LIZJ("ecom_linkmic_room_ids", GsonProtectorUtils.toJson(C19871112iA.LIZ, ecomLinkmicRoomIds));
        }
        C622160OLr c622160OLr18 = this.LIZLLL;
        if (liveRoomParams != null && (instantType = liveRoomParams.getInstantType()) != null) {
            iIntValue = instantType.invoke().intValue();
        } else {
            iIntValue = 0;
        }
        c622160OLr18.LIZ(iIntValue, "instant_type");
        this.LIZLLL.LIZJ("ec_live_font_scale", (String) ECLiveLargeModeConfigHelper.LIZ.getValue());
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (strategyService = iAdapterService.getStrategyService()) != null) {
            int iIntValue2 = ((Number) strategyService.getFeature("live_ohr_common_result", -1)).intValue();
            int iIntValue3 = ((Number) strategyService.getFeature("live_ohr_realtime_result", -1)).intValue();
            int iIntValue4 = ((Number) strategyService.getFeature("live_har_status", -1)).intValue();
            this.LIZLLL.LIZ(iIntValue2, "live_ohr_common_result");
            this.LIZLLL.LIZ(iIntValue3, "live_ohr_realtime_result");
            this.LIZLLL.LIZ(iIntValue4, "live_har_status");
        }
        PageParams pageParams = (PageParams) this.LIZIZ.getParamsModel(Reflection.getOrCreateKotlinClass(PageParams.class));
        if (pageParams != null) {
            this.LIZLLL.LIZJ("ecom_entrance_form", pageParams.getEcomEntranceForm().getValue());
            if (Intrinsics.areEqual(pageParams.getEcomEntranceForm(), C0OM1.LIZIZ)) {
                PromotionParams promotionParams = (PromotionParams) this.LIZIZ.getParamsModel(Reflection.getOrCreateKotlinClass(PromotionParams.class));
                if (promotionParams != null) {
                    c0op63 = promotionParams.a;
                } else {
                    c0op63 = null;
                }
                C622160OLr c622160OLr19 = this.LIZLLL;
                if (c0op63 != null) {
                    flashType = c0op63.getFlashType();
                } else {
                    flashType = 0;
                }
                String strLIZLLL = C622130OLo.LIZLLL(Integer.valueOf(flashType));
                c622160OLr19.getClass();
                c622160OLr19.LJ("carrier_type", strLIZLLL);
                c622160OLr19.LIZJ("live_product_type", "buynow_part");
            }
        }
        C622090OLk c622090OLk = (C622090OLk) this.LIZIZ.getParamsModel(Reflection.getOrCreateKotlinClass(C622090OLk.class));
        String str9 = ProfileManager.VERSION;
        if (c622090OLk != null) {
            Map<String, String> map = c622090OLk.e;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    this.LIZLLL.LIZJ(entry.getKey(), entry.getValue());
                }
            }
            this.LIZLLL.LIZJ("page_name", "live_list");
            C622160OLr c622160OLr20 = this.LIZLLL;
            String str10 = c622090OLk.a;
            if (str10 == null) {
                str10 = "live_shopping_cart";
            }
            c622160OLr20.LIZJ("live_list_channel", str10);
            C622160OLr c622160OLr21 = this.LIZLLL;
            if (liveRoomParams != null) {
                enterFromMerge2 = liveRoomParams.getEnterFromMerge();
            } else {
                enterFromMerge2 = null;
            }
            c622160OLr21.LIZJ("carrier_source", enterFromMerge2);
            C622160OLr c622160OLr22 = this.LIZLLL;
            if (liveRoomParams != null) {
                enterMethod2 = liveRoomParams.getEnterMethod();
            }
            c622160OLr22.LIZJ("source_method", enterMethod2);
            LivePromotionPageRoomInfo livePromotionPageRoomInfoInvoke = c622090OLk.d.invoke();
            if (livePromotionPageRoomInfoInvoke != null) {
                this.LIZLLL.LIZJ("room_type", String.valueOf(livePromotionPageRoomInfoInvoke.getRoomType()));
                this.LIZLLL.LIZJ("instant_room_type", String.valueOf(livePromotionPageRoomInfoInvoke.getInstantRoomType()));
                String receiveAddressId = livePromotionPageRoomInfoInvoke.getReceiveAddressId();
                if (receiveAddressId != null) {
                    this.LIZLLL.LIZJ("receive_address_id", receiveAddressId);
                }
                String addressType = livePromotionPageRoomInfoInvoke.getAddressType();
                if (addressType != null) {
                    this.LIZLLL.LIZJ("address_type", addressType);
                }
                String addressStrategy = livePromotionPageRoomInfoInvoke.getAddressStrategy();
                if (addressStrategy != null) {
                    this.LIZLLL.LIZJ("address_strategy_type", addressStrategy);
                }
            }
            Function0<Boolean> function0 = c622090OLk.g;
            if (function0 != null) {
                Boolean boolValueOf = Boolean.valueOf(function0.invoke().booleanValue());
                if (boolValueOf.booleanValue()) {
                    boolValueOf.booleanValue();
                    this.LIZLLL.LIZJ("is_instant_store", ProfileManager.VERSION);
                }
            }
        }
        C0OML c0oml = (C0OML) this.LIZIZ.getParamsModel(Reflection.getOrCreateKotlinClass(C0OML.class));
        if (c0oml != null) {
            C622160OLr c622160OLr23 = this.LIZLLL;
            if (!c0oml.c.invoke().booleanValue()) {
                str8 = "0";
            } else {
                str8 = ProfileManager.VERSION;
            }
            c622160OLr23.LIZJ("has_flash_notice", str8);
            PromotionParams promotionParams2 = (PromotionParams) this.LIZIZ.getParamsModel(Reflection.getOrCreateKotlinClass(PromotionParams.class));
            if (promotionParams2 != null && (c0op62 = promotionParams2.a) != null && (extraEventParams = c0op62.getExtraEventParams()) != null) {
                this.LIZLLL.LIZLLL(extraEventParams);
            }
            if (c0oml.a.isFromStore()) {
                if (!this.LIZLLL.LJI("enter_from_merge").booleanValue()) {
                    this.LIZLLL.LIZJ("enter_from_merge", "store_page");
                }
                if (!this.LIZLLL.LJI("enter_method").booleanValue()) {
                    this.LIZLLL.LIZJ("enter_method", "live_cell_card");
                }
                if (!this.LIZLLL.LJI("source_page").booleanValue()) {
                    String strLJFF = this.LIZLLL.LJFF("enter_from_merge");
                    String strLJFF2 = this.LIZLLL.LJFF("enter_method");
                    C622160OLr c622160OLr24 = this.LIZLLL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLJFF);
                    sb.append("_temai_");
                    sb.append(strLJFF2);
                    c622160OLr24.LIZJ("source_page", StringBuilderCache.release(sb));
                }
            }
        }
        PromotionParams promotionParams3 = (PromotionParams) this.LIZIZ.getParamsModel(Reflection.getOrCreateKotlinClass(PromotionParams.class));
        if (promotionParams3 != null && (c0op6 = promotionParams3.a) != null) {
            this.LIZLLL.LIZJ("commodity_type", c0op6.getEventItemType());
            if (c0op6.getClientData().LJFF != null) {
                C622160OLr c622160OLr25 = this.LIZLLL;
                String str11 = c0op6.getClientData().LJFF;
                c622160OLr25.getClass();
                c622160OLr25.LJ("search_params", str11);
                c622160OLr25.LIZJ("search_params_backup", c0op6.getClientData().LJFF);
            }
            C622160OLr c622160OLr26 = this.LIZLLL;
            String promotionId = c0op6.getPromotionId();
            c622160OLr26.getClass();
            c622160OLr26.LJ("commodity_id", promotionId);
            c622160OLr26.LJ("product_id", c0op6.getProductId());
            c622160OLr26.LIZJ("inventory_status", c0op6.getInventoryStatus());
            if (!TextUtils.isEmpty(c0op6.getRealPrice())) {
                this.LIZLLL.LIZJ("real_price", c0op6.getRealPrice());
            }
            if (!TextUtils.isEmpty(c0op6.getCostPrice())) {
                this.LIZLLL.LIZJ("cost_price", c0op6.getCostPrice());
            }
            if (!TextUtils.isEmpty(c0op6.getLogid())) {
                this.LIZLLL.LIZJ("logid", c0op6.getLogid());
            }
            C622160OLr c622160OLr27 = this.LIZLLL;
            c622160OLr27.LIZ(c0op6.getIronIndex(), "list_num");
            c622160OLr27.LJ("product_label", c0op6.getEventLabel());
            if (C0OIK.LIZ(c0op6)) {
                str2 = "seckill";
            } else {
                str2 = "nonactivity";
            }
            c622160OLr27.LJ("product_activity_type", str2);
            c622160OLr27.LIZLLL(c0op6.getEventParams());
            c622160OLr27.LIZ(c0op6.getEcomGoodsStatus(), "ecom_goods_status");
            if (c0op6.getActivity() != null) {
                C622160OLr c622160OLr28 = this.LIZLLL;
                ECUIActivity activity = c0op6.getActivity();
                long activityType = 0;
                if (activity != null) {
                    activityId = activity.getActivityId();
                } else {
                    activityId = 0;
                }
                c622160OLr28.LIZIZ(activityId, "ecom_tag_activity_id");
                ECUIActivity activity2 = c0op6.getActivity();
                if (activity2 != null) {
                    activityType = activity2.getActivityType();
                }
                c622160OLr28.LIZIZ(activityType, "ecom_tag_activity_type");
            }
            C622160OLr c622160OLr29 = this.LIZLLL;
            c622160OLr29.LIZ(!c0op6.getSingleSku() ? 1 : 0, "with_sku");
            c622160OLr29.LJ("is_groupbuying", c0op6.getIsGroupBuying());
            ECUIAskExplainInfo askExplainInfo = c0op6.getAskExplainInfo();
            if (askExplainInfo != null && askExplainInfo.isAsked()) {
                i = 1;
            } else {
                i = 0;
            }
            c622160OLr29.LIZ(i, "is_explain_apply");
            if (!c0op6.isPreSale()) {
                str3 = "0";
            } else {
                str3 = ProfileManager.VERSION;
            }
            c622160OLr29.LJ("upfront_presell", str3);
            c622160OLr29.LJ("base_verified_category", c0op6.getBaseVerifiedCategory());
            if (!c0op6.isDiscountPrice()) {
                str4 = "0";
            } else {
                str4 = ProfileManager.VERSION;
            }
            c622160OLr29.LJ("avl_discount", str4);
            if (!c0op6.isCrossborderProduct()) {
                str5 = "0";
            } else {
                str5 = ProfileManager.VERSION;
            }
            c622160OLr29.LJ("is_crossborder_goods", str5);
            c622160OLr29.LJ("label_name", c0op6.getTrackLabelName());
            String labelNameLive = c0op6.getLabelNameLive();
            if (labelNameLive == null) {
                labelNameLive = "";
            }
            c622160OLr29.LJ("label_name_live", labelNameLive);
            if (c0op6.getStatus() == 5) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            c622160OLr29.LIZ(i2, "is_under_stock");
            c622160OLr29.LIZ(c0op6.canShowHotAtmosphere() ? 1 : 0, "is_hot_sale");
            c622160OLr29.LIZ(c0op6.getHotAtmosphereSaleNum(), "hot_sale_num");
            c622160OLr29.LJ("hot_sale_type", c0op6.getHotSaleTypeStr());
            if (!c0op6.getClientData().LIZ) {
                str6 = "0";
            } else {
                str6 = ProfileManager.VERSION;
            }
            c622160OLr29.LIZJ("is_notice", str6);
            C0OM2 c0om2 = c0op6.getClientData().LJI;
            if (c0om2 != null) {
                String str12 = c0om2.LIZJ;
                if (str12 != null) {
                    this.LIZLLL.LIZJ("tab_rank", str12);
                }
                String str13 = c0om2.LJ;
                if (str13 != null) {
                    this.LIZLLL.LIZJ("tab_name", str13);
                }
                String str14 = c0om2.LIZIZ;
                if (str14 == null || str14.length() <= 0) {
                    str14 = "0";
                }
                this.LIZLLL.LIZJ("tab_type", str14);
                String str15 = c0om2.LIZ;
                if (str15 == null || str15.length() <= 0) {
                    str15 = "0";
                }
                this.LIZLLL.LIZJ("live_tab_id", str15);
                String str16 = c0om2.LIZLLL;
                if (str16 == null || str16.length() <= 0) {
                    str16 = "0";
                }
                this.LIZLLL.LIZJ("tab_unique_index", str16);
            }
            if (!this.LIZLLL.LJI("is_exist_matching_button").booleanValue()) {
                C622160OLr c622160OLr30 = this.LIZLLL;
                if (!c0op6.isShowCombination()) {
                    str7 = "0";
                } else {
                    str7 = ProfileManager.VERSION;
                }
                c622160OLr30.LIZJ("is_exist_matching_button", str7);
            }
            if (c0op6.isShowCombination() && (combination = c0op6.getCombination()) != null && (combinationId = combination.getCombinationId()) != null) {
                this.LIZLLL.LIZJ("combination_id", combinationId);
            }
            Integer campainExtraType = c0op6.getCampainExtraType();
            if (campainExtraType != null) {
                this.LIZLLL.LIZ(campainExtraType.intValue(), "campaign_extra_type");
            }
            C622160OLr c622160OLr31 = this.LIZLLL;
            if (!c0op6.isOnExplaining()) {
                str9 = "0";
            }
            c622160OLr31.getClass();
            c622160OLr31.LJ("is_explaining", str9);
            c622160OLr31.LIZ(c0op6.getLocalNum(), "local_num");
            if (c0op6.getClientData().LIZJ != null && c0op6.getClientData().LIZLLL != null) {
                C622160OLr c622160OLr32 = this.LIZLLL;
                String str17 = c0op6.getClientData().LIZJ;
                c622160OLr32.getClass();
                c622160OLr32.LJ("smart_product_exist", str17);
                c622160OLr32.LIZJ("have_smart_like_product", c0op6.getClientData().LIZLLL);
            }
            StandardEventTrack standardEventTrack = c0op6.getStandardEventTrack();
            if (standardEventTrack != null && (trackParamsJSONStr = standardEventTrack.getTrackParamsJSONStr()) != null) {
                this.LIZLLL.LIZJ("standard_track_param", trackParamsJSONStr);
            }
        }
    }

    public final void LIZLLL(Map map) {
        if (map != null) {
            this.LJ.LIZLLL(map);
        }
    }

    public final void LJII(final String str) {
        if (TextUtils.isEmpty(this.LIZ)) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: X.0OLz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJI();
                PageParams pageParams = (PageParams) this.a.LIZIZ.getParamsModel(Reflection.getOrCreateKotlinClass(PageParams.class));
                String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str);
                if ((strTakeIfNotEmpty != null || (pageParams != null && (strTakeIfNotEmpty = pageParams.getBtm()) != null)) && pageParams != null && pageParams.getBtmPageId() != null) {
                    C622230OLy c622230OLy = this.a;
                    C625110OXa.LIZLLL(c622230OLy.LIZ, strTakeIfNotEmpty, PageFinder.via(pageParams.getBtmPageId()), c622230OLy.LJ());
                } else {
                    C622230OLy c622230OLy2 = this.a;
                    C625110OXa.LJ(c622230OLy2.LIZ, c622230OLy2.LJ());
                }
            }
        };
        if (ECLiveABUtils.INSTANCE.getLIST_FPS_OPT_CONFIG().getEnableOpt()) {
            Single.fromCallable(new ACallableS401S0100000_14(runnable, 4)).subscribeOn(Schedulers.io()).subscribe();
        } else {
            runnable.run();
        }
    }

    public final void LIZ(int i, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LJ.LIZ(i, key);
    }

    public final void LIZIZ(long j, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LJ.LIZIZ(j, key);
    }

    public final void LIZJ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LJ.LIZJ(key, str);
    }

    public C622230OLy(String eventName, AbsBaseParams params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = eventName;
        this.LIZIZ = params;
        this.LIZLLL = new C622160OLr();
        this.LJ = new C622160OLr();
    }

    public final void LJIIIIZZ(final String str, final String str2) {
        if (TextUtils.isEmpty(this.LIZ)) {
            return;
        }
        AsyncTaskKt.asyncEvent(new Runnable() { // from class: X.0OM0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJI();
                PageParams pageParams = (PageParams) this.a.LIZIZ.getParamsModel(Reflection.getOrCreateKotlinClass(PageParams.class));
                String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str);
                String btmPageId = null;
                if (strTakeIfNotEmpty == null) {
                    if (pageParams != null) {
                        strTakeIfNotEmpty = pageParams.getBtm();
                    } else {
                        strTakeIfNotEmpty = null;
                    }
                }
                String strTakeIfNotEmpty2 = StringUtilsKt.takeIfNotEmpty(str2);
                if (strTakeIfNotEmpty2 == null) {
                    if (pageParams != null) {
                        btmPageId = pageParams.getBtmPageId();
                    }
                } else {
                    btmPageId = strTakeIfNotEmpty2;
                }
                if (strTakeIfNotEmpty != null && btmPageId != null) {
                    C622230OLy c622230OLy = this.a;
                    C625110OXa.LIZLLL(c622230OLy.LIZ, strTakeIfNotEmpty, PageFinder.via(btmPageId), c622230OLy.LJ());
                    return;
                }
                C622230OLy c622230OLy2 = this.a;
                C625110OXa.LJ(c622230OLy2.LIZ, c622230OLy2.LJ());
            }
        });
    }
}
