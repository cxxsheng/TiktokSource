package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.xiaomi.clientreport.data.Config;
import java.io.File;
import java.util.Map;

/* renamed from: X.0ivD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265280ivD {
    public static String LIZ = "none";
    public static String LIZIZ = "0";
    public static String LIZJ = "disable";
    public static String LIZLLL;
    public static String LJ;
    public static String LJFF;
    public static String LJI;
    public static boolean LJII;
    public static File LJIIIIZZ;
    public static File LJIIIZ;
    public static C1265750ivy LJIIJ;

    public static boolean LIZ() {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.coredump.CoredumpAdapter", "checkCoredumpEnable", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (C1264610iu8.LIZIZ()) {
            LJII("1#all#all#null#lib#SIG#0#0#7#");
            return true;
        }
        C1265750ivy c1265750ivy = LJIIJ;
        if (c1265750ivy != null && c1265750ivy.LIZ) {
            LJII(c1265750ivy.LIZIZ);
            return true;
        }
        LIZJ = "config init exception";
        return false;
    }

    public static String LIZIZ() {
        try {
            Long lValueOf = Long.valueOf(Long.parseLong(LIZIZ.trim()));
            if (lValueOf.longValue() >= Config.DEFAULT_MAX_FILE_LENGTH) {
                Long lValueOf2 = Long.valueOf(lValueOf.longValue() / Config.DEFAULT_MAX_FILE_LENGTH);
                new StringBuilder();
                return O.C(lValueOf2.toString(), "MB");
            }
            new StringBuilder();
            return O.C(lValueOf.toString(), "KB");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.coredump.CoredumpAdapter", "getDumpSize", "java/lang/Throwable", ProfileManager.VERSION);
            return "0";
        }
    }

    public static String LIZJ() {
        try {
            long j = Long.parseLong(LIZIZ.trim());
            if (j < Config.DEFAULT_MAX_FILE_LENGTH) {
                return "size < 1MB";
            }
            long j2 = j / Config.DEFAULT_MAX_FILE_LENGTH;
            if (j2 <= 50) {
                return "1~50MB";
            }
            if (j2 <= 100) {
                return "51~100MB";
            }
            if (j2 <= 200) {
                return "101~200MB";
            }
            if (j2 <= 300) {
                return "201~300MB";
            }
            if (j2 <= 400) {
                return "301~400MB";
            }
            if (j2 <= 500) {
                return "401~500MB";
            }
            if (j2 <= 1000) {
                return "501MB~1GB";
            }
            return "size > 1GB";
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.coredump.CoredumpAdapter", "getDumpSizeRange", "java/lang/Throwable", ProfileManager.VERSION);
            return "0";
        }
    }

    public static boolean LJFF() {
        File[] fileArrListFiles;
        if (LJIIIIZZ == null || "0".equals(LIZIZ) || (fileArrListFiles = LJIIIIZZ.listFiles()) == null) {
            return false;
        }
        for (File file : fileArrListFiles) {
            try {
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.coredump.CoredumpAdapter", "isCoredumpExists", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (file.getName().startsWith("core-") && file.length() > 0 && Long.valueOf(Long.parseLong(LIZIZ.trim())).longValue() == file.length()) {
                return true;
            }
        }
        return false;
    }

    public static void LJII(String str) {
        if (str == null) {
            return;
        }
        try {
            File file = new File(C1264990iuk.LIZLLL(), "core.config");
            LJIIIZ = file;
            if (!file.exists()) {
                LJIIIZ.createNewFile();
            }
            FileUtils.LJI(LJIIIZ, str, false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.coredump.CoredumpAdapter", "writeConfig", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static String LJ(String str) {
        try {
            long j = Long.parseLong(str);
            if (j <= 50) {
                return "0~50ms";
            }
            if (j <= 100) {
                return "50~100ms";
            }
            if (j <= 150) {
                return "100~150ms";
            }
            if (j <= 200) {
                return "150~200ms";
            }
            if (j <= 300) {
                return "200~300ms";
            }
            if (j <= 400) {
                return "300~400ms";
            }
            if (j <= 500) {
                return "400~500ms";
            }
            if (j <= 700) {
                return "500~700ms";
            }
            if (j <= 1000) {
                return "700~1000ms";
            }
            if (j <= 1500) {
                return "1000~1500ms";
            }
            if (j <= 2000) {
                return "1500~2000ms";
            }
            if (j <= PageSessionHandleDelay.DEFAULT) {
                return "2000~3000ms";
            }
            if (j <= 4000) {
                return "3000~4000ms";
            }
            if (j <= 5000) {
                return "4000~5000ms";
            }
            if (j <= 7000) {
                return "5000~7000ms";
            }
            if (j <= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                return "7000~10000ms";
            }
            return "> 10000ms";
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.coredump.CoredumpAdapter", "getTimeRange", "java/lang/Throwable", ProfileManager.VERSION);
            return "none";
        }
    }

    public static String LIZLLL(String str, Map map) {
        String str2;
        if (map != null && (str2 = (String) map.get(str)) != null && !str2.isEmpty()) {
            return str2;
        }
        return "none";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02bd A[Catch: all -> 0x02d8, TryCatch #15 {all -> 0x02d8, blocks: (B:128:0x027b, B:131:0x0283, B:133:0x0289, B:135:0x02bd, B:136:0x02c3, B:138:0x02c9, B:140:0x02cd), top: B:234:0x027b }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02c3 A[Catch: all -> 0x02d8, TryCatch #15 {all -> 0x02d8, blocks: (B:128:0x027b, B:131:0x0283, B:133:0x0289, B:135:0x02bd, B:136:0x02c3, B:138:0x02c9, B:140:0x02cd), top: B:234:0x027b }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0419 A[DONT_GENERATE, PHI: r12 r13
      0x0419: PHI (r12v5 java.io.File) = (r12v4 java.io.File), (r12v9 java.io.File) binds: [B:193:0x040f, B:198:0x0417] A[DONT_GENERATE, DONT_INLINE]
      0x0419: PHI (r13v5 boolean) = (r13v3 boolean), (r13v8 boolean) binds: [B:193:0x040f, B:198:0x0417] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:258:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x017c  */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.String] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(X.C1265600ivj r21, com.bytedance.crash.crash.CrashSummary r22, java.io.File r23, org.json.JSONObject r24) {
        /*
            Method dump skipped, instructions count: 1071
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1265280ivD.LJI(X.0ivj, com.bytedance.crash.crash.CrashSummary, java.io.File, org.json.JSONObject):void");
    }
}
