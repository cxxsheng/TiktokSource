package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NIV, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NIV {

    @SerializedName("dynamic_url")
    public String LIZ;

    @SerializedName("preload")
    public final Integer LIZIZ;

    @SerializedName("add_url_to_schema")
    public final Integer LIZJ;

    @SerializedName("use_na_gyl")
    public final Integer LIZLLL;

    @SerializedName("disable_prefetch")
    public final Integer LJ;

    @SerializedName("page_name")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NIV)) {
            return false;
        }
        C0NIV c0niv = (C0NIV) obj;
        return Intrinsics.areEqual(this.LIZ, c0niv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0niv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0niv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0niv.LIZLLL) && Intrinsics.areEqual(this.LJ, c0niv.LJ) && Intrinsics.areEqual(this.LJFF, c0niv.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str2 = this.LJFF;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcPreloadDynamicPath(dynamicUrl=");
        sb.append(this.LIZ);
        sb.append(", preload=");
        sb.append(this.LIZIZ);
        sb.append(", addUrlToSchema=");
        sb.append(this.LIZJ);
        sb.append(", useNaGyl=");
        sb.append(this.LIZLLL);
        sb.append(", disablePrefetch=");
        sb.append(this.LJ);
        sb.append(", pageName=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final Integer LJ() {
        return this.LIZIZ;
    }

    public final Integer LJFF() {
        return this.LIZLLL;
    }

    public C0NIV() {
        this(null, null, null, null, null, null);
    }

    public final void LJI(String str) {
        this.LIZ = str;
    }

    public C0NIV(String str, Integer num, Integer num2, Integer num3, Integer num4, String str2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = num3;
        this.LJ = num4;
        this.LJFF = str2;
    }
}
