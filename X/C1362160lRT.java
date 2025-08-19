package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lRT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1362160lRT {

    @SerializedName("img_url")
    public final UrlStruct LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("desc")
    public final String LIZJ;

    @SerializedName("schema")
    public final String LIZLLL;

    @SerializedName("background_color_start")
    public final String LJ;

    @SerializedName("background_color_end")
    public final String LJFF;

    @SerializedName("banner_color")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1362160lRT)) {
            return false;
        }
        C1362160lRT c1362160lRT = (C1362160lRT) obj;
        return Intrinsics.areEqual(this.LIZ, c1362160lRT.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1362160lRT.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1362160lRT.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1362160lRT.LIZLLL) && Intrinsics.areEqual(this.LJ, c1362160lRT.LJ) && Intrinsics.areEqual(this.LJFF, c1362160lRT.LJFF) && Intrinsics.areEqual(this.LJI, c1362160lRT.LJI);
    }

    public final int hashCode() {
        UrlStruct urlStruct = this.LIZ;
        int iHashCode = (urlStruct == null ? 0 : urlStruct.hashCode()) * 31;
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
        sb.append("F2fBannerInfo(img_url=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", desc=");
        sb.append(this.LIZJ);
        sb.append(", schema=");
        sb.append(this.LIZLLL);
        sb.append(", background_color_start=");
        sb.append(this.LJ);
        sb.append(", background_color_end=");
        sb.append(this.LJFF);
        sb.append(", bannerColor=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final UrlStruct LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public C1362160lRT() {
        this(null, null, null, null, null, null, null);
    }

    public C1362160lRT(UrlStruct urlStruct, String str, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = urlStruct;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
    }
}
