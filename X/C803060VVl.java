package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VVl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C803060VVl {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LIZIZ;

    @SerializedName("abandon_button")
    public String LIZJ;

    @SerializedName("confirm_button")
    public String LIZLLL;

    @SerializedName("confirm_url")
    public String LJ;

    @SerializedName("message_model")
    public String LJFF;

    @SerializedName("has_notice")
    public boolean LJI;

    @SerializedName("error_code")
    public Integer LJII;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String LJIIIIZZ;

    @SerializedName("notice_name")
    public String LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C803060VVl)) {
            return false;
        }
        C803060VVl c803060VVl = (C803060VVl) obj;
        return Intrinsics.areEqual(this.LIZ, c803060VVl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c803060VVl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c803060VVl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c803060VVl.LIZLLL) && Intrinsics.areEqual(this.LJ, c803060VVl.LJ) && Intrinsics.areEqual(this.LJFF, c803060VVl.LJFF) && this.LJI == c803060VVl.LJI && Intrinsics.areEqual(this.LJII, c803060VVl.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c803060VVl.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c803060VVl.LJIIIZ);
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
        int iHashCode6 = (((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        Integer num = this.LJII;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        String str7 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIIZ;
        return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SafeInfoUserPassportNoticeData(title=");
        sb.append(this.LIZ);
        sb.append(", content=");
        sb.append(this.LIZIZ);
        sb.append(", abandonButton=");
        sb.append(this.LIZJ);
        sb.append(", confirmButton=");
        sb.append(this.LIZLLL);
        sb.append(", confirmUrl=");
        sb.append(this.LJ);
        sb.append(", messageModel=");
        sb.append(this.LJFF);
        sb.append(", hasNotice=");
        sb.append(this.LJI);
        sb.append(", errorCode=");
        sb.append(this.LJII);
        sb.append(", description=");
        sb.append(this.LJIIIIZZ);
        sb.append(", noticeName=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LJIIIZ;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public C803060VVl() {
        this("", "", "", "", "", "", false, 0, "", "");
    }

    public C803060VVl(String str, String str2, String str3, String str4, String str5, String str6, boolean z, Integer num, String str7, String str8) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = z;
        this.LJII = num;
        this.LJIIIIZZ = str7;
        this.LJIIIZ = str8;
    }
}
