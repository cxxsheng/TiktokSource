package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fRN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1131460fRN {

    @SerializedName("widget_type")
    public final int LIZ;

    @SerializedName("widget_name")
    public final String LIZIZ;

    @SerializedName("priority")
    public final int LIZJ;

    @SerializedName("gift_style")
    public final int LIZLLL;

    @SerializedName("expire_time")
    public final long LJ;

    @SerializedName("popup")
    public final C266770AQu LJFF;

    @SerializedName("enable_click")
    public final boolean LJI;

    @SerializedName("click_method")
    public final String LJII;

    @SerializedName("schema")
    public final String LJIIIIZZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final C1132940fTl LJIIIZ;

    @SerializedName("title_suffix")
    public final C1132940fTl LJIIJ;

    @SerializedName("sub_title")
    public final C1132940fTl LJIIJJI;

    @SerializedName("text_countdown")
    public final C1132940fTl LJIIL;

    @SerializedName("text_show")
    public final C1132940fTl LJIILIIL;

    @SerializedName("time_limit")
    public final long LJIILJJIL;

    @SerializedName("log_extra")
    public final Map<String, String> LJIILL;

    @SerializedName("widget_width")
    public final int LJIILLIIL;

    @SerializedName("widget_height")
    public final int LJIIZILJ;

    @SerializedName("widget_icon")
    public final C269070AZq LJIJ;

    @SerializedName("countdown")
    public final C615050Nxc LJIJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1131460fRN)) {
            return false;
        }
        C1131460fRN c1131460fRN = (C1131460fRN) obj;
        return this.LIZ == c1131460fRN.LIZ && Intrinsics.areEqual(this.LIZIZ, c1131460fRN.LIZIZ) && this.LIZJ == c1131460fRN.LIZJ && this.LIZLLL == c1131460fRN.LIZLLL && this.LJ == c1131460fRN.LJ && Intrinsics.areEqual(this.LJFF, c1131460fRN.LJFF) && this.LJI == c1131460fRN.LJI && Intrinsics.areEqual(this.LJII, c1131460fRN.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1131460fRN.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1131460fRN.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1131460fRN.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1131460fRN.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1131460fRN.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1131460fRN.LJIILIIL) && this.LJIILJJIL == c1131460fRN.LJIILJJIL && Intrinsics.areEqual(this.LJIILL, c1131460fRN.LJIILL) && this.LJIILLIIL == c1131460fRN.LJIILLIIL && this.LJIIZILJ == c1131460fRN.LJIIZILJ && Intrinsics.areEqual(this.LJIJ, c1131460fRN.LJIJ) && Intrinsics.areEqual(this.LJIJI, c1131460fRN.LJIJI);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (((((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        long j = this.LJ;
        int i2 = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        C266770AQu c266770AQu = this.LJFF;
        int iHashCode2 = (((i2 + (c266770AQu == null ? 0 : c266770AQu.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        String str2 = this.LJII;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIIIZZ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C1132940fTl c1132940fTl = this.LJIIIZ;
        int iHashCode5 = (iHashCode4 + (c1132940fTl == null ? 0 : c1132940fTl.hashCode())) * 31;
        C1132940fTl c1132940fTl2 = this.LJIIJ;
        int iHashCode6 = (iHashCode5 + (c1132940fTl2 == null ? 0 : c1132940fTl2.hashCode())) * 31;
        C1132940fTl c1132940fTl3 = this.LJIIJJI;
        int iHashCode7 = (iHashCode6 + (c1132940fTl3 == null ? 0 : c1132940fTl3.hashCode())) * 31;
        C1132940fTl c1132940fTl4 = this.LJIIL;
        int iHashCode8 = (iHashCode7 + (c1132940fTl4 == null ? 0 : c1132940fTl4.hashCode())) * 31;
        C1132940fTl c1132940fTl5 = this.LJIILIIL;
        int iHashCode9 = c1132940fTl5 == null ? 0 : c1132940fTl5.hashCode();
        long j2 = this.LJIILJJIL;
        int i3 = (((iHashCode8 + iHashCode9) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        Map<String, String> map = this.LJIILL;
        int iHashCode10 = (((((i3 + (map == null ? 0 : map.hashCode())) * 31) + this.LJIILLIIL) * 31) + this.LJIIZILJ) * 31;
        C269070AZq c269070AZq = this.LJIJ;
        int iHashCode11 = (iHashCode10 + (c269070AZq == null ? 0 : c269070AZq.hashCode())) * 31;
        C615050Nxc c615050Nxc = this.LJIJI;
        return iHashCode11 + (c615050Nxc != null ? c615050Nxc.hashCode() : 0);
    }

    public final String toString() {
        return "GiftPendantBottomWidgetModel(widgetType=" + this.LIZ + ", widgetName=" + this.LIZIZ + ", priority=" + this.LIZJ + ", giftStyle=" + this.LIZLLL + ", expireTime=" + this.LJ + ", popUp=" + this.LJFF + ", enableClick=" + this.LJI + ", clickMethod=" + this.LJII + ", schema=" + this.LJIIIIZZ + ", title=" + this.LJIIIZ + ", titleSuffix=" + this.LJIIJ + ", subTitle=" + this.LJIIJJI + ", textCountdown=" + this.LJIIL + ", textShow=" + this.LJIILIIL + ", timeLimit=" + this.LJIILJJIL + ", logExtra=" + this.LJIILL + ", widgetWidth=" + this.LJIILLIIL + ", widgetHeight=" + this.LJIIZILJ + ", widgetIcon=" + this.LJIJ + ", countDown=" + this.LJIJI + ')';
    }

    public final String LIZ() {
        return this.LJII;
    }

    public final Map<String, String> LIZIZ() {
        return this.LJIILL;
    }

    public final C266770AQu LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public C1131460fRN() {
        this(0, null, 0, 0, 0L, null, false, null, null, null, null, null, null, null, -1L, null, 60, 68, null, null);
    }

    public C1131460fRN(int i, String str, int i2, int i3, long j, C266770AQu c266770AQu, boolean z, String str2, String str3, C1132940fTl c1132940fTl, C1132940fTl c1132940fTl2, C1132940fTl c1132940fTl3, C1132940fTl c1132940fTl4, C1132940fTl c1132940fTl5, long j2, Map<String, String> map, int i4, int i5, C269070AZq c269070AZq, C615050Nxc c615050Nxc) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = j;
        this.LJFF = c266770AQu;
        this.LJI = z;
        this.LJII = str2;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = c1132940fTl;
        this.LJIIJ = c1132940fTl2;
        this.LJIIJJI = c1132940fTl3;
        this.LJIIL = c1132940fTl4;
        this.LJIILIIL = c1132940fTl5;
        this.LJIILJJIL = j2;
        this.LJIILL = map;
        this.LJIILLIIL = i4;
        this.LJIIZILJ = i5;
        this.LJIJ = c269070AZq;
        this.LJIJI = c615050Nxc;
    }
}
