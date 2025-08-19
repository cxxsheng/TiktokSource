package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.ml.ab.OHROptimizationConfig;
import com.ss.android.ugc.aweme.ml.ab.SmartOHROptExperiment;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.140g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202371140g {
    public static int LIZJ;
    public static final C202371140g LIZ = new C202371140g();
    public static final Map<String, C202372140h> LIZIZ = new LinkedHashMap();
    public static int LIZLLL = -2;
    public static int LJ = -1;

    public static int LIZ() {
        C962250b2S c962250b2SLIZ = C1212510hY6.LIZ.LIZ();
        if (c962250b2SLIZ != null) {
            return c962250b2SLIZ.LIZ();
        }
        return 0;
    }

    public final void LJ(int i) {
        int i2 = LJ;
        if (i == i2) {
            return;
        }
        if (i != LIZLLL) {
            LIZIZ("tab_slide", String.valueOf(i2));
        } else if (!LIZJ(this, "tab_slide", 0L, String.valueOf(i2), 2) && !LIZJ(this, "tab_click", 0L, String.valueOf(LJ), 2)) {
            LIZIZ("tab_slide", String.valueOf(LJ));
        }
        LIZLLL = LJ;
        LJ = i;
    }

    public static void LIZIZ(String str, String str2) {
        LIZIZ.put(str, new C202372140h(str, str2));
    }

    public static void LIZLLL(int i, String str, String str2, String str3) {
        OHROptimizationConfig oHROptimizationConfig = (OHROptimizationConfig) SmartOHROptExperiment.LIZ.getValue();
        if (oHROptimizationConfig != null && oHROptimizationConfig.getEnabledMisoperationDetect()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("action", str);
            jSONObject.put("ext_portraits_cl_ai_ohr", String.valueOf(i));
            if (str2 != null) {
                jSONObject.put("from_page", str2);
            }
            if (str3 != null) {
                jSONObject.put("to_page", str3);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("mistaken_touch", jSONObject, "com.ss.android.ugc.aweme.ml.common.MisoperationTracker", "com.ss.android.ugc.aweme.ml.common.MisoperationTracker", "reportMisoperation", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "0");
        }
    }

    public static boolean LIZJ(C202371140g c202371140g, String str, long j, String str2, int i) {
        if ((i & 2) != 0) {
            j = 2000;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        c202371140g.getClass();
        C202372140h c202372140hRemove = LIZIZ.remove(str);
        if (c202372140hRemove == null || SystemClock.uptimeMillis() - c202372140hRemove.LIZLLL >= j) {
            return false;
        }
        LIZLLL(c202372140hRemove.LIZJ, c202372140hRemove.LIZ, c202372140hRemove.LIZIZ, str2);
        return true;
    }
}
