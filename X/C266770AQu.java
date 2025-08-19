package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AQu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266770AQu {

    @SerializedName("popup_key")
    public final String LIZ;

    @SerializedName("head")
    public final C512701sQ LIZIZ;

    @SerializedName("popup_type")
    public final String LIZJ;

    @SerializedName(alternate = {"popup_lynx_config"}, value = "lynx_popup_config")
    public final C266790AQw LIZLLL;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final C0ADE LJ;

    @SerializedName("sub_title")
    public final C0ADE LJFF;

    @SerializedName("template_param")
    public final String LJI;

    @SerializedName("body")
    public final C0ADK LJII;

    @SerializedName("primary_button")
    public final C266780AQv LJIIIIZZ;

    @SerializedName("raw_data")
    public String LJIIIZ;

    @SerializedName("widget_list")
    public final List<Object> LJIIJ;

    @SerializedName("background")
    public final C261510A6o LJIIJJI;

    @SerializedName("log_extra")
    public final Map<String, String> LJIIL;

    @SerializedName("activity_name")
    public final String LJIILIIL;

    @SerializedName("toast")
    public final String LJIILJJIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C266770AQu)) {
            return false;
        }
        C266770AQu c266770AQu = (C266770AQu) obj;
        return Intrinsics.areEqual(this.LIZ, c266770AQu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c266770AQu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c266770AQu.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c266770AQu.LIZLLL) && Intrinsics.areEqual(this.LJ, c266770AQu.LJ) && Intrinsics.areEqual(this.LJFF, c266770AQu.LJFF) && Intrinsics.areEqual(this.LJI, c266770AQu.LJI) && Intrinsics.areEqual(this.LJII, c266770AQu.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c266770AQu.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c266770AQu.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c266770AQu.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c266770AQu.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c266770AQu.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c266770AQu.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c266770AQu.LJIILJJIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C512701sQ c512701sQ = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c512701sQ == null ? 0 : c512701sQ.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C266790AQw c266790AQw = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c266790AQw == null ? 0 : c266790AQw.hashCode())) * 31;
        C0ADE c0ade = this.LJ;
        int iHashCode5 = (iHashCode4 + (c0ade == null ? 0 : c0ade.hashCode())) * 31;
        C0ADE c0ade2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c0ade2 == null ? 0 : c0ade2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C0ADK c0adk = this.LJII;
        int iHashCode8 = (iHashCode7 + (c0adk == null ? 0 : c0adk.hashCode())) * 31;
        C266780AQv c266780AQv = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (c266780AQv == null ? 0 : c266780AQv.hashCode())) * 31;
        String str4 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<Object> list = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (list == null ? 0 : list.hashCode())) * 31;
        C261510A6o c261510A6o = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (c261510A6o == null ? 0 : c261510A6o.hashCode())) * 31;
        Map<String, String> map = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (map == null ? 0 : map.hashCode())) * 31;
        String str5 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIILJJIL;
        return iHashCode14 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        return "RewardPopupInfo(popupKey=" + this.LIZ + ", head=" + this.LIZIZ + ", popupType=" + this.LIZJ + ", lynxPopupConfig=" + this.LIZLLL + ", title=" + this.LJ + ", subTitle=" + this.LJFF + ", templateParam=" + this.LJI + ", body=" + this.LJII + ", primaryButton=" + this.LJIIIIZZ + ", rawData=" + this.LJIIIZ + ", widgetList=" + this.LJIIJ + ", background=" + this.LJIIJJI + ", logExtra=" + this.LJIIL + ", activityName=" + this.LJIILIIL + ", toast=" + this.LJIILJJIL + ')';
    }

    public final String LIZ() {
        return this.LJIIIZ;
    }

    public C266770AQu() {
        this(null, null, "", null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public C266770AQu(String str, C512701sQ c512701sQ, String str2, C266790AQw c266790AQw, C0ADE c0ade, C0ADE c0ade2, String str3, C0ADK c0adk, C266780AQv c266780AQv, String str4, List<Object> list, C261510A6o c261510A6o, Map<String, String> map, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = c512701sQ;
        this.LIZJ = str2;
        this.LIZLLL = c266790AQw;
        this.LJ = c0ade;
        this.LJFF = c0ade2;
        this.LJI = str3;
        this.LJII = c0adk;
        this.LJIIIIZZ = c266780AQv;
        this.LJIIIZ = str4;
        this.LJIIJ = list;
        this.LJIIJJI = c261510A6o;
        this.LJIIL = map;
        this.LJIILIIL = str5;
        this.LJIILJJIL = str6;
    }
}
