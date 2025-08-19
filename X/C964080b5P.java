package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b5P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964080b5P {

    @SerializedName("gender")
    public final Integer LIZ;

    @SerializedName("birthday")
    public final String LIZIZ;

    @SerializedName("city")
    public final String LIZJ;

    @SerializedName("toast")
    public final String LIZLLL;

    @SerializedName("toast_int_value")
    public final Integer LJ;

    @SerializedName("status")
    public final Integer LJFF;

    @SerializedName("items")
    public final List<Object> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964080b5P)) {
            return false;
        }
        C964080b5P c964080b5P = (C964080b5P) obj;
        return Intrinsics.areEqual(this.LIZ, c964080b5P.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964080b5P.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c964080b5P.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c964080b5P.LIZLLL) && Intrinsics.areEqual(this.LJ, c964080b5P.LJ) && Intrinsics.areEqual(this.LJFF, c964080b5P.LJFF) && Intrinsics.areEqual(this.LJI, c964080b5P.LJI);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        List<Object> list = this.LJI;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMUserLabel(gender=");
        sb.append(this.LIZ);
        sb.append(", birthday=");
        sb.append(this.LIZIZ);
        sb.append(", city=");
        sb.append(this.LIZJ);
        sb.append(", toast=");
        sb.append(this.LIZLLL);
        sb.append(", toastIntValue=");
        sb.append(this.LJ);
        sb.append(", labelStatus=");
        sb.append(this.LJFF);
        sb.append(", itemInfo=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public final List<Object> LIZLLL() {
        return this.LJI;
    }

    public final Integer LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final Integer LJI() {
        return this.LJ;
    }

    public C964080b5P() {
        this(null, null, null, null, null, null, null);
    }

    public C964080b5P(Integer num, String str, String str2, String str3, Integer num2, Integer num3, List<Object> list) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = num2;
        this.LJFF = num3;
        this.LJI = list;
    }
}
