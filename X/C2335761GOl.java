package X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.adtracker.model.C2STrackEvent;
import com.bytedance.android.ad.tracker_c2s.storage.IC2SEventStore;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.UserBox;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1GOl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2335761GOl implements IC2SEventStore {
    public C2335771GOm LIZ = new C2335771GOm(C2335721GOh.LJIIJJI().LIZIZ, "ad_tracker_c2s_store_v2_adym3");

    @Override // com.bytedance.android.ad.tracker_c2s.storage.IC2SEventStore
    public final void LIZJ() {
        C2335771GOm c2335771GOm = this.LIZ;
        SharedPreferences.Editor editorLIZIZ = c2335771GOm.LIZIZ();
        if (editorLIZIZ != null) {
            editorLIZIZ.clear();
        }
        c2335771GOm.LIZ();
    }

    @Override // com.bytedance.android.ad.tracker_c2s.storage.IC2SEventStore
    public final void release() {
        this.LIZ.LIZ();
        this.LIZ = null;
    }

    public C2335761GOl() {
        C2335771GOm c2335771GOm = C2335721GOh.LJIIJJI().LJFF;
        if (c2335771GOm != null) {
            SharedPreferences sharedPreferencesLIZJ = c2335771GOm.LIZJ();
            if ((sharedPreferencesLIZJ != null ? sharedPreferencesLIZJ.getInt("sp_c2s_store_version", 0) : 0) < 2) {
                SharedPreferences.Editor editorLIZIZ = c2335771GOm.LIZIZ();
                if (editorLIZIZ != null) {
                    editorLIZIZ.putInt("sp_c2s_store_version", 2);
                }
                c2335771GOm.LIZ();
            }
        }
    }

    @Override // com.bytedance.android.ad.tracker_c2s.storage.IC2SEventStore
    public final List<C2STrackEvent> LIZIZ() {
        Map<String, ?> all;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        SharedPreferences sharedPreferencesLIZJ = this.LIZ.LIZJ();
        if (sharedPreferencesLIZJ == null) {
            all = Collections.emptyMap();
        } else {
            all = sharedPreferencesLIZJ.getAll();
        }
        for (String str : all.keySet()) {
            Object obj = all.get(str);
            if (obj instanceof String) {
                C2STrackEvent c2STrackEventLJII = LJII((String) obj);
                if (c2STrackEventLJII != null) {
                    arrayList.add(c2STrackEventLJII);
                } else {
                    arrayList2.add(str);
                }
            } else {
                arrayList2.add(str);
            }
        }
        if (!arrayList2.isEmpty()) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                SharedPreferences.Editor editorLIZIZ = this.LIZ.LIZIZ();
                if (editorLIZIZ != null) {
                    editorLIZIZ.remove(str2);
                }
            }
            this.LIZ.LIZ();
        }
        return arrayList;
    }

    @Override // com.bytedance.android.ad.tracker_c2s.storage.IC2SEventStore
    public final List<C2STrackEvent> LIZLLL() {
        Map<String, ?> all;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        SharedPreferences sharedPreferencesLIZJ = this.LIZ.LIZJ();
        if (sharedPreferencesLIZJ == null) {
            all = Collections.emptyMap();
        } else {
            all = sharedPreferencesLIZJ.getAll();
        }
        for (String str : all.keySet()) {
            Object obj = all.get(str);
            if (obj instanceof String) {
                C2STrackEvent c2STrackEventLJII = LJII((String) obj);
                if (c2STrackEventLJII != null) {
                    if (c2STrackEventLJII.LJIIIZ > 0) {
                        arrayList.add(c2STrackEventLJII);
                    }
                } else {
                    arrayList2.add(str);
                }
            } else {
                arrayList2.add(str);
            }
        }
        if (!arrayList2.isEmpty()) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                SharedPreferences.Editor editorLIZIZ = this.LIZ.LIZIZ();
                if (editorLIZIZ != null) {
                    editorLIZIZ.remove(str2);
                }
            }
            this.LIZ.LIZ();
        }
        return arrayList;
    }

    @Override // com.bytedance.android.ad.tracker_c2s.storage.IC2SEventStore
    public final void LJFF(C2STrackEvent c2STrackEvent) {
        LJ(c2STrackEvent);
    }

    @Override // com.bytedance.android.ad.tracker_c2s.storage.IC2SEventStore
    public final void LIZ(C2STrackEvent c2STrackEvent) {
        if (c2STrackEvent != null && !TextUtils.isEmpty(c2STrackEvent.LIZ)) {
            String str = c2STrackEvent.LIZ;
            if (!TextUtils.isEmpty(str)) {
                C2335771GOm c2335771GOm = this.LIZ;
                SharedPreferences.Editor editorLIZIZ = c2335771GOm.LIZIZ();
                if (editorLIZIZ != null) {
                    editorLIZIZ.remove(str);
                }
                c2335771GOm.LIZ();
            }
        }
    }

    @Override // com.bytedance.android.ad.tracker_c2s.storage.IC2SEventStore
    public final List<C2STrackEvent> LJI(List<C2STrackEvent> list) {
        if (list.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (C2STrackEvent c2STrackEvent : list) {
            if (!LJ(c2STrackEvent)) {
                arrayList.add(c2STrackEvent);
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.android.ad.tracker_c2s.storage.IC2SEventStore
    public final boolean LJ(C2STrackEvent c2STrackEvent) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (c2STrackEvent == null || TextUtils.isEmpty(c2STrackEvent.LIZ)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(UserBox.TYPE, c2STrackEvent.LIZ).put("tracker_key", c2STrackEvent.LIZIZ).put("ad_id", c2STrackEvent.LIZJ).put("is_standard", c2STrackEvent.LIZLLL).put("non_std_ad_id", c2STrackEvent.LJ);
            JSONArray jSONArray = new JSONArray();
            List<String> list = c2STrackEvent.LJFF;
            if (list != null) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
            }
            jSONObject.put("urls", jSONArray);
            jSONObject.put("log_extra", c2STrackEvent.LJI).put("ad_extra_data", c2STrackEvent.LJII).put("create_timestamp", c2STrackEvent.LJIIIIZZ).put("track_label", c2STrackEvent.LJIIJ).put("tried_count", c2STrackEvent.LJIIIZ).put("retry_when_network_available", c2STrackEvent.LJIILIIL).put("expire_seconds", c2STrackEvent.LJIILJJIL);
            Map<String, String> map = c2STrackEvent.LJIIJJI;
            if (map != null && map.size() != 0) {
                jSONObject.putOpt("context_macro_map", new JSONObject(map));
            }
            Map<String, String> map2 = c2STrackEvent.LJIIL;
            if (map2 != null && map2.size() != 0) {
                jSONObject.putOpt("biz_data", new JSONObject(map2));
            }
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ad.tracker_c2s.sto1.sp.SPEventStore", "encodeC2STrackEvent2StrV2", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        if (TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
            return false;
        }
        C2335771GOm c2335771GOm = this.LIZ;
        String str = c2STrackEvent.LIZ;
        SharedPreferences.Editor editorLIZIZ = c2335771GOm.LIZIZ();
        if (editorLIZIZ != null) {
            editorLIZIZ.putString(str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        c2335771GOm.LIZ();
        return true;
    }

    public static C2STrackEvent LJII(String str) {
        HashMap map;
        HashMap map2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString(UserBox.TYPE);
            String strOptString2 = jSONObject.optString("tracker_key");
            long jOptLong = jSONObject.optLong("ad_id");
            boolean zOptBoolean = jSONObject.optBoolean("is_standard");
            long jOptLong2 = jSONObject.optLong("non_std_ad_id");
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("urls");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    arrayList.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i));
                }
            }
            String strOptString3 = jSONObject.optString("log_extra");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ad_extra_data");
            long jOptLong3 = jSONObject.optLong("create_timestamp");
            String strOptString4 = jSONObject.optString("track_label");
            if (TextUtils.isEmpty(strOptString4) && jSONObject.has("track_type")) {
                switch (jSONObject.optInt("track_type")) {
                    case 0:
                        strOptString4 = "show";
                        break;
                    case 1:
                        strOptString4 = "play";
                        break;
                    case 2:
                        strOptString4 = "click";
                        break;
                    case 3:
                    default:
                        strOptString4 = "";
                        break;
                    case 4:
                        strOptString4 = "play_valid";
                        break;
                    case 5:
                        strOptString4 = "play_over";
                        break;
                    case 6:
                        strOptString4 = "play_25";
                        break;
                    case 7:
                        strOptString4 = "play_50";
                        break;
                    case 8:
                        strOptString4 = "play_75";
                        break;
                    case 9:
                        strOptString4 = "cpv_6s";
                        break;
                    case 10:
                        strOptString4 = "cpv_15s";
                        break;
                }
            }
            int iOptInt = jSONObject.optInt("tried_count", 0);
            boolean zOptBoolean2 = jSONObject.optBoolean("retry_when_network_available");
            long jOptLong4 = jSONObject.optLong("expire_seconds", -1L);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("context_macro_map");
            if (jSONObjectOptJSONObject2 != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                map = null;
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String strOptString5 = jSONObjectOptJSONObject2.optString(next);
                    if (map == null) {
                        map = new HashMap();
                    }
                    map.put(next, strOptString5);
                }
            } else {
                map = null;
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("biz_data");
            if (jSONObjectOptJSONObject3 != null) {
                Iterator<String> itKeys2 = jSONObjectOptJSONObject3.keys();
                map2 = null;
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    String strOptString6 = jSONObjectOptJSONObject3.optString(next2);
                    if (map2 == null) {
                        map2 = new HashMap();
                    }
                    map2.put(next2, strOptString6);
                }
            } else {
                map2 = null;
            }
            C2STrackEvent c2STrackEvent = new C2STrackEvent(strOptString, strOptString2, jOptLong, arrayList, strOptString4, zOptBoolean, jOptLong2, strOptString3, jSONObjectOptJSONObject, iOptInt, map, map2);
            c2STrackEvent.LJIIIIZZ = jOptLong3;
            c2STrackEvent.LJIILIIL = zOptBoolean2;
            c2STrackEvent.LJIILJJIL = jOptLong4;
            return c2STrackEvent;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ad.tracker_c2s.sto1.sp.SPEventStore", "decodeStr2C2STrackEventV2", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }
}
