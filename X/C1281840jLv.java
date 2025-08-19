package X;

import android.os.Process;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.watson.assist.utils.DebugLog;
import com.bytedance.watson.assist.utils.FileUtils;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.BufferedReader;
import java.io.IOException;

/* renamed from: X.0jLv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1281840jLv {
    public static volatile long LIZ;
    public static long LIZIZ;
    public static final Thread LIZJ = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    public static final int LIZLLL = Process.myPid();
    public static final C1281830jLu LJ = new C1281830jLu();

    public static long LIZ(long j) throws IOException {
        if (LIZIZ != 0 && j - LIZ <= 5) {
            return LIZIZ;
        }
        BufferedReader bufferedReaderLIZIZ = FileUtils.LIZIZ(LJ.LIZ);
        long j2 = -1;
        try {
            if (bufferedReaderLIZIZ != null) {
                try {
                    String line = bufferedReaderLIZIZ.readLine();
                    if (line != null && !line.isEmpty() && line.length() >= 11) {
                        String strTrim = line.trim();
                        j2 = Long.parseLong(strTrim.substring(strTrim.indexOf(41) + 1).trim().split(" ")[11]);
                        j2 *= 10;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lib.ut.MainThreadHelper$MainThreadProcFile", "parseCpuTime", "java/lang/Exception", ProfileManager.VERSION);
                    DebugLog.LIZ(Log.getStackTraceString(e));
                }
            }
            LIZIZ = j2;
            LIZ = j;
            return LIZIZ;
        } finally {
            FileUtils.LIZ(bufferedReaderLIZIZ);
        }
    }
}
