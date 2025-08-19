package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0jin, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1296020jin {
    public final int LIZ;
    public final int LIZIZ;

    public final boolean LIZ() {
        int iCurrentTimeMillis = (int) (((System.currentTimeMillis() / 1000) + 28800) % 86400);
        if (iCurrentTimeMillis > this.LIZ && iCurrentTimeMillis < this.LIZIZ) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ParsedPeriod{startTimeInSecondsToday=");
        sb.append(this.LIZ);
        sb.append(", endTimeInSecondsToday=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1296020jin(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
