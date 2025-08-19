package X;

import Y.ARunnableS363S0100000_27;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0izZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1267980izZ implements InterfaceC1288720jX1 {
    public long LIZ = -1;
    public long LIZIZ = -1;
    public long LIZJ = -1;
    public long LIZLLL = -1;
    public long LJ = -1;
    public long LJFF = -1;
    public long LJI = -1;
    public String LJII = "";
    public final AtomicInteger LJIIIIZZ = new AtomicInteger();
    public final AtomicInteger LJIIIZ = new AtomicInteger();
    public final C1262180iqD LJIIJ = C1261960ipr.LIZ;

    @Override // X.InterfaceC1288720jX1
    public final String LIZ(String str) {
        return this.LJII;
    }

    @Override // X.InterfaceC1288720jX1
    public final void stop(String str) {
        ThreadPoolHelper.getDefaultExecutor().execute(new ARunnableS363S0100000_27(this, 88));
    }

    @Override // X.InterfaceC1288720jX1
    public final void start(String str) {
        final int iIncrementAndGet = this.LJIIIIZZ.incrementAndGet();
        ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0iza
            @Override // java.lang.Runnable
            public final void run() {
                C1267980izZ c1267980izZ = this.a;
                int i = iIncrementAndGet;
                c1267980izZ.LJIIJ.getClass();
                c1267980izZ.LIZ = C1262180iqD.LIZLLL();
                c1267980izZ.LJIIJ.getClass();
                c1267980izZ.LIZIZ = C1262180iqD.LJI();
                c1267980izZ.LJIIJ.getClass();
                c1267980izZ.LIZJ = C1262180iqD.LJII();
                c1267980izZ.LJIIJ.getClass();
                c1267980izZ.LIZLLL = C1262180iqD.LJ();
                c1267980izZ.LJIIJ.getClass();
                c1267980izZ.LJ = C1262180iqD.LJFF();
                c1267980izZ.LJIIJ.getClass();
                c1267980izZ.LJFF = C1262180iqD.LIZIZ();
                c1267980izZ.LJIIJ.getClass();
                c1267980izZ.LJI = C1262180iqD.LIZJ();
                c1267980izZ.LJIIIZ.set(i);
            }
        });
    }

    public static void LIZIZ(C1267980izZ c1267980izZ) {
        long jLIZLLL;
        long jLJI;
        long jLJII;
        long jLJ;
        long jLJFF;
        long jLIZIZ;
        long jLIZJ;
        long j;
        if (c1267980izZ.LJIIIIZZ.get() > c1267980izZ.LJIIIZ.get()) {
            ThreadPoolHelper.getScheduledExecutor().schedule(new ARunnableS363S0100000_27(c1267980izZ, 88), 100L, TimeUnit.MILLISECONDS);
            return;
        }
        if (c1267980izZ.LIZ == -1) {
            jLIZLLL = -1;
        } else {
            c1267980izZ.LJIIJ.getClass();
            jLIZLLL = C1262180iqD.LIZLLL() - c1267980izZ.LIZ;
        }
        if (c1267980izZ.LIZIZ == -1) {
            jLJI = -1;
        } else {
            c1267980izZ.LJIIJ.getClass();
            jLJI = C1262180iqD.LJI() - c1267980izZ.LIZIZ;
        }
        if (c1267980izZ.LIZJ == -1) {
            jLJII = -1;
        } else {
            c1267980izZ.LJIIJ.getClass();
            jLJII = C1262180iqD.LJII() - c1267980izZ.LIZJ;
        }
        if (c1267980izZ.LIZLLL == -1) {
            jLJ = -1;
        } else {
            c1267980izZ.LJIIJ.getClass();
            jLJ = C1262180iqD.LJ() - c1267980izZ.LIZLLL;
        }
        if (c1267980izZ.LJ == -1) {
            jLJFF = -1;
        } else {
            c1267980izZ.LJIIJ.getClass();
            jLJFF = C1262180iqD.LJFF() - c1267980izZ.LJ;
        }
        if (c1267980izZ.LJFF == -1) {
            jLIZIZ = -1;
        } else {
            c1267980izZ.LJIIJ.getClass();
            jLIZIZ = C1262180iqD.LIZIZ() - c1267980izZ.LJFF;
        }
        if (c1267980izZ.LJI == -1) {
            jLIZJ = -1;
        } else {
            c1267980izZ.LJIIJ.getClass();
            jLIZJ = C1262180iqD.LIZJ() - c1267980izZ.LJI;
        }
        JSONObject jSONObject = new JSONObject();
        if (jLIZLLL >= 0) {
            try {
                jSONObject.put("bytes", jLIZLLL);
                j = 0;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fp.at.mem25", "sta24", "org/json/JSONException", ProfileManager.VERSION);
                c1267980izZ.LJII = "";
                return;
            }
        } else {
            j = 0;
        }
        if (jLJI >= j) {
            jSONObject.put("major_faults", jLJI);
        }
        if (jLJII >= 0) {
            jSONObject.put("minor_faults", jLJII);
        }
        if (jLJ >= 0) {
            jSONObject.put("gc_count", jLJ);
        }
        if (jLJFF >= 0) {
            jSONObject.put("gc_time", jLJFF);
        }
        if (jLIZIZ >= 0) {
            jSONObject.put("block_gc_count", jLIZIZ);
        }
        if (jLIZJ >= 0) {
            jSONObject.put("block_gc_time", jLIZJ);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("mem", jSONObject);
        c1267980izZ.LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
    }
}
