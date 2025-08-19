package X;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.crossplatform.SkinHelper;
import com.ss.android.ugc.aweme.live.model.GroupPurchaseFlashSale;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Ggv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2343061Ggv {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LJ(String extraJson, JSONObject liveRoomInfo) throws JSONException {
        JSONObject jSONObject;
        String str;
        Intrinsics.checkNotNullParameter(liveRoomInfo, "liveRoomInfo");
        Intrinsics.checkNotNullParameter(extraJson, "extraJson");
        if (StringExtKt.isNotNullOrEmpty(extraJson)) {
            jSONObject = new JSONObject(extraJson);
        } else {
            jSONObject = new JSONObject();
        }
        String strOptString = liveRoomInfo.optString("is_other_channel");
        String strOptString2 = liveRoomInfo.optString("room_id");
        jSONObject.put("icon_type", "house");
        jSONObject.put(Scene.SCENE_SERVICE, "live");
        jSONObject.put("enter_from_merge", liveRoomInfo.optString("enter_from_merge"));
        jSONObject.put("enter_method", liveRoomInfo.optString("enter_method"));
        jSONObject.put("action_type", liveRoomInfo.optString("action_type"));
        jSONObject.put("value", liveRoomInfo.optString("value", GeckoXAdapter.INVALID_BUCKET_ID));
        jSONObject.put("is_other_channel", strOptString);
        jSONObject.put("creative_id", liveRoomInfo.optString("creative_id", GeckoXAdapter.INVALID_BUCKET_ID));
        jSONObject.put("request_id", liveRoomInfo.optString("request_id"));
        if (strOptString != null && strOptString.length() != 0) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        jSONObject.put("is_ad_live_event", str);
        jSONObject.put("ad_session_id", strOptString2);
        jSONObject.put("room_id", strOptString2);
        jSONObject.put("anchor_id", liveRoomInfo.optString("anchor_id"));
        return jSONObject;
    }

    public static JSONObject LIZIZ(String str, GroupPurchaseFlashSale groupPurchaseFlashSale, String str2) throws JSONException {
        JSONObject jSONObject;
        String queryParameter;
        long jLongValue;
        String str3;
        String endTime;
        Long lLIZIZ;
        String startTime;
        Long lLIZIZ2;
        if (str != null) {
            try {
                queryParameter = Uri.parse(str).getQueryParameter("enterprise_tab_extra");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.uti.liv127", "gent5tabex", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
        } else {
            queryParameter = null;
        }
        if (queryParameter != null) {
            jSONObject = new JSONObject(queryParameter);
        } else {
            jSONObject = new JSONObject();
        }
        long jLongValue2 = 0;
        if (groupPurchaseFlashSale != null && (startTime = groupPurchaseFlashSale.getStartTime()) != null && (lLIZIZ2 = C2238781Cd7.LIZIZ(startTime, "UriUtil#startTime", 3)) != null) {
            jLongValue = lLIZIZ2.longValue();
        } else {
            jLongValue = 0;
        }
        if (groupPurchaseFlashSale != null && (endTime = groupPurchaseFlashSale.getEndTime()) != null && (lLIZIZ = C2238781Cd7.LIZIZ(endTime, "UriUtil#endTime", 3)) != null) {
            jLongValue2 = lLIZIZ.longValue();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis > jLongValue2) {
            str3 = "end";
        } else if (jCurrentTimeMillis < jLongValue) {
            str3 = "yet";
        } else {
            str3 = "ing";
        }
        jSONObject.put("flash_sale_state", str3);
        jSONObject.put("live_card_id", str2);
        return jSONObject;
    }

    public static void LIZ(Activity activity, String uniqueKey, String str, String str2, String str3) throws JSONException {
        String searchParams;
        String str4;
        String schema;
        String str5 = str3;
        String str6 = str2;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        if ((activity instanceof FragmentActivity) && activity != null && str != null && str.length() != 0) {
            LiveLocalLifeUtil.LIZ.getClass();
            JSONObject jSONObjectLIZJ = LiveLocalLifeUtil.LIZJ(uniqueKey);
            if (jSONObjectLIZJ == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enter_from_merge", jSONObjectLIZJ.optString("enter_from_merge"));
            jSONObject.put("enter_method", jSONObjectLIZJ.optString("enter_method"));
            jSONObject.put("action_type", jSONObjectLIZJ.optString("action_type"));
            jSONObject.put("anchor_id", jSONObjectLIZJ.optString("anchor_id"));
            jSONObject.put("request_id", jSONObjectLIZJ.optString("request_id"));
            jSONObject.put("is_other_channel", jSONObjectLIZJ.optString("is_other_channel"));
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(uniqueKey);
            String str7 = "";
            if (liveLocalLifeViewModelLIZ == null || (searchParams = liveLocalLifeViewModelLIZ.il1().getSearchParams()) == null) {
                searchParams = "";
            }
            SchemaInfo.Builder builder = new SchemaInfo.Builder(str);
            String strOptString = jSONObjectLIZJ.optString("room_id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            builder.bdpLogField("room_id", strOptString);
            String strOptString2 = jSONObjectLIZJ.optString("anchor_id");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            builder.bdpLogField("anchor_id", strOptString2);
            builder.bdpLogField("enter_from", "livebroadcasting");
            String strOptString3 = jSONObjectLIZJ.optString("enter_from_merge");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            builder.bdpLogField("enter_from_merge", strOptString3);
            String strOptString4 = jSONObjectLIZJ.optString("enter_method");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
            builder.bdpLogField("enter_method", strOptString4);
            String strOptString5 = jSONObjectLIZJ.optString("action_type");
            Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
            builder.bdpLogField("action_type", strOptString5);
            String strOptString6 = jSONObjectLIZJ.optString("video_id", "undefined");
            Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
            builder.bdpLogField("video_id", strOptString6);
            String strOptString7 = jSONObjectLIZJ.optString("request_id");
            Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
            builder.bdpLogField("request_id", strOptString7);
            if (str6 == null) {
                str4 = "";
            } else {
                str4 = str6;
            }
            builder.bdpLogField("product_id", str4);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            builder.bdpLogField("enterprise_tab_extra", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            String strOptString8 = jSONObjectLIZJ.optString("is_other_channel");
            Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
            builder.bdpLogField("is_other_channel", strOptString8);
            String strOptString9 = jSONObjectLIZJ.optString("log_extra", "");
            Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
            builder.bdpLogField("log_extra", strOptString9);
            String strOptString10 = jSONObjectLIZJ.optString("value", GeckoXAdapter.INVALID_BUCKET_ID);
            Intrinsics.checkNotNullExpressionValue(strOptString10, "optString(...)");
            builder.bdpLogField("cid", strOptString10);
            if (str6 == null) {
                str6 = "";
            }
            builder.bdpLogField("groupon_id", str6);
            if (str5 == null) {
                str5 = "";
            }
            builder.bdpLogField("mp_id", str5);
            String strOptString11 = jSONObjectLIZJ.optString("enter_method");
            Intrinsics.checkNotNullExpressionValue(strOptString11, "optString(...)");
            builder.bdpLogField("live_enter_method", strOptString11);
            String strOptString12 = jSONObjectLIZJ.optString("action_type");
            Intrinsics.checkNotNullExpressionValue(strOptString12, "optString(...)");
            builder.bdpLogField("live_action_type", strOptString12);
            builder.bdpLogField("entrance_form", "life_live");
            builder.bdpLogField("search_params", searchParams);
            SchemaInfo schemaInfoBuild = builder.build();
            if (schemaInfoBuild != null && (schema = schemaInfoBuild.toSchema()) != null) {
                str7 = schema;
            }
            MiniAppServiceProxy.inst().getService().openMiniApp(activity, str7, new ExtraParams());
        }
    }

    public static String LIZJ(String uniqueKey, String str, String str2, String extraJson, String skipGrouponDetail, String sessionId, String str3, String str4) throws JSONException, NumberFormatException {
        boolean z;
        boolean z2;
        Uri.Builder builderAppendQueryParameter;
        boolean z3;
        boolean z4;
        int i;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(extraJson, "extraJson");
        Intrinsics.checkNotNullParameter(skipGrouponDetail, "skipGrouponDetail");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (str2 != null && str2.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                LiveLocalLifeUtil.LIZ.getClass();
                JSONObject jSONObjectLIZJ = LiveLocalLifeUtil.LIZJ(uniqueKey);
                if (jSONObjectLIZJ == null) {
                    return "";
                }
                try {
                    String strOptString = jSONObjectLIZJ.optString("room_id");
                    String str5 = "0";
                    if (StringUtilsKt.isNonNullOrEmpty(str3)) {
                        Uri uri = Uri.parse(str3);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        if (extraJson.length() > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z4) {
                            arrayList.add("enterprise_tab_extra");
                        }
                        if (Intrinsics.areEqual(uri.getQueryParameter("life_service_fix_height_percent"), ProfileManager.VERSION)) {
                            String queryParameter = uri.getQueryParameter("height_percent");
                            if (queryParameter != null) {
                                i = Integer.parseInt(queryParameter);
                            } else {
                                i = 0;
                            }
                            int iLIZ = (C0BUG.LIZ() * i) / 100;
                            if (iLIZ > 0) {
                                arrayList.add("height_percent");
                                arrayList2.add(new Pair("height", String.valueOf(C1FZO.LJ(iLIZ))));
                            }
                        }
                        Intrinsics.checkNotNull(uri);
                        builderAppendQueryParameter = C5794027p.LIZ(uri, arrayList).buildUpon();
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            Pair pair = (Pair) it.next();
                            builderAppendQueryParameter.appendQueryParameter((String) pair.getFirst(), (String) pair.getSecond());
                        }
                        Intrinsics.checkNotNull(builderAppendQueryParameter);
                    } else {
                        Uri.Builder builderBuildUpon = Uri.parse("aweme://lynxview/").buildUpon();
                        if (SkinHelper.isWhite()) {
                            builderBuildUpon.appendQueryParameter("theme", "light");
                            builderBuildUpon.appendQueryParameter("status_bar_color", "ffffff");
                            builderBuildUpon.appendQueryParameter("status_font_dark", ProfileManager.VERSION);
                        }
                        builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("channel", "groupon_lynx_confirm_order_page").appendQueryParameter("surl", "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/1325/gecko/resource/groupon_lynx_confirm_order_page/template.js").appendQueryParameter("use_bdx", ProfileManager.VERSION).appendQueryParameter("bundle", "template.js").appendQueryParameter("trans_status_bar", ProfileManager.VERSION).appendQueryParameter("service_type", "groupbuy").appendQueryParameter("hide_nav_bar", ProfileManager.VERSION).appendQueryParameter("hide_own_nav_bar", "0").appendQueryParameter("enter_from", "livebroadcasting").appendQueryParameter("groupon_channel", "livebroadcasting").appendQueryParameter("use_rifle", "0").appendQueryParameter("dynamic", ProfileManager.VERSION).appendQueryParameter("use_gecko_first", ProfileManager.VERSION).appendQueryParameter("room_id", strOptString).appendQueryParameter("activity_id", str2).appendQueryParameter("card_id", str);
                        Intrinsics.checkNotNull(builderAppendQueryParameter);
                    }
                    String strOptString2 = jSONObjectLIZJ.optString("is_other_channel");
                    Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("ad_session_id", strOptString).appendQueryParameter("enter_from_merge", jSONObjectLIZJ.optString("enter_from_merge")).appendQueryParameter("enter_method", jSONObjectLIZJ.optString("enter_method")).appendQueryParameter("action_type", jSONObjectLIZJ.optString("action_type")).appendQueryParameter("video_id", jSONObjectLIZJ.optString("video_id", "undefined")).appendQueryParameter("anchor_id", jSONObjectLIZJ.optString("anchor_id")).appendQueryParameter("value", jSONObjectLIZJ.optString("value", GeckoXAdapter.INVALID_BUCKET_ID)).appendQueryParameter("is_other_channel", strOptString2).appendQueryParameter("creative_id", jSONObjectLIZJ.optString("creative_id", GeckoXAdapter.INVALID_BUCKET_ID)).appendQueryParameter("request_id", jSONObjectLIZJ.optString("request_id"));
                    if (strOptString2 != null && strOptString2.length() != 0) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (!z3) {
                        str5 = ProfileManager.VERSION;
                    }
                    Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("is_ad_live_event", str5).appendQueryParameter("skip_groupon_detail", skipGrouponDetail).appendQueryParameter("trace_session_id", sessionId);
                    if (StringExtKt.isNotNullOrEmpty(str4)) {
                        builderAppendQueryParameter3.appendQueryParameter("source_btm_token", str4);
                    }
                    JSONObject jSONObjectLJ = LJ(extraJson, jSONObjectLIZJ);
                    jSONObjectLJ.put("skip_groupon_detail", skipGrouponDetail);
                    String string = builderAppendQueryParameter3.appendQueryParameter("enterprise_tab_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ)).appendQueryParameter("trade_perf_indicator_pre_jump_duartion", String.valueOf(System.currentTimeMillis())).toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return string;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.uti.liv127", "ggooordur", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return "";
    }

    public static void LJFF(String uniqueKey, FragmentActivity fragmentActivity, String str, String str2, String str3, String str4, String str5, String str6, Map map) throws JSONException {
        String searchParams;
        int i;
        String str7;
        String str8;
        String str9;
        String schema;
        String str10 = str6;
        String str11 = str5;
        String str12 = str3;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        if ((fragmentActivity instanceof FragmentActivity) && fragmentActivity != null && str != null && str.length() != 0) {
            LiveLocalLifeUtil.LIZ.getClass();
            JSONObject jSONObjectLIZJ = LiveLocalLifeUtil.LIZJ(uniqueKey);
            if (jSONObjectLIZJ == null) {
                return;
            }
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(uniqueKey);
            String str13 = "";
            if (liveLocalLifeViewModelLIZ == null || (searchParams = liveLocalLifeViewModelLIZ.il1().getSearchParams()) == null) {
                searchParams = "";
            }
            if (Intrinsics.areEqual(str2, "shelf_card")) {
                i = 2;
            } else if (Intrinsics.areEqual(str2, "live_popup_card")) {
                i = 1;
            } else {
                i = 0;
            }
            if (Intrinsics.areEqual(str2, "shelf_card")) {
                str7 = "shelf";
            } else if (!Intrinsics.areEqual(str2, "live_popup_card")) {
                str7 = "";
            } else {
                str7 = "live_card";
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enter_from_merge", jSONObjectLIZJ.optString("enter_from_merge"));
            jSONObject.put("enter_method", jSONObjectLIZJ.optString("enter_method"));
            jSONObject.put("action_type", jSONObjectLIZJ.optString("action_type"));
            jSONObject.put("anchor_id", jSONObjectLIZJ.optString("anchor_id"));
            jSONObject.put("request_id", jSONObjectLIZJ.optString("request_id"));
            jSONObject.put("is_other_channel", jSONObjectLIZJ.optString("is_other_channel"));
            jSONObject.put("enter_type", i);
            if (Intrinsics.areEqual(str4, "button")) {
                jSONObject.put("skip_groupon_detail", str7);
            }
            SchemaInfo.Builder builder = new SchemaInfo.Builder(str);
            builder.bdpLogField("_param_for_special", "micro_app");
            String strOptString = jSONObjectLIZJ.optString("enter_from_merge");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            builder.bdpLogField("enter_from_merge", strOptString);
            String strOptString2 = jSONObjectLIZJ.optString("enter_method");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            builder.bdpLogField("enter_method", strOptString2);
            builder.bdpLogField("industry_type", "groupbuy");
            builder.bdpLogField("enter_position", str2);
            String strOptString3 = jSONObjectLIZJ.optString("room_id");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            builder.bdpLogField("room_id", strOptString3);
            String strOptString4 = jSONObjectLIZJ.optString("anchor_id");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
            builder.bdpLogField("anchor_id", strOptString4);
            String strOptString5 = jSONObjectLIZJ.optString("enter_method");
            Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
            builder.bdpLogField("live_enter_method", strOptString5);
            String strOptString6 = jSONObjectLIZJ.optString("action_type");
            Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
            builder.bdpLogField("live_action_type", strOptString6);
            String strOptString7 = jSONObjectLIZJ.optString("request_id");
            Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
            builder.bdpLogField("request_id", strOptString7);
            String strOptString8 = jSONObjectLIZJ.optString("video_id", "undefined");
            Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
            builder.bdpLogField("video_id", strOptString8);
            String strOptString9 = jSONObjectLIZJ.optString("action_type");
            Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
            builder.bdpLogField("action_type", strOptString9);
            String strOptString10 = jSONObjectLIZJ.optString("is_other_channel");
            Intrinsics.checkNotNullExpressionValue(strOptString10, "optString(...)");
            builder.bdpLogField("is_other_channel", strOptString10);
            String strOptString11 = jSONObjectLIZJ.optString("value", GeckoXAdapter.INVALID_BUCKET_ID);
            Intrinsics.checkNotNullExpressionValue(strOptString11, "optString(...)");
            builder.bdpLogField("cid", strOptString11);
            String strOptString12 = jSONObjectLIZJ.optString("log_extra", "");
            Intrinsics.checkNotNullExpressionValue(strOptString12, "optString(...)");
            builder.bdpLogField("log_extra", strOptString12);
            builder.bdpLogField("entrance_form", "life_live");
            builder.bdpLogField("enter_from", "livebroadcasting");
            if (str12 == null) {
                str8 = "";
            } else {
                str8 = str12;
            }
            builder.bdpLogField("product_id", str8);
            if (str12 == null) {
                str9 = "";
            } else {
                str9 = str12;
            }
            builder.bdpLogField("groupon_id", str9);
            if (str12 == null) {
                str12 = "";
            }
            builder.bdpLogField("spu_id", str12);
            builder.bdpLogField("from_position", str4);
            if (str11 == null) {
                str11 = "";
            }
            builder.bdpLogField("mp_id", str11);
            if (str10 == null) {
                str10 = "";
            }
            builder.bdpLogField("mp_name", str10);
            builder.bdpLogField("search_params", searchParams);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            builder.bdpLogField("enterprise_tab_extra", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    if (((CharSequence) entry.getKey()).length() > 0) {
                        builder.bdpLogField((String) entry.getKey(), (String) entry.getValue());
                    }
                }
            }
            SchemaInfo schemaInfoBuild = builder.build();
            if (schemaInfoBuild != null && (schema = schemaInfoBuild.toSchema()) != null) {
                str13 = schema;
            }
            MiniAppServiceProxy.inst().getService().openMiniApp(fragmentActivity, str13, new ExtraParams(), new AbsBdpAppStatusListener() { // from class: X.0Usj
                @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                public final void onAppExit(int i2) {
                    Event event = new Event("event_live_maybe_exit_to_preview", System.currentTimeMillis(), null);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("source", "open_miniapp");
                    event.setMapParams(linkedHashMap);
                    EventCenter.enqueueEvent(event);
                }

                @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                public final void onLaunchFinish(int i2, String msg, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.onLaunchFinish(i2, msg, bundle);
                    if (i2 != 0) {
                        Event event = new Event("event_live_life_valid_action", System.currentTimeMillis(), null);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("source", "open_miniapp");
                        event.setMapParams(linkedHashMap);
                        EventCenter.enqueueEvent(event);
                    }
                }
            });
        }
    }

    public static String LIZLLL(String uniqueKey, String str, String str2, String str3, Integer num, String extraJson, String skipGrouponDetail, String sessionId, String str4, Integer num2, String str5) throws JSONException {
        boolean z;
        String str6;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(extraJson, "extraJson");
        Intrinsics.checkNotNullParameter(skipGrouponDetail, "skipGrouponDetail");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (str4 == null) {
            return "";
        }
        boolean z2 = false;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "";
        }
        LiveLocalLifeUtil.LIZ.getClass();
        JSONObject jSONObjectLIZJ = LiveLocalLifeUtil.LIZJ(uniqueKey);
        if (jSONObjectLIZJ == null) {
            return str4;
        }
        try {
            String strOptString = jSONObjectLIZJ.optString("room_id");
            String strOptString2 = jSONObjectLIZJ.optString("is_other_channel");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ad_session_id", strOptString);
            jSONObject.put("enter_from_merge", jSONObjectLIZJ.optString("enter_from_merge"));
            jSONObject.put("enter_method", jSONObjectLIZJ.optString("enter_method"));
            jSONObject.put("action_type", jSONObjectLIZJ.optString("action_type"));
            jSONObject.put("video_id", jSONObjectLIZJ.optString("video_id", "undefined"));
            jSONObject.put("anchor_id", jSONObjectLIZJ.optString("anchor_id"));
            jSONObject.put("value", jSONObjectLIZJ.optString("value", GeckoXAdapter.INVALID_BUCKET_ID));
            jSONObject.put("is_other_channel", strOptString2);
            jSONObject.put("creative_id", jSONObjectLIZJ.optString("creative_id", GeckoXAdapter.INVALID_BUCKET_ID));
            jSONObject.put("request_id", jSONObjectLIZJ.optString("request_id"));
            if (strOptString2 == null || strOptString2.length() == 0) {
                z2 = true;
            }
            if (!z2) {
                str6 = ProfileManager.VERSION;
            } else {
                str6 = "0";
            }
            jSONObject.put("is_ad_live_event", str6);
            jSONObject.put("skip_groupon_detail", skipGrouponDetail);
            jSONObject.put("trace_session_id", sessionId);
            JSONObject jSONObjectLJ = LJ(extraJson, jSONObjectLIZJ);
            jSONObjectLJ.put("skip_groupon_detail", skipGrouponDetail);
            jSONObject.put("enterprise_tab_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("anchor_id", jSONObjectLIZJ.optString("anchor_id"));
            jSONObject2.put("room_id", strOptString);
            jSONObject2.put("card_id", str);
            jSONObject2.put("agg_card_id", str3);
            jSONObject2.put("auth_type", num2);
            jSONObject2.put("enter_type", num);
            jSONObject2.put("activity_id", str2);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
            HashMap map = new HashMap();
            map.put("track_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            map.put("common_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
            Uri.Builder builderAppendQueryParameter = Uri.parse(str4).buildUpon().appendQueryParameter("member_session_id", C2340441Gch.LIZ(map)).appendQueryParameter("member_track_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString).appendQueryParameter("member_common_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
            if (StringExtKt.isNotNullOrEmpty(str5)) {
                builderAppendQueryParameter.appendQueryParameter("source_btm_token", str5);
            }
            String string = builderAppendQueryParameter.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.uti.liv127", "gmem1ur", "java/lang/Exception", ProfileManager.VERSION);
            return str4;
        }
    }
}
