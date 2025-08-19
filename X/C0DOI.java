package X;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Choreographer;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.ECMonitorService;
import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0DOI, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DOI {
    public static final C0DOI LJII = new C0DOI();
    public static final Map<String, C0DOI> LJIIIIZZ = new HashMap();
    public final String LIZ;
    public final boolean LIZIZ;
    public final Map<String, Long> LIZJ;
    public final Map<String, Long> LIZLLL;
    public final Map<String, String> LJ;
    public final Map<String, String> LJFF;
    public final Map<String, Pair<Long, Long>> LJI;

    public static void LJIIJJI() {
        HashMap map = new HashMap();
        map.put("e_commerce", "e_commerce_exit");
        Npth.addTags(map);
    }

    public final void LJII() {
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: X.0D8x
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) throws JSONException {
                C0DOI c0doi = this.a;
                c0doi.LIZLLL("duration");
                c0doi.LJI();
            }
        });
        C338520D8t.LIZ.getClass();
        C338520D8t.LJI("ec_perf_duration_anchor_v3_detail", null);
    }

    public C0DOI() {
        this.LIZJ = new HashMap();
        this.LIZLLL = new HashMap();
        this.LJ = new HashMap();
        this.LJFF = new HashMap();
        this.LJI = new HashMap();
        this.LIZIZ = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJI() throws JSONException {
        if (this.LIZIZ) {
            return;
        }
        JSONObject jSONObject = new JSONObject(this.LJ);
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject(this.LJFF);
        Long lValueOf = (Long) ((HashMap) this.LIZLLL).get("duration");
        for (Map.Entry entry : ((HashMap) this.LIZLLL).entrySet()) {
            Long l = (Long) entry.getValue();
            if (l != null) {
                try {
                    if (l.longValue() > 0) {
                        jSONObject2.put((String) entry.getKey(), String.valueOf(l));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.mon.sho21", "r", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
            }
            if (lValueOf != null && lValueOf.longValue() > 0 && !TextUtils.equals((CharSequence) entry.getKey(), "duration")) {
                lValueOf = Long.valueOf(lValueOf.longValue() - l.longValue());
            }
        }
        if (lValueOf != null && lValueOf.longValue() > 0 && !((HashMap) this.LJI).isEmpty()) {
            long jLongValue = lValueOf.longValue();
            Pair pairCreate = Pair.create(Long.valueOf(SystemClock.elapsedRealtime()), Long.valueOf(SystemClock.elapsedRealtime()));
            long jLongValue2 = 0;
            for (Map.Entry entry2 : ((HashMap) this.LJI).entrySet()) {
                Pair pair = (Pair) entry2.getValue();
                if (!((Long) pair.first).equals(pair.second)) {
                    try {
                        jSONObject2.put((String) entry2.getKey(), String.valueOf(((Long) pair.second).longValue() - ((Long) pair.first).longValue()));
                        if (((Long) pairCreate.first).longValue() <= ((Long) pair.first).longValue()) {
                            if (((Long) pairCreate.second).longValue() >= ((Long) pair.first).longValue() && ((Long) pairCreate.second).longValue() < ((Long) pair.second).longValue()) {
                                pairCreate.second = pair.second;
                            } else if (((Long) pairCreate.second).longValue() < ((Long) pair.first).longValue()) {
                                jLongValue2 += ((Long) pair.first).longValue() - ((Long) pairCreate.second).longValue();
                                pairCreate.second = pair.second;
                            }
                        } else if (((Long) pairCreate.first).longValue() > ((Long) pair.first).longValue() && ((Long) pairCreate.first).longValue() <= ((Long) pair.second).longValue()) {
                            if (((Long) pairCreate.second).longValue() <= ((Long) pair.second).longValue()) {
                                pairCreate.first = pair.first;
                                pairCreate.second = pair.second;
                            } else if (((Long) pairCreate.second).longValue() > ((Long) pair.second).longValue()) {
                                pairCreate.first = pair.first;
                            }
                        } else {
                            jLongValue2 += ((Long) pairCreate.first).longValue() - ((Long) pair.second).longValue();
                            pairCreate.first = pair.first;
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.sh.mon.sho21", "gunise", "java/lang/Exception", ProfileManager.VERSION);
                        ECExceptionMonitor.ensureNotReachHereDetail(e2.toString());
                    }
                }
            }
            ((HashMap) this.LJI).clear();
            lValueOf = Long.valueOf(jLongValue - ((((Long) pairCreate.second).longValue() - ((Long) pairCreate.first).longValue()) - jLongValue2));
        }
        if (lValueOf != null && lValueOf.longValue() > 0 && !this.LIZ.equals("ec_anchor_v3_detail_duration")) {
            try {
                jSONObject2.put("render_duration", String.valueOf(lValueOf));
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.sh.mon.sho21", "r", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e3);
            }
        }
        ECMonitorService.Companion.monitorEvent(this.LIZ, jSONObject, jSONObject2, jSONObject3);
        ((HashMap) LJIIIIZZ).remove(toString());
    }

    public static void LJIIJ(String str) {
        ApmAgent.addPerfTag("e_commerce", str);
    }

    public static void LJIIL(String str) {
        ApmAgent.removePerfTag("e_commerce", str);
    }

    public static void LJIIIZ(String str) {
        HashMap map = new HashMap();
        map.put("e_commerce", str);
        Npth.addTags(map);
    }

    public final void LIZ(String str) {
        ((HashMap) this.LIZJ).put(str, Long.valueOf(SystemClock.elapsedRealtime()));
    }

    public static String LIZJ(String str) {
        C0DOI c0doi = new C0DOI(str);
        String string = c0doi.toString();
        ((HashMap) LJIIIIZZ).put(string, c0doi);
        return string;
    }

    public static C0DOI LJFF(String str) {
        Map<String, C0DOI> map = LJIIIIZZ;
        if (((HashMap) map).get(str) == null) {
            return LJII;
        }
        return (C0DOI) ((HashMap) map).get(str);
    }

    public final void LIZIZ(String str) {
        ((HashMap) this.LJI).put(str, Pair.create(Long.valueOf(SystemClock.elapsedRealtime()), Long.valueOf(SystemClock.elapsedRealtime())));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [S, java.lang.Long] */
    public final void LJ(String str) {
        if (((HashMap) this.LJI).get(str) == null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (((Long) ((Pair) ((HashMap) this.LJI).get(str)).first).longValue() < jElapsedRealtime) {
            ((Pair) ((HashMap) this.LJI).get(str)).second = Long.valueOf(jElapsedRealtime);
        }
    }

    public C0DOI(String str) {
        this.LIZJ = new HashMap();
        this.LIZLLL = new HashMap();
        this.LJ = new HashMap();
        this.LJFF = new HashMap();
        this.LJI = new HashMap();
        this.LIZ = str;
    }

    public final void LIZLLL(String str) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Long l = (Long) ((HashMap) this.LIZJ).remove(str);
        if (l == null) {
            return;
        }
        long jLongValue = jElapsedRealtime - l.longValue();
        if (jLongValue > 0) {
            ((HashMap) this.LIZLLL).put(str, Long.valueOf(jLongValue));
            if (TextUtils.equals(str, "api_duration") && TextUtils.equals(this.LIZ, "ec_anchor_v3_detail_duration")) {
                ((HashMap) this.LIZLLL).put("pack_api_duration", Long.valueOf(jLongValue));
                ((HashMap) this.LIZLLL).remove("api_duration");
            }
        }
    }

    public final void LJIIIIZZ(String str, String str2) {
        ((HashMap) this.LJ).put(str, str2);
    }
}
