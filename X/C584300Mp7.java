package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mp7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C584300Mp7 {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final Integer LJFF;
    public final Integer LJI;
    public final Integer LJII;
    public int LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C584300Mp7)) {
            return false;
        }
        C584300Mp7 c584300Mp7 = (C584300Mp7) obj;
        return this.LIZ == c584300Mp7.LIZ && this.LIZIZ == c584300Mp7.LIZIZ && this.LIZJ == c584300Mp7.LIZJ && this.LIZLLL == c584300Mp7.LIZLLL && this.LJ == c584300Mp7.LJ && Intrinsics.areEqual(this.LJFF, c584300Mp7.LJFF) && Intrinsics.areEqual(this.LJI, c584300Mp7.LJI) && Intrinsics.areEqual(this.LJII, c584300Mp7.LJII);
    }

    public final int hashCode() {
        int i = (((((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        Integer num = this.LJFF;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJI;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJII;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NAImagePreloadConfig(homePagePreload=");
        sb.append(this.LIZ);
        sb.append(", loadMorePreload=");
        sb.append(this.LIZIZ);
        sb.append(", slidePreloadNum=");
        sb.append(this.LIZJ);
        sb.append(", slideFastPreloadNum=");
        sb.append(this.LIZLLL);
        sb.append(", promotionImagePreload=");
        sb.append(this.LJ);
        sb.append(", loadMoreImmPreloadNum=");
        sb.append(this.LJFF);
        sb.append(", loadMoreRadicalizationNum=");
        sb.append(this.LJI);
        sb.append(", loadMoreRadicalizationScope=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C584300Mp7() {
        this(false, false, 0, 0, false, null, null, null);
    }

    public final int LIZ() {
        int i;
        if (this.LJIIIIZZ == 1 && (i = this.LIZLLL) > 0) {
            return i;
        }
        return this.LIZJ;
    }

    public C584300Mp7(boolean z, boolean z2, int i, int i2, boolean z3, Integer num, Integer num2, Integer num3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = z3;
        this.LJFF = num;
        this.LJI = num2;
        this.LJII = num3;
        this.LJIIIIZZ = -1;
    }
}
