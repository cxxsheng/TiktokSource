package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.pull.constants.PullVersion;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hgc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C451630Hgc {
    public final JSONArray LIZ;
    public final String LIZIZ;
    public final List<JSONObject> LIZJ;
    public final C451740Hgn LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final long LJI;
    public final long LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final int LJIIJJI;
    public final boolean LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;

    public final String toString() {
        return this.LJIIIIZZ;
    }

    public static void LIZ(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ttpush_event_extra");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObjectOptJSONObject.put(next, jSONObject2.get(next));
            }
            jSONObject.put("ttpush_event_extra", jSONObjectOptJSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.pul.mo.PullBody", "setEventExtraLocalPush", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public C451630Hgc(String str, long j) throws JSONException {
        boolean z;
        JSONObject jSONObjectOptJSONObject;
        this.LJIIIIZZ = str;
        JSONObject jSONObject = new JSONObject(str);
        long jOptLong = jSONObject.optLong("request_interval_in_second", -1L);
        this.LJI = jSONObject.optLong("red_badge_request_interval_in_second", -1L);
        this.LJII = jSONObject.optLong("local_push_request_interval_in_second", -1L);
        if (((C450450Hei) C450450Hei.LIZ()).LJI() == PullVersion.V1 && jOptLong <= 0) {
            jOptLong = 1800;
        }
        this.LJ = jOptLong;
        this.LJFF = jSONObject.optLong("loop_request_interval_in_second");
        if (jSONObject.optInt("debug_mode") > 0) {
            z = true;
        } else {
            z = false;
        }
        this.LJIIL = z;
        this.LJIIIZ = jSONObject.optString("ab_version");
        this.LJIIJ = jSONObject.optString("push_sign");
        String strOptString = jSONObject.optString("push_str");
        this.LIZIZ = strOptString;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("red_badge");
        this.LIZJ = new ArrayList();
        if (!TextUtils.isEmpty(strOptString)) {
            jSONObjectOptJSONObject = new JSONObject(strOptString);
        } else {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("push");
        }
        if (jSONObjectOptJSONObject != null) {
            this.LJIIJJI = jSONObjectOptJSONObject.optInt("show_interval_in_second");
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("content_list");
            if (jSONArrayOptJSONArray != null) {
                this.LIZ = jSONArrayOptJSONArray;
                for (int i = 0; i < this.LIZ.length(); i++) {
                    JSONObject jSONObject2 = (JSONObject) this.LIZ.get(i);
                    jSONObject2.put("arrive_time", System.currentTimeMillis());
                    jSONObject2.put("request_id", j);
                    this.LIZJ.add(jSONObject2);
                }
            } else {
                this.LIZ = new JSONArray();
            }
        } else {
            this.LJIIJJI = 0;
            this.LIZ = new JSONArray();
        }
        if (jSONObjectOptJSONObject2 != null) {
            jSONObjectOptJSONObject2.put("request_id", j);
            this.LIZLLL = new C451740Hgn(jSONObjectOptJSONObject2);
        } else {
            this.LIZLLL = null;
        }
    }

    public static void LIZIZ(long j, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        try {
            jSONObject.put("next_push_show_interval", j);
            jSONObject.put("next_rule_id", jSONObject2.optLong("id"));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.pul.mo.PullBody", "setNextPush", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
