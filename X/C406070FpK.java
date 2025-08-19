package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FpK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C406070FpK {
    public final String LIZ;
    public final long LIZIZ;
    public final Object LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C406070FpK)) {
            return false;
        }
        C406070FpK c406070FpK = (C406070FpK) obj;
        return Intrinsics.areEqual(this.LIZ, c406070FpK.LIZ) && this.LIZIZ == c406070FpK.LIZIZ && Intrinsics.areEqual(this.LIZJ, c406070FpK.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        Object obj = this.LIZJ;
        return i + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AutoTestEvent(id=");
        sb.append(this.LIZ);
        sb.append(", timestamp=");
        sb.append(this.LIZIZ);
        sb.append(", value=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C406070FpK(long j, Object obj, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
        this.LIZIZ = j;
        this.LIZJ = obj;
    }
}
