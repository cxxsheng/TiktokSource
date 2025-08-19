package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.panda.traceMonitor.ProfileTraceMonitorConfigSettings;
import com.ss.android.ugc.aweme.profile.panda.traceMonitor.ProfileTraceReportRate;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* renamed from: X.1DYJ, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DYJ {
    public final C1CYU LIZ;

    public C1DYJ() {
        C1CYU c1cyu;
        C1990707kE c1990707kE = ProfileTraceReportRate.LIZ;
        if (Random.Default.nextInt(1000) < ((C1990707kE) ProfileTraceReportRate.LIZIZ.getValue()).LIZ() * 1000) {
            c1cyu = new C1CYU();
        } else {
            c1cyu = null;
        }
        this.LIZ = c1cyu;
    }

    public final void LIZIZ() {
        C1CYU c1cyu = this.LIZ;
        if (c1cyu == null) {
            return;
        }
        HashMap<Long, C1DYQ> map = c1cyu.LIZ;
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<Long, C1DYQ> entry : map.entrySet()) {
            HashMap map2 = new HashMap(entry.getValue().LIZ);
            map2.put("exe_count", Long.valueOf(entry.getValue().LJFF));
            map2.put("max_cost", Long.valueOf(entry.getValue().LIZLLL));
            map2.put("min_cost", Long.valueOf(entry.getValue().LJ));
            map2.put("awe_cost", Long.valueOf(entry.getValue().LIZJ));
            for (Map.Entry<String, C1DYR> entry2 : entry.getValue().LJI.entrySet()) {
                JSONObject jSONObject2 = FormatExtensionKtKt.toJSONObject(entry2.getValue().LIZ);
                jSONObject2.put("exe_count", entry2.getValue().LJFF);
                jSONObject2.put("max_cost", entry2.getValue().LIZLLL);
                jSONObject2.put("min_cost", entry2.getValue().LJ);
                jSONObject2.put("awe_cost", entry2.getValue().LIZJ);
                jSONObject.put(entry2.getKey(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            }
            map2.put("virtual_property", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            for (Map.Entry entry3 : map2.entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry3.getKey(), entry3.getValue());
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_holder_cost", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.traceMonitor.ProfileHolderCostReporter", "com.ss.android.ugc.aweme.profile.panda.traceMonitor.ProfileHolderCostReporter", "reportReal", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
        }
        this.LIZ.LIZ.clear();
    }

    public final void LIZ(long j) {
        C1DYQ c1dyq;
        long jCoerceAtMost;
        C1CYU c1cyu = this.LIZ;
        if (c1cyu != null && (c1dyq = c1cyu.LIZ.get(Long.valueOf(j))) != null) {
            try {
                if (c1dyq.LJFF <= ProfileTraceMonitorConfigSettings.LIZJ) {
                    long jNanoTime = System.nanoTime() - c1dyq.LIZIZ;
                    if (jNanoTime <= ProfileTraceMonitorConfigSettings.LIZLLL) {
                        long j2 = c1dyq.LJ;
                        if (j2 > 0) {
                            jCoerceAtMost = RangesKt___RangesKt.coerceAtMost(j2, jNanoTime);
                        } else {
                            jCoerceAtMost = jNanoTime;
                        }
                        c1dyq.LJ = jCoerceAtMost;
                        c1dyq.LIZLLL = RangesKt___RangesKt.coerceAtLeast(c1dyq.LIZLLL, jNanoTime);
                        long j3 = c1dyq.LIZJ;
                        long j4 = c1dyq.LJFF;
                        Long.signum(j3);
                        long j5 = (j3 * j4) + jNanoTime;
                        long j6 = j4 + 1;
                        c1dyq.LIZJ = j5 / j6;
                        c1dyq.LJFF = j6;
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.pan.traceMonitor.ProfileTraceSession", "end", "java/lang/Throwable", ProfileManager.VERSION);
                C10RI.LIZIZ(th);
            }
        }
    }

    public final void LIZJ(long j, C1DYP params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1CYU c1cyu = this.LIZ;
        if (c1cyu != null) {
            HashMap map = new HashMap();
            map.put("method_type", params.LIZ);
            map.put("holder_type", Integer.valueOf(params.LIZIZ));
            map.put("tab_type", Integer.valueOf(params.LIZJ));
            map.put("is_self", Integer.valueOf(params.LIZLLL ? 1 : 0));
            map.put("columns", Integer.valueOf(params.LJ));
            map.put("current_page", params.LJFF);
            map.put("enter_from", params.LJI);
            C1DYQ c1dyq = c1cyu.LIZ.get(Long.valueOf(j));
            if (c1dyq == null) {
                c1dyq = new C1DYQ(map);
                c1cyu.LIZ.put(Long.valueOf(j), c1dyq);
            }
            c1dyq.LIZIZ = System.nanoTime();
        }
    }
}
