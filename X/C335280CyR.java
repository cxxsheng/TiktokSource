package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ECAdLogParams;
import com.bytedance.android.shopping.api.anchorv3.ECAwemeItemInfo;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.api.anchorv3.ECLubanData;
import com.bytedance.android.shopping.api.anchorv3.ECProductDetailPageShowStyle;
import com.bytedance.android.shopping.api.anchorv3.ECProductInfo;
import com.bytedance.android.shopping.api.anchorv3.ECSceneTransitionData;
import com.bytedance.android.shopping.api.anchorv3.ECShareFission;
import com.bytedance.android.shopping.api.anchorv3.ECUIParam;
import com.bytedance.android.shopping.api.anchorv3.WireFrameSchemaInfo;
import com.bytedance.android.shopping.base.event.EventActionImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0CyR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335280CyR implements InterfaceC328930CoC {
    public final /* synthetic */ EventActionImpl a = new EventActionImpl();

    @Override // X.InterfaceC328930CoC
    public final void X91(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.a.X91(value);
    }

    @Override // X.InterfaceC328930CoC
    public final void doEventAction(String actionName, Pair<String, ? extends Object>... params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.doEventAction(actionName, params);
    }

    @Override // X.InterfaceC328930CoC
    public final void initEventContext(Pair<String, ? extends Object>... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.initEventContext(params);
    }

    @Override // X.InterfaceC328930CoC
    public final void nk0(PageFinder pageFinder, String actionName, Map params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.nk0(pageFinder, actionName, params);
    }

    @Override // X.InterfaceC328930CoC
    public final Map<String, Object> getEventParams() {
        return this.a.LIZLLL();
    }

    public final void LIZIZ(String url, String sessionId) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        ECProcessMonitor.LIZ.getClass();
        Map<String, ? extends Object> params = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("origin_schema", ECProcessMonitor.LJ(url)), TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI"), TuplesKt.to("session_id", sessionId), TuplesKt.to("scene_btm", "a1.b8094.c0.d0"));
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.LIZJ("ec_enter_page", params);
    }

    public static String LIZ(ECProductInfo productInfo, ECAwemeItemInfo awemeInfo, JSONObject metaParam, ECAdLogExtra eCAdLogExtra, String str, ECProductDetailPageShowStyle detailPageStyle, ECLubanData eCLubanData, ECLogExtraData logExtraData, JSONObject jSONObject, ECUIParam eCUIParam, String str2, String str3, String str4, String str5, ECShareFission eCShareFission, ECAdLogParams eCAdLogParams, String str6, C335570Cyu c335570Cyu, String str7) throws JSONException {
        Long lLIZ;
        ECSceneTransitionData sceneTransitionData;
        Integer transitionSharedViewId;
        String skuId;
        String headerConfig;
        String transitionName;
        String requestPage;
        String sellPoint;
        String liveWindowRoomId;
        Intrinsics.checkNotNullParameter(productInfo, "productInfo");
        Intrinsics.checkNotNullParameter(awemeInfo, "awemeInfo");
        Intrinsics.checkNotNullParameter(metaParam, "metaParam");
        Intrinsics.checkNotNullParameter(detailPageStyle, "detailPageStyle");
        Intrinsics.checkNotNullParameter(logExtraData, "logExtraData");
        Uri.Builder builderBuildUpon = Uri.parse("sslocal://ec_goods_detail/?rebuild_schema=1").buildUpon();
        builderBuildUpon.appendQueryParameter("meta_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(metaParam));
        if (jSONObject != null) {
            builderBuildUpon.appendQueryParameter("request_additions", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        Integer followStatus = awemeInfo.getFollowStatus();
        if (followStatus != null) {
            int iIntValue = followStatus.intValue();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("follow_status", iIntValue);
            builderBuildUpon.appendQueryParameter("v3_events_additions", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        }
        builderBuildUpon.appendQueryParameter("source_page", logExtraData.getEnterFrom());
        builderBuildUpon.appendQueryParameter("enter_method", logExtraData.getEnterMethod());
        String eComEntranceForm = logExtraData.getEComEntranceForm();
        if (eComEntranceForm != null) {
            builderBuildUpon.appendQueryParameter("ecom_entrance_form", eComEntranceForm);
        }
        builderBuildUpon.appendQueryParameter("item_id", awemeInfo.getItemId());
        builderBuildUpon.appendQueryParameter("show_sku_panel", String.valueOf(detailPageStyle.getShowSkuPanel()));
        String labelNameLive = logExtraData.getLabelNameLive();
        if (labelNameLive != null) {
            builderBuildUpon.appendQueryParameter("label_name_live", labelNameLive);
        }
        String labelNameFromLive = logExtraData.getLabelNameFromLive();
        if (labelNameFromLive != null) {
            builderBuildUpon.appendQueryParameter("label_name_from_live", labelNameFromLive);
        }
        String baseVerifiedCategory = logExtraData.getBaseVerifiedCategory();
        if (baseVerifiedCategory != null) {
            builderBuildUpon.appendQueryParameter("base_verified_category", baseVerifiedCategory);
        }
        if (eCAdLogExtra != null) {
            String logExtra = eCAdLogExtra.getLogExtra();
            if (logExtra != null) {
                builderBuildUpon.appendQueryParameter("log_extra", logExtra);
            }
            String creativeId = eCAdLogExtra.getCreativeId();
            if (creativeId != null) {
                builderBuildUpon.appendQueryParameter("creative_id", creativeId);
            }
            String adExtraData = eCAdLogExtra.getAdExtraData();
            if (adExtraData != null) {
                builderBuildUpon.appendQueryParameter("ad_extra_data", adExtraData);
            }
        }
        if (eCUIParam != null && (liveWindowRoomId = eCUIParam.getLiveWindowRoomId()) != null) {
            builderBuildUpon.appendQueryParameter("live_window_room_id", liveWindowRoomId);
        }
        String frameCovImage = productInfo.getFrameCovImage();
        if (frameCovImage != null) {
            builderBuildUpon.appendQueryParameter("cover_img", frameCovImage);
        }
        if (eCUIParam != null && (sellPoint = eCUIParam.getSellPoint()) != null) {
            builderBuildUpon.appendQueryParameter("elastic_title", sellPoint);
        }
        if (str5 != null) {
            builderBuildUpon.appendQueryParameter("mask_color", str5);
        }
        if (eCAdLogParams != null) {
            Integer numIsFromAd = eCAdLogParams.isFromAd();
            if (numIsFromAd != null) {
                builderBuildUpon.appendQueryParameter("is_from_ad", String.valueOf(numIsFromAd.intValue()));
            }
            String enableCommonAdTrack = eCAdLogParams.getEnableCommonAdTrack();
            if (enableCommonAdTrack != null) {
                builderBuildUpon.appendQueryParameter("enable_common_ad_track", enableCommonAdTrack);
            }
        }
        if (eCUIParam != null) {
            String fractionListenerId = eCUIParam.getFractionListenerId();
            if (fractionListenerId != null) {
                builderBuildUpon.appendQueryParameter("fraction_listener_id", fractionListenerId);
            }
            String pageStateListenerId = eCUIParam.getPageStateListenerId();
            if (pageStateListenerId != null) {
                builderBuildUpon.appendQueryParameter("page_state_listener_id", pageStateListenerId);
            }
            String pageStateListenerExtra = eCUIParam.getPageStateListenerExtra();
            if (pageStateListenerExtra != null) {
                builderBuildUpon.appendQueryParameter("page_state_listener_extra", pageStateListenerExtra);
            }
        }
        if (str7 != null) {
            builderBuildUpon.appendQueryParameter("preload_extra", str7);
        }
        builderBuildUpon.appendQueryParameter("promotion_id", productInfo.getCurrentPromotionId());
        builderBuildUpon.appendQueryParameter("kol_id", awemeInfo.getUserId());
        builderBuildUpon.appendQueryParameter("sec_author_id", awemeInfo.getSecUid());
        if (eCUIParam != null && (requestPage = eCUIParam.getRequestPage()) != null) {
            builderBuildUpon.appendQueryParameter("request_page", requestPage);
        }
        String threeDLogData = logExtraData.getThreeDLogData();
        if (threeDLogData != null) {
            builderBuildUpon.appendQueryParameter("KEY_THREE_D", threeDLogData);
        }
        if (str2 != null) {
            builderBuildUpon.appendQueryParameter("user_addr_id", str2);
        }
        if (str3 != null) {
            builderBuildUpon.appendQueryParameter("ad_ui_control_params", str3);
        }
        if (str4 != null) {
            builderBuildUpon.appendQueryParameter("domain_params", str4);
        }
        if (eCShareFission != null) {
            String shareScene = eCShareFission.getShareScene();
            if (shareScene != null) {
                builderBuildUpon.appendQueryParameter("share_scene", shareScene);
            }
            String secActivityInfo = eCShareFission.getSecActivityInfo();
            if (secActivityInfo != null) {
                builderBuildUpon.appendQueryParameter("sec_activity_info", secActivityInfo);
            }
        }
        if (eCUIParam != null) {
            WireFrameSchemaInfo wireFrameSchemaInfo = eCUIParam.getWireFrameSchemaInfo();
            if (wireFrameSchemaInfo != null) {
                builderBuildUpon.appendQueryParameter("product_pre_info", GsonProtectorUtils.toJson(new Gson(), wireFrameSchemaInfo));
            }
            String firstCid = eCUIParam.getFirstCid();
            if (firstCid != null) {
                builderBuildUpon.appendQueryParameter("first_cid", firstCid);
            }
            String liveHotSaleComponent = eCUIParam.getLiveHotSaleComponent();
            if (liveHotSaleComponent != null) {
                builderBuildUpon.appendQueryParameter("live_hot_sale_component", liveHotSaleComponent);
            }
            ECSceneTransitionData sceneTransitionData2 = eCUIParam.getSceneTransitionData();
            if (sceneTransitionData2 != null && (transitionName = sceneTransitionData2.getTransitionName()) != null) {
                builderBuildUpon.appendQueryParameter("share_element_transition_name", transitionName);
            }
        }
        if (str != null) {
            builderBuildUpon.appendQueryParameter("source_btm_token", str);
        }
        if (eCUIParam != null && (headerConfig = eCUIParam.getHeaderConfig()) != null) {
            builderBuildUpon.appendQueryParameter("header_config", headerConfig);
        }
        if (str6 != null) {
            builderBuildUpon.appendQueryParameter("pendant_params", str6);
        }
        if (eCUIParam != null && (skuId = eCUIParam.getSkuId()) != null) {
            builderBuildUpon.appendQueryParameter("sku_id", skuId);
        }
        if (detailPageStyle.getFullMode()) {
            builderBuildUpon.appendQueryParameter("fullscreen", ProfileManager.VERSION);
        } else {
            builderBuildUpon.appendQueryParameter("fullscreen", "0");
        }
        if (eCLubanData != null) {
            if (eCLubanData.isLuban()) {
                builderBuildUpon.appendQueryParameter("is_luban", ProfileManager.VERSION);
            } else {
                builderBuildUpon.appendQueryParameter("is_luban", "0");
            }
        }
        if (detailPageStyle.getWrappedWithActivity()) {
            builderBuildUpon.appendQueryParameter("open_with_activity", ProfileManager.VERSION);
        } else {
            builderBuildUpon.appendQueryParameter("open_with_activity", "0");
        }
        if (eCUIParam != null) {
            if (eCUIParam.getDisableLiveWindow()) {
                builderBuildUpon.appendQueryParameter("disable_live_window", ProfileManager.VERSION);
            } else {
                builderBuildUpon.appendQueryParameter("disable_live_window", "0");
            }
            if (eCUIParam.getMuteSmallWindow()) {
                builderBuildUpon.appendQueryParameter("small_window_mute", ProfileManager.VERSION);
            } else {
                builderBuildUpon.appendQueryParameter("small_window_mute", "0");
            }
            if (eCUIParam.getVideoPriority()) {
                builderBuildUpon.appendQueryParameter("small_window_priority", ProfileManager.VERSION);
            } else {
                builderBuildUpon.appendQueryParameter("small_window_priority", "0");
            }
            if (eCUIParam.getClientCacheDisable()) {
                builderBuildUpon.appendQueryParameter("client_cache_disable", ProfileManager.VERSION);
            } else {
                builderBuildUpon.appendQueryParameter("client_cache_disable", "0");
            }
            if (eCUIParam.getAutoBuyNow()) {
                builderBuildUpon.appendQueryParameter("auto_buy_now", ProfileManager.VERSION);
            } else {
                builderBuildUpon.appendQueryParameter("auto_buy_now", "0");
            }
            if (eCUIParam.getAutoAddToCart()) {
                builderBuildUpon.appendQueryParameter("auto_add_to_cart", ProfileManager.VERSION);
            } else {
                builderBuildUpon.appendQueryParameter("auto_add_to_cart", "0");
            }
            Integer panelHeightPercent = eCUIParam.getPanelHeightPercent();
            if (panelHeightPercent != null) {
                builderBuildUpon.appendQueryParameter("height_percent", String.valueOf(panelHeightPercent.intValue()));
            }
            Integer panelHeight = eCUIParam.getPanelHeight();
            if (panelHeight != null) {
                builderBuildUpon.appendQueryParameter("panel_height", String.valueOf(panelHeight.intValue()));
            }
        }
        builderBuildUpon.appendQueryParameter("promotion_source", String.valueOf(productInfo.getPromotionSource()));
        if (eCUIParam != null && (sceneTransitionData = eCUIParam.getSceneTransitionData()) != null && (transitionSharedViewId = sceneTransitionData.getTransitionSharedViewId()) != null) {
            builderBuildUpon.appendQueryParameter("share_element_view_id", String.valueOf(transitionSharedViewId.intValue()));
        }
        if (c335570Cyu != null && (lLIZ = c335570Cyu.LIZ()) != null) {
            builderBuildUpon.appendQueryParameter("pre_page_click_start", String.valueOf(lLIZ.longValue()));
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
