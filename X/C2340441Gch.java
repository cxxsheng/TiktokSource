package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.live.model.LiveLocalLifeRoomInfo;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Gch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2340441Gch {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(HashMap infoMap) {
        Intrinsics.checkNotNullParameter(infoMap, "infoMap");
        return PoiServiceImpl.LLJJJJLIIL().generateSession(infoMap);
    }

    public static JSONObject LIZJ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return PoiServiceImpl.LLJJJJLIIL().LIZJ(sessionId);
    }

    public static void LIZLLL(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        PoiServiceImpl.LLJJJJLIIL().LIZIZ(sessionId);
    }

    public static HashMap LIZIZ(String uniqueKey, Map map) {
        String str;
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLJFF = LiveLocalLifeUtil.LJFF(uniqueKey);
        String curUserId = AccountService.LIZLLL().userService().getCurUserId();
        Pair[] pairArr = new Pair[15];
        boolean z = false;
        pairArr[0] = TuplesKt.to("request_id", liveLocalLifeRoomInfoLJFF.getRequestId());
        pairArr[1] = TuplesKt.to("video_id", liveLocalLifeRoomInfoLJFF.getVideoId());
        pairArr[2] = TuplesKt.to("anchor_id", liveLocalLifeRoomInfoLJFF.getAnchorId());
        pairArr[3] = TuplesKt.to("room_id", liveLocalLifeRoomInfoLJFF.getRoomId());
        pairArr[4] = TuplesKt.to("enter_from_merge", liveLocalLifeRoomInfoLJFF.getEnterFromMerge());
        pairArr[5] = TuplesKt.to("enter_method", liveLocalLifeRoomInfoLJFF.getEnterMethod());
        pairArr[6] = TuplesKt.to("action_type", liveLocalLifeRoomInfoLJFF.getActionType());
        pairArr[7] = TuplesKt.to("service_type", "groupbuy");
        pairArr[8] = TuplesKt.to("cid", liveLocalLifeRoomInfoLJFF.getCid());
        pairArr[9] = TuplesKt.to("log_extra", liveLocalLifeRoomInfoLJFF.getLogExtra());
        pairArr[10] = TuplesKt.to("is_other_channel", liveLocalLifeRoomInfoLJFF.isOtherChannel());
        pairArr[11] = TuplesKt.to("life_initial_info", liveLocalLifeRoomInfoLJFF.getLifeInitialInfo());
        pairArr[12] = TuplesKt.to("log_pb", liveLocalLifeRoomInfoLJFF.getLogPb());
        pairArr[13] = TuplesKt.to("is_life", liveLocalLifeRoomInfoLJFF.isLife());
        if (Intrinsics.areEqual(liveLocalLifeRoomInfoLJFF.getAnchorId(), curUserId)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[14] = TuplesKt.to("is_anchor_shelf", str);
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(liveLocalLifeRoomInfoLJFF.getClickMethod())) {
            mapHashMapOf.put("click_method", liveLocalLifeRoomInfoLJFF.getClickMethod());
        }
        if (!TextUtils.isEmpty(liveLocalLifeRoomInfoLJFF.getSearchParams())) {
            mapHashMapOf.put("search_params", liveLocalLifeRoomInfoLJFF.getSearchParams());
        }
        if (!TextUtils.isEmpty(liveLocalLifeRoomInfoLJFF.getFeedRespFrom())) {
            mapHashMapOf.put("resp_from", liveLocalLifeRoomInfoLJFF.getFeedRespFrom());
        }
        Iterator<Map.Entry<String, Object>> it = liveLocalLifeRoomInfoLJFF.getLogInfoV2().entrySet().iterator();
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
        String imTrackerExtra = liveLocalLifeRoomInfoLJFF.getImTrackerExtra();
        if (imTrackerExtra.length() == 0) {
            z = true;
        }
        if (!z) {
            try {
                JSONObject jSONObject = new JSONObject(imTrackerExtra);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next2 = itKeys.next();
                    String strOptString = jSONObject.optString(next2);
                    if (strOptString == null) {
                        strOptString = "";
                    }
                    mapHashMapOf.put(next2, strOptString);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.uti.liv521", "aimpar", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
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
        LiveLocalLifeUtil.LIZ.getClass();
        JSONObject jSONObjectLIZJ = LiveLocalLifeUtil.LIZJ(uniqueKey);
        JSONObject jSONObject = new JSONObject();
        String strOptString14 = null;
        if (jSONObjectLIZJ != null) {
            strOptString = jSONObjectLIZJ.optString("creative_id");
        } else {
            strOptString = null;
        }
        jSONObject.put("creative_id", strOptString);
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        if (jSONObjectLIZJ != null) {
            strOptString2 = jSONObjectLIZJ.optString("is_other_channel");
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
        if (jSONObjectLIZJ != null) {
            strOptString3 = jSONObjectLIZJ.optString("log_extra");
        } else {
            strOptString3 = null;
        }
        jSONObject.put("log_extra", strOptString3);
        jSONObject.put("tag", "groupon_ad");
        if (jSONObjectLIZJ != null) {
            strOptString4 = jSONObjectLIZJ.optString("value");
        } else {
            strOptString4 = null;
        }
        jSONObject.put("value", strOptString4);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("groupon_id", str);
        jSONObject2.put("groupon_price", str2);
        if (jSONObjectLIZJ != null) {
            strOptString5 = jSONObjectLIZJ.optString("anchor_id");
        } else {
            strOptString5 = null;
        }
        jSONObject2.put("anchor_id", strOptString5);
        if (jSONObjectLIZJ != null) {
            strOptString6 = jSONObjectLIZJ.optString("room_id");
        } else {
            strOptString6 = null;
        }
        jSONObject2.put("room_id", strOptString6);
        jSONObject.put("ad_extra_data", jSONObject2);
        if (jSONObjectLIZJ != null) {
            strOptString7 = jSONObjectLIZJ.optString("enter_from_merge");
        } else {
            strOptString7 = null;
        }
        jSONObject.put("enter_from_merge", strOptString7);
        if (jSONObjectLIZJ != null) {
            strOptString8 = jSONObjectLIZJ.optString("enter_method");
        } else {
            strOptString8 = null;
        }
        jSONObject.put("enter_method", strOptString8);
        if (jSONObjectLIZJ != null) {
            strOptString9 = jSONObjectLIZJ.optString("is_other_channel");
        } else {
            strOptString9 = null;
        }
        jSONObject.put("is_other_channel", strOptString9);
        if (jSONObjectLIZJ != null) {
            strOptString10 = jSONObjectLIZJ.optString("request_id");
        } else {
            strOptString10 = null;
        }
        jSONObject.put("request_id", strOptString10);
        if (jSONObjectLIZJ != null) {
            strOptString11 = jSONObjectLIZJ.optString("action_type");
        } else {
            strOptString11 = null;
        }
        jSONObject.put("action_type", strOptString11);
        if (jSONObjectLIZJ != null) {
            strOptString12 = jSONObjectLIZJ.optString("room_id");
        } else {
            strOptString12 = null;
        }
        jSONObject.put("room_id", strOptString12);
        if (jSONObjectLIZJ != null) {
            strOptString13 = jSONObjectLIZJ.optString("anchor_id");
        } else {
            strOptString13 = null;
        }
        jSONObject.put("anchor_id", strOptString13);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        C807910Vfu c807910Vfu = C807920Vfv.LIZ;
        if (jSONObjectLIZJ != null) {
            strOptString14 = jSONObjectLIZJ.optString("room_id");
        }
        c807910Vfu.LIZIZ(strOptString14, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }
}
