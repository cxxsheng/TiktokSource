package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qSi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1555130qSi {

    @SerializedName("tag")
    public final String LIZ;

    @SerializedName("refer")
    public final String LIZIZ;

    @SerializedName("forbidden_open_3rd_app")
    public final boolean LIZJ;

    @SerializedName("forbidden_open_form")
    public final boolean LIZLLL;

    @SerializedName("compliance_data")
    public final String LJ;

    @SerializedName("btm")
    public final String LJFF;

    @SerializedName("bcm")
    public final JsonObject LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1555130qSi)) {
            return false;
        }
        C1555130qSi c1555130qSi = (C1555130qSi) obj;
        return Intrinsics.areEqual(this.LIZ, c1555130qSi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1555130qSi.LIZIZ) && this.LIZJ == c1555130qSi.LIZJ && this.LIZLLL == c1555130qSi.LIZLLL && Intrinsics.areEqual(this.LJ, c1555130qSi.LJ) && Intrinsics.areEqual(this.LJFF, c1555130qSi.LJFF) && Intrinsics.areEqual(this.LJI, c1555130qSi.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str3 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        JsonObject jsonObject = this.LJI;
        return iHashCode4 + (jsonObject != null ? jsonObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenAdRouterModel(tag=");
        sb.append(this.LIZ);
        sb.append(", refer=");
        sb.append(this.LIZIZ);
        sb.append(", forbiddenOpen3rdApp=");
        sb.append(this.LIZJ);
        sb.append(", forbiddenOpenForm=");
        sb.append(this.LIZLLL);
        sb.append(", complianceData=");
        sb.append(this.LJ);
        sb.append(", btm=");
        sb.append(this.LJFF);
        sb.append(", bcm=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JsonObject LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public C1555130qSi() {
        this(null, "", false, false, null, null, null);
    }

    public C1555130qSi(String str, String str2, boolean z, boolean z2, String str3, String str4, JsonObject jsonObject) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = jsonObject;
    }
}
