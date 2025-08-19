package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f5f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1118000f5f {

    @SerializedName("content_list")
    public final List<C968350bCI> LIZ;

    @SerializedName("shortcut_list")
    public final List<C1118010f5g> LIZIZ;

    @SerializedName("download_url")
    public final String LIZJ;

    @SerializedName("did")
    public final Long LIZLLL;

    @SerializedName("background_url_light")
    public final String LJ;

    @SerializedName("background_url_dark")
    public final String LJFF;

    @SerializedName("fallback_light_img")
    public final String LJI;

    @SerializedName("fallback_dark_img")
    public final String LJII;

    @SerializedName("template_type")
    public final String LJIIIIZZ;

    @SerializedName("default_schema")
    public final String LJIIIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final HashMap<String, String> LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1118000f5f)) {
            return false;
        }
        C1118000f5f c1118000f5f = (C1118000f5f) obj;
        return Intrinsics.areEqual(this.LIZ, c1118000f5f.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1118000f5f.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1118000f5f.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1118000f5f.LIZLLL) && Intrinsics.areEqual(this.LJ, c1118000f5f.LJ) && Intrinsics.areEqual(this.LJFF, c1118000f5f.LJFF) && Intrinsics.areEqual(this.LJI, c1118000f5f.LJI) && Intrinsics.areEqual(this.LJII, c1118000f5f.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1118000f5f.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1118000f5f.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1118000f5f.LJIIJ);
    }

    public final int hashCode() {
        List<C968350bCI> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<C1118010f5g> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        HashMap<String, String> map = this.LJIIJ;
        return iHashCode10 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "FeedWidgetResponse(contentList=" + this.LIZ + ", shortcutList=" + this.LIZIZ + ", downloadUrl=" + this.LIZJ + ", did=" + this.LIZLLL + ", backgroundUrlLight=" + this.LJ + ", backgroundUrlDark=" + this.LJFF + ", fallbackLightImg=" + this.LJI + ", fallbackDarkImg=" + this.LJII + ", templateType=" + this.LJIIIIZZ + ", defaultSchema=" + this.LJIIIZ + ", extra=" + this.LJIIJ + ')';
    }

    public final List<C968350bCI> LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LJIIIZ;
    }

    public final HashMap<String, String> LIZJ() {
        return this.LJIIJ;
    }

    public final String LIZLLL() {
        return this.LJII;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final List<C1118010f5g> LJFF() {
        return this.LIZIZ;
    }

    public final String LJI() {
        return this.LJIIIIZZ;
    }

    public C1118000f5f() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    public C1118000f5f(List<C968350bCI> list, List<C1118010f5g> list2, String str, Long l, String str2, String str3, String str4, String str5, String str6, String str7, HashMap<String, String> map) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = str;
        this.LIZLLL = l;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = str7;
        this.LJIIJ = map;
    }
}
