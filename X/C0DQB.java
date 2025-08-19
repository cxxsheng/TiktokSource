package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DQB, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DQB {
    public final C341330DJo LIZ;
    public final String LIZIZ;
    public final long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DQB)) {
            return false;
        }
        C0DQB c0dqb = (C0DQB) obj;
        return Intrinsics.areEqual(this.LIZ, c0dqb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0dqb.LIZIZ) && this.LIZJ == c0dqb.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.LIZJ;
        return ((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PriceConfig(price=");
        sb.append(this.LIZ);
        sb.append(", filledText=");
        sb.append(this.LIZIZ);
        sb.append(", saleNum=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0DQB(C341330DJo price, String str, long j) {
        Intrinsics.checkNotNullParameter(price, "price");
        this.LIZ = price;
        this.LIZIZ = str;
        this.LIZJ = j;
    }
}
