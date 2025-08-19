package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hAa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1197930hAa {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1197930hAa)) {
            return false;
        }
        C1197930hAa c1197930hAa = (C1197930hAa) obj;
        return Intrinsics.areEqual(this.LIZ, c1197930hAa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1197930hAa.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SameProductQueryData(searchImageUrl=");
        sb.append(this.LIZ);
        sb.append(", productId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1197930hAa(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
