package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTV, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UTV {
    public final String LIZ;
    public final Object LIZIZ;
    public final String LIZJ;

    public C0UTV() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UTV)) {
            return false;
        }
        C0UTV c0utv = (C0UTV) obj;
        return Intrinsics.areEqual(this.LIZ, c0utv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0utv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0utv.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Object obj = this.LIZIZ;
        return ((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniAppData(url=");
        sb.append(this.LIZ);
        sb.append(", extraParams=");
        sb.append(this.LIZIZ);
        sb.append(", openFrom=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UTV(int i) {
        this.LIZ = "";
        this.LIZIZ = null;
        this.LIZJ = "";
    }
}
