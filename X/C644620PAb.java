package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PAb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C644620PAb {
    public final byte[] LIZ;
    public final int LIZIZ;
    public final long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C644620PAb)) {
            return false;
        }
        C644620PAb c644620PAb = (C644620PAb) obj;
        return Intrinsics.areEqual(this.LIZ, c644620PAb.LIZ) && this.LIZIZ == c644620PAb.LIZIZ && this.LIZJ == c644620PAb.LIZJ;
    }

    public final int hashCode() {
        byte[] bArr = this.LIZ;
        int iHashCode = (((bArr == null ? 0 : Arrays.hashCode(bArr)) * 31) + this.LIZIZ) * 31;
        long j = this.LIZJ;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDataFrame(inout=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(", samples=");
        sb.append(this.LIZIZ);
        sb.append(", timestamp=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C644620PAb(byte[] bArr, int i, long j) {
        this.LIZ = bArr;
        this.LIZIZ = i;
        this.LIZJ = j;
    }
}
