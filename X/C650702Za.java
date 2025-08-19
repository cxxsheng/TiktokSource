package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Za, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C650702Za {

    @SerializedName("gradient_start")
    public final String LIZ;

    @SerializedName("gradient_end")
    public final String LIZIZ;

    @SerializedName("gradient_direction")
    public final int LIZJ;

    @SerializedName("tilt_angle")
    public final int LIZLLL;

    @SerializedName("outer_strokes")
    public final int LJ;

    @SerializedName("stroke_gradient")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C650702Za)) {
            return false;
        }
        C650702Za c650702Za = (C650702Za) obj;
        return Intrinsics.areEqual(this.LIZ, c650702Za.LIZ) && Intrinsics.areEqual(this.LIZIZ, c650702Za.LIZIZ) && this.LIZJ == c650702Za.LIZJ && this.LIZLLL == c650702Za.LIZLLL && this.LJ == c650702Za.LJ && Intrinsics.areEqual(this.LJFF, c650702Za.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        String str3 = this.LJFF;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyTabTextStruct(startGradientColor=");
        sb.append(this.LIZ);
        sb.append(", endGradientColor=");
        sb.append(this.LIZIZ);
        sb.append(", gradientDirection=");
        sb.append(this.LIZJ);
        sb.append(", skewAngle=");
        sb.append(this.LIZLLL);
        sb.append(", textStroke=");
        sb.append(this.LJ);
        sb.append(", textStrokeColor=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C650702Za() {
        this("", "", 1, 0, 0, "");
    }

    public C650702Za(String str, String str2, int i, int i2, int i3, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = str3;
    }
}
