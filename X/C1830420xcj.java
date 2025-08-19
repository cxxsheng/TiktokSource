package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xcj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1830420xcj {
    public final byte[] LIZ;
    public final int LIZIZ;
    public final long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1830420xcj)) {
            return false;
        }
        C1830420xcj c1830420xcj = (C1830420xcj) obj;
        return Intrinsics.areEqual(this.LIZ, c1830420xcj.LIZ) && this.LIZIZ == c1830420xcj.LIZIZ && this.LIZJ == c1830420xcj.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = ((Arrays.hashCode(this.LIZ) * 31) + this.LIZIZ) * 31;
        long j = this.LIZJ;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioData(data=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(", length=");
        sb.append(this.LIZIZ);
        sb.append(", timestamp=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1830420xcj(byte[] data, int i, long j) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
        this.LIZIZ = i;
        this.LIZJ = j;
    }
}
