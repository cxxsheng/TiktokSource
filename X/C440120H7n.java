package X;

import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.0H7n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440120H7n {
    public static long LIZ;
    public static double LIZIZ = -1.0d;
    public static final /* synthetic */ int LIZJ = 0;

    public static long LIZIZ() {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long j = -1;
        for (int i = 0; i < iAvailableProcessors; i++) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("/sys/devices/system/cpu/cpu");
                sb.append(i);
                sb.append("/cpufreq/stats/time_in_state");
                BufferedReader bufferedReader = new BufferedReader(new FileReader(StringBuilderCache.release(sb)), 50);
                while (true) {
                    try {
                        String it = bufferedReader.readLine();
                        Intrinsics.checkNotNullExpressionValue(it, "it");
                        if (it.length() == 0) {
                            break;
                        }
                        String[] strArr = (String[]) new Regex("\\s+").split(it, 0).toArray(new String[0]);
                        if (strArr.length == 2) {
                            j += Long.parseLong(strArr[1]);
                        }
                    } catch (Throwable th) {
                        bufferedReader.close();
                        throw th;
                    }
                }
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.ann.uti.PerformanceUtil", "getDeviceUseJiffiesTime", "java/lang/Throwable", ProfileManager.VERSION);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return j;
    }

    public static long LIZ() throws IOException {
        BufferedReader bufferedReader;
        int iMyPid = Process.myPid();
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/proc/");
            sb.append(iMyPid);
            sb.append("/stat");
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(StringBuilderCache.release(sb))), 1000);
        } catch (Throwable th) {
            th = th;
            bufferedReader = null;
        }
        try {
            String load = bufferedReader.readLine();
            Intrinsics.checkNotNullExpressionValue(load, "load");
            String[] strArr = (String[]) new Regex(" ").split(load, 0).toArray(new String[0]);
            long j = Long.parseLong(strArr[13]) + Long.parseLong(strArr[14]) + Long.parseLong(strArr[15]) + Long.parseLong(strArr[16]);
            bufferedReader.close();
            return j;
        } catch (Throwable th2) {
            th = th2;
            try {
                CatcherTrace.reportThrowable(th, "c.b.a.ann.uti.PerformanceUtil", "getAppUseJiffiesTime", "java/lang/Throwable", ProfileManager.VERSION);
            } finally {
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
            }
        }
    }
}
