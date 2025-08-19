package X;

import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;

/* renamed from: X.0H50, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H50 {
    public static long LIZ = -1;
    public static C440070H7i LIZIZ;

    public static double LIZ() {
        try {
            return (Runtime.getRuntime().maxMemory() / 1024.0d) / 1024.0d;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.pe.com39", "gappmaxmem3lim", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return -1.0d;
        }
    }

    public static boolean LIZIZ() {
        File file = new File("/proc/stat");
        if (file.exists() && file.canRead()) {
            return true;
        }
        return false;
    }

    public static double LIZJ() {
        double d;
        Process processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec = null;
        double d2 = 0.0d;
        try {
            processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(Runtime.getRuntime(), "top -n 1");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.getInputStream()));
            int i = -1;
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                String strTrim = line.trim();
                if (!TextUtils.isEmpty(strTrim)) {
                    if (strTrim.contains("CPU")) {
                        String[] strArrSplit = strTrim.split("\\s+");
                        int i2 = 0;
                        while (true) {
                            if (i2 >= strArrSplit.length) {
                                break;
                            }
                            if (!strArrSplit[i2].contains("CPU")) {
                                i2++;
                            } else if (i2 != -1) {
                                i = i2;
                            }
                        }
                    }
                    if (strTrim.startsWith(String.valueOf(Process.myPid())) && i != -1) {
                        String[] strArrSplit2 = strTrim.split("\\s+");
                        if (strArrSplit2.length > i) {
                            String strSubstring = strArrSplit2[i];
                            if (strSubstring.endsWith("%")) {
                                strSubstring = strSubstring.substring(0, strSubstring.lastIndexOf("%"));
                            }
                            try {
                                if (Build.VERSION.SDK_INT >= 26) {
                                    d = Double.parseDouble(strSubstring) / Runtime.getRuntime().availableProcessors();
                                } else {
                                    d = Double.parseDouble(strSubstring);
                                }
                                d2 = d;
                            } catch (NumberFormatException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.l.co.pe.com39", "reaappcupibshetop", "java/lang/NumberFormatException", ProfileManager.VERSION);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.a.l.co.pe.com39", "reaappcupibshetop", "java/lang/Throwable", ProfileManager.VERSION);
                if (processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec != null) {
                    break;
                }
            } finally {
                if (processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec != null) {
                    processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.destroy();
                }
            }
        }
        return d2;
    }
}
