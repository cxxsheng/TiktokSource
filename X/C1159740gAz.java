package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0gAz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1159740gAz {
    public boolean LIZ;
    public long LIZIZ;
    public long LIZJ;

    public final long LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!this.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLocalTime");
            sb.append(jCurrentTimeMillis);
            StringBuilderCache.release(sb);
            return jCurrentTimeMillis;
        }
        long jElapsedRealtime = this.LIZJ + (SystemClock.elapsedRealtime() - this.LIZIZ);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getServerTime");
        sb2.append(jElapsedRealtime);
        StringBuilderCache.release(sb2);
        return jElapsedRealtime;
    }
}
