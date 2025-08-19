package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FvS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2326591FvS {

    @SerializedName("index")
    public final Integer LIZ;

    @SerializedName("resource_type")
    public final Integer LIZIZ;

    @SerializedName("text")
    public final String LIZJ;

    @SerializedName("font_size")
    public final int LIZLLL;

    @SerializedName("font_color")
    public final String LJ;

    @SerializedName("image")
    public final String LJFF;

    @SerializedName("height")
    public final int LJI;

    @SerializedName("width")
    public final int LJII;

    @SerializedName("padding")
    public final C1877320yqN LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2326591FvS)) {
            return false;
        }
        C2326591FvS c2326591FvS = (C2326591FvS) obj;
        return Intrinsics.areEqual(this.LIZ, c2326591FvS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2326591FvS.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2326591FvS.LIZJ) && this.LIZLLL == c2326591FvS.LIZLLL && Intrinsics.areEqual(this.LJ, c2326591FvS.LJ) && Intrinsics.areEqual(this.LJFF, c2326591FvS.LJFF) && this.LJI == c2326591FvS.LJI && this.LJII == c2326591FvS.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c2326591FvS.LJIIIIZZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL) * 31;
        String str2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode5 = (((((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJI) * 31) + this.LJII) * 31;
        C1877320yqN c1877320yqN = this.LJIIIIZZ;
        return iHashCode5 + (c1877320yqN != null ? c1877320yqN.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShopWindowProfileCardSubtitleVO(index=");
        sb.append(this.LIZ);
        sb.append(", resourceType=");
        sb.append(this.LIZIZ);
        sb.append(", text=");
        sb.append(this.LIZJ);
        sb.append(", fontSize=");
        sb.append(this.LIZLLL);
        sb.append(", fontColor=");
        sb.append(this.LJ);
        sb.append(", image=");
        sb.append(this.LJFF);
        sb.append(", height=");
        sb.append(this.LJI);
        sb.append(", width=");
        sb.append(this.LJII);
        sb.append(", padding=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final C1877320yqN LJ() {
        return this.LJIIIIZZ;
    }

    public final Integer LJFF() {
        return this.LIZIZ;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    public final int LJII() {
        return this.LJII;
    }

    public C2326591FvS() {
        this(null, null, null, 0, null, null, 0, 0, null);
    }

    public C2326591FvS(Integer num, Integer num2, String str, int i, String str2, String str3, int i2, int i3, C1877320yqN c1877320yqN) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = str;
        this.LIZLLL = i;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = i2;
        this.LJII = i3;
        this.LJIIIIZZ = c1877320yqN;
    }
}
