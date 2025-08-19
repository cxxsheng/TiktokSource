package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lGW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1355370lGW {
    public final String LIZ = "im_in_app_push_performance";
    public final String LIZIZ;
    public final Map<String, Long> LIZJ;
    public final Map<String, Long> LIZLLL;

    public C1355370lGW() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("metric_");
        sb.append("im_in_app_push_performance");
        this.LIZIZ = StringBuilderCache.release(sb);
        this.LIZJ = new ConcurrentHashMap();
        this.LIZLLL = new ConcurrentHashMap();
    }

    public final void LIZ(long j, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (((ConcurrentHashMap) this.LIZJ).get(name) != null) {
            String str = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("begin twice for name:");
            sb.append(name);
            IMLog.e(str, StringBuilderCache.release(sb));
            return;
        }
        ((ConcurrentHashMap) this.LIZJ).put(name, Long.valueOf(j));
    }

    public static void LIZJ(C1355370lGW c1355370lGW, String name) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        c1355370lGW.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        Long l = (Long) ((ConcurrentHashMap) c1355370lGW.LIZJ).get(name);
        if (l == null) {
            String str = c1355370lGW.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("end with not begin for name:");
            sb.append(name);
            IMLog.e(str, StringBuilderCache.release(sb));
            ((ConcurrentHashMap) c1355370lGW.LIZLLL).put(name, 0L);
            return;
        }
        if (((ConcurrentHashMap) c1355370lGW.LIZLLL).get(name) != null) {
            String str2 = c1355370lGW.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("end twice for name:");
            sb2.append(name);
            IMLog.e(str2, StringBuilderCache.release(sb2));
            return;
        }
        ((ConcurrentHashMap) c1355370lGW.LIZLLL).put(name, Long.valueOf(jUptimeMillis - l.longValue()));
    }
}
