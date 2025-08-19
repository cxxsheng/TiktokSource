package X;

import O.O;
import android.content.Context;
import android.os.BatteryManager;
import android.os.Build;
import android.os.PowerManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.watson.assist.utils.DebugLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.0jM6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1281950jM6 implements InterfaceC1276120jCh {
    public static volatile C1281950jM6 LJI = null;
    public static boolean LJII = true;
    public static int LJIIIIZZ;
    public boolean LIZ;
    public final C1281990jMA LIZIZ;
    public final C1282040jMF LIZJ;
    public final C1281940jM5 LIZLLL;
    public final C1281870jLy LJ;
    public C1281970jM8 LJFF;

    @Override // X.InterfaceC1276120jCh
    public final C1281970jM8 getConfig() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1276120jCh
    public final boolean LIZ() {
        return this.LIZIZ.LIZLLL;
    }

    @Override // X.InterfaceC1276120jCh
    public final float LIZIZ() {
        return this.LIZIZ.LJFF;
    }

    @Override // X.InterfaceC1276120jCh
    public final boolean LIZLLL() {
        return this.LJ.LIZ();
    }

    @Override // X.InterfaceC1276120jCh
    public final List<C1282000jMB> LJFF() {
        return this.LIZLLL.LIZIZ();
    }

    @Override // X.InterfaceC1276120jCh
    public final String LJIIIIZZ() {
        return C1281850jLw.LJ();
    }

    @Override // X.InterfaceC1276120jCh
    public final void LJIIJJI() {
        this.LIZLLL.LIZJ();
    }

    @Override // X.InterfaceC1276120jCh
    public final int LIZJ() {
        PowerManager powerManager = this.LIZIZ.LIZIZ;
        if (powerManager != null) {
            return powerManager.isPowerSaveMode() ? 1 : 0;
        }
        return -1;
    }

    @Override // X.InterfaceC1276120jCh
    public final double LJI() {
        C1281940jM5 c1281940jM5 = this.LIZLLL;
        if (c1281940jM5.LIZ.getConfig().LJII && c1281940jM5.LIZ.getConfig().LIZJ) {
            return c1281940jM5.LJIIIIZZ.LJFF;
        }
        return 0.0d;
    }

    @Override // X.InterfaceC1276120jCh
    public final double LJIIIZ() {
        C1281940jM5 c1281940jM5 = this.LIZLLL;
        if (!c1281940jM5.LIZ.getConfig().LIZIZ && !c1281940jM5.LIZ.getConfig().LIZJ) {
            return 0.0d;
        }
        return c1281940jM5.LJIIJ.LJIILL;
    }

    @Override // X.InterfaceC1276120jCh
    public final double LJIIL() {
        C1281940jM5 c1281940jM5 = this.LIZLLL;
        if (c1281940jM5.LIZ.getConfig().LIZJ) {
            return c1281940jM5.LJIIJ.LJIILJJIL;
        }
        return 0.0d;
    }

    public final int LJIILLIIL() {
        C1282040jMF c1282040jMF = this.LIZJ;
        if (Build.VERSION.SDK_INT >= 29) {
            PowerManager powerManager = c1282040jMF.LIZIZ;
            if (powerManager != null) {
                return powerManager.getCurrentThermalStatus();
            }
            return -1;
        }
        c1282040jMF.getClass();
        return -1;
    }

    public final double LJIJ() {
        C1281940jM5 c1281940jM5 = this.LIZLLL;
        if (c1281940jM5.LIZ.getConfig().LJIIIZ && c1281940jM5.LIZ.getConfig().LIZJ) {
            return c1281940jM5.LJIIJ.LJIIZILJ;
        }
        return 0.0d;
    }

    public static void LJIJJ() {
        LJIIIIZZ &= -2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeOptFlag for all:");
        sb.append(1);
        sb.append(",now:");
        sb.append(LJIIIIZZ);
        DebugLog.LIZJ(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1276120jCh
    public final C1282020jMD LJIILIIL() {
        C1282020jMD c1282020jMD = new C1282020jMD();
        c1282020jMD.LIZ = C1281850jLw.LJ();
        c1282020jMD.LIZIZ = this.LIZIZ.LIZLLL;
        c1282020jMD.LIZJ = getBatteryLevel();
        c1282020jMD.LIZLLL = LJIILLIIL();
        c1282020jMD.LJ = LIZJ();
        c1282020jMD.LJFF = this.LIZIZ.LJFF;
        c1282020jMD.LJI = this.LIZLLL.LIZ();
        return c1282020jMD;
    }

    @Override // X.InterfaceC1276120jCh
    public final int getBatteryLevel() {
        C1281990jMA c1281990jMA = this.LIZIZ;
        if (!DebugLog.LIZ) {
            BatteryManager batteryManager = c1281990jMA.LIZJ;
            if (batteryManager != null) {
                int longProperty = c1281990jMA.LJ;
                try {
                    longProperty = (int) batteryManager.getLongProperty(4);
                    return longProperty;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.watson.ass36.co.bat13.BatteryInfoManager", "getBatteryLevel", "java/lang/Exception", ProfileManager.VERSION);
                    DebugLog.LIZ(O.C("getBatteryLevel exception:", e.getMessage()));
                    return longProperty;
                }
            }
            return c1281990jMA.LJ;
        }
        return c1281990jMA.LJ;
    }

    @Override // X.InterfaceC1276120jCh
    public final synchronized C1281950jM6 start() {
        if (!this.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start, obj:");
            sb.append(this);
            DebugLog.d(StringBuilderCache.release(sb));
            this.LIZIZ.getClass();
            this.LIZJ.getClass();
            C1281940jM5 c1281940jM5 = this.LIZLLL;
            if (!c1281940jM5.LIZIZ) {
                c1281940jM5.LIZIZ = true;
                c1281940jM5.LIZJ();
            }
            this.LIZ = true;
            DebugLog.d("start, end");
        }
        return this;
    }

    @Override // X.InterfaceC1276120jCh
    public final List<C1274510jA6> LJIIJ() {
        List<C1275200jBD> listLIZJ = C1281850jLw.LIZJ();
        if (listLIZJ == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int size = listLIZJ.size();
        for (int i = 0; i < size; i++) {
            C1275200jBD c1275200jBD = listLIZJ.get(i);
            C1274510jA6 c1274510jA6 = new C1274510jA6();
            c1274510jA6.LIZ = c1275200jBD.LIZ;
            c1274510jA6.LIZIZ = c1275200jBD.LIZIZ;
            c1274510jA6.LIZJ = c1275200jBD.LIZJ;
            c1274510jA6.LJ = C1281850jLw.LIZIZ(i, "/scaling_max_freq");
            c1274510jA6.LJFF = C1281850jLw.LIZIZ(i, "/scaling_cur_freq");
            long jLIZIZ = C1281850jLw.LIZIZ(i, "/scaling_max_freq");
            c1274510jA6.LJI = jLIZIZ;
            long j = c1274510jA6.LJ;
            if (j != -1 && jLIZIZ != -1 && j == jLIZIZ) {
                c1274510jA6.LIZLLL = true;
            }
            c1274510jA6.LJII = C1281850jLw.LJFF(i, j);
            c1274510jA6.LJIIIIZZ = C1281850jLw.LJFF(i, c1274510jA6.LJFF);
            c1274510jA6.LJIIIZ = C1281850jLw.LJFF(i, c1274510jA6.LJI);
            arrayList.add(c1274510jA6);
        }
        return arrayList;
    }

    public final synchronized void LJIILL() {
        if (this.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("end, obj:");
            sb.append(this);
            DebugLog.d(StringBuilderCache.release(sb));
            this.LIZIZ.getClass();
            this.LIZJ.getClass();
            C1281940jM5 c1281940jM5 = this.LIZLLL;
            if (c1281940jM5.LIZIZ) {
                c1281940jM5.LIZIZ = false;
                C1281880jLz c1281880jLz = c1281940jM5.LJ;
                ((ArrayList) c1281880jLz.LIZ).clear();
                ((ArrayList) c1281880jLz.LIZIZ).clear();
                ((ArrayList) c1281880jLz.LIZJ).clear();
                c1281880jLz.LJFF = 0L;
                c1281880jLz.LJI = 0L;
                c1281880jLz.LJII = 0L;
                ((HashMap) c1281940jM5.LJFF).clear();
                ((HashMap) c1281940jM5.LJI).clear();
                C1281960jM7 c1281960jM7 = c1281940jM5.LJIIIIZZ;
                ((ArrayList) c1281960jM7.LIZ).clear();
                ((ArrayList) c1281960jM7.LIZIZ).clear();
                c1281960jM7.LIZJ = 0L;
                c1281960jM7.LIZLLL = 0L;
                c1281960jM7.LJ = 0L;
                c1281960jM7.LJFF = 0.0d;
                C1281930jM4 c1281930jM4 = c1281940jM5.LJIIJ;
                c1281930jM4.LIZ = null;
                c1281930jM4.LIZIZ = -1;
                c1281930jM4.LJII = 0L;
                c1281930jM4.LJIIL = 0L;
                c1281930jM4.LJIILIIL = 0L;
                c1281930jM4.LJIILJJIL = 0.0d;
                c1281930jM4.LJIILL = 0.0d;
                ((HashMap) c1281940jM5.LJIIJJI).clear();
                ((HashMap) c1281940jM5.LJIIL).clear();
                C967500bAv c967500bAv = c1281940jM5.LJIILJJIL;
                ((ArrayList) c967500bAv.LIZ).clear();
                ((ArrayList) c967500bAv.LIZIZ).clear();
                c967500bAv.LIZJ = 0L;
                c967500bAv.LIZLLL = 0L;
                c967500bAv.LJ = 0L;
                c1281940jM5.LJIILL.clear();
            }
            this.LIZ = false;
        }
    }

    @Override // X.InterfaceC1276120jCh
    public final C1281980jM9 LJII() {
        List<List<Integer>> listLIZ;
        boolean z;
        boolean z2;
        C1281940jM5 c1281940jM5 = this.LIZLLL;
        if (c1281940jM5.LIZ.getConfig().LJIIIIZZ && (listLIZ = c1281940jM5.LIZ()) != null) {
            if (listLIZ.size() == 2) {
                z = true;
            } else {
                z = false;
            }
            if (listLIZ.size() == 3) {
                z2 = true;
            } else {
                z2 = false;
            }
            C1281980jM9 c1281980jM9 = new C1281980jM9();
            int i = 0;
            for (List<Integer> list : listLIZ) {
                if (list != null && list.size() >= 5) {
                    if (i == 0) {
                        c1281980jM9.LIZ = list.get(0).intValue();
                        c1281980jM9.LIZIZ = list.get(1).intValue();
                        c1281980jM9.LIZJ = list.get(2).intValue();
                        c1281980jM9.LIZLLL = list.get(3).intValue();
                        float fIntValue = list.get(4).intValue();
                        c1281980jM9.LIZ = fIntValue;
                        c1281980jM9.LJ = fIntValue;
                    } else {
                        if (i == 1) {
                            if (z2) {
                                c1281980jM9.LJFF = list.get(0).intValue();
                                c1281980jM9.LJI = list.get(1).intValue();
                                c1281980jM9.LJII = list.get(2).intValue();
                                c1281980jM9.LJIIIIZZ = list.get(3).intValue();
                                c1281980jM9.LJIIIZ = list.get(4).intValue();
                            }
                        } else if (i != 1) {
                            if (i == 2 && z2) {
                                c1281980jM9.LJIIJ = list.get(0).intValue();
                                c1281980jM9.LJIIJJI = list.get(1).intValue();
                                c1281980jM9.LJIIL = list.get(2).intValue();
                                c1281980jM9.LJIILIIL = list.get(3).intValue();
                                c1281980jM9.LJIILJJIL = list.get(4).intValue();
                            }
                        }
                        if (z) {
                            c1281980jM9.LJFF = 0.0f;
                            c1281980jM9.LJI = 0.0f;
                            c1281980jM9.LJII = 0.0f;
                            c1281980jM9.LJIIIIZZ = 0.0f;
                            c1281980jM9.LJIIIZ = 0.0f;
                            c1281980jM9.LJIIJ = list.get(0).intValue();
                            c1281980jM9.LJIIJJI = list.get(1).intValue();
                            c1281980jM9.LJIIL = list.get(2).intValue();
                            c1281980jM9.LJIILIIL = list.get(3).intValue();
                            c1281980jM9.LJIILJJIL = list.get(4).intValue();
                        }
                    }
                    i++;
                }
            }
            return c1281980jM9;
        }
        return null;
    }

    public static C1281950jM6 LJIIZILJ(Context context) {
        if (LJI == null) {
            synchronized (C1281950jM6.class) {
                if (LJI == null) {
                    LJI = new C1281950jM6(context, C1281970jM8.LJIILIIL);
                }
            }
        }
        return LJI;
    }

    public static void LJJ(boolean z) {
        LJII = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setOptEnable:");
        sb.append(z);
        DebugLog.LIZJ(StringBuilderCache.release(sb));
        if (z) {
            LJIILJJIL(1);
        } else {
            LJIJJ();
        }
    }

    public final void LJIL(List<Long> list) {
        this.LIZLLL.LJIILLIIL = list;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set maxFreq List:");
        sb.append(list);
        DebugLog.LIZJ(StringBuilderCache.release(sb));
    }

    public final void LJJI(C1281970jM8 c1281970jM8) {
        if (c1281970jM8 != null) {
            this.LJFF = c1281970jM8;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update config : ");
            sb.append(c1281970jM8);
            sb.append(", obj:");
            sb.append(this);
            DebugLog.LIZJ(StringBuilderCache.release(sb));
        }
    }

    public static void LJIILJJIL(int i) {
        LJIIIIZZ |= i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addOptFlag for all:");
        sb.append(i);
        sb.append(",now:");
        sb.append(LJIIIIZZ);
        DebugLog.LIZJ(StringBuilderCache.release(sb));
    }

    public final double LJIJI(int i) {
        C1281940jM5 c1281940jM5 = this.LIZLLL;
        if (c1281940jM5.LIZ.getConfig().LIZJ && c1281940jM5.LIZ.getConfig().LJFF) {
            C1281930jM4 c1281930jM4 = (C1281930jM4) ((HashMap) c1281940jM5.LJIIL).get(Long.valueOf(i));
            if (c1281930jM4 != null) {
                return c1281930jM4.LJIILJJIL;
            }
            return 0.0d;
        }
        return 0.0d;
    }

    @Override // X.InterfaceC1276120jCh
    public final List<C1282000jMB> LJ(int i) {
        List<C1282000jMB> listLIZIZ;
        C1281940jM5 c1281940jM5 = this.LIZLLL;
        if (((c1281940jM5.LIZ.getConfig().LIZIZ && c1281940jM5.LIZ.getConfig().LJ) || (c1281940jM5.LIZ.getConfig().LIZJ && c1281940jM5.LIZ.getConfig().LJFF)) && i > 0 && (listLIZIZ = c1281940jM5.LIZIZ()) != null) {
            ArrayList arrayList = (ArrayList) listLIZIZ;
            int size = arrayList.size();
            if (i > size) {
                i = size;
            }
            return arrayList.subList(0, i);
        }
        return null;
    }

    public final void LJIJJLI(List<Integer> list) {
        C1281940jM5 c1281940jM5 = this.LIZLLL;
        if (c1281940jM5.LIZ.getConfig().LJI) {
            if ((c1281940jM5.LIZ.getConfig().LIZIZ && c1281940jM5.LIZ.getConfig().LJ) || (c1281940jM5.LIZ.getConfig().LIZJ && c1281940jM5.LIZ.getConfig().LJFF)) {
                c1281940jM5.LJIILL.clear();
                if (list != null) {
                    for (Integer num : list) {
                        if (num != null) {
                            c1281940jM5.LJIILL.add(Long.valueOf(num.longValue()));
                        }
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setCareThreadList:");
                sb.append(c1281940jM5.LJIILL);
                DebugLog.LIZJ(StringBuilderCache.release(sb));
            }
        }
    }

    public C1281950jM6(Context context, C1281970jM8 c1281970jM8) {
        C1281970jM8 c1281970jM82;
        Context applicationContext = context.getApplicationContext();
        if (c1281970jM8 == null) {
            c1281970jM82 = C1281970jM8.LJIILIIL;
        } else {
            c1281970jM82 = c1281970jM8;
        }
        this.LJFF = c1281970jM82;
        this.LIZIZ = new C1281990jMA(applicationContext, this);
        this.LIZJ = new C1282040jMF(applicationContext, this);
        this.LIZLLL = new C1281940jM5(applicationContext, this);
        this.LJ = new C1281870jLy(this);
        if (LJII) {
            LJIILJJIL(1);
        } else {
            LJIJJ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new assist obj:");
        sb.append(this);
        sb.append(" config : ");
        sb.append(c1281970jM8);
        DebugLog.LIZJ(StringBuilderCache.release(sb));
    }
}
