package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k0s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1307230k0s {

    @SerializedName("resource_id")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("cover")
    public final UrlStruct LIZJ;

    @SerializedName("land_type")
    public final Integer LIZLLL;

    @SerializedName("sub_title")
    public final String LJ;

    @SerializedName("button_text")
    public final String LJFF;

    @SerializedName("value")
    public final String LJI;

    @SerializedName("schema")
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1307230k0s)) {
            return false;
        }
        C1307230k0s c1307230k0s = (C1307230k0s) obj;
        return Intrinsics.areEqual(this.LIZ, c1307230k0s.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1307230k0s.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1307230k0s.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1307230k0s.LIZLLL) && Intrinsics.areEqual(this.LJ, c1307230k0s.LJ) && Intrinsics.areEqual(this.LJFF, c1307230k0s.LJFF) && Intrinsics.areEqual(this.LJI, c1307230k0s.LJI) && Intrinsics.areEqual(this.LJII, c1307230k0s.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlStruct urlStruct = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (urlStruct == null ? 0 : urlStruct.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJII;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenGuideCard(resourceId=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", cover=");
        sb.append(this.LIZJ);
        sb.append(", landType=");
        sb.append(this.LIZLLL);
        sb.append(", subTitle=");
        sb.append(this.LJ);
        sb.append(", buttonText=");
        sb.append(this.LJFF);
        sb.append(", value=");
        sb.append(this.LJI);
        sb.append(", schema=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final UrlStruct LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LJII;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public final String LJII() {
        return this.LJI;
    }

    public C1307230k0s() {
        this(null, null, null, null, null, null, null, null);
    }

    public C1307230k0s(String str, String str2, UrlStruct urlStruct, Integer num, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = urlStruct;
        this.LIZLLL = num;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = str6;
    }
}
