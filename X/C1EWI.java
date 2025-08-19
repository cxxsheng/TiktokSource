package X;

import android.os.Process;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.alog.middleware.ALogService;
import com.ss.android.agilelogger.ALog;
import com.ss.android.agilelogger.utils.StackTraceUtils;
import com.ss.android.ugc.aweme.ab.ALogQueueOptAB;

/* renamed from: X.1EWI, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EWI extends ALogService {
    public static boolean LJIIIZ(final int i, final String str, final String str2) {
        if (((Boolean) ALogQueueOptAB.LIZLLL.getValue()).booleanValue()) {
            final int iMyTid = Process.myTid();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            C2321441Fn9.LIZJ.submit(new Runnable() { // from class: X.1EWJ
                @Override // java.lang.Runnable
                public final void run() {
                    ALog.writeAsyncLog(i, str, str2, iMyTid, jCurrentTimeMillis);
                }
            });
            return true;
        }
        return false;
    }

    public static boolean LJIIJ(final int i, final String str, final String str2, final Throwable th) {
        if (((Boolean) ALogQueueOptAB.LIZLLL.getValue()).booleanValue()) {
            final int iMyTid = Process.myTid();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            C2321441Fn9.LIZJ.submit(new Runnable() { // from class: X.12bF
                @Override // java.lang.Runnable
                public final void run() {
                    String stackTraceString;
                    String str3 = str2;
                    Throwable th2 = th;
                    int i2 = i;
                    String str4 = str;
                    int i3 = iMyTid;
                    long j = jCurrentTimeMillis;
                    if (str3 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str3);
                        sb.append("\n");
                        sb.append(StackTraceUtils.getStackTraceString(th2));
                        stackTraceString = StringBuilderCache.release(sb);
                    } else {
                        stackTraceString = StackTraceUtils.getStackTraceString(th2);
                    }
                    ALog.writeAsyncLog(i2, str4, stackTraceString, i3, j);
                }
            });
            return true;
        }
        return false;
    }
}
