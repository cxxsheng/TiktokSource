package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AlP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2192961AlP {
    public int LIZ;
    public final Object LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    public C2192961AlP() {
        this(15, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2192961AlP)) {
            return false;
        }
        C2192961AlP c2192961AlP = (C2192961AlP) obj;
        return this.LIZ == c2192961AlP.LIZ && Intrinsics.areEqual(this.LIZIZ, c2192961AlP.LIZIZ) && this.LIZJ == c2192961AlP.LIZJ && this.LIZLLL == c2192961AlP.LIZLLL;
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

    public C2192961AlP(int i, Object obj) {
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
