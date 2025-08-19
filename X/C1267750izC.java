package X;

import android.os.Build;
import android.os.Debug;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.gc.GcStatisticAB;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import kotlin.random.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0izC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1267750izC {
    public static C936300aMb LIZ;

    public static C936300aMb LIZ() {
        C936300aMb c936300aMb = new C936300aMb();
        if (GcStatisticAB.LIZ().LIZJ()) {
            c936300aMb.LIZ = Long.parseLong(Debug.getRuntimeStat("art.gc.gc-count"));
            c936300aMb.LIZIZ = Long.parseLong(Debug.getRuntimeStat("art.gc.gc-time"));
        }
        c936300aMb.LIZJ = Long.parseLong(Debug.getRuntimeStat("art.gc.blocking-gc-count"));
        c936300aMb.LIZLLL = Long.parseLong(Debug.getRuntimeStat("art.gc.blocking-gc-time"));
        return c936300aMb;
    }

    public static void LIZJ(int i) {
        C936300aMb c936300aMb;
        if (!GcStatisticAB.LIZ().LIZIZ()) {
            return;
        }
        if (i != 1) {
            if (i != 2 || (c936300aMb = LIZ) == null) {
                return;
            }
            LIZIZ("gc_info_timer_v1", "timer_first_frame", null, -1.0d, c936300aMb, null);
            LIZ = null;
            return;
        }
        if (C1263420isD.LIZ() > 30000) {
            return;
        }
        if (LIZ == null) {
            LIZ = LIZ();
        }
        LIZIZ("gc_info_timer_v1", "timer_main_focus", null, -1.0d, new C936300aMb(), LIZ);
    }

    public static boolean LIZIZ(final String str, final String str2, final String str3, final double d, C936300aMb c936300aMb, C936300aMb c936300aMb2) {
        float fLIZLLL;
        final C936300aMb c936300aMbLIZ = c936300aMb2;
        if (c936300aMb == null) {
            return false;
        }
        if (d >= 0.0d) {
            fLIZLLL = C356301Ju.LIZ().LIZIZ();
        } else {
            fLIZLLL = C356301Ju.LIZ().LIZLLL();
        }
        if (C356301Ju.LIZ().LIZ() && (fLIZLLL >= 1.0f || (fLIZLLL > 0.0f && Random.Default.nextFloat() < fLIZLLL))) {
            return false;
        }
        if (c936300aMbLIZ == null) {
            c936300aMbLIZ = LIZ();
        }
        c936300aMbLIZ.LIZ -= c936300aMb.LIZ;
        c936300aMbLIZ.LIZIZ -= c936300aMb.LIZIZ;
        c936300aMbLIZ.LIZJ -= c936300aMb.LIZJ;
        c936300aMbLIZ.LIZLLL -= c936300aMb.LIZLLL;
        final long jLIZ = C1263420isD.LIZ();
        LegoExecutor.INSTANCE.workExecutor(false).execute(new Runnable() { // from class: X.0izB
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String str4 = str2;
                String str5 = str3;
                long j = jLIZ;
                double d2 = d;
                C936300aMb c936300aMb3 = c936300aMbLIZ;
                String str6 = str;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("report_scene", str4);
                    if (str5 != null) {
                        jSONObject.put("timer_stage", str5);
                    }
                    jSONObject.put("dev_api", Build.VERSION.SDK_INT);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("");
                    if (C1263420isD.LIZ == -1) {
                        C1263420isD.LIZ = C1263420isD.LIZJ("release_build_version");
                    }
                    sb.append(C1263420isD.LIZ);
                    jSONObject.put("boot_type", StringBuilderCache.release(sb));
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("app_time", j);
                    if (d2 >= 0.0d) {
                        double d3 = 60.0d;
                        if (d2 <= 60.0d) {
                            d3 = ((int) (d2 * 100.0d)) / 100.0d;
                        }
                        jSONObject2.put("fps_value", d3);
                    }
                    jSONObject2.put("gc_count", c936300aMb3.LIZ);
                    jSONObject2.put("gc_time", c936300aMb3.LIZIZ);
                    jSONObject2.put("block_gc_count", c936300aMb3.LIZJ);
                    jSONObject2.put("block_gc_time", c936300aMb3.LIZLLL);
                    ApmAgent.monitorEvent(str6, jSONObject, jSONObject2, null);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.gc.GcStatisticHelper", "lambda$doReport$0", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
        return true;
    }
}
