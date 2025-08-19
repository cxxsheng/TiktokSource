package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11HI, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11HI {
    public final String LIZ;
    public final long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11HI)) {
            return false;
        }
        C11HI c11hi = (C11HI) obj;
        return Intrinsics.areEqual(this.LIZ, c11hi.LIZ) && this.LIZIZ == c11hi.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FormatShopCartProductUpdateEvent(schema=");
        sb.append(this.LIZ);
        sb.append(", productId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C11HI(String str, long j) {
        this.LIZ = str;
        this.LIZIZ = j;
    }
}
