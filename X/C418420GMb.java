package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GMb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C418420GMb {

    @SerializedName("pet_count")
    public final Integer LIZ;

    @SerializedName("face_count")
    public final Integer LIZIZ;

    @SerializedName("faceCount")
    public final Integer LIZJ;

    @SerializedName("age")
    public final Integer LIZLLL;

    @SerializedName("gender")
    public final String LJ;

    @SerializedName("vlmInfo")
    public final String LJFF;

    @SerializedName("width")
    public final Integer LJI;

    @SerializedName("height")
    public final Integer LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C418420GMb)) {
            return false;
        }
        C418420GMb c418420GMb = (C418420GMb) obj;
        return Intrinsics.areEqual(this.LIZ, c418420GMb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c418420GMb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c418420GMb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c418420GMb.LIZLLL) && Intrinsics.areEqual(this.LJ, c418420GMb.LJ) && Intrinsics.areEqual(this.LJFF, c418420GMb.LJFF) && Intrinsics.areEqual(this.LJI, c418420GMb.LJI) && Intrinsics.areEqual(this.LJII, c418420GMb.LJII);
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
        String str = this.LJ;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num5 = this.LJI;
        int iHashCode7 = (iHashCode6 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.LJII;
        return iHashCode7 + (num6 != null ? num6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemoteRefImageInfo(petCount=");
        sb.append(this.LIZ);
        sb.append(", faceCount=");
        sb.append(this.LIZIZ);
        sb.append(", faceCountOld=");
        sb.append(this.LIZJ);
        sb.append(", age=");
        sb.append(this.LIZLLL);
        sb.append(", gender=");
        sb.append(this.LJ);
        sb.append(", vlmInfo=");
        sb.append(this.LJFF);
        sb.append(", width=");
        sb.append(this.LJI);
        sb.append(", height=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final Integer LJFF() {
        return this.LJII;
    }

    public final Integer LJI() {
        return this.LIZ;
    }

    public final String LJII() {
        return this.LJFF;
    }

    public final Integer LJIIIIZZ() {
        return this.LJI;
    }

    public final Integer LIZLLL() {
        Integer num = this.LIZIZ;
        if (num == null) {
            return this.LIZJ;
        }
        return num;
    }

    public C418420GMb() {
        this(null, null, null, null, null, null, null, null);
    }

    public static C418420GMb LIZ(C418420GMb c418420GMb) {
        Integer num = c418420GMb.LIZ;
        Integer num2 = c418420GMb.LIZIZ;
        Integer num3 = c418420GMb.LIZJ;
        Integer num4 = c418420GMb.LIZLLL;
        String str = c418420GMb.LJ;
        Integer num5 = c418420GMb.LJI;
        Integer num6 = c418420GMb.LJII;
        c418420GMb.getClass();
        return new C418420GMb(num, num2, num3, num4, str, null, num5, num6);
    }

    public C418420GMb(Integer num, Integer num2, Integer num3, Integer num4, String str, String str2, Integer num5, Integer num6) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = num5;
        this.LJII = num6;
    }
}
