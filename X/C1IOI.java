package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1IOI, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IOI {
    public static boolean LIZ;
    public static long LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static long LJFF;
    public static C1IOK LJI;

    public static C1IOK LIZIZ() {
        C1IOK c1iok = LJI;
        if (c1iok == null) {
            return new C1IOK();
        }
        return c1iok;
    }

    public static void LIZJ() throws JSONException {
        if (!LIZ && LIZIZ > 0 && LIZJ > 0 && LIZLLL > 0 && LJ > 0 && LJFF > 0) {
            LIZ = true;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("encode_memory_cache_ratio", LIZIZ);
            jSONObject.put("bitmap_memory_cache_ratio", LIZJ);
            jSONObject.put("anim_memory_cache_ratio", LIZLLL);
            jSONObject.put("big_memory_cache_ratio", LJ);
            jSONObject.put("prefetch_memory_cache_ratio", LJFF);
            jSONObject.put("max_memory_cache_size", LIZ(1.0f));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("fresco_memory_cache_size", jSONObject, "com.ss.android.ugc.aweme.dpf.session.fresco.FrescoMemoryCacheManager", "com.ss.android.ugc.aweme.dpf.session.fresco.FrescoMemoryCacheManager", "report", "()V", "0");
        }
    }

    public static long LIZ(float f) {
        return (long) (Runtime.getRuntime().maxMemory() * f);
    }
}
