package X;

import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm6.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* renamed from: X.02jo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C714102jo {
    public static String LIZ;

    public static long LIZ() {
        BufferedReader bufferedReader;
        int iMyPid = Process.myPid();
        BufferedReader bufferedReader2 = null;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/proc/");
            sb.append(iMyPid);
            sb.append("/stat");
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(StringBuilderCache.release(sb))), 1000);
        } catch (Throwable th) {
            th = th;
        }
        try {
            String line = bufferedReader.readLine();
            bufferedReader.close();
            String[] strArrSplit = line.split(" ");
            long j = Long.parseLong(strArrSplit[13]) + Long.parseLong(strArrSplit[14]);
            IOUtils.LIZ(bufferedReader);
            return j;
        } catch (Throwable th2) {
            th = th2;
            bufferedReader2 = bufferedReader;
            CatcherTrace.reportThrowable(th, "c.b.apm6.uti.proc.CommonProcUtil", "gappcputi", "java/lang/Throwable", ProfileManager.VERSION);
            IOUtils.LIZ(bufferedReader2);
            return -1L;
        }
    }

    public static String LIZIZ(int i) throws IOException {
        BufferedReader bufferedReader;
        if (!TextUtils.isEmpty(LIZ)) {
            return LIZ;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/proc/");
            sb.append(i);
            sb.append("/cmdline");
            bufferedReader = new BufferedReader(new FileReader(StringBuilderCache.release(sb)));
            try {
                String line = bufferedReader.readLine();
                if (!TextUtils.isEmpty(line)) {
                    line = line.trim();
                }
                LIZ = line;
                try {
                    bufferedReader.close();
                    return line;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.apm6.uti.proc.CommonProcUtil", "getProcessName", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return line;
                }
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.apm6.uti.proc.CommonProcUtil", "getProcessName", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                            return null;
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.apm6.uti.proc.CommonProcUtil", "getProcessName", "java/io/IOException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            return null;
                        }
                    }
                    return null;
                } catch (Throwable th2) {
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                            throw th2;
                        } catch (IOException e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.apm6.uti.proc.CommonProcUtil", "getProcessName", "java/io/IOException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                            throw th2;
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
        }
    }
}
