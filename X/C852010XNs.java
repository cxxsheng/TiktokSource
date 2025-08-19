package X;

import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.librarian.LibrarianMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.0XNs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C852010XNs extends LibrarianMonitor {
    public static volatile boolean LIZIZ;
    public static volatile boolean LIZJ;
    public static final ConcurrentLinkedQueue<Pair<String, Pair<Long, Long>>> LIZLLL = new ConcurrentLinkedQueue<>();
    public volatile Method LIZ;

    @Override // com.bytedance.librarian.LibrarianMonitor
    public final void LIZ(String str) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_load_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(str);
        LIZJ(jUptimeMillis, str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0055, code lost:
    
        if (r10 == null) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0096 A[Catch: Exception -> 0x00b3, TryCatch #3 {Exception -> 0x00b3, blocks: (B:25:0x005d, B:27:0x0071, B:28:0x0075, B:30:0x007b, B:32:0x0089, B:33:0x0096, B:34:0x009a, B:45:0x00b2), top: B:64:0x005d }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.bytedance.librarian.LibrarianMonitor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C852010XNs.LIZIZ(java.lang.String):void");
    }

    public static void LIZJ(long j, String str) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper() && C997103oM.LIZ.LJ) {
            C997103oM.LIZ.LIZ(SystemClock.uptimeMillis() - j, "load_so_total");
        }
        if (LIZJ && C709802j7.LIZIZ()) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("main_");
                sb.append(str);
                str = StringBuilderCache.release(sb);
            }
            LIZLLL.add(new Pair<>(str, new Pair(Long.valueOf(j), Long.valueOf(jUptimeMillis))));
        }
    }
}
