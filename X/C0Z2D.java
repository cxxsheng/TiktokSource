package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z2D, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z2D {
    public int LIZ;
    public final Object LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    public C0Z2D() {
        this(15, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0Z2D)) {
            return false;
        }
        C0Z2D c0z2d = (C0Z2D) obj;
        return this.LIZ == c0z2d.LIZ && Intrinsics.areEqual(this.LIZIZ, c0z2d.LIZIZ) && this.LIZJ == c0z2d.LIZJ && this.LIZLLL == c0z2d.LIZLLL;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Object obj = this.LIZIZ;
        return ((((i + (obj == null ? 0 : obj.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Item(pos=");
        sb.append(this.LIZ);
        sb.append(", id=");
        sb.append(this.LIZIZ);
        sb.append(", status=");
        sb.append(this.LIZJ);
        sb.append(", newStatus=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0Z2D(int i, Object obj) {
        int i2;
        if ((i & 1) != 0) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        obj = (i & 2) != 0 ? null : obj;
        this.LIZ = i2;
        this.LIZIZ = obj;
        this.LIZJ = 0;
        this.LIZLLL = 0;
    }
}
