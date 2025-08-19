package X;

import android.app.Activity;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.model.GroupPurchaseFlashSale;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Ggu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2343051Ggu {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LJ(String extraJson, JSONObject liveRoomInfo) throws JSONException {
        JSONObject jSONObject;
        String str;
        Intrinsics.checkNotNullParameter(liveRoomInfo, "liveRoomInfo");
        Intrinsics.checkNotNullParameter(extraJson, "extraJson");
        if (C2340471Gck.LIZJ(extraJson)) {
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

    public static JSONObject LIZIZ(String str, GroupPurchaseFlashSale groupPurchaseFlashSale, String str2) {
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
                CatcherTrace.reportThrowable(e, "c.b.lo.l.uti.liv127", "gent5tabex", "java/lang/Exception", ProfileManager.VERSION);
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
        if (groupPurchaseFlashSale != null && (startTime = groupPurchaseFlashSale.getStartTime()) != null && (lLIZIZ2 = C2238771Cd6.LIZIZ(startTime, "UriUtil#startTime", 3)) != null) {
            jLongValue = lLIZIZ2.longValue();
        } else {
            jLongValue = 0;
        }
        if (groupPurchaseFlashSale != null && (endTime = groupPurchaseFlashSale.getEndTime()) != null && (lLIZIZ = C2238771Cd6.LIZIZ(endTime, "UriUtil#endTime", 3)) != null) {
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

    public static void LIZ(Activity activity, String uniqueKey, String str, String str2, String str3) {
        String searchParams;
        String str4;
        String str5 = str2;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        if ((activity instanceof FragmentActivity) && activity != null && str != null && str.length() != 0) {
            C2340481Gcl.LIZ.getClass();
            JSONObject jSONObjectLIZIZ = C2340481Gcl.LIZIZ(uniqueKey);
            if (jSONObjectLIZIZ == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enter_from_merge", jSONObjectLIZIZ.optString("enter_from_merge"));
            jSONObject.put("enter_method", jSONObjectLIZIZ.optString("enter_method"));
            jSONObject.put("action_type", jSONObjectLIZIZ.optString("action_type"));
            jSONObject.put("anchor_id", jSONObjectLIZIZ.optString("anchor_id"));
            jSONObject.put("request_id", jSONObjectLIZIZ.optString("request_id"));
            jSONObject.put("is_other_channel", jSONObjectLIZIZ.optString("is_other_channel"));
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(uniqueKey);
            String str6 = "";
            if (liveLocalLifeViewModelLIZ == null || (searchParams = liveLocalLifeViewModelLIZ.il1().getSearchParams()) == null) {
                searchParams = "";
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String strOptString = jSONObjectLIZIZ.optString("room_id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "liveRoomInfo.optString(ROOM_ID)");
            linkedHashMap.put("room_id", strOptString);
            String strOptString2 = jSONObjectLIZIZ.optString("anchor_id");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "liveRoomInfo.optString(ANCHOR_ID)");
            linkedHashMap.put("anchor_id", strOptString2);
            linkedHashMap.put("enter_from", "livebroadcasting");
            String strOptString3 = jSONObjectLIZIZ.optString("enter_from_merge");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "liveRoomInfo.optString(ENTER_FROM_MERGE)");
            linkedHashMap.put("enter_from_merge", strOptString3);
            String strOptString4 = jSONObjectLIZIZ.optString("enter_method");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "liveRoomInfo.optString(ENTER_METHOD)");
            linkedHashMap.put("enter_method", strOptString4);
            String strOptString5 = jSONObjectLIZIZ.optString("action_type");
            Intrinsics.checkNotNullExpressionValue(strOptString5, "liveRoomInfo.optString(ACTION_TYPE)");
            linkedHashMap.put("action_type", strOptString5);
            String strOptString6 = jSONObjectLIZIZ.optString("video_id", "undefined");
            Intrinsics.checkNotNullExpressionValue(strOptString6, "liveRoomInfo.optString(VIDEO_ID, \"undefined\")");
            linkedHashMap.put("video_id", strOptString6);
            String strOptString7 = jSONObjectLIZIZ.optString("request_id");
            Intrinsics.checkNotNullExpressionValue(strOptString7, "liveRoomInfo.optString(REQUEST_ID)");
            linkedHashMap.put("request_id", strOptString7);
            if (str5 == null) {
                str4 = "";
            } else {
                str4 = str5;
            }
            linkedHashMap.put("product_id", str4);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "enterpriseTabExtra.toString()");
            linkedHashMap.put("enterprise_tab_extra", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            String strOptString8 = jSONObjectLIZIZ.optString("is_other_channel");
            Intrinsics.checkNotNullExpressionValue(strOptString8, "liveRoomInfo.optString(IS_OTHER_CHANNEL)");
            linkedHashMap.put("is_other_channel", strOptString8);
            String strOptString9 = jSONObjectLIZIZ.optString("log_extra", "");
            Intrinsics.checkNotNullExpressionValue(strOptString9, "liveRoomInfo.optString(LOG_EXTRA, \"\")");
            linkedHashMap.put("log_extra", strOptString9);
            String strOptString10 = jSONObjectLIZIZ.optString("value", GeckoXAdapter.INVALID_BUCKET_ID);
            Intrinsics.checkNotNullExpressionValue(strOptString10, "liveRoomInfo.optString(VALUE, \"-1\")");
            linkedHashMap.put("cid", strOptString10);
            if (str5 == null) {
                str5 = "";
            }
            linkedHashMap.put("groupon_id", str5);
            if (str3 != null) {
                str6 = str3;
            }
            linkedHashMap.put("mp_id", str6);
            String strOptString11 = jSONObjectLIZIZ.optString("enter_method");
            Intrinsics.checkNotNullExpressionValue(strOptString11, "liveRoomInfo.optString(ENTER_METHOD)");
            linkedHashMap.put("live_enter_method", strOptString11);
            String strOptString12 = jSONObjectLIZIZ.optString("action_type");
            Intrinsics.checkNotNullExpressionValue(strOptString12, "liveRoomInfo.optString(ACTION_TYPE)");
            linkedHashMap.put("live_action_type", strOptString12);
            linkedHashMap.put("entrance_form", "life_live");
            linkedHashMap.put("search_params", searchParams);
            HostServiceUtilsKt.LJJIJIL().LIZJ(activity, HostServiceUtilsKt.LJJIJIL().LIZ(str, linkedHashMap), null, null);
        }
    }

    public static String LIZJ(String uniqueKey, String str, String str2, String extraJson, String skipGrouponDetail, String sessionId, String str3, String str4) {
        boolean z;
        boolean z2;
        boolean z3;
        Uri.Builder builderAppendQueryParameter;
        boolean z4;
        boolean z5;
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
                C2340481Gcl.LIZ.getClass();
                JSONObject jSONObjectLIZIZ = C2340481Gcl.LIZIZ(uniqueKey);
                if (jSONObjectLIZIZ == null) {
                    return "";
                }
                try {
                    String strOptString = jSONObjectLIZIZ.optString("room_id");
                    if (str3 != null && str3.length() != 0) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    String str5 = "0";
                    if (!z3) {
                        Uri uri = Uri.parse(str3);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        if (extraJson.length() > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            arrayList.add("enterprise_tab_extra");
                        }
                        if (Intrinsics.areEqual(uri.getQueryParameter("life_service_fix_height_percent"), ProfileManager.VERSION)) {
                            String queryParameter = uri.getQueryParameter("height_percent");
                            if (queryParameter != null) {
                                i = Integer.parseInt(queryParameter);
                            } else {
                                i = 0;
                            }
                            int iLIZ = (C1555340qT3.LIZ() * i) / 100;
                            if (iLIZ > 0) {
                                arrayList.add("height_percent");
                                arrayList2.add(new Pair("height", String.valueOf(C2321321Fmx.LJ(iLIZ))));
                            }
                        }
                        builderAppendQueryParameter = C5795027q.LIZ(uri, arrayList).buildUpon();
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            Pair pair = (Pair) it.next();
                            builderAppendQueryParameter.appendQueryParameter((String) pair.getFirst(), (String) pair.getSecond());
                        }
                        Intrinsics.checkNotNullExpressionValue(builderAppendQueryParameter, "{\n                val or…          }\n            }");
                    } else {
                        Uri.Builder builderBuildUpon = Uri.parse("aweme://lynxview/").buildUpon();
                        LiveLifeSaaSUtil.LIZLLL().LIZ();
                        if (Intrinsics.areEqual("light", "light")) {
                            builderBuildUpon.appendQueryParameter("theme", "light");
                            builderBuildUpon.appendQueryParameter("status_bar_color", "ffffff");
                            builderBuildUpon.appendQueryParameter("status_font_dark", ProfileManager.VERSION);
                        }
                        builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("channel", "groupon_lynx_confirm_order_page").appendQueryParameter("surl", "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/1325/gecko/resource/groupon_lynx_confirm_order_page/template.js").appendQueryParameter("use_bdx", ProfileManager.VERSION).appendQueryParameter("bundle", "template.js").appendQueryParameter("trans_status_bar", ProfileManager.VERSION).appendQueryParameter("service_type", "groupbuy").appendQueryParameter("hide_nav_bar", ProfileManager.VERSION).appendQueryParameter("hide_own_nav_bar", "0").appendQueryParameter("enter_from", "livebroadcasting").appendQueryParameter("groupon_channel", "livebroadcasting").appendQueryParameter("use_rifle", "0").appendQueryParameter("dynamic", ProfileManager.VERSION).appendQueryParameter("use_gecko_first", ProfileManager.VERSION).appendQueryParameter("room_id", strOptString).appendQueryParameter("activity_id", str2).appendQueryParameter("card_id", str);
                        Intrinsics.checkNotNullExpressionValue(builderAppendQueryParameter, "{\n                Uri.pa…ID, cardId)\n            }");
                    }
                    String strOptString2 = jSONObjectLIZIZ.optString("is_other_channel");
                    Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("ad_session_id", strOptString).appendQueryParameter("enter_from_merge", jSONObjectLIZIZ.optString("enter_from_merge")).appendQueryParameter("enter_method", jSONObjectLIZIZ.optString("enter_method")).appendQueryParameter("action_type", jSONObjectLIZIZ.optString("action_type")).appendQueryParameter("video_id", jSONObjectLIZIZ.optString("video_id", "undefined")).appendQueryParameter("anchor_id", jSONObjectLIZIZ.optString("anchor_id")).appendQueryParameter("value", jSONObjectLIZIZ.optString("value", GeckoXAdapter.INVALID_BUCKET_ID)).appendQueryParameter("is_other_channel", strOptString2).appendQueryParameter("creative_id", jSONObjectLIZIZ.optString("creative_id", GeckoXAdapter.INVALID_BUCKET_ID)).appendQueryParameter("request_id", jSONObjectLIZIZ.optString("request_id"));
                    if (strOptString2 != null && strOptString2.length() != 0) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    if (!z4) {
                        str5 = ProfileManager.VERSION;
                    }
                    Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("is_ad_live_event", str5).appendQueryParameter("skip_groupon_detail", skipGrouponDetail).appendQueryParameter("trace_session_id", sessionId);
                    if (C2340471Gck.LIZJ(str4)) {
                        builderAppendQueryParameter3.appendQueryParameter("source_btm_token", str4);
                    }
                    JSONObject jSONObjectLJ = LJ(extraJson, jSONObjectLIZIZ);
                    jSONObjectLJ.put("skip_groupon_detail", skipGrouponDetail);
                    String string = builderAppendQueryParameter3.appendQueryParameter("enterprise_tab_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ)).toString();
                    Intrinsics.checkNotNullExpressionValue(string, "uri.appendQueryParameter…              .toString()");
                    return string;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.l.uti.liv127", "ggooordur", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return "";
    }

    public static void LJFF(String uniqueKey, FragmentActivity fragmentActivity, String str, String str2, String str3, String str4, String str5, String str6, Map map) {
        String searchParams;
        int i;
        String str7;
        String str8;
        String str9;
        String str10 = str5;
        String str11 = str3;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        if ((fragmentActivity instanceof FragmentActivity) && fragmentActivity != null && str != null && str.length() != 0) {
            C2340481Gcl.LIZ.getClass();
            JSONObject jSONObjectLIZIZ = C2340481Gcl.LIZIZ(uniqueKey);
            if (jSONObjectLIZIZ == null) {
                return;
            }
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(uniqueKey);
            String str12 = "";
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
            jSONObject.put("enter_from_merge", jSONObjectLIZIZ.optString("enter_from_merge"));
            jSONObject.put("enter_method", jSONObjectLIZIZ.optString("enter_method"));
            jSONObject.put("action_type", jSONObjectLIZIZ.optString("action_type"));
            jSONObject.put("anchor_id", jSONObjectLIZIZ.optString("anchor_id"));
            jSONObject.put("request_id", jSONObjectLIZIZ.optString("request_id"));
            jSONObject.put("is_other_channel", jSONObjectLIZIZ.optString("is_other_channel"));
            jSONObject.put("enter_type", i);
            if (Intrinsics.areEqual(str4, "button")) {
                jSONObject.put("skip_groupon_detail", str7);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("_param_for_special", "micro_app");
            String strOptString = jSONObjectLIZIZ.optString("enter_from_merge");
            Intrinsics.checkNotNullExpressionValue(strOptString, "liveRoomInfo.optString(ENTER_FROM_MERGE)");
            linkedHashMap.put("enter_from_merge", strOptString);
            String strOptString2 = jSONObjectLIZIZ.optString("enter_method");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "liveRoomInfo.optString(ENTER_METHOD)");
            linkedHashMap.put("enter_method", strOptString2);
            linkedHashMap.put("industry_type", "groupbuy");
            linkedHashMap.put("enter_position", str2);
            String strOptString3 = jSONObjectLIZIZ.optString("room_id");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "liveRoomInfo.optString(ROOM_ID)");
            linkedHashMap.put("room_id", strOptString3);
            String strOptString4 = jSONObjectLIZIZ.optString("anchor_id");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "liveRoomInfo.optString(ANCHOR_ID)");
            linkedHashMap.put("anchor_id", strOptString4);
            String strOptString5 = jSONObjectLIZIZ.optString("enter_method");
            Intrinsics.checkNotNullExpressionValue(strOptString5, "liveRoomInfo.optString(ENTER_METHOD)");
            linkedHashMap.put("live_enter_method", strOptString5);
            String strOptString6 = jSONObjectLIZIZ.optString("action_type");
            Intrinsics.checkNotNullExpressionValue(strOptString6, "liveRoomInfo.optString(ACTION_TYPE)");
            linkedHashMap.put("live_action_type", strOptString6);
            String strOptString7 = jSONObjectLIZIZ.optString("request_id");
            Intrinsics.checkNotNullExpressionValue(strOptString7, "liveRoomInfo.optString(REQUEST_ID)");
            linkedHashMap.put("request_id", strOptString7);
            String strOptString8 = jSONObjectLIZIZ.optString("video_id", "undefined");
            Intrinsics.checkNotNullExpressionValue(strOptString8, "liveRoomInfo.optString(VIDEO_ID, \"undefined\")");
            linkedHashMap.put("video_id", strOptString8);
            String strOptString9 = jSONObjectLIZIZ.optString("action_type");
            Intrinsics.checkNotNullExpressionValue(strOptString9, "liveRoomInfo.optString(ACTION_TYPE)");
            linkedHashMap.put("action_type", strOptString9);
            String strOptString10 = jSONObjectLIZIZ.optString("is_other_channel");
            Intrinsics.checkNotNullExpressionValue(strOptString10, "liveRoomInfo.optString(IS_OTHER_CHANNEL)");
            linkedHashMap.put("is_other_channel", strOptString10);
            String strOptString11 = jSONObjectLIZIZ.optString("value", GeckoXAdapter.INVALID_BUCKET_ID);
            Intrinsics.checkNotNullExpressionValue(strOptString11, "liveRoomInfo.optString(VALUE, \"-1\")");
            linkedHashMap.put("cid", strOptString11);
            String strOptString12 = jSONObjectLIZIZ.optString("log_extra", "");
            Intrinsics.checkNotNullExpressionValue(strOptString12, "liveRoomInfo.optString(LOG_EXTRA, \"\")");
            linkedHashMap.put("log_extra", strOptString12);
            linkedHashMap.put("entrance_form", "life_live");
            linkedHashMap.put("enter_from", "livebroadcasting");
            if (str11 == null) {
                str8 = "";
            } else {
                str8 = str11;
            }
            linkedHashMap.put("product_id", str8);
            if (str11 == null) {
                str9 = "";
            } else {
                str9 = str11;
            }
            linkedHashMap.put("groupon_id", str9);
            if (str11 == null) {
                str11 = "";
            }
            linkedHashMap.put("spu_id", str11);
            linkedHashMap.put("from_position", str4);
            if (str10 == null) {
                str10 = "";
            }
            linkedHashMap.put("mp_id", str10);
            if (str6 != null) {
                str12 = str6;
            }
            linkedHashMap.put("mp_name", str12);
            linkedHashMap.put("search_params", searchParams);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "enterpriseTabExtra.toString()");
            linkedHashMap.put("enterprise_tab_extra", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    if (((CharSequence) entry.getKey()).length() > 0) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            HostServiceUtilsKt.LJJIJIL().LIZJ(fragmentActivity, HostServiceUtilsKt.LJJIJIL().LIZ(str, linkedHashMap), AFLambdaS317S0000000_19.get$arr$(139), AFLambdaS317S0000000_19.get$arr$(140));
        }
    }

    public static String LIZLLL(String uniqueKey, String str, String str2, String str3, Integer num, String extraJson, String skipGrouponDetail, String sessionId, String str4, Integer num2, String str5) {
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
        C2340481Gcl.LIZ.getClass();
        JSONObject jSONObjectLIZIZ = C2340481Gcl.LIZIZ(uniqueKey);
        if (jSONObjectLIZIZ == null) {
            return str4;
        }
        try {
            String strOptString = jSONObjectLIZIZ.optString("room_id");
            String strOptString2 = jSONObjectLIZIZ.optString("is_other_channel");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ad_session_id", strOptString);
            jSONObject.put("enter_from_merge", jSONObjectLIZIZ.optString("enter_from_merge"));
            jSONObject.put("enter_method", jSONObjectLIZIZ.optString("enter_method"));
            jSONObject.put("action_type", jSONObjectLIZIZ.optString("action_type"));
            jSONObject.put("video_id", jSONObjectLIZIZ.optString("video_id", "undefined"));
            jSONObject.put("anchor_id", jSONObjectLIZIZ.optString("anchor_id"));
            jSONObject.put("value", jSONObjectLIZIZ.optString("value", GeckoXAdapter.INVALID_BUCKET_ID));
            jSONObject.put("is_other_channel", strOptString2);
            jSONObject.put("creative_id", jSONObjectLIZIZ.optString("creative_id", GeckoXAdapter.INVALID_BUCKET_ID));
            jSONObject.put("request_id", jSONObjectLIZIZ.optString("request_id"));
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
            JSONObject jSONObjectLJ = LJ(extraJson, jSONObjectLIZIZ);
            jSONObjectLJ.put("skip_groupon_detail", skipGrouponDetail);
            jSONObject.put("enterprise_tab_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().apply {\n   …\n            }.toString()");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("anchor_id", jSONObjectLIZIZ.optString("anchor_id"));
            jSONObject2.put("room_id", strOptString);
            jSONObject2.put("card_id", str);
            jSONObject2.put("agg_card_id", str3);
            jSONObject2.put("auth_type", num2);
            jSONObject2.put("enter_type", num);
            jSONObject2.put("activity_id", str2);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "JSONObject().apply {\n   …\n            }.toString()");
            HashMap map = new HashMap();
            map.put("track_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            map.put("common_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
            Uri.Builder builderAppendQueryParameter = Uri.parse(str4).buildUpon().appendQueryParameter("member_session_id", C2340451Gci.LIZ(map)).appendQueryParameter("member_track_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString).appendQueryParameter("member_common_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
            if (C2340471Gck.LIZJ(str5)) {
                builderAppendQueryParameter.appendQueryParameter("source_btm_token", str5);
            }
            String string = builderAppendQueryParameter.toString();
            Intrinsics.checkNotNullExpressionValue(string, "parse(url).buildUpon()\n …              .toString()");
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.uti.liv127", "gmem1ur", "java/lang/Exception", ProfileManager.VERSION);
            return str4;
        }
    }
}
