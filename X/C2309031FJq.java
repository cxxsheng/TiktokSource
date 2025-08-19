package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FJq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2309031FJq {

    @SerializedName("tab_icon_left_spacing")
    public int LIZ;

    @SerializedName("tab_icon_size")
    public int LIZIZ;

    @SerializedName("rightmost_tab_icon_right_spacing")
    public int LIZJ;

    @SerializedName("tab_icon_right_spacing")
    public int LIZLLL;

    @SerializedName("cta_config")
    public C964040b5L LJ;

    @SerializedName("tab_text_spacing")
    public int LJFF;

    @SerializedName("red_dot_config")
    public C2309071FJu LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2309031FJq)) {
            return false;
        }
        C2309031FJq c2309031FJq = (C2309031FJq) obj;
        return this.LIZ == c2309031FJq.LIZ && this.LIZIZ == c2309031FJq.LIZIZ && this.LIZJ == c2309031FJq.LIZJ && this.LIZLLL == c2309031FJq.LIZLLL && Intrinsics.areEqual(this.LJ, c2309031FJq.LJ) && this.LJFF == c2309031FJq.LJFF && Intrinsics.areEqual(this.LJI, c2309031FJq.LJI);
    }

    public final int hashCode() {
        int i = ((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        C964040b5L c964040b5L = this.LJ;
        int iHashCode = (((i + (c964040b5L == null ? 0 : c964040b5L.hashCode())) * 31) + this.LJFF) * 31;
        C2309071FJu c2309071FJu = this.LJI;
        return iHashCode + (c2309071FJu != null ? c2309071FJu.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("V2Params(tabIconLeftSpacing=");
        sb.append(this.LIZ);
        sb.append(", tabIconSize=");
        sb.append(this.LIZIZ);
        sb.append(", rightmostTabIconRightSpacing=");
        sb.append(this.LIZJ);
        sb.append(", tabIconRightSpacing=");
        sb.append(this.LIZLLL);
        sb.append(", ctaConfig=");
        sb.append(this.LJ);
        sb.append(", tabTextSpacing=");
        sb.append(this.LJFF);
        sb.append(", redDotConfig=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C964040b5L LIZ() {
        return this.LJ;
    }

    public final C2309071FJu LIZIZ() {
        return this.LJI;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final int LJFF() {
        return this.LIZIZ;
    }

    public final int LJI() {
        return this.LJFF;
    }

    public C2309031FJq() {
        this(2, 8, 3, 6, null, 20, null);
    }

    public C2309031FJq(int i, int i2, int i3, int i4, C964040b5L c964040b5L, int i5, C2309071FJu c2309071FJu) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = c964040b5L;
        this.LJFF = i5;
        this.LJI = c2309071FJu;
    }
}
