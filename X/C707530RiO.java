package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RiO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C707530RiO {

    @SerializedName("single_tap")
    public final C698220RKf LIZ;

    @SerializedName("long_press")
    public final C698220RKf LIZIZ;

    @SerializedName("double_tap")
    public final C698220RKf LIZJ;

    @SerializedName("swipe_drag_mix")
    public final C698220RKf LIZLLL;

    @SerializedName("rotation")
    public final C698220RKf LJ;

    @SerializedName("scale")
    public final C698220RKf LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C707530RiO)) {
            return false;
        }
        C707530RiO c707530RiO = (C707530RiO) obj;
        return Intrinsics.areEqual(this.LIZ, c707530RiO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c707530RiO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c707530RiO.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c707530RiO.LIZLLL) && Intrinsics.areEqual(this.LJ, c707530RiO.LJ) && Intrinsics.areEqual(this.LJFF, c707530RiO.LJFF);
    }

    public final int hashCode() {
        C698220RKf c698220RKf = this.LIZ;
        int iHashCode = (c698220RKf == null ? 0 : c698220RKf.hashCode()) * 31;
        C698220RKf c698220RKf2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c698220RKf2 == null ? 0 : c698220RKf2.hashCode())) * 31;
        C698220RKf c698220RKf3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c698220RKf3 == null ? 0 : c698220RKf3.hashCode())) * 31;
        C698220RKf c698220RKf4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c698220RKf4 == null ? 0 : c698220RKf4.hashCode())) * 31;
        C698220RKf c698220RKf5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c698220RKf5 == null ? 0 : c698220RKf5.hashCode())) * 31;
        C698220RKf c698220RKf6 = this.LJFF;
        return iHashCode5 + (c698220RKf6 != null ? c698220RKf6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConsumerConfig(singleTapConfig=");
        sb.append(this.LIZ);
        sb.append(", longTapConfig=");
        sb.append(this.LIZIZ);
        sb.append(", doubleTapConfig=");
        sb.append(this.LIZJ);
        sb.append(", dragConfig=");
        sb.append(this.LIZLLL);
        sb.append(", rotationConfig=");
        sb.append(this.LJ);
        sb.append(", scaleConfig=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C698220RKf LIZ() {
        return this.LIZJ;
    }

    public final C698220RKf LIZIZ() {
        return this.LIZLLL;
    }

    public final C698220RKf LIZJ() {
        return this.LIZIZ;
    }

    public final C698220RKf LIZLLL() {
        return this.LJ;
    }

    public final C698220RKf LJ() {
        return this.LJFF;
    }

    public final C698220RKf LJFF() {
        return this.LIZ;
    }

    public C707530RiO() {
        this(new C698220RKf(false, false), new C698220RKf(false, false), new C698220RKf(false, false), new C698220RKf(false, false), new C698220RKf(false, false), new C698220RKf(false, false));
    }

    public C707530RiO(C698220RKf c698220RKf, C698220RKf c698220RKf2, C698220RKf c698220RKf3, C698220RKf c698220RKf4, C698220RKf c698220RKf5, C698220RKf c698220RKf6) {
        this.LIZ = c698220RKf;
        this.LIZIZ = c698220RKf2;
        this.LIZJ = c698220RKf3;
        this.LIZLLL = c698220RKf4;
        this.LJ = c698220RKf5;
        this.LJFF = c698220RKf6;
    }
}
