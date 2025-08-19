package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ydA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869130ydA<T> {
    public final int LIZ;
    public final T LIZIZ;
    public final byte[] LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1869130ydA)) {
            return false;
        }
        C1869130ydA c1869130ydA = (C1869130ydA) obj;
        return this.LIZ == c1869130ydA.LIZ && Intrinsics.areEqual(this.LIZIZ, c1869130ydA.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1869130ydA.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        T t2 = this.LIZIZ;
        int iHashCode = (i + (t2 != null ? t2.hashCode() : 0)) * 31;
        byte[] bArr = this.LIZJ;
        return iHashCode + (bArr != null ? Arrays.hashCode(bArr) : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DecodeData(nextOffset=");
        sb.append(this.LIZ);
        sb.append(", value=");
        sb.append(this.LIZIZ);
        sb.append(", bytes=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public C1869130ydA(int i, T t2, byte[] bArr) {
        this.LIZ = i;
        this.LIZIZ = t2;
        this.LIZJ = bArr;
    }
}
