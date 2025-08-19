package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X54, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X54 {
    public final long LIZ;
    public final Integer LIZIZ;

    public C0X54() {
        this(3, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0X54)) {
            return false;
        }
        C0X54 c0x54 = (C0X54) obj;
        return this.LIZ == c0x54.LIZ && Intrinsics.areEqual(this.LIZIZ, c0x54.LIZIZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        Integer num = this.LIZIZ;
        return i + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SicilyDownloadData(startDownloadTime=");
        sb.append(this.LIZ);
        sb.append(", currentDownloadId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0X54(int i, Integer num) {
        long jCurrentTimeMillis;
        if ((i & 1) != 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        num = (i & 2) != 0 ? null : num;
        this.LIZ = jCurrentTimeMillis;
        this.LIZIZ = num;
    }
}
