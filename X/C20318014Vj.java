package X;

import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14Vj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20318014Vj extends C20317714Vg {
    public int LIZJ;
    public final AbstractC2335891GOy LJII;
    public boolean LIZIZ = true;
    public List<String> LIZLLL = C2335881GOx.LIZ(true);
    public List<String> LJ = C2335881GOx.LIZ(false);
    public List<String> LJFF = new ArrayList();
    public boolean LJI = false;
    public int LJIIIIZZ = 10000;
    public boolean LJIIIZ = true;
    public final List<String> LJIIJ = new ArrayList();

    public C20318014Vj(C20318114Vk c20318114Vk) {
        this.LIZ = c20318114Vk.LIZ;
        this.LIZJ = 0;
        this.LJII = c20318114Vk.LIZIZ;
        SystemClock.uptimeMillis();
    }

    @Override // X.C20317714Vg
    public final void LIZ(JSONObject jSONObject) {
        super.LIZ(jSONObject);
        boolean z = false;
        try {
            this.LIZIZ = C20317714Vg.LIZIZ("store_when_offline", jSONObject, true);
            this.LIZJ = jSONObject.optInt("android_store_impl", 0);
            if (this.LIZLLL == null) {
                this.LIZLLL = new ArrayList();
            }
            ((ArrayList) this.LIZLLL).clear();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("macro_standard");
            if (jSONArrayOptJSONArray != null) {
                LIZJ(this.LIZLLL, jSONArrayOptJSONArray);
                C2335881GOx.LIZIZ(this.LIZLLL);
            } else {
                ((ArrayList) this.LIZLLL).addAll(C2335881GOx.LIZ(true));
            }
            if (this.LJ == null) {
                this.LJ = new ArrayList();
            }
            ((ArrayList) this.LJ).clear();
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("macro_non_standard");
            if (jSONArrayOptJSONArray2 != null) {
                LIZJ(this.LJ, jSONArrayOptJSONArray2);
                C2335881GOx.LIZIZ(this.LJ);
            } else {
                ((ArrayList) this.LJ).addAll(C2335881GOx.LIZ(false));
            }
            if (this.LJFF == null) {
                this.LJFF = new ArrayList();
            }
            ((ArrayList) this.LJFF).clear();
            LIZJ(this.LJFF, jSONObject.optJSONArray("macro_blocklist"));
            this.LJI = jSONObject.optBoolean("is_enable_runtime", false);
            this.LJIIIIZZ = jSONObject.optInt("request_timeout", 10000);
            ((ArrayList) this.LJIIJ).clear();
            LIZJ(this.LJIIJ, jSONObject.optJSONArray("redirect_blocklist"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ad.tracker_c2s.set.C2SSetting", "extractFromJson", "java/lang/Throwable", ProfileManager.VERSION);
            th.getMessage();
        }
        SystemClock.uptimeMillis();
        if (jSONObject.optInt("enable_url_encode_compat", 1) == 1) {
            z = true;
        }
        this.LJIIIZ = z;
    }

    public static void LIZJ(List list, JSONArray jSONArray) throws JSONException {
        if (jSONArray != null && list != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    Object obj = jSONArray.get(i);
                    if (obj instanceof String) {
                        list.add(obj);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ad.tracker_c2s.set.C2SSetting", "parseJSONArray2List", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
            }
        }
    }
}
