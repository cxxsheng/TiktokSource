package X;

import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.14wR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20469214wR {
    public static volatile boolean LJIILJJIL = true;
    public static volatile int LJIILL = 1024;
    public static volatile int LJIILLIIL = 10;
    public static volatile boolean LJIIZILJ = true;
    public static volatile boolean LJIJ = true;
    public static volatile long LJIJI = 300000;
    public static volatile long LJIJJ = 30000;
    public static volatile int LJIJJLI = 7;
    public static volatile boolean LJIL;
    public static volatile int LJJ;
    public static volatile Map<String, Integer> LJJI;
    public SharedPreferences LIZ;
    public boolean LIZIZ = LJIILJJIL;
    public int LIZJ = LJIILL * 1024;
    public int LIZLLL = LJIILLIIL;
    public boolean LJ = LJIIZILJ;
    public boolean LJFF = LJIJ;
    public long LJI = LJIJI;
    public long LJII = LJIJJ;
    public int LJIIIIZZ = LJIJJLI;
    public boolean LJIIIZ = LJIL;
    public int LJIIJ = LJJ;
    public Map<String, Integer> LJIIJJI = LJJI;
    public JSONObject LJIIL;
    public volatile boolean LJIILIIL;

    public final void LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.LJIIJJI.clear();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            int iOptInt = jSONObject.optInt(next, 0);
            if (iOptInt > 0 && iOptInt <= 10000) {
                this.LJIIJJI.put(next, Integer.valueOf(iOptInt));
            }
        }
    }

    public final void LIZJ(boolean z) {
        if (!z) {
            this.LJIILIIL = false;
            return;
        }
        this.LJIILIIL = true;
        LJIILJJIL = true;
        LJIL = true;
        LJJ = 10000;
        LJJI = null;
        this.LIZIZ = LJIILJJIL;
        this.LJIIIZ = LJIL;
        this.LJIIJ = LJJ;
        this.LJIIJJI = LJJI;
    }

    public final void LIZIZ(JSONObject jSONObject) {
        SharedPreferences.Editor editorEdit;
        boolean z;
        boolean z2;
        boolean z3;
        if (jSONObject == null) {
            return;
        }
        SharedPreferences sharedPreferences = this.LIZ;
        if (sharedPreferences != null) {
            editorEdit = sharedPreferences.edit();
        } else {
            this.LJIIL = jSONObject;
            editorEdit = null;
        }
        boolean z4 = false;
        if (jSONObject.optInt("enabled", LJIILJJIL ? 1 : 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        this.LIZIZ = z;
        if (editorEdit != null) {
            editorEdit.putBoolean("enabled", z);
        }
        if (jSONObject.has("max_request_body_size_kb")) {
            int iOptInt = jSONObject.optInt("max_request_body_size_kb", LJIILL) * 1024;
            this.LIZJ = iOptInt;
            if (editorEdit != null) {
                editorEdit.putInt("max_request_body_size_kb", iOptInt);
            }
        }
        if (jSONObject.has("max_request_count")) {
            int iOptInt2 = jSONObject.optInt("max_request_count", LJIILLIIL);
            this.LIZLLL = iOptInt2;
            if (editorEdit != null) {
                editorEdit.putInt("max_request_count", iOptInt2);
            }
        }
        if (jSONObject.has("error_report_enable")) {
            if (jSONObject.optInt("error_report_enable", LJIIZILJ ? 1 : 0) == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.LJ = z3;
            if (editorEdit != null) {
                editorEdit.putBoolean("error_report_enable", z3);
            }
        }
        if (jSONObject.has("latency_report_enable")) {
            if (jSONObject.optInt("latency_report_enable", LJIJ ? 1 : 0) == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.LJFF = z2;
            if (editorEdit != null) {
                editorEdit.putBoolean("latency_report_enable", z2);
            }
        }
        if (jSONObject.has("report_interval_ms")) {
            long jOptLong = jSONObject.optLong("report_interval_ms", LJIJI);
            this.LJI = jOptLong;
            if (editorEdit != null) {
                editorEdit.putLong("report_interval_ms", jOptLong);
            }
        }
        if (jSONObject.has("coldstart_report_delay_ms")) {
            long jOptLong2 = jSONObject.optLong("coldstart_report_delay_ms", LJIJJ);
            this.LJII = jOptLong2;
            if (editorEdit != null) {
                editorEdit.putLong("coldstart_report_delay_ms", jOptLong2);
            }
        }
        if (jSONObject.has("data_keep_alive_days")) {
            int iOptInt3 = jSONObject.optInt("data_keep_alive_days", LJIJJLI);
            this.LJIIIIZZ = iOptInt3;
            if (editorEdit != null) {
                editorEdit.putLong("data_keep_alive_days", iOptInt3);
            }
        }
        if (jSONObject.has("sentry_enabled")) {
            if (jSONObject.optInt("sentry_enabled", LJIL ? 1 : 0) == 1) {
                z4 = true;
            }
            this.LJIIIZ = z4;
            if (editorEdit != null) {
                editorEdit.putBoolean("sentry_enabled", z4);
            }
        }
        if (jSONObject.has("sentry_coldstart_sampling_rate")) {
            int iOptInt4 = jSONObject.optInt("sentry_coldstart_sampling_rate", LJJ);
            this.LJIIJ = iOptInt4;
            if (editorEdit != null) {
                editorEdit.putInt("sentry_coldstart_sampling_rate", iOptInt4);
            }
        }
        if (jSONObject.has("sentry_events")) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("sentry_events");
            LIZ(jSONObjectOptJSONObject);
            if (editorEdit != null) {
                editorEdit.putString("sentry_events", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject));
                editorEdit.apply();
            }
        } else if (editorEdit != null) {
            editorEdit.apply();
        }
        if (this.LJIILIIL) {
            LIZJ(true);
        }
    }
}
