package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01QK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01QK {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01QK)) {
            return false;
        }
        C01QK c01qk = (C01QK) obj;
        return Intrinsics.areEqual(this.LIZ, c01qk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01qk.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public C01QK() {
        this(null, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageData(pageName=");
        sb.append(this.LIZ);
        sb.append(", pageLimitedData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01QK(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
