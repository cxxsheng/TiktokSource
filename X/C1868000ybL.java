package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ybL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1868000ybL {

    @SerializedName("AddressLines")
    public final List<String> LIZ;

    @SerializedName("AdminArea")
    public final String LIZIZ;

    @SerializedName("Locality")
    public final String LIZJ;

    @SerializedName("PostalCode")
    public final String LIZLLL;

    @SerializedName("SubLocality")
    public final String LJ;

    @SerializedName("TimeZone")
    public final String LJFF;

    @SerializedName("aoi")
    public final List<C1868050ybQ> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1868000ybL)) {
            return false;
        }
        C1868000ybL c1868000ybL = (C1868000ybL) obj;
        return Intrinsics.areEqual(this.LIZ, c1868000ybL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1868000ybL.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1868000ybL.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1868000ybL.LIZLLL) && Intrinsics.areEqual(this.LJ, c1868000ybL.LJ) && Intrinsics.areEqual(this.LJFF, c1868000ybL.LJFF) && Intrinsics.areEqual(this.LJI, c1868000ybL.LJI);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<C1868050ybQ> list2 = this.LJI;
        return iHashCode6 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Place(AddressLines=");
        sb.append(this.LIZ);
        sb.append(", AdminArea=");
        sb.append((Object) this.LIZIZ);
        sb.append(", Locality=");
        sb.append((Object) this.LIZJ);
        sb.append(", PostalCode=");
        sb.append((Object) this.LIZLLL);
        sb.append(", SubLocality=");
        sb.append((Object) this.LJ);
        sb.append(", TimeZone=");
        sb.append((Object) this.LJFF);
        sb.append(", aoi=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1868050ybQ> LIZ() {
        return this.LJI;
    }

    public C1868000ybL(List<String> list, String str, String str2, String str3, String str4, String str5, List<C1868050ybQ> list2) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = list2;
    }
}
