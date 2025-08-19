package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1H26, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H26 {
    public C1H28 LIZ;
    public Float LIZIZ;
    public Float LIZJ;

    public C1H26() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1H26)) {
            return false;
        }
        C1H26 c1h26 = (C1H26) obj;
        return Intrinsics.areEqual(this.LIZ, c1h26.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c1h26.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c1h26.LIZJ);
    }

    public final int hashCode() {
        C1H28 c1h28 = this.LIZ;
        int iHashCode = (c1h28 == null ? 0 : c1h28.hashCode()) * 31;
        Float f = this.LIZIZ;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.LIZJ;
        return iHashCode2 + (f2 != null ? f2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GestureData(move=");
        sb.append(this.LIZ);
        sb.append(", rotate=");
        sb.append(this.LIZIZ);
        sb.append(", scale=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1H26(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }
}
