package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0koq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338210koq {

    @SerializedName("cover")
    public String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZIZ;

    @SerializedName("title_right_icon")
    public String LIZJ;

    @SerializedName("sub_title")
    public String LIZLLL;

    @SerializedName("btn_text")
    public String LJ;

    @SerializedName("btn_left_icon")
    public String LJFF;

    @SerializedName("layout_schema")
    public String LJI;

    @SerializedName("btn_schema")
    public String LJII;

    @SerializedName("mob_json_string")
    public String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1338210koq)) {
            return false;
        }
        C1338210koq c1338210koq = (C1338210koq) obj;
        return Intrinsics.areEqual(this.LIZ, c1338210koq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1338210koq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1338210koq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1338210koq.LIZLLL) && Intrinsics.areEqual(this.LJ, c1338210koq.LJ) && Intrinsics.areEqual(this.LJFF, c1338210koq.LJFF) && Intrinsics.areEqual(this.LJI, c1338210koq.LJI) && Intrinsics.areEqual(this.LJII, c1338210koq.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1338210koq.LJIIIIZZ);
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
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIIIZZ;
        return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InterestData(cover=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", titleRightIcon=");
        sb.append(this.LIZJ);
        sb.append(", subTitle=");
        sb.append(this.LIZLLL);
        sb.append(", btnText=");
        sb.append(this.LJ);
        sb.append(", btnLeftIcon=");
        sb.append(this.LJFF);
        sb.append(", layoutSchema=");
        sb.append(this.LJI);
        sb.append(", btnSchema=");
        sb.append(this.LJII);
        sb.append(", mobJsonString=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LJII;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final String LJFF() {
        return this.LJIIIIZZ;
    }

    public final String LJI() {
        return this.LIZLLL;
    }

    public final String LJII() {
        return this.LIZIZ;
    }

    public final String LJIIIIZZ() {
        return this.LIZJ;
    }

    public C1338210koq() {
        this(null, "null", "null", "null", null, null, null, null, null);
    }

    public C1338210koq(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
        this.LJIIIIZZ = str9;
    }
}
