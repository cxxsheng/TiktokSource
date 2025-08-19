package X;

import Y.AObjectS164S0100000_26;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.api.SearchComponentApi;
import com.ss.android.ugc.aweme.search.common.middlebff.api.ECMiddlePageBffApi;
import com.ss.android.ugc.aweme.search.common.middlebff.config.MiddlePageBffAB;
import com.ss.android.ugc.aweme.search.common.middlebff.config.MiddlePageNewerPrefetchAB;
import com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.EcMiddlePageBffData;
import com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.EcMiddlePageLegacyData;
import com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.IEcMiddlePageBffManager;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gPv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1169000gPv implements IEcMiddlePageBffManager {
    public final C1169030gPy LIZ = new C1169030gPy();
    public final NextLiveData<EcMiddlePageBffData> LIZIZ = new NextLiveData<>();

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.IEcMiddlePageBffManager
    public final EcMiddlePageBffData getBffResponseData() {
        return this.LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.IEcMiddlePageBffManager
    public final EcMiddlePageLegacyData getNewerResponseData() {
        return this.LIZ.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.IEcMiddlePageBffManager
    public final void LIZ(AObjectS164S0100000_26 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZIZ.removeObserver(observer);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.IEcMiddlePageBffManager
    public final void LIZJ(AObjectS164S0100000_26 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ.LIZ.removeObserver(observer);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.IEcMiddlePageBffManager
    public final void tryPutBffDataToGlobalProps(JSONObject globalProps) throws JSONException {
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        EcMiddlePageBffData value = this.LIZIZ.getValue();
        if (value != null) {
            JsonObject bffPerformance = value.getBffPerformance();
            if (bffPerformance != null) {
                bffPerformance.addProperty("postDataTime", Long.valueOf(System.currentTimeMillis()));
            }
            globalProps.putOpt("bff_data", FormatExtensionKtKt.toJSONObject(value));
        }
        EcMiddlePageLegacyData value2 = this.LIZ.LIZ.getValue();
        if (value2 != null) {
            JsonObject newerPerformance = value2.getNewerPerformance();
            if (newerPerformance != null) {
                newerPerformance.addProperty("postDataTime", Long.valueOf(System.currentTimeMillis()));
            }
            globalProps.putOpt("bff_legacy_data", FormatExtensionKtKt.toJSONObject(value2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v8 */
    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.IEcMiddlePageBffManager
    public final void prefetchMiddlePageBff(JSONObject globalProps) throws JSONException {
        boolean z;
        Object obj;
        String string;
        String strOptString;
        String strOptString2;
        String str;
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        boolean z2 = false;
        int i = 1;
        i = 1;
        i = 1;
        if (((Number) MiddlePageBffAB.LIZ.getValue()).intValue() == 1) {
            C1169020gPx c1169020gPx = new C1169020gPx(globalProps);
            final C1169030gPy c1169030gPy = this.LIZ;
            String strOptString3 = c1169020gPx.LIZ.optString("enter_from");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            String strOptString4 = c1169020gPx.LIZ.optString("enter_from_second");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
            c1169030gPy.getClass();
            if (((Number) MiddlePageNewerPrefetchAB.LIZ.getValue()).intValue() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z && Intrinsics.areEqual(strOptString3, "search_order_center")) {
                final HashMap<String, Object> map = new HashMap<>();
                map.put("search_channel", "ecom_search_middle_page");
                map.put("search_source", "");
                map.put("search_second_source", "ecom_search_middle_newer_scroll");
                if (!StringsKt__StringsJVMKt.startsWith$default(strOptString4, "xtab_homepage__homepage_top_tab", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(strOptString4, "xtab_homepage__homepage_bottom_3tab", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(strOptString4, "xtab_homepage__homepage_bottom_tab", false, 2, null)) {
                    str = "1098,1031";
                } else {
                    str = "1099,1031";
                }
                map.put("ecom_scene_id", str);
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("new_people_card_product_style", 2);
                map.put(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                map.put("enter_from", strOptString3);
                map.put("enter_from_second", strOptString4);
                map.put("cursor", 0);
                map.put("count", 10);
                final long jCurrentTimeMillis = System.currentTimeMillis();
                ((ECMiddlePageBffApi) SearchComponentApi.LIZ("https://ecom.ecombdapi.com", null, true).create(ECMiddlePageBffApi.class)).requestNewerData(map).enqueue(new Callback<JsonObject>() { // from class: X.0gQz
                    @Override // com.bytedance.retrofit2.Callback
                    public final void onFailure(Call<JsonObject> call, Throwable t2) {
                        JsonObject jsonObject;
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(t2, "t");
                        EcMiddlePageLegacyData ecMiddlePageLegacyData = new EcMiddlePageLegacyData();
                        try {
                            jsonObject = new JsonParser().parse(JsonParseUtils.LIZLLL(map)).getAsJsonObject();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.mid4.leg.EcSearchMiddleNewerManager$requestNewerData$1", "ofai1", "java/lang/Exception", ProfileManager.VERSION);
                            jsonObject = new JsonObject();
                        }
                        ecMiddlePageLegacyData.setNewerRequest(jsonObject);
                        ecMiddlePageLegacyData.setNewerResponse(null);
                        ecMiddlePageLegacyData.setFinish(ProfileManager.VERSION);
                        JsonObject jsonObject2 = new JsonObject();
                        jsonObject2.addProperty("requestTime", Long.valueOf(jCurrentTimeMillis));
                        jsonObject2.addProperty("responseTime", Long.valueOf(System.currentTimeMillis()));
                        ecMiddlePageLegacyData.setNewerPerformance(jsonObject2);
                        c1169030gPy.LIZ.setValue(ecMiddlePageLegacyData);
                    }

                    @Override // com.bytedance.retrofit2.Callback
                    public final void onResponse(Call<JsonObject> call, SsResponse<JsonObject> response) {
                        JsonObject jsonObject;
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(response, "response");
                        EcMiddlePageLegacyData ecMiddlePageLegacyData = new EcMiddlePageLegacyData();
                        try {
                            jsonObject = new JsonParser().parse(JsonParseUtils.LIZLLL(map)).getAsJsonObject();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.mid4.leg.EcSearchMiddleNewerManager$requestNewerData$1", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                            jsonObject = new JsonObject();
                        }
                        ecMiddlePageLegacyData.setNewerRequest(jsonObject);
                        ecMiddlePageLegacyData.setNewerResponse(response.body());
                        ecMiddlePageLegacyData.setFinish(ProfileManager.VERSION);
                        JsonObject jsonObject2 = new JsonObject();
                        jsonObject2.addProperty("requestTime", Long.valueOf(jCurrentTimeMillis));
                        jsonObject2.addProperty("responseTime", Long.valueOf(System.currentTimeMillis()));
                        ecMiddlePageLegacyData.setNewerPerformance(jsonObject2);
                        c1169030gPy.LIZ.setValue(ecMiddlePageLegacyData);
                    }
                });
            }
            HashMap map2 = new HashMap();
            map2.put("enter_from", c1169020gPx.LIZ.optString("enter_from"));
            map2.put("enter_from_second", c1169020gPx.LIZ.optString("enter_from_second"));
            map2.put("seven_page_can_slide", c1169020gPx.LIZ.optString("seven_page_can_slide"));
            String str2 = "0";
            if (!c1169020gPx.LIZ.optBoolean("personal_recommend_status")) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map2.put("personal_recommend_status", obj);
            JSONObject jSONObjectOptJSONObject = c1169020gPx.LIZ.optJSONObject("biz");
            if (jSONObjectOptJSONObject != null && (strOptString2 = jSONObjectOptJSONObject.optString("is_saas")) != null) {
                str2 = strOptString2;
            }
            map2.put("is_saas", str2);
            HashMap map3 = new HashMap();
            Object valueByKey = ConfigCenter.getInstance().getValueByKey("ec_search_middle_page_bff_request_config");
            if (valueByKey == null || (string = valueByKey.toString()) == null || StringsKt__StringsKt.isBlank(string)) {
                string = "{\n    \"global_props_params\":[\n        {\n            \"value_source\": \"biz.middleInfoExtra.search_channel\",\n            \"name\": \"search_channel\",\n            \"desc\": \"search_channel\"\n        },\n        {\n            \"value_source\": \"previous_page\",\n            \"name\": \"previous_page\",\n            \"desc\": \"previous_page\"\n        }\n    ],\n    \"ab_params\": [\n        {\n            \"value_source\": \"settings.search_ecom_new_hot_board_enable\",\n            \"name\": \"search_ecom_new_hot_board_enable\",\n            \"desc\": \"决定分类词的展现：开关，是否开启新热榜，与常用分类互斥\"\n        },\n        {\n            \"value_source\": \"settings.ab_params_to_service\",\n            \"name\": \"ab_params_to_service\",\n            \"desc\": \"suggest_query透传参数\"\n        }\n    ],\n    \"common_categories\": [\n        {\n            \"value_source\": \"biz.middleInfoExtra.hide_category_word\",\n            \"name\": \"hide_category_word\",\n            \"desc\": \"决定分类词的展现：非电商场景，是否隐藏常用分类，默认为true\"\n        },\n        {\n            \"value_source\": \"biz.middleInfoExtra.suggest_word\",\n            \"name\": \"suggest_word\",\n            \"desc\": \"猜搜词，电商风格\"\n        },\n        {\n            \"value_source\": \"biz.wordInfo.word\",\n            \"name\": \"word_info_word\",\n            \"desc\": \"猜搜词，综搜风格\"\n        },\n        {\n            \"value_source\": \"biz.middleInfoExtra.suggest_word_id\",\n            \"name\": \"suggest_word_id\",\n            \"desc\": \"猜搜词ID，电商风格\"\n        },\n        {\n            \"value_source\": \"biz.wordInfo.wordId\",\n            \"name\": \"word_info_word_id\",\n            \"desc\": \"猜搜词ID，综搜风格\"\n        },\n        {\n            \"value_source\": \"biz.middleInfoExtra.enter_group_id\",\n            \"name\": \"enter_group_id\",\n            \"desc\": \"group_id，电商风格\"\n        },\n        {\n            \"value_source\": \"biz.gid\",\n            \"name\": \"biz_group_id\",\n            \"desc\": \"group_id，综搜风格\"\n        },\n        {\n            \"value_source\": \"biz.middleInfoExtra.penetrate_params_passthrough\",\n            \"name\": \"penetrate_params_pass_through\",\n            \"desc\": \"下游使用，透传参数\"\n        }\n    \n    ],\n    \"hot_spot_rank\": [\n    ],\n    \"market_hour\":[\n        {\n            \"value_source\": \"biz.middleInfoExtra.hide_billboard\",\n            \"name\": \"hide_billboard\",\n            \"desc\": \"hide_billboard,是否隐藏小时达\"\n        },\n        {\n            \"value_source\": \"biz.middleInfoExtra.ecom_scene_id\",\n            \"name\": \"ecom_scene_id\",\n            \"desc\": \"ecom_scene_id,for小时达\"\n        },\n        {\n            \"value_source\": \"biz.middleInfoExtra.address\",\n            \"name\": \"address\",\n            \"desc\": \"用户地址,for小时达\"\n        }\n    ],\n    \"cross_border\":[\n        {\n            \"value_source\": \"biz.middleInfoExtra.crossborder_config\",\n            \"name\": \"cross_border_config\",\n            \"desc\": \"跨境电商配置\"\n        }\n    ]\n\n}";
            }
            try {
                HashMap map4 = (HashMap) GsonUtil.fromJson(string, new TypeToken<HashMap<String, List<? extends C1169040gPz>>>() { // from class: X.01Tr
                }.getType());
                if (map4 != null) {
                    for (Map.Entry entry : map4.entrySet()) {
                        Object key = entry.getKey();
                        List<C1169040gPz> list = (List) entry.getValue();
                        JsonObject jsonObject = (JsonObject) map3.get(key);
                        if (jsonObject == null) {
                            jsonObject = new JsonObject();
                        }
                        map3.put(key, jsonObject);
                        i = i;
                        z2 = z2;
                        for (C1169040gPz c1169040gPz : list) {
                            String strLIZIZ = c1169040gPz.LIZIZ();
                            char[] cArr = new char[i];
                            cArr[z2 ? 1 : 0] = c1169020gPx.LIZIZ;
                            int i2 = 0;
                            List listSplit$default = StringsKt__StringsKt.split$default(strLIZIZ, cArr, z2 ? 1 : 0, z2 ? 1 : 0, 6, (Object) null);
                            int size = listSplit$default.size();
                            if (size > 0 && c1169020gPx.LIZ.length() > 0) {
                                JSONObject jSONObject2 = c1169020gPx.LIZ;
                                int i3 = 0;
                                for (Object obj2 : listSplit$default) {
                                    i2++;
                                    if (i3 < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    }
                                    String str3 = (String) obj2;
                                    if (jSONObject2 == null || jSONObject2.length() <= 0 || !jSONObject2.has(str3) || (strOptString = jSONObject2.optString(str3)) == null || StringsKt__StringsKt.isBlank(strOptString)) {
                                        break;
                                    }
                                    if (i3 >= size - 1) {
                                        break;
                                    }
                                    try {
                                        jSONObject2 = new JSONObject(strOptString);
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.mid4.req1.bf", "gvafglpro7", "java/lang/Exception", ProfileManager.VERSION);
                                        jSONObject2 = new JSONObject();
                                    }
                                    i3 = i2;
                                }
                                strOptString = null;
                            } else {
                                strOptString = null;
                            }
                            if (StringExtKt.isNotNullOrEmpty(strOptString)) {
                                jsonObject.addProperty(c1169040gPz.LIZ(), strOptString);
                            }
                            z2 = false;
                            i = 1;
                        }
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.com.mid4.req1.bf", "gcon", "java/lang/Exception", ProfileManager.VERSION);
            }
            final HashMap<String, Object> map5 = new HashMap<>();
            map5.putAll(map2);
            map5.putAll(map3);
            Call<JsonObject> callRequestMiddlePageBff = ((ECMiddlePageBffApi) SearchComponentApi.LIZ("https://ecom.ecombdapi.com", null, i).create(ECMiddlePageBffApi.class)).requestMiddlePageBff(map5);
            final long jCurrentTimeMillis2 = System.currentTimeMillis();
            callRequestMiddlePageBff.enqueue(new Callback<JsonObject>() { // from class: X.0gQy
                @Override // com.bytedance.retrofit2.Callback
                public final void onFailure(Call<JsonObject> call, Throwable t2) {
                    JsonObject jsonObject2;
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(t2, "t");
                    EcMiddlePageBffData ecMiddlePageBffData = new EcMiddlePageBffData();
                    try {
                        jsonObject2 = new JsonParser().parse(JsonParseUtils.LIZLLL(map5)).getAsJsonObject();
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sea.com.mid4.ECSearchMiddleBffManager$prefetchMiddlePageBff$1", "ofai1", "java/lang/Exception", ProfileManager.VERSION);
                        jsonObject2 = new JsonObject();
                    }
                    ecMiddlePageBffData.setBffRequest(jsonObject2);
                    ecMiddlePageBffData.setBffResponse(null);
                    JsonObject jsonObject3 = new JsonObject();
                    jsonObject3.addProperty("requestTime", Long.valueOf(jCurrentTimeMillis2));
                    jsonObject3.addProperty("responseTime", Long.valueOf(System.currentTimeMillis()));
                    ecMiddlePageBffData.setBffPerformance(jsonObject3);
                    this.LIZIZ.setValue(ecMiddlePageBffData);
                }

                @Override // com.bytedance.retrofit2.Callback
                public final void onResponse(Call<JsonObject> call, SsResponse<JsonObject> response) {
                    JsonObject jsonObject2;
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    EcMiddlePageBffData ecMiddlePageBffData = new EcMiddlePageBffData();
                    try {
                        jsonObject2 = new JsonParser().parse(JsonParseUtils.LIZLLL(map5)).getAsJsonObject();
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sea.com.mid4.ECSearchMiddleBffManager$prefetchMiddlePageBff$1", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                        jsonObject2 = new JsonObject();
                    }
                    ecMiddlePageBffData.setBffRequest(jsonObject2);
                    ecMiddlePageBffData.setBffResponse(response.body());
                    JsonObject jsonObject3 = new JsonObject();
                    jsonObject3.addProperty("requestTime", Long.valueOf(jCurrentTimeMillis2));
                    jsonObject3.addProperty("responseTime", Long.valueOf(System.currentTimeMillis()));
                    ecMiddlePageBffData.setBffPerformance(jsonObject3);
                    this.LIZIZ.setValue(ecMiddlePageBffData);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.IEcMiddlePageBffManager
    public final void LIZIZ(FragmentActivity activity, AObjectS164S0100000_26 observer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZIZ.observe(activity, observer);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.IEcMiddlePageBffManager
    public final void LIZLLL(FragmentActivity activity, AObjectS164S0100000_26 observer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ.LIZ.observe(activity, observer);
    }
}
