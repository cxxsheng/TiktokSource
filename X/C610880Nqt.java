package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nqt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C610880Nqt {
    public Float LIZ;
    public Float LIZIZ;
    public Float LIZJ;
    public Integer LIZLLL;
    public Integer LJ;
    public Integer LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C610880Nqt)) {
            return false;
        }
        C610880Nqt c610880Nqt = (C610880Nqt) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c610880Nqt.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c610880Nqt.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c610880Nqt.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c610880Nqt.LIZLLL) && Intrinsics.areEqual(this.LJ, c610880Nqt.LJ) && Intrinsics.areEqual(this.LJFF, c610880Nqt.LJFF);
    }

    public final int hashCode() {
        Float f = this.LIZ;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Float f2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJFF;
        return iHashCode5 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabScrollState(selectedPositionX=");
        sb.append(this.LIZ);
        sb.append(", prevPositionX=");
        sb.append(this.LIZIZ);
        sb.append(", nextPositionX=");
        sb.append(this.LIZJ);
        sb.append(", selectedPositionWidth=");
        sb.append(this.LIZLLL);
        sb.append(", prevPositionWidth=");
        sb.append(this.LJ);
        sb.append(", nextPositionWidth=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZ(int i, Float f, Integer num) {
        if (f != null) {
            f.floatValue();
            if (num != null) {
                num.intValue();
                float f2 = i;
                if (f2 >= f.floatValue() && f2 < f.floatValue() + num.intValue()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public C610880Nqt(Float f, Float f2, Float f3, Integer num, Integer num2, Integer num3) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = num;
        this.LJ = num2;
        this.LJFF = num3;
    }
}
