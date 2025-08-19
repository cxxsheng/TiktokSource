package X;

import android.content.Context;
import android.os.FileObserver;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FilenameFilter;

/* renamed from: X.0iuv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265100iuv {
    public boolean LIZ;
    public final FileObserverC1265140iuz LIZIZ;
    public final Context LIZJ;
    public final File LIZLLL;
    public C1265090iuu LJ;

    public static long LIZJ(String str) {
        String[] strArrSplit = str.split("_");
        if (strArrSplit.length == 4) {
            try {
                return Long.decode(strArrSplit[1]).longValue();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.anr1.AnrInfoMonitor", "getCrashTimeFromFileName", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return System.currentTimeMillis();
    }

    public static int LIZLLL(String str) {
        String[] strArrSplit = str.split("_");
        if (strArrSplit.length == 4) {
            try {
                return Integer.decode(strArrSplit[2]).intValue();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.anr1.AnrInfoMonitor", "getPidFromFileName", "java/lang/Throwable", ProfileManager.VERSION);
                return 0;
            }
        }
        return 0;
    }

    public final void LJ(File file) {
        File[] fileArrListFiles;
        if (this.LIZLLL.exists() && (fileArrListFiles = this.LIZLLL.listFiles(new C1266650ixQ())) != null) {
            for (File file2 : fileArrListFiles) {
                try {
                    int iLIZLLL = LIZLLL(file2.getName());
                    long jLIZJ = LIZJ(file2.getName());
                    if (iLIZLLL != 0 && jLIZJ != 0) {
                        StringBuffer stringBuffer = new StringBuffer();
                        File fileLIZ = LIZ(file, jLIZJ, iLIZLLL, stringBuffer);
                        if (fileLIZ == null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Not found matched directory pid:");
                            sb.append(iLIZLLL);
                            sb.append("_");
                            sb.append(file2.getName());
                            sb.append("_:reason:");
                            sb.append((Object) stringBuffer);
                            C1265110iuw.LIZJ(new Exception(StringBuilderCache.release(sb)));
                        } else {
                            file2.renameTo(new File(fileLIZ, "anr_info.txt"));
                        }
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Invalid ANR Info File Name :{");
                        sb2.append(file2.getName());
                        sb2.append("}");
                        C1265110iuw.LIZJ(new Exception(StringBuilderCache.release(sb2)));
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.cr.anr1.AnrInfoMonitor", "processUndetectedAnrInfo", "java/lang/Throwable", ProfileManager.VERSION);
                    C1263980it7.LJ("NPTH_ANR_ERROR", th);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0iuz] */
    public C1265100iuv(Context context, File file) {
        this.LIZJ = context;
        File fileLIZIZ = C1265480ivX.LIZIZ(file, "anr_info");
        this.LIZLLL = fileLIZIZ;
        final String absolutePath = fileLIZIZ.getAbsolutePath();
        this.LIZIZ = new FileObserver(absolutePath) { // from class: X.0iuz
            public final File LIZ;

            {
                super(absolutePath, 264);
                this.LIZ = new File(absolutePath);
            }

            @Override // android.os.FileObserver
            public void onEvent(int i, String str) {
                if ((i & 8) != 0 && str.startsWith("ai_") && C1265100iuv.LIZLLL(str) == Process.myPid() && str.endsWith("_other")) {
                    C1265070ius.LIZIZ(new File(this.LIZ, str), C1265100iuv.LIZJ(str));
                }
            }
        };
    }

    public static String LIZIZ(int i, long j, boolean z) {
        String str;
        if (z) {
            str = "_current";
        } else {
            str = "_other";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ai_");
        sb.append(j);
        sb.append("_");
        sb.append(i);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static File LIZ(File file, long j, final long j2, StringBuffer stringBuffer) {
        long j3;
        long j4;
        File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: X.02Re
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb.append(j2);
                return str.endsWith(StringBuilderCache.release(sb));
            }
        });
        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
            int length = fileArrListFiles.length;
            char c = 0;
            int i = 0;
            while (i < length) {
                File file2 = fileArrListFiles[i];
                if (file2.isDirectory()) {
                    String[] strArrSplit = file2.getName().split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    if (strArrSplit.length == 2) {
                        try {
                            j3 = Long.parseLong(strArrSplit[c]);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.cr.anr1.AnrInfoMonitor", "findMatchedCrashDirectory", "java/lang/Throwable", ProfileManager.VERSION);
                            j3 = 0;
                        }
                        if (j3 != 0 && j3 <= j) {
                            File[] fileArrListFiles2 = file2.listFiles();
                            if (fileArrListFiles2 == null) {
                                stringBuffer.append("crashDirs is null ");
                            } else {
                                for (File file3 : fileArrListFiles2) {
                                    if (!file3.isDirectory()) {
                                        stringBuffer.append("crashDirs is not directory ");
                                    } else {
                                        String str = C1265240iv9.f;
                                        if (!new File(file3, C1265240iv9.f).exists()) {
                                            stringBuffer.append("hasSummaryFile is false ");
                                        } else if (new File(file3, "anr_info.txt").exists()) {
                                            stringBuffer.append("anrinfo exist:");
                                        } else {
                                            try {
                                                j4 = Long.parseLong(file3.getName());
                                                if (j4 != 0 && Math.abs(j4 - j) <= 35000) {
                                                    return file3;
                                                }
                                            } catch (Throwable th2) {
                                                CatcherTrace.reportThrowable(th2, "c.b.cr.anr1.AnrInfoMonitor", "findMatchedCrashDirectory", "java/lang/Throwable", ProfileManager.VERSION);
                                                j4 = 0;
                                            }
                                            stringBuffer.append("last error:" + j4 + "_" + j);
                                        }
                                    }
                                }
                            }
                        } else {
                            stringBuffer.append("startTime:" + j3 + "_" + j);
                        }
                    } else {
                        continue;
                    }
                }
                i++;
                c = 0;
            }
            return null;
        }
        stringBuffer.append("processDirs==null");
        return null;
    }
}
