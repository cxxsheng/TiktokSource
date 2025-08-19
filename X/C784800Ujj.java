package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ujj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784800Ujj {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C784800Ujj)) {
            return false;
        }
        C784800Ujj c784800Ujj = (C784800Ujj) obj;
        return Intrinsics.areEqual(this.LIZ, c784800Ujj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c784800Ujj.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnCreatePageParams(uniqueKey=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C784800Ujj(String uniqueKey, String str) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LIZ = uniqueKey;
        this.LIZIZ = str;
    }
}
