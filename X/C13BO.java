package X;

import android.os.Build;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.block.BlockCheckServiceImpl;
import com.ss.android.ugc.aweme.fps.FpsSampleV2AiAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.13BO, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13BO {
    public static double LIZ;
    public static long LIZIZ;
    public static int LIZJ;
    public static int LIZLLL;
    public static int LJ;
    public static long LJFF;
    public static C1287700jVN LJI;
    public static double LJII;
    public static int LJIIIIZZ;
    public static int LJIIIZ;
    public static long LJIIJ;
    public static C13BR LJIIJJI;

    public static int LIZ() {
        LJIIIIZZ(false);
        return LIZJ;
    }

    public static long LIZIZ() {
        LJIIIIZZ(false);
        return LIZIZ;
    }

    public static int LIZJ() {
        LJIIIIZZ(false);
        return LIZLLL;
    }

    public static int LIZLLL() {
        LJIIIZ();
        return LJIIIIZZ;
    }

    public static int LJ() {
        LJIIIIZZ(false);
        return LJ;
    }

    public static int LJFF() {
        LJIIIZ();
        return LJIIIZ;
    }

    public static double LJI() {
        LJIIIIZZ(false);
        return LIZ;
    }

    public static double LJII() {
        LJIIIZ();
        return LJII;
    }

    public static void LJIIIZ() {
        if (Build.VERSION.SDK_INT < 24) {
            LJIIIIZZ(true);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LJIIJ > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            if (LJIIJJI == null) {
                LJIIJJI = new C03XO() { // from class: X.13BR
                    @Override // X.C03XO
                    public final void LIZ(boolean z, C13BW result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        C13BO.LJII = result.LIZJ;
                        int i = result.LIZIZ;
                        C13BO.LJIIIIZZ = i;
                        C13BO.LJIIIZ = result.LIZ;
                        AbstractC19939512tC abstractC19939512tC = AbstractC19939512tC.LJIILJJIL;
                        if (abstractC19939512tC != null) {
                            abstractC19939512tC.LJI("ui_drop_x_count_v2", Integer.valueOf(i), false);
                        }
                        AbstractC19939512tC abstractC19939512tC2 = AbstractC19939512tC.LJIILJJIL;
                        if (abstractC19939512tC2 != null) {
                            abstractC19939512tC2.LJI("ui_fps_v2", Float.valueOf(result.LIZJ), false);
                        }
                    }
                };
            }
            int iLIZ = BlockCheckServiceImpl.LJI().LIZ("client_ai_feature", 1000L, LJIIJJI);
            LJIIJ = jCurrentTimeMillis;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshUiFpsV2[");
            sb.append(iLIZ);
            sb.append("]: ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            StringBuilderCache.release(sb);
        }
    }

    public static void LJIIIIZZ(final boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LJFF > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            if (LJI == null) {
                if (((Boolean) FpsSampleV2AiAB.LIZ.getValue()).booleanValue()) {
                    C13BQ c13bq = new C13BQ();
                    LJI = c13bq;
                    c13bq.LJIJJLI = 1;
                    c13bq.LJIL = 2;
                    c13bq.LJJ = 7;
                    c13bq.LJJI = 14;
                    c13bq.LJJIII = new C13BV() { // from class: X.13BP
                        @Override // X.C13BV
                        public final void LIZ(C13BS c13bs) {
                            AbstractC19939512tC abstractC19939512tC;
                            if (c13bs != null) {
                                C13BO.LIZLLL = c13bs.LIZLLL + c13bs.LJ + c13bs.LJFF;
                                C13BO.LJ = c13bs.LIZIZ;
                                if (z) {
                                    C13BO.LJIIIIZZ = C13BO.LIZLLL;
                                    C13BO.LJIIIZ = C13BO.LJ;
                                }
                                AbstractC19939512tC abstractC19939512tC2 = AbstractC19939512tC.LJIILJJIL;
                                if (abstractC19939512tC2 != null) {
                                    abstractC19939512tC2.LJI("ui_drop_x_count", Integer.valueOf(C13BO.LIZLLL), false);
                                }
                                if (z && (abstractC19939512tC = AbstractC19939512tC.LJIILJJIL) != null) {
                                    abstractC19939512tC.LJI("ui_drop_x_count_v2", Integer.valueOf(C13BO.LJIIIIZZ), false);
                                }
                                float f = c13bs.LIZ;
                                C13BO.LIZ = f;
                                AbstractC19939512tC abstractC19939512tC3 = AbstractC19939512tC.LJIILJJIL;
                                if (abstractC19939512tC3 != null) {
                                    abstractC19939512tC3.LJI("ui_fps", Float.valueOf(f), false);
                                }
                                if (z) {
                                    C13BO.LJII = C13BO.LIZ;
                                    AbstractC19939512tC abstractC19939512tC4 = AbstractC19939512tC.LJIILJJIL;
                                    if (abstractC19939512tC4 != null) {
                                        abstractC19939512tC4.LJI("ui_fps_v2", Float.valueOf(c13bs.LIZ), false);
                                    }
                                }
                            }
                        }
                    };
                } else {
                    C1287700jVN c1287700jVN = new C1287700jVN("client_ai_feature");
                    LJI = c1287700jVN;
                    c1287700jVN.LJ = new FpsTracer.IDropFrameCallback() { // from class: X.13BN
                        @Override // com.bytedance.apm.trace.fps.FpsTracer.IDropFrameCallback
                        public final void LIZ(JSONObject jSONObject) {
                            AbstractC19939512tC abstractC19939512tC;
                            if (jSONObject != null) {
                                try {
                                    Iterator<String> itKeys = jSONObject.keys();
                                    int iOptInt = 0;
                                    int i = 0;
                                    while (itKeys.hasNext()) {
                                        String next = itKeys.next();
                                        Intrinsics.checkNotNull(next);
                                        int i2 = Integer.parseInt(next);
                                        if (i2 > 1) {
                                            iOptInt += jSONObject.optInt(next);
                                        }
                                        if (i2 > i) {
                                            i = i2;
                                        }
                                    }
                                    C13BO.LIZLLL = iOptInt;
                                    C13BO.LJ = i;
                                    if (z) {
                                        C13BO.LJIIIIZZ = iOptInt;
                                        C13BO.LJIIIZ = i;
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.ut.MLUiBlockUtils$refreshUiFps$2", "dropFrame", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                                AbstractC19939512tC abstractC19939512tC2 = AbstractC19939512tC.LJIILJJIL;
                                if (abstractC19939512tC2 != null) {
                                    abstractC19939512tC2.LJI("ui_drop_x_count", Integer.valueOf(C13BO.LIZLLL), false);
                                }
                                if (z && (abstractC19939512tC = AbstractC19939512tC.LJIILJJIL) != null) {
                                    abstractC19939512tC.LJI("ui_drop_x_count_v2", Integer.valueOf(C13BO.LJIIIIZZ), false);
                                }
                            }
                        }
                    };
                    C1287700jVN c1287700jVN2 = LJI;
                    if (c1287700jVN2 != null) {
                        c1287700jVN2.LJFF = new InterfaceC1287800jVX() { // from class: X.13BU
                            @Override // X.InterfaceC1287800jVX
                            public final void LIZIZ(int i, long j) {
                                C13BO.LIZIZ = j;
                                C13BO.LIZJ = i;
                            }
                        };
                    }
                    C1287700jVN c1287700jVN3 = LJI;
                    if (c1287700jVN3 != null) {
                        c1287700jVN3.LIZJ(new FpsTracer.IFPSCallBack() { // from class: X.13BM
                            @Override // com.bytedance.apm.trace.fps.FpsTracer.IFPSCallBack
                            public final void fpsCallBack(double d) {
                                C13BO.LIZ = d;
                                AbstractC19939512tC abstractC19939512tC = AbstractC19939512tC.LJIILJJIL;
                                if (abstractC19939512tC != null) {
                                    abstractC19939512tC.LJI("ui_fps", Float.valueOf((float) d), false);
                                }
                                if (z) {
                                    C13BO.LJII = d;
                                    AbstractC19939512tC abstractC19939512tC2 = AbstractC19939512tC.LJIILJJIL;
                                    if (abstractC19939512tC2 != null) {
                                        abstractC19939512tC2.LJI("ui_fps_v2", Float.valueOf((float) d), false);
                                    }
                                }
                            }
                        });
                    }
                }
            }
            C1287700jVN c1287700jVN4 = LJI;
            if (c1287700jVN4 != null) {
                c1287700jVN4.LJ();
            }
            C20010613Bd.LIZJ(1000L, new Runnable() { // from class: X.13BT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1287700jVN c1287700jVN5 = C13BO.LJI;
                    if (c1287700jVN5 != null) {
                        c1287700jVN5.LJFF();
                    }
                }
            });
            LJFF = jCurrentTimeMillis;
        }
    }
}
