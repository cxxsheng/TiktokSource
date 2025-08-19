package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zxF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920020zxF {

    @SerializedName("head_image_url")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("sub_title_before_star")
    public final String LIZJ;

    @SerializedName("star_url")
    public final String LIZLLL;

    @SerializedName("sub_title_after_star")
    public final String LJ;

    @SerializedName("button_text")
    public final String LJFF;

    @SerializedName("force_show")
    public final Boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1920020zxF)) {
            return false;
        }
        C1920020zxF c1920020zxF = (C1920020zxF) obj;
        return Intrinsics.areEqual(this.LIZ, c1920020zxF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1920020zxF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1920020zxF.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1920020zxF.LIZLLL) && Intrinsics.areEqual(this.LJ, c1920020zxF.LJ) && Intrinsics.areEqual(this.LJFF, c1920020zxF.LJFF) && Intrinsics.areEqual(this.LJI, c1920020zxF.LJI);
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
        Boolean bool = this.LJI;
        return iHashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(headImageUrl=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", subTitleBeforeStar=");
        sb.append(this.LIZJ);
        sb.append(", starUrl=");
        sb.append(this.LIZLLL);
        sb.append(", subTitleAfterStar=");
        sb.append(this.LJ);
        sb.append(", buttonText=");
        sb.append(this.LJFF);
        sb.append(", forceShow=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public C1920020zxF() {
        this(null, null, null, null, null, null, Boolean.FALSE);
    }

    public C1920020zxF(String str, String str2, String str3, String str4, String str5, String str6, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = bool;
    }
}
