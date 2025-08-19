package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.19vQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21736919vQ {
    public final long LIZ;
    public final long LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append("/");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C21736919vQ(double d) {
        this((long) (d * 10000.0d), ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    public C21736919vQ(long j, long j2) {
        if (j2 == 0) {
            this.LIZ = 0L;
            this.LIZIZ = 1L;
        } else {
            this.LIZ = j;
            this.LIZIZ = j2;
        }
    }
}
