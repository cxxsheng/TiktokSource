package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.power.monitor.IPowerMonitorService;
import com.ss.android.ugc.aweme.power.monitor.PowerMonitorService;
import com.ss.android.ugc.aweme.power.powersave.PowerSavingMode;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.134c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199923134c {
    public static boolean LIZ;
    public static long LIZIZ;
    public static int LIZJ;
    public static long LIZLLL;
    public static int LJ;
    public static long LJFF;
    public static long LJII;
    public static long LJIIIZ;
    public static long LJIIJ;
    public static long LJIIL;
    public static C199976136d LJIILJJIL;
    public static boolean LJIILL;
    public static int LJIILLIIL;
    public static int LJIIZILJ;
    public static int LJIJ;
    public static float LJIJI;
    public static long LJIJJ;
    public static int LJI = -1;
    public static int LJIIIIZZ = -1;
    public static int LJIIJJI = -1;
    public static float LJIILIIL = -1.0f;

    public static void LJIILJJIL() {
        LJIIJJI();
    }

    public static void LJIILL() {
        LJIIJJI();
    }

    public static void LJIILLIIL() {
        LJIIJJI();
    }

    public static int LIZJ() {
        LJIIJJI();
        return LJIILLIIL;
    }

    public static int LIZLLL() {
        LJIIJJI();
        return LJIJ;
    }

    public static boolean LJ() {
        return PowerSavingMode.LIZ().LJIIIZ;
    }

    public static int LJIIIIZZ() {
        LJIIJJI();
        return LJIIZILJ;
    }

    public static C199976136d LJFF() {
        return C199978136f.LIZJ(AppContextManager.INSTANCE.getApplicationContext()).LIZ(new InterfaceC199983136k() { // from class: X.136Y
            @Override // X.InterfaceC199983136k
            public final void LIZ(C199979136g c199979136g) {
            }

            @Override // X.InterfaceC199983136k
            public final C199975136c getConfig() {
                C136X c136x = new C136X(10000, false);
                c136x.LJ = true;
                c136x.LJFF = true;
                c136x.LJI = true;
                c136x.LJII = true;
                C199975136c c199975136cLIZ = c136x.LIZ();
                Intrinsics.checkNotNullExpressionValue(c199975136cLIZ, "build(...)");
                return c199975136cLIZ;
            }
        });
    }

    public static int LJI() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LJIIJ > 180000) {
            LJIIJJI = C199926134f.LIZIZ("power_downgrade_safe_battery_level", -1);
            LJIIJ = jCurrentTimeMillis;
        }
        return LJIIJJI;
    }

    public static float LJII() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LJIIL > 180000) {
            LJIILIIL = C199926134f.LIZ("power_downgrade_safe_battery_level_confidence", -1.0f);
            LJIIL = jCurrentTimeMillis;
        }
        return LJIILIIL;
    }

    public static void LJIIJJI() {
        if (!LJIILL) {
            IPowerMonitorService iPowerMonitorServiceLIZJ = PowerMonitorService.LIZJ();
            if (iPowerMonitorServiceLIZJ != null) {
                iPowerMonitorServiceLIZJ.LIZ(new InterfaceC1280200jJH() { // from class: X.134d
                    @Override // X.InterfaceC1280200jJH
                    public final void LJJIIJ(int i, C20156813n9 info) {
                        boolean z;
                        boolean z2;
                        Intrinsics.checkNotNullParameter(info, "info");
                        C1280190jJG c1280190jJG = InterfaceC1280200jJH.E3;
                        c1280190jJG.getClass();
                        boolean z3 = false;
                        if ((i & 1) > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c1280190jJG.getClass();
                        if ((i & 2) > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        c1280190jJG.getClass();
                        if ((i & 4) > 0) {
                            z3 = true;
                        }
                        C199923134c.LJIILLIIL += ObjectExtKt.toInt(z);
                        C199923134c.LJIIZILJ += ObjectExtKt.toInt(z2);
                        C199923134c.LJIJ += ObjectExtKt.toInt(z3);
                        if (z || z2 || z3) {
                            C19948512ue c19948512ue = new C19948512ue();
                            c19948512ue.LJIIJJI(Boolean.valueOf(z), "is_cpu_abnormal");
                            c19948512ue.LJIIJJI(Boolean.valueOf(z2), "is_thermal_abnormal");
                            c19948512ue.LJIIJJI(Boolean.valueOf(z3), "is_current_abnormal");
                            MLCommonService.Companion.getClass();
                            C03W1.LIZ.onNotifyCommonEvent("on_power_abnormal", c19948512ue);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onAbnormal,cpu abnormal:");
                            sb.append(z);
                            sb.append(",thermal abnormal: ");
                            sb.append(z2);
                            sb.append(",current abnormal:");
                            sb.append(z3);
                            StringBuilderCache.release(sb);
                        }
                    }
                });
            }
            LJIILL = true;
        }
    }

    public static int LIZ() {
        int iLIZLLL;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LIZLLL > 30000) {
            if (LJIILJJIL == null) {
                LJIILJJIL = LJFF();
            }
            C199976136d c199976136d = LJIILJJIL;
            if (c199976136d != null) {
                iLIZLLL = c199976136d.LIZLLL();
            } else {
                iLIZLLL = 0;
            }
            LIZJ = iLIZLLL;
            LIZLLL = jCurrentTimeMillis;
        }
        return LIZJ;
    }

    public static float LIZIZ() {
        float fLJ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LJIJJ > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            if (LJIILJJIL == null) {
                LJIILJJIL = LJFF();
            }
            C199976136d c199976136d = LJIILJJIL;
            if (c199976136d != null) {
                fLJ = c199976136d.LJ();
            } else {
                fLJ = 0.0f;
            }
            LJIJI = fLJ;
            LJIJJ = jCurrentTimeMillis;
        }
        return LJIJI;
    }

    public static int LJIIJ() {
        int iLJIIIIZZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LJII > 30000) {
            if (LJIILJJIL == null) {
                LJIILJJIL = LJFF();
            }
            C199976136d c199976136d = LJIILJJIL;
            if (c199976136d != null) {
                iLJIIIIZZ = c199976136d.LJIIIIZZ();
            } else {
                iLJIIIIZZ = -1;
            }
            LJI = iLJIIIIZZ;
            LJII = jCurrentTimeMillis;
        }
        return LJI;
    }

    public static int LJIIL() {
        int iLJFF;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LJFF > 30000) {
            if (LJIILJJIL == null) {
                LJIILJJIL = LJFF();
            }
            C199976136d c199976136d = LJIILJJIL;
            if (c199976136d != null) {
                iLJFF = c199976136d.LJFF();
            } else {
                iLJFF = 0;
            }
            LJ = iLJFF;
            LJFF = jCurrentTimeMillis;
        }
        return LJ;
    }

    public static boolean LJIILIIL() {
        boolean zLJIIIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LIZIZ > 30000) {
            if (LJIILJJIL == null) {
                LJIILJJIL = LJFF();
            }
            C199976136d c199976136d = LJIILJJIL;
            if (c199976136d != null) {
                zLJIIIZ = c199976136d.LJIIIZ();
            } else {
                zLJIIIZ = false;
            }
            LIZ = zLJIIIZ;
            LIZIZ = jCurrentTimeMillis;
        }
        return LIZ;
    }

    public static int LJIIIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LJIIIZ > 30000) {
            float fLIZIZ = LIZIZ();
            if (fLIZIZ > 0.0f && fLIZIZ <= 37.0f) {
                LJIIIIZZ = 0;
            } else if (fLIZIZ <= 41.0f) {
                LJIIIIZZ = 1;
            } else if (fLIZIZ <= 45.0f) {
                LJIIIIZZ = 2;
            } else if (fLIZIZ > 45.0f) {
                LJIIIIZZ = 3;
            }
            LJIIIZ = jCurrentTimeMillis;
        }
        return LJIIIIZZ;
    }
}
