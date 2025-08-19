package X;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.live_ad.utils.JsonToStringAdapter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ge4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2341291Ge4 {

    @SerializedName("card_infos")
    public final Map<String, C2341331Ge8> LIZ;

    @SerializedName("dynamic_icon_url")
    public final C1484910odS LIZIZ;

    @SerializedName("icon_url")
    public final C1484910odS LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C2341311Ge6 LIZLLL;

    @SerializedName("log_extra")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String LJ;

    @SerializedName("native_site_config")
    public final C2211411Ba4 LJFF;

    @SerializedName("room_id")
    public final String LJI;

    @SerializedName("web_title")
    public final String LJII;

    @SerializedName("web_url")
    public final String LJIIIIZZ;

    @SerializedName("anchor_id")
    public final String LJIIIZ;

    @SerializedName("server_time")
    public final long LJIIJ;

    @SerializedName("agg_preload_config")
    public final C2341401GeF LJIIJJI;

    @SerializedName("perf_log")
    public Map<String, ? extends Object> LJIIL;

    @SerializedName("life_component_atmosphere")
    public List<C2341141Gdp> LJIILIIL;

    @SerializedName("level_config")
    public final C965460b7d LJIILJJIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2341291Ge4)) {
            return false;
        }
        C2341291Ge4 c2341291Ge4 = (C2341291Ge4) obj;
        return Intrinsics.areEqual(this.LIZ, c2341291Ge4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2341291Ge4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2341291Ge4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2341291Ge4.LIZLLL) && Intrinsics.areEqual(this.LJ, c2341291Ge4.LJ) && Intrinsics.areEqual(this.LJFF, c2341291Ge4.LJFF) && Intrinsics.areEqual(this.LJI, c2341291Ge4.LJI) && Intrinsics.areEqual(this.LJII, c2341291Ge4.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2341291Ge4.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2341291Ge4.LJIIIZ) && this.LJIIJ == c2341291Ge4.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c2341291Ge4.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c2341291Ge4.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c2341291Ge4.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c2341291Ge4.LJIILJJIL);
    }

    public final int hashCode() {
        Map<String, C2341331Ge8> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        C1484910odS c1484910odS = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1484910odS == null ? 0 : c1484910odS.hashCode())) * 31;
        C1484910odS c1484910odS2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1484910odS2 == null ? 0 : c1484910odS2.hashCode())) * 31;
        C2341311Ge6 c2341311Ge6 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c2341311Ge6 == null ? 0 : c2341311Ge6.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        C2211411Ba4 c2211411Ba4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c2211411Ba4 == null ? 0 : c2211411Ba4.hashCode())) * 31;
        String str2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIZ;
        int iHashCode10 = str5 == null ? 0 : str5.hashCode();
        long j = this.LJIIJ;
        int i = (((iHashCode9 + iHashCode10) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        C2341401GeF c2341401GeF = this.LJIIJJI;
        int iHashCode11 = (i + (c2341401GeF == null ? 0 : c2341401GeF.hashCode())) * 31;
        Map<String, ? extends Object> map2 = this.LJIIL;
        int iHashCode12 = (iHashCode11 + (map2 == null ? 0 : map2.hashCode())) * 31;
        List<C2341141Gdp> list = this.LJIILIIL;
        int iHashCode13 = (iHashCode12 + (list == null ? 0 : list.hashCode())) * 31;
        C965460b7d c965460b7d = this.LJIILJJIL;
        return iHashCode13 + (c965460b7d != null ? c965460b7d.hashCode() : 0);
    }

    public final String toString() {
        return "GroupPurchaseComponentInfo(cardInfos=" + this.LIZ + ", dynamicIconUrl=" + this.LIZIZ + ", iconUrl=" + this.LIZJ + ", extra=" + this.LIZLLL + ", logExtra=" + this.LJ + ", native_site_config=" + this.LJFF + ", roomId=" + this.LJI + ", webTitle=" + this.LJII + ", webUrl=" + this.LJIIIIZZ + ", anchorId=" + this.LJIIIZ + ", serverTime=" + this.LJIIJ + ", aggPreloadConfig=" + this.LJIIJJI + ", perfLog=" + this.LJIIL + ", lifeComponentAtmosphere=" + this.LJIILIIL + ", levelConfig=" + this.LJIILJJIL + ')';
    }

    public final C2341401GeF LIZ() {
        return this.LJIIJJI;
    }

    public final Map<String, C2341331Ge8> LIZIZ() {
        return this.LIZ;
    }

    public final C1484910odS LIZJ() {
        return this.LIZIZ;
    }

    public final C2341311Ge6 LIZLLL() {
        return this.LIZLLL;
    }

    public final C965460b7d LJ() {
        return this.LJIILJJIL;
    }

    public final List<C2341141Gdp> LJFF() {
        return this.LJIILIIL;
    }

    public final String LJI() {
        return this.LJ;
    }

    public final C2211411Ba4 LJII() {
        return this.LJFF;
    }

    public final Map<String, Object> LJIIIIZZ() {
        return this.LJIIL;
    }

    public final long LJIIIZ() {
        return this.LJIIJ;
    }

    public final String LJIIJ() {
        return this.LJII;
    }

    public final String LJIIJJI() {
        return this.LJIIIIZZ;
    }

    public C2341291Ge4(Map<String, C2341331Ge8> map, C1484910odS c1484910odS, C1484910odS c1484910odS2, C2341311Ge6 c2341311Ge6, String str, C2211411Ba4 c2211411Ba4, String str2, String str3, String str4, String str5, long j, C2341401GeF c2341401GeF, Map<String, ? extends Object> map2, List<C2341141Gdp> list, C965460b7d c965460b7d) {
        this.LIZ = map;
        this.LIZIZ = c1484910odS;
        this.LIZJ = c1484910odS2;
        this.LIZLLL = c2341311Ge6;
        this.LJ = str;
        this.LJFF = c2211411Ba4;
        this.LJI = str2;
        this.LJII = str3;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = str5;
        this.LJIIJ = j;
        this.LJIIJJI = c2341401GeF;
        this.LJIIL = map2;
        this.LJIILIIL = list;
        this.LJIILJJIL = c965460b7d;
    }
}
