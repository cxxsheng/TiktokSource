package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03rB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1014603rB {
    public final C1014303r8 LIZ;
    public final C1014303r8 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1014603rB)) {
            return false;
        }
        C1014603rB c1014603rB = (C1014603rB) obj;
        return Intrinsics.areEqual(this.LIZ, c1014603rB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1014603rB.LIZIZ);
    }

    public final int hashCode() {
        C1014303r8 c1014303r8 = this.LIZ;
        int iHashCode = (c1014303r8 == null ? 0 : c1014303r8.hashCode()) * 31;
        C1014303r8 c1014303r82 = this.LIZIZ;
        return iHashCode + (c1014303r82 != null ? c1014303r82.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(hideParams=");
        sb.append(this.LIZ);
        sb.append(", showParams=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1014603rB() {
        this(null, null);
    }

    public C1014603rB(C1014303r8 c1014303r8, C1014303r8 c1014303r82) {
        this.LIZ = c1014303r8;
        this.LIZIZ = c1014303r82;
    }
}
