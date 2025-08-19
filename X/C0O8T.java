package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O8T, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O8T {

    @SerializedName("width")
    public final int LIZ;

    @SerializedName("height")
    public final int LIZIZ;

    @SerializedName("left")
    public final Integer LIZJ;

    @SerializedName("right")
    public final Integer LIZLLL;

    @SerializedName("top")
    public final Integer LJ;

    @SerializedName("bottom")
    public final Integer LJFF;

    @SerializedName("z_position")
    public final Integer LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0O8T)) {
            return false;
        }
        C0O8T c0o8t = (C0O8T) obj;
        return this.LIZ == c0o8t.LIZ && this.LIZIZ == c0o8t.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0o8t.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0o8t.LIZLLL) && Intrinsics.areEqual(this.LJ, c0o8t.LJ) && Intrinsics.areEqual(this.LJFF, c0o8t.LJFF) && Intrinsics.areEqual(this.LJI, c0o8t.LJI);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        Integer num = this.LIZJ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJI;
        return iHashCode4 + (num5 != null ? num5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayoutInfo(width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", left=");
        sb.append(this.LIZJ);
        sb.append(", right=");
        sb.append(this.LIZLLL);
        sb.append(", top=");
        sb.append(this.LJ);
        sb.append(", bottom=");
        sb.append(this.LJFF);
        sb.append(", zPosition=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LJFF;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public final Integer LIZLLL() {
        return this.LIZLLL;
    }

    public final Integer LJ() {
        return this.LJ;
    }

    public final int LJFF() {
        return this.LIZ;
    }

    public final Integer LJI() {
        return this.LJI;
    }

    public C0O8T() {
        this(0, 0, null, null, null, null, null);
    }

    public C0O8T(int i, int i2, Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = num;
        this.LIZLLL = num2;
        this.LJ = num3;
        this.LJFF = num4;
        this.LJI = num5;
    }
}
