package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15mI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20661115mI {

    @SerializedName("im_info")
    public final C20661515mM LIZ;

    @SerializedName("detail_url")
    public final String LIZIZ;

    @SerializedName("share_template")
    public final String LIZJ;

    @SerializedName("qr_extra")
    public final String LIZLLL;

    @SerializedName("token_extra")
    public final String LJ;

    @SerializedName("share_scene")
    public final String LJFF;

    @SerializedName("ecom_share_track_params")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20661115mI)) {
            return false;
        }
        C20661115mI c20661115mI = (C20661115mI) obj;
        return Intrinsics.areEqual(this.LIZ, c20661115mI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20661115mI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20661115mI.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20661115mI.LIZLLL) && Intrinsics.areEqual(this.LJ, c20661115mI.LJ) && Intrinsics.areEqual(this.LJFF, c20661115mI.LJFF) && Intrinsics.areEqual(this.LJI, c20661115mI.LJI);
    }

    public final int hashCode() {
        C20661515mM c20661515mM = this.LIZ;
        int iHashCode = (c20661515mM == null ? 0 : c20661515mM.hashCode()) * 31;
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
        String str6 = this.LJI;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcomActivity(imInfo=");
        sb.append(this.LIZ);
        sb.append(", detailUrl=");
        sb.append(this.LIZIZ);
        sb.append(", shareTemplate=");
        sb.append(this.LIZJ);
        sb.append(", qrExtra=");
        sb.append(this.LIZLLL);
        sb.append(", tokenExtra=");
        sb.append(this.LJ);
        sb.append(", shareScene=");
        sb.append(this.LJFF);
        sb.append(", ecomShareTrackParams=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LJI;
    }

    public final C20661515mM LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final String LJI() {
        return this.LJ;
    }

    public C20661115mI() {
        this(null, null, null, null, null, null, null);
    }

    public C20661115mI(C20661515mM c20661515mM, String str, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = c20661515mM;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
    }
}
