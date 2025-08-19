package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilenameFilter;
import java.io.InputStreamReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HOd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444440HOd {
    public static int LIZ = -1;
    public static int LIZIZ = -1;
    public static final Pattern LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^0-([\\d]+)$");

    public static int LIZIZ() {
        File[] fileArrListFiles;
        int iLIZ = LIZ;
        if (iLIZ <= 0) {
            iLIZ = LIZ("/sys/devices/system/cpu/possible");
            if (iLIZ < 0 && (iLIZ = LIZ("/sys/devices/system/cpu/present")) < 0) {
                try {
                    fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new FilenameFilter() { // from class: X.0HOe
                        public final Pattern LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^cpu[\\d]+$");

                        @Override // java.io.FilenameFilter
                        public final boolean accept(File dir, String filename) {
                            Intrinsics.checkNotNullParameter(dir, "dir");
                            Intrinsics.checkNotNullParameter(filename, "filename");
                            try {
                                return this.LIZ.matcher(filename).matches();
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.exc.ut.RewardedAdCpuUtils$getCpuCoreNumberFromCpuFiles$cpuFiles$1", "accept", "java/lang/Exception", ProfileManager.VERSION);
                                RewardLogUtils.aLogError("getCpuCoreNumberFromCpuFiles error", e);
                                return false;
                            }
                        }
                    });
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.exc.ut.RewardedAdCpuUtils", "gcpcornumfcpfil3", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                    iLIZ = fileArrListFiles.length;
                } else {
                    iLIZ = Runtime.getRuntime().availableProcessors();
                }
            }
            LIZ = iLIZ;
        }
        return iLIZ;
    }

    public static int LIZ(String str) {
        BufferedReader bufferedReader;
        int i;
        int i2 = -1;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(str)));
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    try {
                        Matcher matcher = LIZJ.matcher(line);
                        if (matcher.matches()) {
                            String strGroup = matcher.group(1);
                            if (strGroup != null) {
                                i = Integer.parseInt(strGroup);
                            } else {
                                i = 0;
                            }
                            i2 = i + 1;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.exc.ut.RewardedAdCpuUtils", "gcpcornumfstr", "java/lang/Exception", ProfileManager.VERSION);
                        RewardLogUtils.aLogError("getCpuCoreNumberFromString error", e);
                    }
                }
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.exc.ut.RewardedAdCpuUtils", "gcpcornumffi", "java/lang/Throwable", ProfileManager.VERSION);
                    if (bufferedReader != null) {
                        bufferedReader.close();
                        return i2;
                    }
                    return i2;
                } catch (Throwable th2) {
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                            throw th2;
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.s.a.exc.ut.RewardedAdCpuUtils", "gcpcornumffi", "java/lang/Throwable", ProfileManager.VERSION);
                            throw th2;
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
        }
        try {
            bufferedReader.close();
            return i2;
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.s.a.exc.ut.RewardedAdCpuUtils", "gcpcornumffi", "java/lang/Throwable", ProfileManager.VERSION);
            return i2;
        }
    }
}
