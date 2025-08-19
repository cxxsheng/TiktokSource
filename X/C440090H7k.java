package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.InputStreamReader;

/* renamed from: X.0H7k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440090H7k {
    public static long LIZJ() throws Throwable {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/stat")), 1000);
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                String[] strArrSplit = line.split(" ");
                long j = Long.parseLong(strArrSplit[2]) + Long.parseLong(strArrSplit[3]) + Long.parseLong(strArrSplit[4]) + Long.parseLong(strArrSplit[6]) + Long.parseLong(strArrSplit[5]) + Long.parseLong(strArrSplit[7]) + Long.parseLong(strArrSplit[8]);
                LIZ(bufferedReader);
                return j;
            } catch (Exception e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.mon12", "gtotcputi", "java/lang/Exception", ProfileManager.VERSION);
                LIZ(bufferedReader);
                return -1L;
            } catch (Throwable th) {
                th = th;
                LIZ(bufferedReader);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
    }

    public static long LIZLLL() throws Throwable {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/stat")), 1000);
        } catch (Exception e) {
            e = e;
            bufferedReader = null;
        } catch (Throwable th) {
            th = th;
            bufferedReader = null;
        }
        try {
            String line = bufferedReader.readLine();
            bufferedReader.close();
            String[] strArrSplit = line.split(" ");
            long j = Long.parseLong(strArrSplit[2]) + Long.parseLong(strArrSplit[3]) + Long.parseLong(strArrSplit[4]) + Long.parseLong(strArrSplit[6]) + Long.parseLong(strArrSplit[7]) + Long.parseLong(strArrSplit[8]);
            LIZ(bufferedReader);
            return j;
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.mon12", "getUsedCPUTime", "java/lang/Exception", ProfileManager.VERSION);
            LIZ(bufferedReader);
            return -1L;
        } catch (Throwable th2) {
            th = th2;
            LIZ(bufferedReader);
            throw th;
        }
    }

    public static void LIZ(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.liv6.sta4.mon12", "clo", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public static long LIZIZ(int i) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/proc/");
            sb.append(i);
            sb.append("/stat");
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(StringBuilderCache.release(sb))), 1000);
        } catch (Exception e) {
            e = e;
        } catch (Throwable th) {
            th = th;
        }
        try {
            String line = bufferedReader.readLine();
            bufferedReader.close();
            String[] strArrSplit = line.split(" ");
            long j = Long.parseLong(strArrSplit[13]) + Long.parseLong(strArrSplit[14]) + Long.parseLong(strArrSplit[15]) + Long.parseLong(strArrSplit[16]);
            LIZ(bufferedReader);
            return j;
        } catch (Exception e2) {
            e = e2;
            bufferedReader2 = bufferedReader;
            CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.mon12", "gappcputi", "java/lang/Exception", ProfileManager.VERSION);
            LIZ(bufferedReader2);
            return -1L;
        } catch (Throwable th2) {
            th = th2;
            bufferedReader2 = bufferedReader;
            LIZ(bufferedReader2);
            throw th;
        }
    }
}
