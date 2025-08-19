package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0exh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1113060exh {

    @SerializedName("click_target")
    public final String LIZ;

    @SerializedName("icon_schema")
    public final String LIZIZ;

    @SerializedName("icon_url")
    public final String LIZJ;

    @SerializedName("red_dot")
    public final Integer LIZLLL;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LJ;

    @SerializedName("red_dot_text")
    public final String LJFF;

    @SerializedName("icon_url_dark")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1113060exh)) {
            return false;
        }
        C1113060exh c1113060exh = (C1113060exh) obj;
        return Intrinsics.areEqual(this.LIZ, c1113060exh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1113060exh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1113060exh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1113060exh.LIZLLL) && Intrinsics.areEqual(this.LJ, c1113060exh.LJ) && Intrinsics.areEqual(this.LJFF, c1113060exh.LJFF) && Intrinsics.areEqual(this.LJI, c1113060exh.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Icon(clickTarget=");
        sb.append(this.LIZ);
        sb.append(", iconSchema=");
        sb.append(this.LIZIZ);
        sb.append(", iconUrl=");
        sb.append(this.LIZJ);
        sb.append(", redDot=");
        sb.append(this.LIZLLL);
        sb.append(", title=");
        sb.append(this.LJ);
        sb.append(", redDotText=");
        sb.append(this.LJFF);
        sb.append(", iconUrlDark=");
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

    public final Integer LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public C1113060exh() {
        this(null, null, null, null, null, null, null);
    }

    public C1113060exh(String str, String str2, String str3, Integer num, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = num;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
    }
}
