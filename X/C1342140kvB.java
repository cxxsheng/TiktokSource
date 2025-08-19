package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kvB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1342140kvB {

    @SerializedName("large")
    public final String LIZ;

    @SerializedName("medium")
    public final String LIZIZ;

    @SerializedName("small")
    public final String LIZJ;

    @SerializedName("png_large")
    public final String LIZLLL;

    @SerializedName("png_medium")
    public final String LJ;

    @SerializedName("png_small")
    public final String LJFF;

    @SerializedName("url")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1342140kvB)) {
            return false;
        }
        C1342140kvB c1342140kvB = (C1342140kvB) obj;
        return Intrinsics.areEqual(this.LIZ, c1342140kvB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1342140kvB.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1342140kvB.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1342140kvB.LIZLLL) && Intrinsics.areEqual(this.LJ, c1342140kvB.LJ) && Intrinsics.areEqual(this.LJFF, c1342140kvB.LJFF) && Intrinsics.areEqual(this.LJI, c1342140kvB.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateCoverStruct(large=");
        sb.append(this.LIZ);
        sb.append(", medium=");
        sb.append(this.LIZIZ);
        sb.append(", small=");
        sb.append(this.LIZJ);
        sb.append(", png_large=");
        sb.append(this.LIZLLL);
        sb.append(", png_medium=");
        sb.append(this.LJ);
        sb.append(", png_small=");
        sb.append(this.LJFF);
        sb.append(", url=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final String LJI() {
        return this.LJI;
    }

    public C1342140kvB() {
        this(null, null, null, null, null, null, null);
    }

    public C1342140kvB(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
    }
}
