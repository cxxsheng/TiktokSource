package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdinstall.oaid.Oaid;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushClient;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I9j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C466080I9j {
    public static volatile C466080I9j LIZIZ;
    public final Map<String, Map<String, AbstractC466300IAf>> LIZ = new ConcurrentHashMap();

    public static C466080I9j LIZIZ() {
        if (LIZIZ == null) {
            synchronized (C466080I9j.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C466080I9j();
                }
            }
        }
        return LIZIZ;
    }

    public final C466140I9p LIZ(int i) {
        Map concurrentHashMap = (Map) ((ConcurrentHashMap) this.LIZ).get(String.valueOf(i));
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap();
            ((ConcurrentHashMap) this.LIZ).put(String.valueOf(i), concurrentHashMap);
        }
        C466140I9p c466140I9p = (C466140I9p) concurrentHashMap.get("activate");
        if (c466140I9p == null) {
            C466140I9p c466140I9p2 = new C466140I9p();
            concurrentHashMap.put("activate", c466140I9p2);
            return c466140I9p2;
        }
        return c466140I9p;
    }

    public final C0IAZ LIZJ(int i) {
        Map concurrentHashMap = (Map) ((ConcurrentHashMap) this.LIZ).get(String.valueOf(i));
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap();
            ((ConcurrentHashMap) this.LIZ).put(String.valueOf(i), concurrentHashMap);
        }
        C0IAZ c0iaz = (C0IAZ) concurrentHashMap.get("params");
        if (c0iaz == null) {
            C0IAZ c0iaz2 = new C0IAZ();
            concurrentHashMap.put("params", c0iaz2);
            return c0iaz2;
        }
        return c0iaz;
    }

    public final C466130I9o LIZLLL(int i) {
        Map concurrentHashMap = (Map) ((ConcurrentHashMap) this.LIZ).get(String.valueOf(i));
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap();
            ((ConcurrentHashMap) this.LIZ).put(String.valueOf(i), concurrentHashMap);
        }
        C466130I9o c466130I9o = (C466130I9o) concurrentHashMap.get(MiPushClient.COMMAND_REGISTER);
        if (c466130I9o == null) {
            C466130I9o c466130I9o2 = new C466130I9o();
            concurrentHashMap.put(MiPushClient.COMMAND_REGISTER, c466130I9o2);
            return c466130I9o2;
        }
        return c466130I9o;
    }

    public final C466150I9q LJ(int i) {
        Map concurrentHashMap = (Map) ((ConcurrentHashMap) this.LIZ).get(String.valueOf(i));
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap();
            ((ConcurrentHashMap) this.LIZ).put(String.valueOf(i), concurrentHashMap);
        }
        C466150I9q c466150I9q = (C466150I9q) concurrentHashMap.get("verify");
        if (c466150I9q == null) {
            C466150I9q c466150I9q2 = new C466150I9q();
            concurrentHashMap.put("verify", c466150I9q2);
            return c466150I9q2;
        }
        return c466150I9q;
    }

    public static void LJFF(C466050I9g c466050I9g, JSONObject jSONObject, JSONObject jSONObject2) {
        boolean z;
        C0ICS c0icsLIZ;
        String str;
        JSONObject jSONObject3 = new JSONObject();
        if (!TextUtils.isEmpty(jSONObject2.optString("device_id_str"))) {
            z = true;
        } else {
            z = false;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("oaid");
        String name = null;
        if (jSONObjectOptJSONObject != null) {
            c0icsLIZ = C0ICS.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject));
        } else {
            c0icsLIZ = null;
        }
        boolean zIsEmpty = TextUtils.isEmpty(jSONObject.optString("install_id"));
        boolean zIsEmpty2 = TextUtils.isEmpty(jSONObject.optString("device_id"));
        try {
            jSONObject3.put("reqeust_did_success", z);
            jSONObject3.put("empty_iid", zIsEmpty);
            jSONObject3.put("empty_did", zIsEmpty2);
            if (c0icsLIZ == null) {
                str = null;
            } else {
                str = c0icsLIZ.LIZ;
            }
            jSONObject3.put("dr_oaid", str);
            jSONObject3.put("oaid_thread_switch_ts", C0IBF.LIZIZ - C0IBF.LIZ);
            jSONObject3.put("oaid_file_load_ts", C0IBF.LIZJ - C0IBF.LIZIZ);
            jSONObject3.put("oaid_sys_call_ts", C0IBF.LIZLLL - C0IBF.LIZJ);
            jSONObject3.put("oaid_save_ts", C0IBF.LJ - C0IBF.LIZLLL);
            jSONObject3.put("dr_wait_oaid_realtime", C0IBF.LJI - C0IBF.LJFF);
            jSONObject3.put("dr_wait_oaid_estimate_time", C0IBF.LJI - C0IBF.LJFF);
            jSONObject3.put("support_oaid", jSONObject.optBoolean("oaid_may_support"));
            C0IDQ c0idq = Oaid.instance(c466050I9g.LIZJ).LIZ;
            if (c0idq != null) {
                name = c0idq.getName();
            }
            jSONObject3.put("oaid_impl", name);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdinstall.uti.EventUtils", "onDidFetchResult", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (c466050I9g != null) {
            }
        }
        C0I9G c0i9g = c466050I9g.LJJIIZ;
        if (c0i9g != null) {
            c0i9g.onEvent("did_fetch_result", jSONObject3);
        }
        C0I9Q.LIZ("did_fetch_result, " + jSONObject3);
    }
}
