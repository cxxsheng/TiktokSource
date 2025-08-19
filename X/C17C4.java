package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17C4, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17C4 {
    public final int LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final int LIZLLL;
    public final int LJ;

    public C17C4() {
        this(null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17C4)) {
            return false;
        }
        C17C4 c17c4 = (C17C4) obj;
        return this.LIZ == c17c4.LIZ && Intrinsics.areEqual(this.LIZIZ, c17c4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c17c4.LIZJ) && this.LIZLLL == c17c4.LIZLLL && this.LJ == c17c4.LJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Integer num = this.LIZIZ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        return ((((iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31) + this.LIZLLL) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PkExposeData(leftTime=");
        sb.append(this.LIZ);
        sb.append(", pkState=");
        sb.append(this.LIZIZ);
        sb.append(", playMode=");
        sb.append(this.LIZJ);
        sb.append(", iconId=");
        sb.append(this.LIZLLL);
        sb.append(", loadStatus=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C17C4(Integer num, int i) {
        this(0, (i & 2) != 0 ? null : num, null, 0, 0);
    }

    public C17C4(int i, Integer num, Integer num2, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = i2;
        this.LJ = i3;
    }
}
