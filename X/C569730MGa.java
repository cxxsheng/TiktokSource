package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MGa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C569730MGa {

    @SerializedName("msg_cover")
    public String LIZ;

    @SerializedName("msg_cover_no_btn")
    public String LIZIZ;

    @SerializedName("ref_msg_cover")
    public String LIZJ;

    @SerializedName("ref_msg_cover_no_btn")
    public String LIZLLL;

    @SerializedName("banner_icon")
    public String LJ;

    @SerializedName("history_list_bg_image_start")
    public String LJFF;

    @SerializedName("history_list_bg_image_not_completed")
    public String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C569730MGa)) {
            return false;
        }
        C569730MGa c569730MGa = (C569730MGa) obj;
        return Intrinsics.areEqual(this.LIZ, c569730MGa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c569730MGa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c569730MGa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c569730MGa.LIZLLL) && Intrinsics.areEqual(this.LJ, c569730MGa.LJ) && Intrinsics.areEqual(this.LJFF, c569730MGa.LJFF) && Intrinsics.areEqual(this.LJI, c569730MGa.LJI);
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
        sb.append("ShootCardImgConfig(msgCover=");
        sb.append(this.LIZ);
        sb.append(", msgCoverEmpty=");
        sb.append(this.LIZIZ);
        sb.append(", refCover=");
        sb.append(this.LIZJ);
        sb.append(", refCoverEmpty=");
        sb.append(this.LIZLLL);
        sb.append(", bannerIcon=");
        sb.append(this.LJ);
        sb.append(", historyDialogBgImgStart=");
        sb.append(this.LJFF);
        sb.append(", historyDialogBgImg=");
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
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public C569730MGa() {
        this("", "", "", "", null, "", "");
    }

    public C569730MGa(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
    }
}
