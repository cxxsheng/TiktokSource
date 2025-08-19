package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.model.LiveLocalLifeRoomInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Gci, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2340451Gci {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(HashMap infoMap) {
        Intrinsics.checkNotNullParameter(infoMap, "infoMap");
        return HostServiceUtilsKt.LJJJJL().generateSession(infoMap);
    }

    public static JSONObject LIZJ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return HostServiceUtilsKt.LJJJJL().LIZJ(sessionId);
    }

    public static void LIZLLL(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        HostServiceUtilsKt.LJJJJL().LIZIZ(sessionId);
    }

    public static HashMap LIZIZ(String uniqueKey, Map map) {
        String str;
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLIZLLL = C2340481Gcl.LIZLLL(uniqueKey);
        String uid = HostServiceUtilsKt.LJI().getUid();
        Pair[] pairArr = new Pair[15];
        boolean z = false;
        pairArr[0] = TuplesKt.to("request_id", liveLocalLifeRoomInfoLIZLLL.getRequestId());
        pairArr[1] = TuplesKt.to("video_id", liveLocalLifeRoomInfoLIZLLL.getVideoId());
        pairArr[2] = TuplesKt.to("anchor_id", liveLocalLifeRoomInfoLIZLLL.getAnchorId());
        pairArr[3] = TuplesKt.to("room_id", liveLocalLifeRoomInfoLIZLLL.getRoomId());
        pairArr[4] = TuplesKt.to("enter_from_merge", liveLocalLifeRoomInfoLIZLLL.getEnterFromMerge());
        pairArr[5] = TuplesKt.to("enter_method", liveLocalLifeRoomInfoLIZLLL.getEnterMethod());
        pairArr[6] = TuplesKt.to("action_type", liveLocalLifeRoomInfoLIZLLL.getActionType());
        pairArr[7] = TuplesKt.to("service_type", "groupbuy");
        pairArr[8] = TuplesKt.to("cid", liveLocalLifeRoomInfoLIZLLL.getCid());
        pairArr[9] = TuplesKt.to("log_extra", liveLocalLifeRoomInfoLIZLLL.getLogExtra());
        pairArr[10] = TuplesKt.to("is_other_channel", liveLocalLifeRoomInfoLIZLLL.isOtherChannel());
        pairArr[11] = TuplesKt.to("life_initial_info", liveLocalLifeRoomInfoLIZLLL.getLifeInitialInfo());
        pairArr[12] = TuplesKt.to("log_pb", liveLocalLifeRoomInfoLIZLLL.getLogPb());
        pairArr[13] = TuplesKt.to("is_life", liveLocalLifeRoomInfoLIZLLL.isLife());
        if (Intrinsics.areEqual(liveLocalLifeRoomInfoLIZLLL.getAnchorId(), uid)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[14] = TuplesKt.to("is_anchor_shelf", str);
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(liveLocalLifeRoomInfoLIZLLL.getClickMethod())) {
            mapHashMapOf.put("click_method", liveLocalLifeRoomInfoLIZLLL.getClickMethod());
        }
        if (!TextUtils.isEmpty(liveLocalLifeRoomInfoLIZLLL.getSearchParams())) {
            mapHashMapOf.put("search_params", liveLocalLifeRoomInfoLIZLLL.getSearchParams());
        }
        if (!TextUtils.isEmpty(liveLocalLifeRoomInfoLIZLLL.getFeedRespFrom())) {
            mapHashMapOf.put("resp_from", liveLocalLifeRoomInfoLIZLLL.getFeedRespFrom());
        }
        Iterator<Map.Entry<String, Object>> it = liveLocalLifeRoomInfoLIZLLL.getLogInfoV2().entrySet().iterator();
        while (true) {
            String str2 = "";
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, Object> next = it.next();
            String key = next.getKey();
            Object value = next.getValue();
            if (!mapHashMapOf.containsKey(key)) {
                if (value != null && (string2 = value.toString()) != null) {
                    str2 = string2;
                }
                mapHashMapOf.put(key, str2);
            }
        }
        String imTrackerExtra = liveLocalLifeRoomInfoLIZLLL.getImTrackerExtra();
        if (imTrackerExtra.length() == 0) {
            z = true;
        }
        if (!z) {
            try {
                JSONObject jSONObject = new JSONObject(imTrackerExtra);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "imTrackerParams.keys()");
                while (itKeys.hasNext()) {
                    String imKey = itKeys.next();
                    Intrinsics.checkNotNullExpressionValue(imKey, "imKey");
                    String strOptString = jSONObject.optString(imKey);
                    if (strOptString == null) {
                        strOptString = "";
                    }
                    mapHashMapOf.put(imKey, strOptString);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.l.uti.liv521", "aimpar", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                Object key2 = entry.getKey();
                Object value2 = entry.getValue();
                if (value2 == null || (string = value2.toString()) == null) {
                    string = "";
                }
                mapHashMapOf.put(key2, string);
            }
        }
        return mapHashMapOf;
    }

    public static void LJ(String uniqueKey, String str, String str2) {
        String strOptString;
        String strOptString2;
        String str3;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        String strOptString7;
        String strOptString8;
        String strOptString9;
        String strOptString10;
        String strOptString11;
        String strOptString12;
        String strOptString13;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        C2340481Gcl.LIZ.getClass();
        JSONObject jSONObjectLIZIZ = C2340481Gcl.LIZIZ(uniqueKey);
        JSONObject jSONObject = new JSONObject();
        String strOptString14 = null;
        if (jSONObjectLIZIZ != null) {
            strOptString = jSONObjectLIZIZ.optString("creative_id");
        } else {
            strOptString = null;
        }
        jSONObject.put("creative_id", strOptString);
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        if (jSONObjectLIZIZ != null) {
            strOptString2 = jSONObjectLIZIZ.optString("is_other_channel");
        } else {
            strOptString2 = null;
        }
        if (loaderUtil.isNotNullOrEmpty(strOptString2)) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        jSONObject.put("is_ad_live_event", str3);
        jSONObject.put("is_ad_event", ProfileManager.VERSION);
        jSONObject.put("isFromDOUPlus", true);
        jSONObject.put("groupon_id", str);
        jSONObject.put("groupon_price", str2);
        if (jSONObjectLIZIZ != null) {
            strOptString3 = jSONObjectLIZIZ.optString("log_extra");
        } else {
            strOptString3 = null;
        }
        jSONObject.put("log_extra", strOptString3);
        jSONObject.put("tag", "groupon_ad");
        if (jSONObjectLIZIZ != null) {
            strOptString4 = jSONObjectLIZIZ.optString("value");
        } else {
            strOptString4 = null;
        }
        jSONObject.put("value", strOptString4);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("groupon_id", str);
        jSONObject2.put("groupon_price", str2);
        if (jSONObjectLIZIZ != null) {
            strOptString5 = jSONObjectLIZIZ.optString("anchor_id");
        } else {
            strOptString5 = null;
        }
        jSONObject2.put("anchor_id", strOptString5);
        if (jSONObjectLIZIZ != null) {
            strOptString6 = jSONObjectLIZIZ.optString("room_id");
        } else {
            strOptString6 = null;
        }
        jSONObject2.put("room_id", strOptString6);
        jSONObject.put("ad_extra_data", jSONObject2);
        if (jSONObjectLIZIZ != null) {
            strOptString7 = jSONObjectLIZIZ.optString("enter_from_merge");
        } else {
            strOptString7 = null;
        }
        jSONObject.put("enter_from_merge", strOptString7);
        if (jSONObjectLIZIZ != null) {
            strOptString8 = jSONObjectLIZIZ.optString("enter_method");
        } else {
            strOptString8 = null;
        }
        jSONObject.put("enter_method", strOptString8);
        if (jSONObjectLIZIZ != null) {
            strOptString9 = jSONObjectLIZIZ.optString("is_other_channel");
        } else {
            strOptString9 = null;
        }
        jSONObject.put("is_other_channel", strOptString9);
        if (jSONObjectLIZIZ != null) {
            strOptString10 = jSONObjectLIZIZ.optString("request_id");
        } else {
            strOptString10 = null;
        }
        jSONObject.put("request_id", strOptString10);
        if (jSONObjectLIZIZ != null) {
            strOptString11 = jSONObjectLIZIZ.optString("action_type");
        } else {
            strOptString11 = null;
        }
        jSONObject.put("action_type", strOptString11);
        if (jSONObjectLIZIZ != null) {
            strOptString12 = jSONObjectLIZIZ.optString("room_id");
        } else {
            strOptString12 = null;
        }
        jSONObject.put("room_id", strOptString12);
        if (jSONObjectLIZIZ != null) {
            strOptString14 = jSONObjectLIZIZ.optString("anchor_id");
        }
        jSONObject.put("anchor_id", strOptString14);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().apply {\n   …d\"))\n        }.toString()");
        InterfaceC1913790znC interfaceC1913790znCLJJJJZ = HostServiceUtilsKt.LJJJJZ();
        if (jSONObjectLIZIZ == null || (strOptString13 = jSONObjectLIZIZ.optString("room_id")) == null) {
            strOptString13 = "";
        }
        interfaceC1913790znCLJJJJZ.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, strOptString13);
    }
}
