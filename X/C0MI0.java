package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MI0, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MI0 {
    public final int LIZ;
    public final int LIZIZ;
    public final Long LIZJ;
    public final Long LIZLLL;
    public final Long LJ;
    public Long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MI0)) {
            return false;
        }
        C0MI0 c0mi0 = (C0MI0) obj;
        return this.LIZ == c0mi0.LIZ && this.LIZIZ == c0mi0.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0mi0.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0mi0.LIZLLL) && Intrinsics.areEqual(this.LJ, c0mi0.LJ) && Intrinsics.areEqual(this.LJFF, c0mi0.LJFF);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        Long l = this.LIZJ;
        int iHashCode = (i + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LJ;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.LJFF;
        return iHashCode3 + (l4 != null ? l4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionInfo(action=");
        sb.append(this.LIZ);
        sb.append(", joinCount=");
        sb.append(this.LIZIZ);
        sb.append(", clientStartTime=");
        sb.append(this.LIZJ);
        sb.append(", serverStartTime=");
        sb.append(this.LIZLLL);
        sb.append(", serverEndMsgTime=");
        sb.append(this.LJ);
        sb.append(", clientEndTime=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0MI0(int i, int i2, Long l, Long l2, Long l3, Long l4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = l;
        this.LIZLLL = l2;
        this.LJ = l3;
        this.LJFF = l4;
    }

    public /* synthetic */ C0MI0(int i, int i2, Long l, Long l2, Long l3, Long l4, int i3) {
        this(i, i2, (i3 & 4) != 0 ? null : l, (i3 & 8) != 0 ? null : l2, (i3 & 16) != 0 ? null : l3, (i3 & 32) == 0 ? l4 : null);
    }
}
