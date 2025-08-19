package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E28, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E28 {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final Float LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0E28)) {
            return false;
        }
        C0E28 c0e28 = (C0E28) obj;
        return Intrinsics.areEqual(this.LIZ, c0e28.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0e28.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0e28.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0e28.LIZLLL) && Intrinsics.areEqual(this.LJ, c0e28.LJ) && Intrinsics.areEqual((Object) this.LJFF, (Object) c0e28.LJFF);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Float f = this.LJFF;
        return iHashCode5 + (f != null ? f.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabTextSliceStyle(bgColor=");
        sb.append(this.LIZ);
        sb.append(", fontSizeSp=");
        sb.append(this.LIZIZ);
        sb.append(", fontColor=");
        sb.append(this.LIZJ);
        sb.append(", margin_vertical=");
        sb.append(this.LIZLLL);
        sb.append(", borderColor=");
        sb.append(this.LJ);
        sb.append(", borderWidth=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0E28() {
        this(null, null, null, null, null, null);
    }

    public C0E28(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Float f) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = num5;
        this.LJFF = f;
    }
}
