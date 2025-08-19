package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OHG, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OHG {
    public final int LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final Integer LJ;
    public final String LJFF;
    public final String LJI;

    public C0OHG() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OHG)) {
            return false;
        }
        C0OHG c0ohg = (C0OHG) obj;
        return this.LIZ == c0ohg.LIZ && this.LIZIZ == c0ohg.LIZIZ && this.LIZJ == c0ohg.LIZJ && this.LIZLLL == c0ohg.LIZLLL && Intrinsics.areEqual(this.LJ, c0ohg.LJ) && Intrinsics.areEqual(this.LJFF, c0ohg.LJFF) && Intrinsics.areEqual(this.LJI, c0ohg.LJI);
    }

    public final int hashCode() {
        int i = ((((((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Integer num = this.LJ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LJFF;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJI;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECSelectModel(selectCardPosition=");
        sb.append(this.LIZ);
        sb.append(", isUserAction=");
        sb.append(this.LIZIZ);
        sb.append(", isExpand=");
        sb.append(this.LIZJ);
        sb.append(", needAnim=");
        sb.append(this.LIZLLL);
        sb.append(", isReplayDefaultProduct=");
        sb.append(this.LJ);
        sb.append(", promotionId=");
        sb.append(this.LJFF);
        sb.append(", fragmentId=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0OHG(int i) {
        this(-1, false, false, false, null, null, null);
    }

    public static C0OHG LIZ(C0OHG c0ohg, int i, boolean z, boolean z2, int i2) {
        boolean z3;
        Integer num;
        String str;
        boolean z4 = z2;
        boolean z5 = z;
        int i3 = i;
        if ((i2 & 1) != 0) {
            i3 = c0ohg.LIZ;
        }
        if ((i2 & 2) != 0) {
            z5 = c0ohg.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            z4 = c0ohg.LIZJ;
        }
        if ((i2 & 8) != 0) {
            z3 = c0ohg.LIZLLL;
        } else {
            z3 = true;
        }
        String str2 = null;
        if ((i2 & 16) != 0) {
            num = c0ohg.LJ;
        } else {
            num = null;
        }
        if ((i2 & 32) != 0) {
            str = c0ohg.LJFF;
        } else {
            str = null;
        }
        if ((i2 & 64) != 0) {
            str2 = c0ohg.LJI;
        }
        c0ohg.getClass();
        return new C0OHG(i3, z5, z4, z3, num, str, str2);
    }

    public C0OHG(int i, boolean z, boolean z2, boolean z3, Integer num, String str, String str2) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = num;
        this.LJFF = str;
        this.LJI = str2;
    }
}
