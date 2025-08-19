package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bF4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970070bF4 {

    @SerializedName("bottom_text")
    public final String LIZ;

    @SerializedName("button")
    public final C962840b3P LIZIZ;

    @SerializedName("desc")
    public final String LIZJ;

    @SerializedName("icon")
    public final String LIZLLL;

    @SerializedName("popup_style")
    public final Integer LJ;

    @SerializedName("sub_button")
    public final C417401d3 LJFF;

    @SerializedName("sub_desc")
    public final String LJI;

    @SerializedName("sub_title")
    public final String LJII;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C970070bF4)) {
            return false;
        }
        C970070bF4 c970070bF4 = (C970070bF4) obj;
        return Intrinsics.areEqual(this.LIZ, c970070bF4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c970070bF4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c970070bF4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c970070bF4.LIZLLL) && Intrinsics.areEqual(this.LJ, c970070bF4.LJ) && Intrinsics.areEqual(this.LJFF, c970070bF4.LJFF) && Intrinsics.areEqual(this.LJI, c970070bF4.LJI) && Intrinsics.areEqual(this.LJII, c970070bF4.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c970070bF4.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C962840b3P c962840b3P = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c962840b3P == null ? 0 : c962840b3P.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        C417401d3 c417401d3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c417401d3 == null ? 0 : c417401d3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        return iHashCode8 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Popup(bottom_text=");
        sb.append(this.LIZ);
        sb.append(", button=");
        sb.append(this.LIZIZ);
        sb.append(", desc=");
        sb.append(this.LIZJ);
        sb.append(", icon=");
        sb.append(this.LIZLLL);
        sb.append(", popup_style=");
        sb.append(this.LJ);
        sb.append(", sub_button=");
        sb.append(this.LJFF);
        sb.append(", sub_desc=");
        sb.append(this.LJI);
        sb.append(", sub_title=");
        sb.append(this.LJII);
        sb.append(", title=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C962840b3P LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LJII;
    }

    public final String LIZLLL() {
        return this.LJIIIIZZ;
    }

    public C970070bF4() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C970070bF4(String str, C962840b3P c962840b3P, String str2, String str3, Integer num, C417401d3 c417401d3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = c962840b3P;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = num;
        this.LJFF = c417401d3;
        this.LJI = str4;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
    }
}
