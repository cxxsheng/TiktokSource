package X;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0iuw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265110iuw {
    public static long LIZ = -1;
    public static ActivityManager.ProcessErrorStateInfo LIZIZ;

    /* JADX WARN: Removed duplicated region for block: B:23:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ() {
        /*
            android.app.Application r1 = X.C1264990iuk.LIZJ()
            java.lang.String r0 = "activity"
            java.lang.Object r7 = r1.getSystemService(r0)
            android.app.ActivityManager r7 = (android.app.ActivityManager) r7
            r11 = 0
            if (r7 != 0) goto L10
            return r11
        L10:
            int r0 = android.os.Process.myPid()
            r2 = 101303(0x18bb7, float:1.41956E-40)
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r7)
            if (r1 != 0) goto L8f
            java.lang.Object[] r8 = new java.lang.Object[r11]
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r7, r8)
            if (r1 != 0) goto L8f
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r1 = "()Ljava/util/List;"
            r10.<init>(r11, r1)
            r1 = 1523884029(0x5ad49ffd, float:2.9924302E16)
            r10.setHashTokenValue(r1)
            r10.psm = r11
            r4 = 101303(0x18bb7, float:1.41956E-40)
            java.lang.String r5 = "android/app/ActivityManager"
            java.lang.String r6 = "getRunningAppProcesses"
            java.lang.String r9 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r2 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r1 = r2.isIntercept()
            if (r1 == 0) goto L77
            java.lang.String r5 = "android/app/ActivityManager"
            java.lang.String r6 = "getRunningAppProcesses"
            java.lang.Object r9 = r2.getReturnValue()
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r1 = r2.getReturnValue()
            java.util.List r1 = (java.util.List) r1
        L5d:
            r4 = 1
            if (r1 == 0) goto L94
            java.util.Iterator r2 = r1.iterator()
        L64:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L94
            java.lang.Object r1 = r2.next()
            android.app.ActivityManager$RunningAppProcessInfo r1 = (android.app.ActivityManager.RunningAppProcessInfo) r1
            if (r1 == 0) goto L64
            int r1 = r1.pid
            if (r1 != r0) goto L64
            return r11
        L77:
            java.util.List r1 = r7.getRunningAppProcesses()
            java.lang.String r14 = "android/app/ActivityManager"
            java.lang.String r15 = "getRunningAppProcesses"
            r20 = 1
            r12 = r3
            r13 = r4
            r16 = r7
            r17 = r8
            r18 = r1
            r19 = r10
            r12.postInvoke(r13, r14, r15, r16, r17, r18, r19, r20)
            goto L5d
        L8f:
            java.util.List r1 = r7.getRunningAppProcesses()
            goto L5d
        L94:
            java.util.List r1 = r7.getProcessesInErrorState()
            if (r1 == 0) goto Lb5
            java.util.Iterator r3 = r1.iterator()
        L9e:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto Lb5
            java.lang.Object r2 = r3.next()
            android.app.ActivityManager$ProcessErrorStateInfo r2 = (android.app.ActivityManager.ProcessErrorStateInfo) r2
            if (r2 == 0) goto L9e
            int r1 = r2.pid
            if (r1 != r0) goto L9e
            int r0 = r2.condition
            if (r0 != r4) goto Lb5
            return r11
        Lb5:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1265110iuw.LIZIZ():boolean");
    }

    public static void LIZJ(Throwable th) {
        C1263980it7.LJ("NPTH_ANR_ERROR", th);
    }

    public static String LIZ(Context context) {
        ActivityManager.ProcessErrorStateInfo next;
        ActivityManager.ProcessErrorStateInfo processErrorStateInfo;
        if (SystemClock.uptimeMillis() - LIZ < 5000) {
            System.out.println("get_anr_info_is_time_out");
        } else {
            try {
                ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                if (activityManager != null) {
                    int i = 0;
                    loop0: while (i < 150) {
                        List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
                        if (processesInErrorState != null) {
                            Iterator<ActivityManager.ProcessErrorStateInfo> it = processesInErrorState.iterator();
                            while (it.hasNext()) {
                                next = it.next();
                                if (next.condition == 2) {
                                    break loop0;
                                }
                            }
                        }
                        i++;
                        if (150 == i) {
                            break;
                        }
                        SystemClock.sleep(600L);
                    }
                    System.out.println("get_anr_info_times_out");
                    next = null;
                    if (next != null && Process.myPid() == next.pid) {
                        processErrorStateInfo = LIZIZ;
                        if (processErrorStateInfo == null && C1265260ivB.LJFF(processErrorStateInfo, next)) {
                            LIZ = SystemClock.uptimeMillis();
                            return null;
                        }
                        LIZIZ = next;
                        LIZ = SystemClock.uptimeMillis();
                        return C1265260ivB.LIZLLL(next);
                    }
                } else {
                    next = null;
                    if (next != null) {
                        processErrorStateInfo = LIZIZ;
                        if (processErrorStateInfo == null) {
                        }
                        LIZIZ = next;
                        LIZ = SystemClock.uptimeMillis();
                        return C1265260ivB.LIZLLL(next);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.anr1.ANRUtils", "getNewCurrentProcessANRInfo", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }
}
