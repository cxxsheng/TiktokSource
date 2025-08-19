package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s77, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1618620s77 {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("log_extra")
    public final String LIZIZ;

    @SerializedName("dynamic_icon_url")
    public final C1484910odS LIZJ;

    @SerializedName("open_url")
    public final String LIZLLL;

    @SerializedName("web_url")
    public final String LJ;

    @SerializedName("web_title")
    public final String LJFF;

    @SerializedName("poi_room_info")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1618620s77)) {
            return false;
        }
        C1618620s77 c1618620s77 = (C1618620s77) obj;
        return Intrinsics.areEqual(this.LIZ, c1618620s77.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1618620s77.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1618620s77.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1618620s77.LIZLLL) && Intrinsics.areEqual(this.LJ, c1618620s77.LJ) && Intrinsics.areEqual(this.LJFF, c1618620s77.LJFF) && Intrinsics.areEqual(this.LJI, c1618620s77.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1484910odS c1484910odS = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1484910odS == null ? 0 : c1484910odS.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupPurchaseItem(id=");
        sb.append(this.LIZ);
        sb.append(", logExtra=");
        sb.append(this.LIZIZ);
        sb.append(", dynamicIconUrl=");
        sb.append(this.LIZJ);
        sb.append(", openUrl=");
        sb.append(this.LIZLLL);
        sb.append(", webUrl=");
        sb.append(this.LJ);
        sb.append(", webTitle=");
        sb.append(this.LJFF);
        sb.append(", poiRoomInfo=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1484910odS LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public C1618620s77() {
        this(null, null, null, null, null, null, null);
    }

    public C1618620s77(String str, String str2, C1484910odS c1484910odS, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c1484910odS;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
    }
}
