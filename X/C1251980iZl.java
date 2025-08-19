package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.AppThreadExecutor;
import java.util.Set;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0iZl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1251980iZl {
    public static void LIZ(int i) {
        boolean z;
        ThreadPoolExecutor threadPoolExecutor;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCorePoolSize :");
        sb.append(i);
        sb.append(' ');
        int maximumPoolSize = 0;
        if (AppThreadExecutor.f8358m == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        AppThreadExecutor appThreadExecutor = AppThreadExecutor.f8358m;
        if (appThreadExecutor != null && (threadPoolExecutor = appThreadExecutor.d) != null) {
            Set<String> set = C1237890iD2.LIZ;
            ExecutorC1251970iZk executorC1251970iZk = AppThreadExecutor.o;
            if (executorC1251970iZk != null) {
                maximumPoolSize = executorC1251970iZk.f.getMaximumPoolSize();
            }
            threadPoolExecutor.setCorePoolSize(RangesKt___RangesKt.coerceAtLeast((int) (C1237890iD2.LIZJ * (i - maximumPoolSize)), 1));
        }
    }
}
