package X;

import android.content.Context;
import android.content.ContextWrapper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jarvis.experiencemap.config.impl.CpuConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* renamed from: X.0jMJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282080jMJ extends AbstractC1261460ip3<C1282130jMO, CpuConfig> {
    public static final C1282080jMJ LJIIJ = new C1282080jMJ();
    public C1281950jM6 LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;

    @Override // X.AbstractC1261460ip3
    public final List<String> LIZLLL() {
        return Arrays.asList("TimedOccasion");
    }

    @Override // X.InterfaceC1094870eUM
    public final List<Long> getIdList() {
        return Arrays.asList(Long.valueOf(C1282220jMX.LIZIZ), Long.valueOf(C1282220jMX.LJFF), Long.valueOf(C1282220jMX.LJJJJ));
    }

    @Override // X.AbstractC1261460ip3
    public final void LJFF() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        CpuConfig cpuConfig = (CpuConfig) this.LIZJ;
        if (cpuConfig != null) {
            Random random = new Random();
            if (cpuConfig.getSystemSamplingRate() > 0.0d && random.nextDouble() < cpuConfig.getSystemSamplingRate()) {
                z = true;
            } else {
                z = false;
            }
            this.LJ = z;
            if (cpuConfig.getThreadSamplingRate() > 0.0d && random.nextDouble() < cpuConfig.getThreadSamplingRate()) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.LJFF = z2;
            if (cpuConfig.getSchedStatSamplingRate() > 0.0d && random.nextDouble() < cpuConfig.getSchedStatSamplingRate()) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.LJI = z3;
            if (cpuConfig.getContextSwitchSamplingRate() > 0.0d && random.nextDouble() < cpuConfig.getContextSwitchSamplingRate()) {
                z4 = true;
            } else {
                z4 = false;
            }
            this.LJII = z4;
            if (cpuConfig.getPowerSamplingRate() > 0.0d && random.nextDouble() < cpuConfig.getPowerSamplingRate()) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.LJIIIIZZ = z5;
            if (cpuConfig.getPageFaultSamplingRate() > 0.0d && random.nextDouble() < cpuConfig.getPageFaultSamplingRate()) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.LJIIIZ = z6;
        }
        if (this.LIZLLL == null) {
            C1281970jM8 c1281970jM8 = new C1281970jM8();
            c1281970jM8.LIZJ = true;
            if (this.LJ) {
                c1281970jM8.LJII = true;
            }
            if (this.LJFF) {
                c1281970jM8.LJFF = true;
            } else {
                c1281970jM8.LJFF = true;
                c1281970jM8.LJI = true;
            }
            final Context contextLIZ = C1260390inK.LIZ();
            if (contextLIZ.getApplicationContext() == null) {
                contextLIZ = new ContextWrapper(contextLIZ) { // from class: X.0jMP
                    @Override // android.content.ContextWrapper, android.content.Context
                    public final Context getApplicationContext() {
                        return contextLIZ;
                    }
                };
            }
            C1281950jM6 c1281950jM6LIZIZ = C1282060jMH.LIZIZ(contextLIZ, c1281970jM8);
            if (!this.LJFF) {
                c1281950jM6LIZIZ.LJIJJLI(Arrays.asList(Integer.valueOf(C0H7P.LIZ)));
            }
            this.LIZLLL = c1281950jM6LIZIZ;
        }
        this.LIZLLL.start();
    }

    @Override // X.AbstractC1261460ip3
    public final /* bridge */ /* synthetic */ C1261580ipF LIZ(AbstractC1261590ipG abstractC1261590ipG) {
        return null;
    }

    @Override // X.AbstractC1261460ip3
    public final List LIZIZ(AbstractC1261590ipG abstractC1261590ipG) {
        C1282130jMO c1282130jMO = (C1282130jMO) abstractC1261590ipG;
        ArrayList arrayList = new ArrayList();
        C1282090jMK c1282090jMK = c1282130jMO.LIZIZ;
        if (c1282090jMK != null) {
            arrayList.add(new C1261580ipF(C1282220jMX.LIZIZ, c1282130jMO.LIZ, c1282090jMK, (Map<String, String>) null));
        }
        C1282110jMM c1282110jMM = c1282130jMO.LIZJ;
        if (c1282110jMM != null) {
            arrayList.add(new C1261580ipF(C1282220jMX.LJFF, c1282130jMO.LIZ, c1282110jMM, (Map<String, String>) null));
        }
        C1282100jML c1282100jML = c1282130jMO.LIZLLL;
        if (c1282100jML != null) {
            arrayList.add(new C1261580ipF(C1282220jMX.LJJJJ, c1282130jMO.LIZ, c1282100jML, (Map<String, String>) null));
        }
        return arrayList;
    }

    @Override // X.AbstractC1261460ip3
    public final AbstractC1261590ipG LJ(long j) throws IOException {
        C1281930jM4 c1281930jM4;
        C1281930jM4 c1281930jM42;
        C1282120jMN[] c1282120jMNArr;
        C1282110jMM c1282110jMM;
        C1282100jML c1282100jML;
        String line;
        List<C1282000jMB> listLJ;
        C1281950jM6 c1281950jM6 = this.LIZLLL;
        if (c1281950jM6 != null) {
            c1281950jM6.LJIIJJI();
            C1282130jMO c1282130jMO = new C1282130jMO();
            C1281940jM5 c1281940jM5 = this.LIZLLL.LIZLLL;
            if (!c1281940jM5.LIZ.getConfig().LIZIZ && !c1281940jM5.LIZ.getConfig().LIZJ) {
                c1281930jM4 = null;
            } else {
                c1281930jM4 = c1281940jM5.LJIIJ;
            }
            C1281950jM6 c1281950jM62 = this.LIZLLL;
            int i = C0H7P.LIZ;
            C1281940jM5 c1281940jM52 = c1281950jM62.LIZLLL;
            if ((c1281940jM52.LIZ.getConfig().LIZIZ && c1281940jM52.LIZ.getConfig().LJ) || (c1281940jM52.LIZ.getConfig().LIZJ && c1281940jM52.LIZ.getConfig().LJFF)) {
                c1281930jM42 = (C1281930jM4) ((HashMap) c1281940jM52.LJIIL).get(Long.valueOf(i));
            } else {
                c1281930jM42 = null;
            }
            c1282130jMO.LIZ = j;
            C1282090jMK c1282090jMK = new C1282090jMK();
            c1282090jMK.LIZ = j;
            c1282090jMK.LIZIZ = this.LIZLLL.LJIIL();
            c1282090jMK.LIZJ = this.LIZLLL.LJI();
            c1282090jMK.LIZLLL = this.LIZLLL.LJIJI(i);
            if (c1281930jM4 != null) {
                c1282090jMK.LJ = c1281930jM4.LJII;
            }
            if (c1281930jM42 != null) {
                c1282090jMK.LJFF = c1281930jM42.LJII;
                c1282090jMK.LJI = c1281930jM42.LJIIIZ;
                c1282090jMK.LJII = c1281930jM42.LIZJ;
                c1282090jMK.LJIIIIZZ = c1281930jM42.LJIIJ;
            }
            if (this.LJFF && (listLJ = this.LIZLLL.LJ(20)) != null) {
                c1282120jMNArr = new C1282120jMN[listLJ.size()];
                for (int i2 = 0; i2 < listLJ.size(); i2++) {
                    C1282000jMB c1282000jMB = listLJ.get(i2);
                    C1282120jMN c1282120jMN = new C1282120jMN();
                    c1282120jMN.LIZ = c1282000jMB.LIZIZ;
                    c1282120jMN.LIZIZ = c1282000jMB.LIZ;
                    c1282120jMN.LIZJ = c1282000jMB.LJIILJJIL;
                    c1282120jMN.LIZLLL = c1282000jMB.LJII;
                    c1282120jMN.LJ = c1282000jMB.LJIIIZ;
                    c1282120jMN.LJFF = c1282000jMB.LIZLLL;
                    c1282120jMN.LJI = c1282000jMB.LJFF;
                    c1282120jMN.LJII = c1282000jMB.LIZJ;
                    c1282120jMN.LJIIIIZZ = c1282000jMB.LJIIJ;
                    c1282120jMN.LJIIIZ = c1282000jMB.LJIIJJI;
                    c1282120jMNArr[i2] = c1282120jMN;
                }
            } else {
                c1282120jMNArr = null;
            }
            c1282090jMK.LJIIL = c1282120jMNArr;
            if (this.LJI) {
                String str = C0H8U.LIZ;
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(new File(C0H8U.LIZIZ))));
                    try {
                        line = bufferedReader.readLine();
                        bufferedReader.close();
                    } catch (Throwable th) {
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.ja.exp9.ut.ProcFileUtils", "readSchedStat", "java/lang/Throwable", ProfileManager.VERSION);
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                try {
                                    bufferedReader.close();
                                    throw th2;
                                } catch (Throwable th3) {
                                    CatcherTrace.reportThrowable(th3, "c.b.ja.exp9.ut.ProcFileUtils", "readSchedStat", "java/lang/Throwable", ProfileManager.VERSION);
                                    th.addSuppressed(th3);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th4) {
                            bufferedReader.close();
                            throw th4;
                        }
                    }
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ja.exp9.ut.ProcFileUtils", "readSchedStat", "java/io/IOException", ProfileManager.VERSION);
                    C1261240ioh.LIZIZ("read proc schedstat failed!", e.getMessage());
                    line = null;
                }
                c1282090jMK.LJIIJJI = line;
            }
            if (this.LJII) {
                String str2 = C0H8U.LIZ;
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream(new File(C0H8U.LIZ))));
                    String str3 = null;
                    String str4 = null;
                    while (true) {
                        try {
                            String line2 = bufferedReader2.readLine();
                            if (line2 == null) {
                                break;
                            }
                            str3 = str4;
                            str4 = line2;
                        } catch (Throwable th5) {
                            try {
                                CatcherTrace.reportThrowable(th5, "c.b.ja.exp9.ut.ProcFileUtils", "readContextSwitch", "java/lang/Throwable", ProfileManager.VERSION);
                                try {
                                    throw th5;
                                } catch (Throwable th6) {
                                    try {
                                        bufferedReader2.close();
                                        throw th6;
                                    } catch (Throwable th7) {
                                        CatcherTrace.reportThrowable(th7, "c.b.ja.exp9.ut.ProcFileUtils", "readContextSwitch", "java/lang/Throwable", ProfileManager.VERSION);
                                        th5.addSuppressed(th7);
                                        throw th6;
                                    }
                                }
                            } catch (Throwable th8) {
                                bufferedReader2.close();
                                throw th8;
                            }
                        }
                    }
                    if (str3 != null && str3.startsWith("voluntary")) {
                        c1282090jMK.LJIIIZ = Long.parseLong(str3.substring(24).trim());
                    }
                    if (str4 != null && str4.startsWith("nonvoluntary")) {
                        c1282090jMK.LJIIJ = Long.parseLong(str4.substring(27).trim());
                    }
                    bufferedReader2.close();
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ja.exp9.ut.ProcFileUtils", "readContextSwitch", "java/lang/Exception", ProfileManager.VERSION);
                    C1261240ioh.LIZIZ("read proc status failed!", e2.getMessage());
                }
            }
            c1282130jMO.LIZIZ = c1282090jMK;
            if (this.LJIIIZ) {
                c1282110jMM = new C1282110jMM();
                c1282110jMM.LIZ = j;
                if (c1281930jM4 != null) {
                    c1282110jMM.LIZIZ = c1281930jM4.LIZLLL;
                    c1282110jMM.LIZJ = c1281930jM4.LJFF;
                }
                if (c1281930jM42 != null) {
                    c1282110jMM.LIZLLL = c1281930jM42.LIZLLL;
                    c1282110jMM.LJ = c1281930jM42.LJFF;
                }
            } else {
                c1282110jMM = null;
            }
            c1282130jMO.LIZJ = c1282110jMM;
            try {
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.ja.exp9.mon.cap.cpu5.CpuCapture", "getPowerInfo", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (this.LJIIIIZZ) {
                c1282100jML = new C1282100jML();
                c1282100jML.LIZ = j;
                C1281950jM6 c1281950jM63 = this.LIZLLL;
                c1282100jML.LIZIZ = c1281950jM63.LIZIZ.LIZLLL;
                c1282100jML.LIZJ = c1281950jM63.LIZJ();
                c1282100jML.LIZLLL = this.LIZLLL.getBatteryLevel();
                C1281950jM6 c1281950jM64 = this.LIZLLL;
                c1282100jML.LJ = c1281950jM64.LIZIZ.LJFF;
                c1282100jML.LJFF = c1281950jM64.LJIILLIIL();
            } else {
                c1282100jML = null;
            }
            c1282130jMO.LIZLLL = c1282100jML;
            return c1282130jMO;
        }
        return null;
    }
}
