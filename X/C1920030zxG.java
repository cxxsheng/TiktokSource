package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zxG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920030zxG {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("time_delay")
    public final int LIZIZ;

    @SerializedName("left_icon_url")
    public final String LIZJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZLLL;

    @SerializedName("sub_title")
    public final String LJ;

    @SerializedName("button_text")
    public final String LJFF;

    @SerializedName("open_url")
    public final String LJI;

    @SerializedName("skip_login_check")
    public final boolean LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1920030zxG)) {
            return false;
        }
        C1920030zxG c1920030zxG = (C1920030zxG) obj;
        return Intrinsics.areEqual(this.LIZ, c1920030zxG.LIZ) && this.LIZIZ == c1920030zxG.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1920030zxG.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1920030zxG.LIZLLL) && Intrinsics.areEqual(this.LJ, c1920030zxG.LJ) && Intrinsics.areEqual(this.LJFF, c1920030zxG.LJFF) && Intrinsics.areEqual(this.LJI, c1920030zxG.LJI) && this.LJII == c1920030zxG.LJII;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        return ((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + (this.LJII ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalSurveyBannerInfo(id=");
        sb.append(this.LIZ);
        sb.append(", timeDelay=");
        sb.append(this.LIZIZ);
        sb.append(", leftIconUrl=");
        sb.append(this.LIZJ);
        sb.append(", title=");
        sb.append(this.LIZLLL);
        sb.append(", subTitle=");
        sb.append(this.LJ);
        sb.append(", buttonText=");
        sb.append(this.LJFF);
        sb.append(", openUrl=");
        sb.append(this.LJI);
        sb.append(", skipLoginCheck=");
        sb.append(this.LJII);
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
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJI;
    }

    public final boolean LJ() {
        return this.LJII;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public final int LJI() {
        return this.LIZIZ;
    }

    public final String LJII() {
        return this.LIZLLL;
    }

    public C1920030zxG() {
        this(null, 0, null, null, null, null, null, false);
    }

    public C1920030zxG(String str, int i, String str2, String str3, String str4, String str5, String str6, boolean z) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = z;
    }
}
