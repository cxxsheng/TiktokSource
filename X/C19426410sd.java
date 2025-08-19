package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10sd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19426410sd {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("text_size")
    public final int LIZIZ;

    @SerializedName("horizontal_padding")
    public final float LIZJ;

    @SerializedName("vertical_padding")
    public final float LIZLLL;

    @SerializedName("text_color")
    public final String LJ;

    @SerializedName("bg_color")
    public final String LJFF;

    @SerializedName("radius")
    public final int LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19426410sd)) {
            return false;
        }
        C19426410sd c19426410sd = (C19426410sd) obj;
        return Intrinsics.areEqual(this.LIZ, c19426410sd.LIZ) && this.LIZIZ == c19426410sd.LIZIZ && Float.compare(this.LIZJ, c19426410sd.LIZJ) == 0 && Float.compare(this.LIZLLL, c19426410sd.LIZLLL) == 0 && Intrinsics.areEqual(this.LJ, c19426410sd.LJ) && Intrinsics.areEqual(this.LJFF, c19426410sd.LJFF) && this.LJI == c19426410sd.LJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31;
        String str2 = this.LJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RelationTagConfig(text=");
        sb.append(this.LIZ);
        sb.append(", textSize=");
        sb.append(this.LIZIZ);
        sb.append(", horizontalPadding=");
        sb.append(this.LIZJ);
        sb.append(", verticalPadding=");
        sb.append(this.LIZLLL);
        sb.append(", textColor=");
        sb.append(this.LJ);
        sb.append(", bgColor=");
        sb.append(this.LJFF);
        sb.append(", radius=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final float LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final int LJFF() {
        return this.LIZIZ;
    }

    public final float LJI() {
        return this.LIZLLL;
    }

    public C19426410sd() {
        this(null, 10, 3.0f, 0.5f, "#99161823", "#0D161823", 2);
    }

    public C19426410sd(String str, int i, float f, float f2, String str2, String str3, int i2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = f;
        this.LIZLLL = f2;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = i2;
    }
}
