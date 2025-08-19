package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.eztf.EZTFRouterConfig;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0CyS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335290CyS implements InterfaceC2239111Cde {
    public static final C335270CyQ LIZ = new C335270CyQ();

    @Override // X.InterfaceC2239111Cde
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC2239111Cde
    public final void tag() {
    }

    @Override // X.InterfaceC2239111Cde
    public final EZTFRouterConfig settings() {
        return ECSettingKeys.getEC_EZTF_PDP();
    }

    @Override // X.InterfaceC2239111Cde
    public final String LIZ(JSONObject params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Uri.Builder builderBuildUpon = Uri.parse("sslocal://ec_goods_pdp").buildUpon();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("product_id", params.optString("product_id"));
        jSONObject.put("promotion_id", params.optString("promotion_id"));
        jSONObject.put("shop_id", params.optString("shop_id"));
        jSONObject.put("product_type", params.optString("product_type"));
        jSONObject.put("cover_img", params.optString("cover_img"));
        jSONObject.put("product_pre_info", params.optString("product_pre_info"));
        builderBuildUpon.appendQueryParameter("product_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("author_id", params.optString("author_id"));
        jSONObject2.put("author_open_id", params.optString("author_open_id"));
        jSONObject2.put("sec_author_id", params.optString("sec_author_id"));
        jSONObject2.put("item_id", params.optString("item_id"));
        jSONObject2.put("live_room_id", params.optString("live_room_id"));
        jSONObject2.put("rank_id", params.optString("rank_id"));
        jSONObject2.put("elastic_title", params.optString("elastic_title"));
        jSONObject2.put("target_id", params.optString("target_id"));
        jSONObject2.put("small_video_id", params.optString("small_video_id"));
        builderBuildUpon.appendQueryParameter("biz_context", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("user_addr_id", params.optString("user_addr_id"));
        jSONObject3.put("follow_status", params.optString("follow_status"));
        jSONObject3.put("receive_address_id", params.optString("receive_address_id"));
        jSONObject3.put("address_type", params.optInt("address_type"));
        builderBuildUpon.appendQueryParameter("user_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("ecom_entrance_form", params.optString("ecom_entrance_form"));
        jSONObject4.put("carrier_source", params.optString("carrier_source"));
        jSONObject4.put("enter_from", params.optString("enter_from"));
        jSONObject4.put("marketing_channel", params.optString("marketing_channel"));
        jSONObject4.put("ecom_scene_id", params.optString("ecom_scene_id"));
        jSONObject4.put("enter_method", params.optString("enter_method"));
        jSONObject4.put("from_video", params.optInt("from_video"));
        jSONObject4.put("module_label", params.optString("module_label"));
        jSONObject4.put("channel_opeimal_content", params.optString("channel_opeimal_content"));
        jSONObject4.put("domain_params", params.optString("domain_params"));
        jSONObject4.put("source_method", params.optString("source_method"));
        jSONObject4.put("ecom_group_type", params.optString("ecom_group_type"));
        jSONObject4.put("share_content", params.optString("share_content"));
        jSONObject4.put("share_object", params.optString("share_object"));
        jSONObject4.put("channel_id", params.optString("channel_id"));
        jSONObject4.put("channel_type", params.optInt("channel_type"));
        jSONObject4.put("open_mall_when_close", params.optString("open_mall_when_close"));
        builderBuildUpon.appendQueryParameter("chain_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4));
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        jSONObject6.put("qian_chuan_ab", params.optString("qian_chuan_ab"));
        jSONObject6.put("creative_id", params.optString("creative_id"));
        jSONObject6.put("is_luban", params.optInt("is_luban"));
        jSONObject6.put("page_id", params.optString("page_id"));
        jSONObject6.put("source_type", params.optString("source_type"));
        jSONObject6.put("ad_extra_data", params.optString("ad_extra_data"));
        jSONObject6.put("is_ad_traffic", params.optInt("is_ad_traffic"));
        jSONObject6.put("group_id", params.optString("group_id"));
        jSONObject6.put("shop_ad_data", params.optString("shop_ad_data"));
        jSONObject6.put("shop_web_url", params.optString("shop_web_url"));
        jSONObject6.put("shop_open_url", params.optString("shop_open_url"));
        jSONObject6.put("is_star_atlas", params.optInt("is_star_atlas"));
        jSONObject6.put("is_from_ad", params.optBoolean("is_from_ad"));
        jSONObject6.put("enable_common_ad_track", params.optBoolean("enable_common_ad_track"));
        jSONObject5.put("ad_params", jSONObject6);
        JSONObject jSONObject7 = new JSONObject();
        jSONObject7.put("cps_track", params.optString("cps_track"));
        jSONObject7.put("cps_report_type", params.optInt("cps_report_type"));
        jSONObject5.put("cps_params", jSONObject7);
        JSONObject jSONObject8 = new JSONObject();
        jSONObject8.put("activity_id", params.optString("activity_id"));
        jSONObject8.put("new_source_id", params.optString("new_source_id"));
        jSONObject5.put("bolt_param", jSONObject8);
        JSONObject jSONObject9 = new JSONObject();
        jSONObject9.put("reflow_decrypt", params.optString("reflow_decrypt"));
        jSONObject9.put("ec_s", params.optString("ec_s"));
        jSONObject5.put("safe_param", jSONObject9);
        builderBuildUpon.appendQueryParameter("custom_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5));
        JSONObject jSONObject10 = new JSONObject();
        jSONObject10.put("open_with_activity", params.optInt("open_with_activity"));
        jSONObject10.put("live_window_room_id", params.optString("live_window_room_id"));
        jSONObject10.put("full_mode", params.optInt("full_mode"));
        jSONObject10.put("show_sku_panel", params.optInt("show_sku_panel"));
        jSONObject10.put("clear_screen_upon", params.optString("clear_screen_upon"));
        jSONObject10.put("disable_live_window", params.optInt("disable_live_window"));
        jSONObject10.put("small_window_mute", params.optInt("small_window_mute"));
        jSONObject10.put("small_window_priority", params.optInt("small_window_priority"));
        jSONObject10.put("icon_type", params.optString("icon_type"));
        jSONObject10.put("mask_color", params.optString("mask_color"));
        jSONObject10.put("request_page", params.optString("request_page"));
        jSONObject10.put("action_type", params.optString("action_type"));
        jSONObject10.put("panel_height", params.optInt("panel_height"));
        jSONObject10.put("height_percent", params.optInt("height_percent"));
        jSONObject10.put("ecom_share_track_params", params.optString("ecom_share_track_params"));
        jSONObject10.put("scene_transition_data", params.optString("scene_transition_data"));
        jSONObject10.put("fraction_listener_id", params.optString("fraction_listener_id"));
        builderBuildUpon.appendQueryParameter("client_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject10));
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject11 = new JSONObject();
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put("client.native_params.event_additions");
        jSONObject11.put("to", jSONArray2);
        jSONObject11.put("data", params.optString("event_additions"));
        jSONArray.put(jSONObject11);
        JSONObject jSONObject12 = new JSONObject();
        JSONArray jSONArray3 = new JSONArray();
        jSONArray3.put("client.native_params.entrance_info");
        jSONObject12.put("to", jSONArray3);
        jSONObject12.put("data", params.optString("entrance_info"));
        jSONArray.put(jSONObject12);
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(params.optString("log_extra"));
        if (strTakeIfNotEmpty != null) {
            JSONObject jSONObject13 = new JSONObject();
            JSONArray jSONArray4 = new JSONArray();
            jSONArray4.put("custom_params.ad_params");
            jSONArray4.put("client.native_params.entrance_info");
            jSONObject13.put("to", jSONArray4);
            JSONObject jSONObject14 = new JSONObject();
            jSONObject14.put("log_extra", strTakeIfNotEmpty);
            jSONObject13.put("data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject14));
            jSONArray.put(jSONObject13);
        }
        builderBuildUpon.appendQueryParameter("pass_through", jSONArray.toString());
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
