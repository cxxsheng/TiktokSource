package X;

import android.app.Activity;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.gc.GCListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jarvis.experience.metric.alloc.JavaAllocDetailMetrics;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.legoImp.task.memory.gc.GcCallbackReportAB;
import com.ss.android.ugc.aweme.rig.RigServiceImpl;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0iqI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1262230iqI extends GCListener {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public JSONObject LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public int LJIIJJI;
    public int LJI = -1;
    public final int LJIIL = Process.myPid();

    @Override // com.bytedance.common.jato.gc.GCListener
    public final void onGCStart(int i, int i2, int i3) {
        this.LJ = C1262180iqD.LJII();
        this.LJFF = C1262180iqD.LJI();
        this.LJIIJJI = 0;
        this.LJIIJ = 0L;
        this.LJIIIZ = 0L;
    }

    @Override // com.bytedance.common.jato.gc.GCListener
    public final void onWaitGc(int i, int i2, int i3) {
        if (this.LJIIJ == 0) {
            this.LJIIJ = System.nanoTime();
        }
        this.LJIIJJI++;
        if (i == this.LJIIL) {
            this.LJIIIZ = System.nanoTime();
        }
        this.LJI = i3;
    }

    @Override // com.bytedance.common.jato.gc.GCListener
    public final void onGCEnd(final int i, final int i2, final int i3, final long j, final boolean z, final long j2, final long j3, final long j4, final long j5, long j6) {
        final long j7;
        final long j8;
        long j9 = this.LJIIIZ;
        this.LJIIIZ = 0L;
        long j10 = this.LJIIJ;
        this.LJIIJ = 0L;
        final int i4 = this.LJIIJJI;
        this.LJIIJJI = 0;
        long jNanoTime = System.nanoTime();
        if (j9 > 0) {
            j7 = (jNanoTime - j9) / 1000;
        } else {
            j7 = 0;
        }
        if (j10 > 0) {
            j8 = (jNanoTime - j10) / 1000;
        } else {
            j8 = 0;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ThreadPoolHelper.getIOExecutor().execute(new Runnable(this) { // from class: X.0iqH
            public CallbackRunnable _d_p;
            public final /* synthetic */ C1262230iqI a;
            public final /* synthetic */ C1262180iqD l;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                long j11;
                JSONObject jSONObjectOptJSONObject;
                long jOptLong;
                long jOptLong2;
                JSONObject jSONObjectLIZ;
                C1262230iqI c1262230iqI = this.a;
                final int i5 = i3;
                final int i6 = i2;
                final long j12 = j;
                long j13 = jCurrentTimeMillis;
                long j14 = c1262230iqI.LIZ;
                final long j15 = j2;
                final long j16 = j3;
                final int i7 = i;
                final long j17 = j5;
                final long j18 = j4;
                final boolean z2 = z;
                final C1262180iqD c1262180iqD = this.l;
                Intrinsics.checkNotNull(c1262180iqD);
                final long j19 = j7;
                final long j20 = j8;
                final int i8 = i4;
                final int i9 = this.a.LJI;
                final String str = C1261950ipq.LIZ;
                JSONObject jSONObject = null;
                C1261950ipq.LIZ = null;
                if (str == null && (GcCallbackReportAB.LIZ().LIZLLL() <= 0 || RangesKt___RangesKt.random(new IntRange(1, GcCallbackReportAB.LIZ().LIZLLL()), Random.Default) != 1 || j13 - c1262230iqI.LJIIIIZZ < GcCallbackReportAB.LIZ().LIZIZ())) {
                    return;
                }
                c1262230iqI.LJIIIIZZ = j13;
                long j21 = 0;
                if (j14 > 0) {
                    j11 = j13 - j14;
                } else {
                    j11 = -1;
                }
                JSONObject jSONObject2 = c1262230iqI.LJII;
                JavaAllocDetailMetrics javaAllocDetailMetricsLIZIZ = JavaAllocDetailMetrics.LIZIZ();
                if (javaAllocDetailMetricsLIZIZ.LIZ.get() > 0 && (javaAllocDetailMetricsLIZIZ.LIZJ & 1) != 0 && (jSONObjectLIZ = JavaAllocDetailMetrics.LIZIZ().LIZ()) != null) {
                    jSONObjectOptJSONObject = jSONObjectLIZ.optJSONObject("alloc");
                } else {
                    jSONObjectOptJSONObject = null;
                }
                c1262230iqI.LJII = jSONObjectOptJSONObject;
                if (jSONObject2 != null && jSONObjectOptJSONObject != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    jSONObject = new JSONObject();
                    long j22 = 0;
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject(next);
                        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject(next);
                        if (jSONObjectOptJSONObject3 != null) {
                            long jOptLong3 = jSONObjectOptJSONObject3.optLong("size");
                            if (jSONObjectOptJSONObject2 != null) {
                                jOptLong = jSONObjectOptJSONObject2.optLong("size");
                            } else {
                                jOptLong = 0;
                            }
                            long j23 = jOptLong3 - jOptLong;
                            long jOptLong4 = jSONObjectOptJSONObject3.optLong("count");
                            if (jSONObjectOptJSONObject2 != null) {
                                jOptLong2 = jSONObjectOptJSONObject2.optLong("count");
                            } else {
                                jOptLong2 = 0;
                            }
                            long j24 = jOptLong4 - jOptLong2;
                            jSONObject.put(next, new JSONObject().put("size", j23).put("count", j24));
                            j21 += j23;
                            j22 += j24;
                        }
                    }
                    jSONObject.put("total", new JSONObject().put("size", j21).put("count", j22));
                }
                final C1262240iqJ c1262240iqJ = new C1262240iqJ();
                c1262240iqJ.LIZ = c1262230iqI.LIZIZ;
                c1262240iqJ.LIZIZ = c1262230iqI.LIZJ;
                c1262240iqJ.LIZJ = c1262230iqI.LIZLLL;
                c1262240iqJ.LIZLLL = c1262230iqI.LJ;
                c1262240iqJ.LJ = c1262230iqI.LJFF;
                final long j25 = j11;
                final JSONObject jSONObject3 = jSONObject;
                ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0iqK
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                        C1261580ipF c1261580ipFLIZ;
                        Object objLIZIZ;
                        int i10 = i5;
                        int i11 = i6;
                        long j26 = j12;
                        long j27 = j25;
                        long j28 = j15;
                        long j29 = j16;
                        int i12 = i7;
                        long j30 = j17;
                        long j31 = j18;
                        boolean z3 = z2;
                        C1262180iqD c1262180iqD2 = c1262180iqD;
                        long j32 = j19;
                        long j33 = j20;
                        int i13 = i8;
                        int i14 = i9;
                        C1262240iqJ c1262240iqJ2 = c1262240iqJ;
                        String str2 = str;
                        JSONObject jSONObject4 = jSONObject3;
                        Class<?> cls = null;
                        if (jSONObject4 != null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4);
                        } else {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                        }
                        try {
                            JSONObject jSONObject5 = new JSONObject();
                            jSONObject5.put("gc_cause", i10);
                            jSONObject5.put("gc_type", i11);
                            jSONObject5.put("app_time", System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ);
                            long j34 = 1000;
                            jSONObject5.put("gc_time", j26 / j34);
                            if (GcCallbackReportAB.LIZ().LIZLLL() > 0) {
                                jSONObject5.put("simple_rate", Float.valueOf(1.0f / GcCallbackReportAB.LIZ().LIZLLL()));
                            }
                            if (j27 > 0) {
                                jSONObject5.put("gc_interval", j27);
                            }
                            jSONObject5.put("freed_bytes", j28);
                            jSONObject5.put("freed_objs", j29);
                            jSONObject5.put("heap_size", Runtime.getRuntime().maxMemory());
                            jSONObject5.put("total_memory", Runtime.getRuntime().totalMemory());
                            jSONObject5.put("used_memory", Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory());
                            jSONObject5.put(Scene.SCENE_SERVICE, C2265801Dfb.LIZ);
                            Activity topActivity = ActivityStack.getTopActivity();
                            if (topActivity != null) {
                                cls = topActivity.getClass();
                            }
                            jSONObject5.put("activity_name", String.valueOf(cls));
                            jSONObject5.put("thread_name", C714202jp.LIZ(i12));
                            jSONObject5.put("thread_nice", Process.getThreadPriority(i12));
                            jSONObject5.put("freed_larged_objs", j30);
                            jSONObject5.put("freed_larged_bytes", j31);
                            jSONObject5.put("clear_soft_ref", z3);
                            c1262180iqD2.getClass();
                            jSONObject5.put("gc_count_total", C1262180iqD.LJ());
                            jSONObject5.put("gc_time_total", C1262180iqD.LJFF() / j34);
                            jSONObject5.put("block_gc_count_total", C1262180iqD.LIZIZ());
                            jSONObject5.put("block_gc_time_total", C1262180iqD.LIZJ() / j34);
                            jSONObject5.put("allcated_bytes", C1262180iqD.LIZLLL() - c1262240iqJ2.LIZ);
                            jSONObject5.put("allcated_bytes_total", C1262180iqD.LIZLLL());
                            long jLJII = C1262180iqD.LJII();
                            long jLJI = C1262180iqD.LJI();
                            long j35 = c1262240iqJ2.LIZLLL;
                            if (j35 > 0) {
                                jSONObject5.put("minor_faults_in_gc", jLJII - j35);
                                jSONObject5.put("major_faults_in_gc", jLJI - c1262240iqJ2.LJ);
                            }
                            long j36 = c1262240iqJ2.LIZJ;
                            if (j36 > 0) {
                                jSONObject5.put("minor_faults_diff", jLJII - j36);
                                jSONObject5.put("major_faults_diff", jLJI - c1262240iqJ2.LIZIZ);
                            }
                            jSONObject5.put("minor_faults", jLJII);
                            jSONObject5.put("major_faults", jLJI);
                            jSONObject5.put("main_wait", j32);
                            jSONObject5.put("wait_duration", j33);
                            if (i14 >= 0) {
                                jSONObject5.put("wait_cause", i14);
                            }
                            jSONObject5.put("wait_count", i13);
                            jSONObject5.put("is_background", ActivityStack.isAppBackGround());
                            if (str2 != null) {
                                jSONObject5.put("with_alloc", str2);
                            }
                            if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString != null) {
                                jSONObject5.put("detail", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                            }
                            if (C1261570ipE.LIZIZ() && (c1261580ipFLIZ = C1261570ipE.LIZ(C1282220jMX.LJIILJJIL)) != null && (objLIZIZ = c1261580ipFLIZ.LIZIZ()) != null && (objLIZIZ instanceof C1267690iz6)) {
                                jSONObject5.put("last_fragment", ((C1267690iz6) objLIZIZ).LIZIZ);
                                jSONObject5.put("last_fragment_duration", System.currentTimeMillis() - ((C1267690iz6) objLIZIZ).LIZ);
                            }
                            RigServiceImpl.LIZLLL().reportEvent("prf_gc_callback", jSONObject5);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.mem.gc.GCCallbackReporterKt", "rinn", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }

            {
                C1262180iqD c1262180iqD = C1261960ipr.LIZ;
                this.a = this;
                this.l = c1262180iqD;
            }
        });
        this.LIZ = jCurrentTimeMillis;
        this.LIZIZ = C1262180iqD.LIZLLL();
        this.LIZJ = C1262180iqD.LJI();
        this.LIZLLL = C1262180iqD.LJII();
        this.LJI = -1;
    }
}
