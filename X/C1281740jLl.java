package X;

import Y.ARunnableS363S0100000_27;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Debug;
import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0jLl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1281740jLl {
    public static final String[] LJIIJJI = {"KSThread", "XYThread", "vdp:vidtask:m"};
    public static final String[] LJIIL = {"MediaLoad", "com.video.mdl.network_manager", "com.video.mdl.network_session"};
    public static ArrayList<String> LJIILIIL;
    public Context LIZ;
    public int LIZIZ = 60;
    public int LIZJ;
    public long LIZLLL;
    public long LJ;
    public C1281780jLp LJFF;
    public C1281770jLo LJI;
    public C1281760jLn LJII;
    public C1281790jLq LJIIIIZZ;
    public ArrayList<C1281810jLs> LJIIIZ;
    public C1281720jLj LJIIJ;

    public static C1281740jLl LJ() {
        return C469180ILh.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final Map<String, Object> LJFF() {
        HashMap map = new HashMap();
        synchronized (this) {
            C1281780jLp c1281780jLp = this.LJFF;
            if (c1281780jLp != null && c1281780jLp.LIZIZ > 0) {
                map.putAll(c1281780jLp.LIZ());
            }
            C1281770jLo c1281770jLo = this.LJI;
            if (c1281770jLo != null) {
                Map mapLIZ = c1281770jLo.LIZ();
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getMetricsLog: ");
                    sb.append(mapLIZ);
                    TTVideoEngineLog.d("PlayerMetrics", StringBuilderCache.release(sb));
                }
                if (((HashMap) mapLIZ).size() > 0) {
                    map.putAll(mapLIZ);
                }
            }
            C1281720jLj c1281720jLj = this.LJIIJ;
            if (c1281720jLj != null) {
                HashMap map2 = new HashMap(c1281720jLj.LIZ);
                if (map2.size() > 0) {
                    map.putAll(map2);
                }
            }
        }
        return map;
    }

    public final void LIZJ() {
        ArrayList<C1281810jLs> arrayList;
        ArrayList<C1281810jLs> arrayList2 = this.LJIIIZ;
        if (arrayList2 != null && !arrayList2.isEmpty() && this.LJIIIZ.size() > 5) {
            C1281780jLp c1281780jLp = this.LJFF;
            if (c1281780jLp != null && (arrayList = this.LJIIIZ) != null) {
                c1281780jLp.LIZ = 0;
                c1281780jLp.LIZIZ = 0;
                c1281780jLp.LIZJ = 0;
                Iterator<C1281810jLs> it = arrayList.iterator();
                int i = 0;
                int iAbs = 0;
                while (it.hasNext()) {
                    C1281810jLs next = it.next();
                    if (i > 0) {
                        iAbs = Math.abs(i - next.LIZ);
                    }
                    C1281780jLp c1281780jLp2 = this.LJFF;
                    if (iAbs > c1281780jLp2.LIZ) {
                        c1281780jLp2.LIZ = iAbs;
                    }
                    if (iAbs > 1) {
                        c1281780jLp2.LIZJ++;
                    }
                    i = next.LIZ;
                }
                if (this.LJIIIZ.size() > 1) {
                    C1281810jLs c1281810jLs = this.LJIIIZ.get(0);
                    ArrayList<C1281810jLs> arrayList3 = this.LJIIIZ;
                    this.LJFF.LIZIZ = c1281810jLs.LIZ - arrayList3.get(arrayList3.size() - 1).LIZ;
                }
            }
            TTVideoEngineLog.d("PlayerMetrics", "startDiagnose");
            this.LJIIIZ.remove(0);
        }
    }

    public final void LIZIZ() {
        C1281770jLo c1281770jLo;
        C1281770jLo c1281770jLo2;
        C1281720jLj c1281720jLj;
        TTVideoEngineLog.d("PlayerMetrics", "start collectMetrics");
        C1281810jLs c1281810jLs = new C1281810jLs();
        if ((this.LIZJ & 1) > 0 && (c1281720jLj = this.LJIIJ) != null) {
            C1C7B.LIZ(new ARunnableS363S0100000_27(c1281720jLj, 94), false);
        }
        if ((this.LIZJ & 2) > 0 && (c1281770jLo2 = this.LJI) != null && c1281770jLo2.LIZJ > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int iLIZ = C2371431Hla.LIZ(this.LIZ);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            C1281770jLo c1281770jLo3 = this.LJI;
            int i = c1281770jLo3.LIZ;
            if (i > 0) {
                c1281770jLo3.LIZIZ = iLIZ - i;
            } else {
                c1281770jLo3.LIZIZ = 0;
            }
            c1281770jLo3.LIZ = iLIZ;
            c1281810jLs.LIZ = iLIZ;
            long j = jCurrentTimeMillis2 - c1281770jLo3.LIZJ;
            c1281810jLs.LIZIZ = j;
            c1281770jLo3.LIZLLL = j;
            c1281770jLo3.LIZJ = jCurrentTimeMillis2;
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("METRICS_ABILITY_POWER ");
                sb.append(this.LJI.LIZ);
                sb.append(" costTime: ");
                sb.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
                sb.append(" powertime: ");
                sb.append(c1281810jLs.LIZIZ);
                TTVideoEngineLog.d("PlayerMetrics", StringBuilderCache.release(sb));
            }
        }
        if ((this.LIZJ & 16) > 0) {
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
            Debug.getMemoryInfo(memoryInfo);
            int totalPss = memoryInfo.getTotalPss() / 1024;
            long jCurrentTimeMillis4 = System.currentTimeMillis();
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("METRICS_ABILITY_MEMORY ");
                sb2.append(totalPss);
                sb2.append(" costTime: ");
                sb2.append(jCurrentTimeMillis4 - jCurrentTimeMillis3);
                TTVideoEngineLog.d("PlayerMetrics", StringBuilderCache.release(sb2));
            }
        }
        if ((this.LIZJ & 4) > 0 && (c1281770jLo = this.LJI) != null) {
            if (c1281770jLo.LJ > 0) {
                long jCurrentTimeMillis5 = System.currentTimeMillis();
                c1281770jLo.LJFF += jCurrentTimeMillis5 - c1281770jLo.LJ;
                c1281770jLo.LJ = jCurrentTimeMillis5;
            }
            C1281770jLo c1281770jLo4 = this.LJI;
            if (c1281770jLo4.LJI > 0) {
                long jCurrentTimeMillis6 = System.currentTimeMillis();
                c1281770jLo4.LJII += jCurrentTimeMillis6 - c1281770jLo4.LJI;
                c1281770jLo4.LJI = jCurrentTimeMillis6;
            }
        }
        if ((this.LIZJ & 256) > 0) {
            synchronized (this) {
                ArrayList<C1281810jLs> arrayList = this.LJIIIZ;
                if (arrayList != null) {
                    arrayList.add(c1281810jLs);
                }
                LIZJ();
            }
        }
    }

    public final void LIZ(String str) {
        C1281720jLj c1281720jLj;
        int i = this.LIZJ;
        if ((i & 1) <= 0 || (i & 32) <= 0 || (c1281720jLj = this.LJIIJ) == null) {
            return;
        }
        c1281720jLj.getClass();
        if (!TextUtils.isEmpty(str) && c1281720jLj.LIZJ != null) {
            String[] strArrSplit = str.split("=|;");
            c1281720jLj.LIZJ.clear();
            c1281720jLj.LIZLLL.clear();
            for (int i2 = 0; i2 < strArrSplit.length - 1; i2 += 2) {
                C1281730jLk c1281730jLk = new C1281730jLk();
                c1281730jLk.LJIIIIZZ = 1;
                c1281730jLk.LIZ = strArrSplit[i2];
                int i3 = i2 + 1;
                c1281730jLk.LIZIZ = strArrSplit[i3];
                c1281720jLj.LIZJ.add(c1281730jLk);
                if (C1281720jLj.LJII) {
                    try {
                        c1281720jLj.LIZLLL.add(Integer.valueOf(Integer.parseInt(strArrSplit[i3])));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.tt.pla11.thr1", "refsinthr12", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v49, types: [X.0jLn, android.os.PowerManager$OnThermalStatusChangedListener] */
    public final void LJI(Context context) {
        Context context2;
        boolean z;
        if (this.LIZJ == 0) {
            return;
        }
        if (this.LIZ == null) {
            this.LIZ = context.getApplicationContext();
        }
        if ((this.LIZJ & 2) > 0) {
            if (this.LJI == null) {
                this.LJI = new C1281770jLo();
            }
            Context context3 = this.LIZ;
            if (context3 != null && this.LJIIIIZZ == null) {
                C1281790jLq c1281790jLq = new C1281790jLq(context3);
                this.LJIIIIZZ = c1281790jLq;
                c1281790jLq.LIZIZ = new C1281800jLr(this);
                if (c1281790jLq.LIZ != null) {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
                    intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
                    Intent intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context3, c1281790jLq.LIZ, intentFilter);
                    if (intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver != null) {
                        int intExtra = intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("plugged", -1);
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("BatteryListener state: ");
                            sb.append(intExtra);
                            TTVideoEngineLog.i("BatteryListener", StringBuilderCache.release(sb));
                        }
                        if (intExtra == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c1281790jLq.LIZJ = z;
                    }
                }
                if (!this.LJIIIIZZ.LIZJ) {
                    TTVideoEngineLog.i("PlayerMetrics", "getInitialCharging");
                    this.LJI.LIZJ = System.currentTimeMillis();
                    this.LJI.LIZ = C2371431Hla.LIZ(this.LIZ);
                    this.LJI.getClass();
                }
            }
        }
        if ((this.LIZJ & 4) > 0 && (context2 = this.LIZ) != null && this.LJII == null && Build.VERSION.SDK_INT >= 29) {
            try {
                final PowerManager powerManager = (PowerManager) context2.getSystemService("power");
                if (powerManager != 0) {
                    TTVideoEngineLog.i("PlayerMetrics", "start thermal");
                    ?? r0 = new PowerManager.OnThermalStatusChangedListener(powerManager) { // from class: X.0jLn
                        /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
                        /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
                        /* JADX WARN: Removed duplicated region for block: B:18:0x0057  */
                        /* JADX WARN: Removed duplicated region for block: B:24:0x0075  */
                        @Override // android.os.PowerManager.OnThermalStatusChangedListener
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onThermalStatusChanged(int r11) {
                            /*
                                r10 = this;
                                X.0jLl r0 = r10.a
                                X.0jLo r0 = r0.LJI
                                if (r0 != 0) goto L7
                                return
                            L7:
                                boolean r0 = com.ss.ttvideoengine.utils.TTVideoEngineLog.disableStringBuilderOptimize()
                                if (r0 == 0) goto L22
                                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                java.lang.String r0 = "onThermalStatusChanged "
                                r1.append(r0)
                                r1.append(r11)
                                java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                java.lang.String r0 = "PlayerMetrics"
                                com.ss.ttvideoengine.utils.TTVideoEngineLog.i(r0, r1)
                            L22:
                                X.0jLl r0 = r10.a
                                X.0jLo r9 = r0.LJI
                                r3 = 0
                                if (r9 == 0) goto L72
                                r0 = 4
                                if (r11 != r0) goto L5a
                                long r0 = java.lang.System.currentTimeMillis()
                                r9.LJ = r0
                            L33:
                                X.0jLl r0 = r10.a
                                X.0jLo r9 = r0.LJI
                                long r1 = r9.LJI
                                int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                                if (r0 <= 0) goto L57
                                long r5 = r9.LJII
                                long r7 = java.lang.System.currentTimeMillis()
                                X.0jLl r0 = r10.a
                                X.0jLo r2 = r0.LJI
                                long r0 = r2.LJI
                                long r7 = r7 - r0
                                long r5 = r5 + r7
                                r9.LJII = r5
                                r2.LJI = r3
                            L4f:
                                X.0jLl r0 = r10.a
                                X.0jLo r0 = r0.LJI
                                r0.getClass()
                                return
                            L57:
                                r9.LJI = r3
                                goto L4f
                            L5a:
                                long r1 = r9.LJ
                                int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                                if (r0 <= 0) goto L80
                                long r5 = r9.LJFF
                                long r7 = java.lang.System.currentTimeMillis()
                                X.0jLl r0 = r10.a
                                X.0jLo r2 = r0.LJI
                                long r0 = r2.LJ
                                long r7 = r7 - r0
                                long r5 = r5 + r7
                                r9.LJFF = r5
                                r2.LJ = r3
                            L72:
                                r0 = 5
                                if (r11 != r0) goto L33
                                X.0jLl r0 = r10.a
                                X.0jLo r2 = r0.LJI
                                long r0 = java.lang.System.currentTimeMillis()
                                r2.LJI = r0
                                goto L4f
                            L80:
                                r9.LJ = r3
                                goto L72
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1281760jLn.onThermalStatusChanged(int):void");
                        }
                    };
                    this.LJII = r0;
                    powerManager.addThermalStatusListener(r0);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.pla11.pla48", "stthe3", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("thermalError: ");
                sb2.append(e);
                TTVideoEngineLog.i("PlayerMetrics", StringBuilderCache.release(sb2));
            }
        }
        if ((this.LIZJ & 1) > 0) {
            if (LJIILIIL == null) {
                LJIILIIL = new ArrayList<>();
                if ((this.LIZJ & 64) > 0) {
                    int i = 0;
                    while (true) {
                        String[] strArr = LJIIL;
                        if (i >= strArr.length) {
                            break;
                        }
                        LJIILIIL.add(strArr[i]);
                        i++;
                    }
                }
                if ((this.LIZJ & 128) > 0) {
                    int i2 = 0;
                    while (true) {
                        String[] strArr2 = LJIIJJI;
                        if (i2 >= strArr2.length) {
                            break;
                        }
                        LJIILIIL.add(strArr2[i2]);
                        i2++;
                    }
                }
            }
            if (this.LJIIJ == null) {
                C1281720jLj c1281720jLj = new C1281720jLj();
                this.LJIIJ = c1281720jLj;
                ArrayList<String> arrayList = LJIILIIL;
                if (arrayList != null) {
                    c1281720jLj.LIZIZ = new CopyOnWriteArrayList<>();
                    c1281720jLj.LIZJ = new CopyOnWriteArrayList<>();
                    c1281720jLj.LIZLLL = new CopyOnWriteArrayList<>();
                    C1281730jLk c1281730jLk = new C1281730jLk();
                    c1281730jLk.LIZ = "proc";
                    c1281730jLk.LJIIIIZZ = 1;
                    c1281720jLj.LJ = c1281730jLk;
                    C1281730jLk c1281730jLk2 = new C1281730jLk();
                    c1281730jLk2.LIZ = "self";
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(Process.myPid());
                    sb3.append("");
                    c1281730jLk2.LIZIZ = StringBuilderCache.release(sb3);
                    c1281730jLk2.LJIIIIZZ = 1;
                    c1281720jLj.LIZIZ.add(c1281730jLk2);
                    int i3 = 0;
                    while (i3 < arrayList.size()) {
                        String str = arrayList.get(i3);
                        i3++;
                        C1281730jLk c1281730jLk3 = new C1281730jLk();
                        c1281730jLk3.LIZ = str;
                        if (str != null && str.equals("MediaLoad")) {
                            c1281730jLk3.LJIIIIZZ = 2;
                        } else {
                            c1281730jLk3.LJIIIIZZ = 1;
                        }
                        c1281720jLj.LIZIZ.add(c1281730jLk3);
                    }
                }
                C1281720jLj c1281720jLj2 = this.LJIIJ;
                c1281720jLj2.getClass();
                C1C7B.LIZ(new ARunnableS363S0100000_27(c1281720jLj2, 93), false);
            }
        }
        synchronized (this) {
            if (this.LJFF == null) {
                this.LJFF = new C1281780jLp();
            }
            if (this.LJIIIZ == null) {
                this.LJIIIZ = new ArrayList<>();
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.LJ;
        if (j == 0) {
            this.LIZLLL = 0L;
        } else {
            this.LIZLLL += (jCurrentTimeMillis - j) / 1000;
        }
        this.LJ = jCurrentTimeMillis;
        int i4 = this.LIZIZ;
        if (i4 > 0 && this.LIZLLL >= i4) {
            this.LIZLLL = 0L;
            LIZIZ();
        }
    }
}
