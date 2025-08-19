package X;

import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.simreporterdt.service.ISimAntiLostService;
import com.ss.android.ugc.aweme.simreporterdt.service.ISimConvergeService;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IEvent;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13Zy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20075113Zy {
    public static void LIZLLL(boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = null;
        LIZIZ(null, jSONObject, false);
        if (jSONObject.length() <= 0) {
            return;
        }
        if (PlayerSettingCenter.INSTANCE.getEnableMergeOnePlay()) {
            Object obj = jSONObject.get("play_sess");
            if (obj instanceof String) {
                str = (String) obj;
            }
            C20075413a1.LIZIZ().getClass();
            C20075413a1.LIZLLL(str, jSONObject, z);
            return;
        }
        IEvent iEventLIZJ = C20059413Tx.LIZJ();
        if (iEventLIZJ == null) {
            return;
        }
        iEventLIZJ.onEvent("play_session_events", jSONObject);
    }

    public static JSONObject LIZ(HashMap map, ISimConvergeService.EventName eventName) {
        if (map != null && map.containsKey(eventName.name())) {
            JSONObject jSONObject = (JSONObject) map.get(eventName.name());
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            jSONObject.length();
            if (!PlayerSettingCenter.isEnableMocJsonOpt().booleanValue()) {
                SystemClock.elapsedRealtimeNanos();
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                SystemClock.elapsedRealtimeNanos();
                JSONObject jSONObject2 = new JSONObject(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                SystemClock.elapsedRealtimeNanos();
                jSONObject2.length();
            }
            return jSONObject;
        }
        return new JSONObject();
    }

    public static void LIZJ(String str, JSONObject finalDataJson) throws JSONException {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(finalDataJson, "finalDataJson");
        HashMap<String, JSONObject> mapLJ = ((C20075313a0) C20077913aQ.LIZ()).LJ(str);
        JSONObject jSONObjectLIZ = LIZ(mapLJ, ISimConvergeService.EventName.VIDEO_REQUEST);
        JSONObject jSONObjectLIZ2 = LIZ(mapLJ, ISimConvergeService.EventName.VIDEO_PLAY_QUALITY);
        JSONObject jSONObjectLIZ3 = LIZ(mapLJ, ISimConvergeService.EventName.VIDEO_REQUEST_RESPONSE);
        if (jSONObjectLIZ3.length() > 0) {
            Iterator<String> itKeys = jSONObjectLIZ3.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                finalDataJson.put(next, jSONObjectLIZ3.get(next));
            }
        }
        if (jSONObjectLIZ.length() > 0) {
            Iterator<String> itKeys2 = jSONObjectLIZ.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                finalDataJson.put(next2, jSONObjectLIZ.get(next2));
            }
        }
        if (jSONObjectLIZ2.length() > 0) {
            Iterator<String> itKeys3 = jSONObjectLIZ2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys3, "keys(...)");
            while (itKeys3.hasNext()) {
                String next3 = itKeys3.next();
                finalDataJson.put(next3, jSONObjectLIZ2.get(next3));
            }
        }
        if (finalDataJson.length() == 0) {
            return;
        }
        int i3 = 1;
        if (jSONObjectLIZ.length() > 0) {
            i = 1;
        } else {
            i = 0;
        }
        finalDataJson.put("video_request", i);
        if (jSONObjectLIZ2.length() > 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        finalDataJson.put("video_play_quality", i2);
        if (jSONObjectLIZ3.length() <= 0) {
            i3 = 0;
        }
        finalDataJson.put("video_request_response", i3);
    }

    public static void LIZIZ(String str, JSONObject finalDataJson, boolean z) throws JSONException {
        HashMap<String, JSONObject> mapLJ;
        int i;
        int i2;
        int size;
        Object objKeySet;
        Intrinsics.checkNotNullParameter(finalDataJson, "finalDataJson");
        if (!z && ((C20075313a0) C20077913aQ.LIZ()).LIZIZ.size() <= 0) {
            return;
        }
        int i3 = 0;
        if (!z) {
            C20075313a0 c20075313a0 = (C20075313a0) C20077913aQ.LIZ();
            if (c20075313a0.LIZIZ.isEmpty()) {
                mapLJ = null;
            } else {
                String first = c20075313a0.LIZIZ.getFirst();
                c20075313a0.LIZIZ.remove(0);
                mapLJ = c20075313a0.LIZ(first);
                ISimAntiLostService iSimAntiLostServiceLIZIZ = c20075313a0.LIZIZ(first);
                if (iSimAntiLostServiceLIZIZ != null) {
                    iSimAntiLostServiceLIZIZ.free();
                }
                if (!TextUtils.isEmpty(first) && c20075313a0.LJ.containsKey(first)) {
                    c20075313a0.LJ.remove(first);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SimConvergeServiceImpl->read:  [api-2] sessionID = ");
                sb.append(first);
                sb.append(", the number of events = ");
                if (mapLJ != null) {
                    size = mapLJ.size();
                } else {
                    size = -1;
                }
                sb.append(size);
                sb.append(", keyset = ");
                if (mapLJ != null) {
                    objKeySet = mapLJ.keySet();
                } else {
                    objKeySet = -1;
                }
                sb.append(objKeySet);
                StringBuilderCache.release(sb);
            }
        } else {
            mapLJ = ((C20075313a0) C20077913aQ.LIZ()).LJ(str);
        }
        JSONObject jSONObjectLIZ = LIZ(mapLJ, ISimConvergeService.EventName.VIDEO_REQUEST);
        JSONObject jSONObjectLIZ2 = LIZ(mapLJ, ISimConvergeService.EventName.VIDEO_PLAY_QUALITY);
        JSONObject jSONObjectLIZ3 = LIZ(mapLJ, ISimConvergeService.EventName.VIDEO_REQUEST_RESPONSE);
        if (jSONObjectLIZ3.length() > 0) {
            Iterator<String> itKeys = jSONObjectLIZ3.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                finalDataJson.put(next, jSONObjectLIZ3.get(next));
            }
        }
        if (jSONObjectLIZ.length() > 0) {
            Iterator<String> itKeys2 = jSONObjectLIZ.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                finalDataJson.put(next2, jSONObjectLIZ.get(next2));
            }
        }
        if (jSONObjectLIZ2.length() > 0) {
            Iterator<String> itKeys3 = jSONObjectLIZ2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys3, "keys(...)");
            while (itKeys3.hasNext()) {
                String next3 = itKeys3.next();
                finalDataJson.put(next3, jSONObjectLIZ2.get(next3));
            }
        }
        if (finalDataJson.length() == 0) {
            return;
        }
        finalDataJson.put("video_play_end", z ? 1 : 0);
        if (jSONObjectLIZ.length() > 0) {
            i = 1;
        } else {
            i = 0;
        }
        finalDataJson.put("video_request", i);
        if (jSONObjectLIZ2.length() > 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        finalDataJson.put("video_play_quality", i2);
        if (jSONObjectLIZ3.length() > 0) {
            i3 = 1;
        }
        finalDataJson.put("video_request_response", i3);
    }
}
