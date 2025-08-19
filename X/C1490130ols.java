package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ols, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1490130ols {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public C1490130ols() {
        this(null, null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1490130ols)) {
            return false;
        }
        C1490130ols c1490130ols = (C1490130ols) obj;
        return Intrinsics.areEqual(this.LIZ, c1490130ols.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1490130ols.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1490130ols.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageGetRequestProductInfo(productId=");
        sb.append(this.LIZ);
        sb.append(", promotionId=");
        sb.append(this.LIZIZ);
        sb.append(", skuId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1490130ols(String str, String str2, String str3, int i) {
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        str3 = (i & 4) != 0 ? null : str3;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
