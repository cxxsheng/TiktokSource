package X;

import android.content.Context;
import com.bytedance.crash.general.AppInfo;
import com.bytedance.crash.general.HardwareInfo;
import com.bytedance.crash.general.RomInfo;
import java.io.File;
import org.json.JSONObject;

/* renamed from: X.0ivi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265590ivi {
    public static C1265590ivi LJFF;
    public final File LIZ;
    public final Context LIZIZ;
    public AppInfo LIZJ;
    public RomInfo LIZLLL;
    public HardwareInfo LJ;

    public final AppInfo LIZIZ() {
        if (this.LIZJ == null) {
            synchronized (this) {
                if (this.LIZJ == null) {
                    this.LIZJ = AppInfo.get(this.LIZIZ, this.LIZ);
                }
            }
        }
        return this.LIZJ;
    }

    public static C1265590ivi LIZ() {
        if (LJFF == null) {
            synchronized (C1265590ivi.class) {
                if (LJFF == null) {
                    Context contextLJ = C1264990iuk.LJ();
                    File fileLJFF = C1264990iuk.LJFF();
                    if (contextLJ != null && fileLJFF != null) {
                        LJFF = new C1265590ivi(contextLJ, fileLJFF);
                    }
                }
            }
        }
        return LJFF;
    }

    public static long LIZJ() {
        C1265590ivi c1265590iviLIZ = LIZ();
        if (c1265590iviLIZ != null) {
            if (c1265590iviLIZ.LJ == null) {
                synchronized (c1265590iviLIZ) {
                    if (c1265590iviLIZ.LJ == null) {
                        c1265590iviLIZ.LJ = HardwareInfo.get(c1265590iviLIZ.LIZIZ, c1265590iviLIZ.LIZ);
                    }
                }
            }
            return c1265590iviLIZ.LJ.getJiffy();
        }
        return -1L;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:9|(1:18)(2:17|19)|3|4|14) */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x002a, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002b, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.b.cr.gen.RomInfoHelper", "checkRoot", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJ() {
        /*
            java.lang.String r0 = "/data/local/su"
            java.lang.String r1 = "/data/local/bin/su"
            java.lang.String r2 = "/data/local/xbin/su"
            java.lang.String r3 = "/system/xbin/su"
            java.lang.String r4 = "/system/bin/su"
            java.lang.String r5 = "/system/bin/.ext/su"
            java.lang.String r6 = "/system/bin/failsafe/su"
            java.lang.String r7 = "/system/sd/xbin/su"
            java.lang.String r8 = "/system/usr/we-need-root/su"
            java.lang.String r9 = "/sbin/su"
            java.lang.String r10 = "/su/bin/su"
            java.lang.String[] r7 = new java.lang.String[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10}
            r6 = 0
            r5 = 0
        L1c:
            r1 = r7[r5]
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> L2a
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L2a
            boolean r0 = r0.exists()     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto L36
            goto L3d
        L2a:
            r4 = move-exception
            java.lang.String r3 = "c.b.cr.gen.RomInfoHelper"
            java.lang.String r2 = "checkRoot"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L36:
            int r5 = r5 + 1
            r0 = 11
            if (r5 >= r0) goto L3e
            goto L1c
        L3d:
            r6 = 1
        L3e:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1265590ivi.LJ():boolean");
    }

    public static long LIZLLL(long j) {
        C1265590ivi c1265590iviLIZ = LIZ();
        if (c1265590iviLIZ != null) {
            if (j == 0) {
                return c1265590iviLIZ.LIZIZ().mLastUpdateTime;
            }
            AppInfo appInfoFindAppInfo = AppInfo.findAppInfo(c1265590iviLIZ.LIZ, j);
            if (appInfoFindAppInfo != null) {
                return appInfoFindAppInfo.mLastUpdateTime;
            }
        }
        return 0L;
    }

    public C1265590ivi(Context context, File file) {
        this.LIZ = C1265480ivX.LIZIZ(file, "general");
        this.LIZIZ = context;
    }

    public static void LJFF(long j, JSONObject jSONObject) {
        AppInfo appInfoFindAppInfo;
        C1265590ivi c1265590iviLIZ = LIZ();
        if (c1265590iviLIZ != null) {
            AppInfo appInfoLIZIZ = c1265590iviLIZ.LIZIZ();
            if (j > 0 && j < appInfoLIZIZ.mLastUpdateTime && (appInfoFindAppInfo = AppInfo.findAppInfo(c1265590iviLIZ.LIZ, j)) != null) {
                appInfoLIZIZ = appInfoFindAppInfo;
            }
            appInfoLIZIZ.putTo(jSONObject);
        }
    }
}
