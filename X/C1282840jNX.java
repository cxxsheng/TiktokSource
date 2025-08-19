package X;

import android.content.SharedPreferences;
import android.os.Process;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm6.cpu.CgroupFetcher;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.monitor.collector.PerfMonitorManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0jNX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282840jNX {
    public static boolean LJII;
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public final C1282820jNV LIZIZ;
    public final C1282850jNY LIZJ;
    public SharedPreferences LIZLLL;
    public InterfaceC1282620jNB LJ;
    public InterfaceC1282780jNR LJFF;
    public C1281950jM6 LJI;

    public C1282840jNX() {
        if (!LJII) {
            try {
                this.LJI = C1282060jMH.LIZ(ApmContext.getContext());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.apm6.cpu5.col.CpuCollectManager", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        C1282850jNY c1282850jNY = new C1282850jNY(this.LJI);
        this.LIZJ = c1282850jNY;
        this.LIZIZ = new C1282820jNV(c1282850jNY, this.LJI);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x008f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0081 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r12 = this;
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/lang/Throwable"
            java.lang.String r4 = "checkProcessState"
            java.lang.String r3 = "c.b.apm6.cpu5.col.CpuCollectManager"
            android.content.SharedPreferences r0 = r12.LIZLLL
            java.util.Map r0 = r0.getAll()
            if (r0 == 0) goto Lc3
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r11 = r0.iterator()
        L18:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto Lc3
            java.lang.Object r0 = r11.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r7 = r0.getKey()     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> Lbd
            java.lang.Object r1 = r0.getValue()     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r0 = ","
            java.lang.String[] r1 = r1.split(r0)     // Catch: java.lang.Throwable -> Lbd
            r0 = 0
            r2 = r1[r0]     // Catch: java.lang.Throwable -> Lbd
            java.io.File r10 = new java.io.File     // Catch: java.lang.Throwable -> Lbd
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r0 = "/proc/"
            r1.append(r0)     // Catch: java.lang.Throwable -> Lbd
            r1.append(r2)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r0 = "/stat"
            r1.append(r0)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lbd
            r10.<init>(r0)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r9 = ""
            r8 = 0
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L6e
            java.io.FileReader r1 = new java.io.FileReader     // Catch: java.lang.Throwable -> L6e
            java.lang.String r0 = r10.getPath()     // Catch: java.lang.Throwable -> L6e
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L6e
            r0 = 100
            r2.<init>(r1, r0)     // Catch: java.lang.Throwable -> L6e
            java.lang.String r9 = r2.readLine()     // Catch: java.lang.Throwable -> L6b
            goto L78
        L6b:
            r0 = move-exception
            r8 = r2
            goto L6f
        L6e:
            r0 = move-exception
        L6f:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> Lb6
            if (r8 == 0) goto L7b
            r8.close()     // Catch: java.lang.Throwable -> Lbd
            goto L7b
        L78:
            r2.close()     // Catch: java.lang.Throwable -> Lbd
        L7b:
            boolean r0 = r9.isEmpty()     // Catch: java.lang.Throwable -> Lbd
            if (r0 == 0) goto L8f
            android.content.SharedPreferences r0 = r12.LIZLLL     // Catch: java.lang.Throwable -> Lbd
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch: java.lang.Throwable -> Lbd
            android.content.SharedPreferences$Editor r0 = r0.remove(r7)     // Catch: java.lang.Throwable -> Lbd
            r0.apply()     // Catch: java.lang.Throwable -> Lbd
            goto L18
        L8f:
            java.lang.String r0 = " "
            java.lang.String[] r0 = r9.split(r0)     // Catch: java.lang.Throwable -> Lbd
            r2 = 1
            r1 = r0[r2]     // Catch: java.lang.Throwable -> Lbd
            int r0 = r1.length()     // Catch: java.lang.Throwable -> Lbd
            int r0 = r0 - r2
            java.lang.String r0 = r1.substring(r2, r0)     // Catch: java.lang.Throwable -> Lbd
            boolean r0 = r7.endsWith(r0)     // Catch: java.lang.Throwable -> Lbd
            if (r0 != 0) goto L18
            android.content.SharedPreferences r0 = r12.LIZLLL     // Catch: java.lang.Throwable -> Lbd
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch: java.lang.Throwable -> Lbd
            android.content.SharedPreferences$Editor r0 = r0.remove(r7)     // Catch: java.lang.Throwable -> Lbd
            r0.apply()     // Catch: java.lang.Throwable -> Lbd
            goto L18
        Lb6:
            r0 = move-exception
            if (r8 == 0) goto Lbc
            r8.close()     // Catch: java.lang.Throwable -> Lbd
        Lbc:
            throw r0     // Catch: java.lang.Throwable -> Lbd
        Lbd:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            goto L18
        Lc3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1282840jNX.LIZ():void");
    }

    public final boolean LIZIZ() {
        boolean z;
        if (this.LJ.isForeground()) {
            this.LIZLLL.edit().putString(com.bytedance.apm6.foundation.context.ApmContext.getCurrentProcessName(), Process.myPid() + Constants.ACCEPT_TIME_SEPARATOR_SP + this.LJ.isForeground()).apply();
            return true;
        }
        Map<String, ?> all = this.LIZLLL.getAll();
        if (all != null) {
            Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
            while (it.hasNext()) {
                try {
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.apm6.cpu5.col.CpuCollectManager", "isFront", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (((String) it.next().getValue()).split(Constants.ACCEPT_TIME_SEPARATOR_SP)[1].equals("true")) {
                    z = true;
                    break;
                }
            }
            z = false;
        } else {
            z = false;
        }
        CgroupFetcher.CGROUP_LEVEL cgroup_levelValueOf = CgroupFetcher.CGROUP_LEVEL.valueOf(PerfMonitorManager.getInstance().getProcCGroup(CgroupFetcher.LIZ));
        if (z || this.LJ.isForeground() || cgroup_levelValueOf == CgroupFetcher.CGROUP_LEVEL.TOP_APP || cgroup_levelValueOf == CgroupFetcher.CGROUP_LEVEL.FOREGROUND) {
            return true;
        }
        return false;
    }
}
