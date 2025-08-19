package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Na, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21570319Na {

    @SerializedName("logo")
    public final String LIZ;

    @SerializedName("logo_w")
    public final int LIZIZ;

    @SerializedName("logo_h")
    public final int LIZJ;

    @SerializedName("android_package_name")
    public final String LIZLLL;

    @SerializedName("android_download_url")
    public final String LJ;

    @SerializedName("user_link")
    public final String LJFF;

    @SerializedName("detail_link")
    public final String LJI;

    @SerializedName("android_laxin_url")
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21570319Na)) {
            return false;
        }
        C21570319Na c21570319Na = (C21570319Na) obj;
        return Intrinsics.areEqual(this.LIZ, c21570319Na.LIZ) && this.LIZIZ == c21570319Na.LIZIZ && this.LIZJ == c21570319Na.LIZJ && Intrinsics.areEqual(this.LIZLLL, c21570319Na.LIZLLL) && Intrinsics.areEqual(this.LJ, c21570319Na.LJ) && Intrinsics.areEqual(this.LJFF, c21570319Na.LJFF) && Intrinsics.areEqual(this.LJI, c21570319Na.LJI) && Intrinsics.areEqual(this.LJII, c21570319Na.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJII;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XiGuaConfigData(xiguaIcon=");
        sb.append(this.LIZ);
        sb.append(", logoWidth=");
        sb.append(this.LIZIZ);
        sb.append(", logoHeight=");
        sb.append(this.LIZJ);
        sb.append(", packageName=");
        sb.append(this.LIZLLL);
        sb.append(", downloadUrl=");
        sb.append(this.LJ);
        sb.append(", userLink=");
        sb.append(this.LJFF);
        sb.append(", detailLink=");
        sb.append(this.LJI);
        sb.append(", laxinUrl=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C21570319Na() {
        this("https://lf3-cdn-tos.douyinstatic.com/obj/aweme-client-static-resource/landscape_xigua_logo.png", 90, 24, "com.ss.android.article.video", "https://lf1-ttcdn-tos.pstatp.com/obj/rocketpackagebackup/inner_update/bXvSL1596512333VideoArticle_update_v4.7.0_1cf0371.apk", "snssdk32://pgcprofile", "snssdk32://detail", "https://z.ixigua.com/UJUM");
    }

    public C21570319Na(String str, int i, int i2, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = str6;
    }
}
