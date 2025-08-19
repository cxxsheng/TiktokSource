package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.basic.experiment.GrouponTopToolEntranceExp;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0bMd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C974760bMd {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("new_framework")
    public final int LIZIZ;

    @SerializedName("valid_days")
    public final int LIZJ;

    @SerializedName("precreate_valid_days")
    public final int LIZLLL;

    @SerializedName("preload_interval_seconds")
    public final int LJ;

    @SerializedName("cold_start_preload_delay_time")
    public final long LJFF;

    @SerializedName("diamond_lynx_config")
    public final List<C968030bBm> LJI;

    @SerializedName("diamond_merged_lynx_config")
    public final List<C968030bBm> LJII;

    @SerializedName("feeds_lynx_config")
    public final List<C968030bBm> LJIIIIZZ;

    @SerializedName("feeds_saas_lynx_config")
    public final List<C968030bBm> LJIIIZ;

    @SerializedName("cache_lynx_config")
    public final List<C968030bBm> LJIIJ;

    @SerializedName("fallback_feeds_lynx_config")
    public final List<C968030bBm> LJIIJJI;

    @SerializedName("fallback_feeds_saas_lynx_config")
    public final List<C968030bBm> LJIIL;

    @SerializedName("precreate_feeds_saas_lynx_config")
    public final List<C968030bBm> LJIILIIL;

    @SerializedName("precreate_diamond_merged_lynx_config")
    public final List<C968030bBm> LJIILJJIL;

    @SerializedName("preload_feed_lynx_config")
    public final List<C968040bBn> LJIILL;

    @SerializedName("preload_diamond_lynx_config")
    public final List<C968040bBn> LJIILLIIL;

    @SerializedName("multi_tab_preload_lynx_config")
    public final List<C968040bBn> LJIIZILJ;

    @SerializedName("precreate_feed_lynx_config")
    public final List<C968040bBn> LJIJ;

    @SerializedName("precreate_diamond_lynx_config")
    public final List<C968040bBn> LJIJI;

    @SerializedName("multi_tab_precreate_lynx_config")
    public final List<C968040bBn> LJIJJ;

    @SerializedName("cache_feeds_preload_count")
    public final int LJIJJLI;

    @SerializedName("use_new_preload_type")
    public final int LJIL;

    @SerializedName("enable_feed_preload_use_mock_data")
    public final int LJJ;

    @SerializedName("enable_diamond_preload_use_mock_data")
    public final int LJJI;

    @SerializedName("enable_preload_in_idle")
    public final int LJJIFFI;

    @SerializedName("enable_preload_in_page")
    public final int LJJII;

    @SerializedName("only_preload_in_homepage")
    public final int LJJIII;

    @SerializedName("only_preload_in_background")
    public final int LJJIIJ;

    @SerializedName("lock_opt")
    public final int LJJIIJZLJL;

    @SerializedName("multi_preload_in_page")
    public final int LJJIIZ;

    @SerializedName("multi_precreate_in_page")
    public final int LJJIIZI;

    @SerializedName("enable_preload_in_tab")
    public final int LJJIJ;

    @SerializedName("enable_preload_after_cache_render")
    public final int LJJIJIIJI;

    @SerializedName("delay_cancel_preload_after_cache_render")
    public final int LJJIJIIJIL;

    @SerializedName("delay_preload_in_page")
    public final int LJJIJIL;

    @SerializedName("enable_init_anniex")
    public final int LJJIJL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C974760bMd)) {
            return false;
        }
        C974760bMd c974760bMd = (C974760bMd) obj;
        return this.LIZ == c974760bMd.LIZ && this.LIZIZ == c974760bMd.LIZIZ && this.LIZJ == c974760bMd.LIZJ && this.LIZLLL == c974760bMd.LIZLLL && this.LJ == c974760bMd.LJ && this.LJFF == c974760bMd.LJFF && Intrinsics.areEqual(this.LJI, c974760bMd.LJI) && Intrinsics.areEqual(this.LJII, c974760bMd.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c974760bMd.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c974760bMd.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c974760bMd.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c974760bMd.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c974760bMd.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c974760bMd.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c974760bMd.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c974760bMd.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c974760bMd.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c974760bMd.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c974760bMd.LJIJ) && Intrinsics.areEqual(this.LJIJI, c974760bMd.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c974760bMd.LJIJJ) && this.LJIJJLI == c974760bMd.LJIJJLI && this.LJIL == c974760bMd.LJIL && this.LJJ == c974760bMd.LJJ && this.LJJI == c974760bMd.LJJI && this.LJJIFFI == c974760bMd.LJJIFFI && this.LJJII == c974760bMd.LJJII && this.LJJIII == c974760bMd.LJJIII && this.LJJIIJ == c974760bMd.LJJIIJ && this.LJJIIJZLJL == c974760bMd.LJJIIJZLJL && this.LJJIIZ == c974760bMd.LJJIIZ && this.LJJIIZI == c974760bMd.LJJIIZI && this.LJJIJ == c974760bMd.LJJIJ && this.LJJIJIIJI == c974760bMd.LJJIJIIJI && this.LJJIJIIJIL == c974760bMd.LJJIJIIJIL && this.LJJIJIL == c974760bMd.LJJIJIL && this.LJJIJL == c974760bMd.LJJIJL;
    }

    public final int hashCode() {
        int i = ((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        long j = this.LJFF;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        List<C968030bBm> list = this.LJI;
        int iHashCode = (i2 + (list == null ? 0 : list.hashCode())) * 31;
        List<C968030bBm> list2 = this.LJII;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<C968030bBm> list3 = this.LJIIIIZZ;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<C968030bBm> list4 = this.LJIIIZ;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<C968030bBm> list5 = this.LJIIJ;
        int iHashCode5 = (iHashCode4 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<C968030bBm> list6 = this.LJIIJJI;
        int iHashCode6 = (iHashCode5 + (list6 == null ? 0 : list6.hashCode())) * 31;
        List<C968030bBm> list7 = this.LJIIL;
        int iHashCode7 = (iHashCode6 + (list7 == null ? 0 : list7.hashCode())) * 31;
        List<C968030bBm> list8 = this.LJIILIIL;
        int iHashCode8 = (iHashCode7 + (list8 == null ? 0 : list8.hashCode())) * 31;
        List<C968030bBm> list9 = this.LJIILJJIL;
        int iHashCode9 = (iHashCode8 + (list9 == null ? 0 : list9.hashCode())) * 31;
        List<C968040bBn> list10 = this.LJIILL;
        int iHashCode10 = (iHashCode9 + (list10 == null ? 0 : list10.hashCode())) * 31;
        List<C968040bBn> list11 = this.LJIILLIIL;
        int iHashCode11 = (iHashCode10 + (list11 == null ? 0 : list11.hashCode())) * 31;
        List<C968040bBn> list12 = this.LJIIZILJ;
        int iHashCode12 = (iHashCode11 + (list12 == null ? 0 : list12.hashCode())) * 31;
        List<C968040bBn> list13 = this.LJIJ;
        int iHashCode13 = (iHashCode12 + (list13 == null ? 0 : list13.hashCode())) * 31;
        List<C968040bBn> list14 = this.LJIJI;
        int iHashCode14 = (iHashCode13 + (list14 == null ? 0 : list14.hashCode())) * 31;
        List<C968040bBn> list15 = this.LJIJJ;
        return ((((((((((((((((((((((((((((((((iHashCode14 + (list15 != null ? list15.hashCode() : 0)) * 31) + this.LJIJJLI) * 31) + this.LJIL) * 31) + this.LJJ) * 31) + this.LJJI) * 31) + this.LJJIFFI) * 31) + this.LJJII) * 31) + this.LJJIII) * 31) + this.LJJIIJ) * 31) + this.LJJIIJZLJL) * 31) + this.LJJIIZ) * 31) + this.LJJIIZI) * 31) + this.LJJIJ) * 31) + this.LJJIJIIJI) * 31) + this.LJJIJIIJIL) * 31) + this.LJJIJIL) * 31) + this.LJJIJL;
    }

    public final String toString() {
        return "Config(enable=" + this.LIZ + ", newFramework=" + this.LIZIZ + ", validDays=" + this.LIZJ + ", precreateValidDays=" + this.LIZLLL + ", preloadIntervalSeconds=" + this.LJ + ", coldStartPreloadDelayTime=" + this.LJFF + ", diamondLynxConfig=" + this.LJI + ", diamondMergedLynxConfig=" + this.LJII + ", feedsLynxConfig=" + this.LJIIIIZZ + ", feedsSaasLynxConfig=" + this.LJIIIZ + ", cacheLynxConfig=" + this.LJIIJ + ", fallbackFeedsLynxConfig=" + this.LJIIJJI + ", fallbackFeedsSaasLynxConfig=" + this.LJIIL + ", preCreateFeedsSaasLynxConfig=" + this.LJIILIIL + ", preCreateDiamondMergedLynxConfig=" + this.LJIILJJIL + ", preloadFeedLynxConfig=" + this.LJIILL + ", preloadDiamondLynxConfig=" + this.LJIILLIIL + ", multiTabPreloadLynxConfig=" + this.LJIIZILJ + ", precreateFeedLynxConfig=" + this.LJIJ + ", precreateDiamondLynxConfig=" + this.LJIJI + ", multiTabPrecreateLynxConfig=" + this.LJIJJ + ", feedsPreloadCount=" + this.LJIJJLI + ", useNewPreloadType=" + this.LJIL + ", enableFeedPreloadUseMockData=" + this.LJJ + ", enableDiamondPreloadUseMockData=" + this.LJJI + ", enablePreloadInIdle=" + this.LJJIFFI + ", enablePreloadInPage=" + this.LJJII + ", onlyPreloadInHomepage=" + this.LJJIII + ", onlyPreloadInBackground=" + this.LJJIIJ + ", lockOpt=" + this.LJJIIJZLJL + ", multiPreloadInPage=" + this.LJJIIZ + ", multiPreCreateInPage=" + this.LJJIIZI + ", enablePreloadInTab=" + this.LJJIJ + ", enablePreloadAfterCacheRender=" + this.LJJIJIIJI + ", delayCancelPreloadAfterCacheRender=" + this.LJJIJIIJIL + ", delayPreloadInPage=" + this.LJJIJIL + ", enableInitAnniex=" + this.LJJIJL + ')';
    }

    public final int LIZLLL() {
        return this.LJJIJIIJIL;
    }

    public final int LJ() {
        return this.LJJIJIL;
    }

    public final int LJII() {
        return this.LIZ;
    }

    public final int LJIIIIZZ() {
        return this.LJJI;
    }

    public final int LJIIIZ() {
        return this.LJJ;
    }

    public final int LJIIJ() {
        return this.LJJIJL;
    }

    public final int LJIIJJI() {
        return this.LJJIJIIJI;
    }

    public final int LJIIL() {
        return this.LJJIFFI;
    }

    public final int LJIILIIL() {
        return this.LJJII;
    }

    public final int LJIILJJIL() {
        return this.LJJIJ;
    }

    public final List<C968030bBm> LJIILL() {
        return this.LJIIJJI;
    }

    public final List<C968030bBm> LJIILLIIL() {
        return this.LJIIL;
    }

    public final List<C968030bBm> LJIIZILJ() {
        return this.LJIIIIZZ;
    }

    public final List<C968030bBm> LJIJ() {
        return this.LJIIIZ;
    }

    public final int LJIJI() {
        return this.LJIJJLI;
    }

    public final int LJIJJ() {
        return this.LJJIIJZLJL;
    }

    public final int LJIJJLI() {
        return this.LJJIIZI;
    }

    public final int LJIL() {
        return this.LJJIIZ;
    }

    public final List<C968040bBn> LJJ() {
        return this.LJIJJ;
    }

    public final List<C968040bBn> LJJI() {
        return this.LJIIZILJ;
    }

    public final int LJJIFFI() {
        return this.LIZIZ;
    }

    public final int LJJII() {
        return this.LJJIIJ;
    }

    public final int LJJIII() {
        return this.LJJIII;
    }

    public final List<C968030bBm> LJJIIJZLJL() {
        return this.LJIILIIL;
    }

    public final List<C968040bBn> LJJIIZ() {
        return this.LJIJI;
    }

    public final List<C968040bBn> LJJIIZI() {
        return this.LJIJ;
    }

    public final int LJJIJ() {
        return this.LIZLLL;
    }

    public final List<C968040bBn> LJJIJIIJI() {
        return this.LJIILLIIL;
    }

    public final List<C968040bBn> LJJIJIIJIL() {
        return this.LJIILL;
    }

    public final int LJJIJIL() {
        return this.LJ;
    }

    public final int LJJIJL() {
        return this.LJIL;
    }

    public final int LJJIJLIJ() {
        return this.LIZJ;
    }

    public C974760bMd() {
        this(0, 0, 0, 0, 0, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 1, 1, 1, 1, 0, 0, 0, 0, 1, 0, 0, 0, 1, 0);
    }

    public final List<C968030bBm> LIZJ(NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        return LIZ(nearbyPageType, LIZIZ(this.LJIIJ));
    }

    public final List<C968030bBm> LJFF(NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        return LIZ(nearbyPageType, LIZIZ(this.LJI));
    }

    public final List<C968030bBm> LJI(NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        return LIZ(nearbyPageType, LIZIZ(this.LJII));
    }

    public final List<C968030bBm> LJJIIJ(NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        return LIZ(nearbyPageType, LIZIZ(this.LJIILJJIL));
    }

    public static List LIZIZ(List list) {
        ArrayList arrayList = null;
        if (AnonymousClass0979.LIZ()) {
            if (list != null) {
                arrayList = new ArrayList();
                for (Object obj : list) {
                    C968030bBm c968030bBm = (C968030bBm) obj;
                    if (c968030bBm.LIZJ() == 1 || c968030bBm.LIZJ() == 2) {
                        arrayList.add(obj);
                    }
                }
            }
            return arrayList;
        }
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj2 : list) {
                C968030bBm c968030bBm2 = (C968030bBm) obj2;
                if (c968030bBm2.LIZJ() == 0 || c968030bBm2.LIZJ() == 2) {
                    arrayList.add(obj2);
                }
            }
        }
        return arrayList;
    }

    public static List LIZ(NearbyPageType nearbyPageType, List list) {
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        if (GrouponTopToolEntranceExp.LIZIZ(nearbyPageType)) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                String strLJ = ((C968030bBm) obj).LJ();
                if (strLJ == null || !StringsKt__StringsKt.contains$default((CharSequence) strLJ, (CharSequence) "top_util_card", false, 2, (Object) null)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return list;
    }

    public C974760bMd(int i, int i2, int i3, int i4, int i5, long j, List<C968030bBm> list, List<C968030bBm> list2, List<C968030bBm> list3, List<C968030bBm> list4, List<C968030bBm> list5, List<C968030bBm> list6, List<C968030bBm> list7, List<C968030bBm> list8, List<C968030bBm> list9, List<C968040bBn> list10, List<C968040bBn> list11, List<C968040bBn> list12, List<C968040bBn> list13, List<C968040bBn> list14, List<C968040bBn> list15, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = j;
        this.LJI = list;
        this.LJII = list2;
        this.LJIIIIZZ = list3;
        this.LJIIIZ = list4;
        this.LJIIJ = list5;
        this.LJIIJJI = list6;
        this.LJIIL = list7;
        this.LJIILIIL = list8;
        this.LJIILJJIL = list9;
        this.LJIILL = list10;
        this.LJIILLIIL = list11;
        this.LJIIZILJ = list12;
        this.LJIJ = list13;
        this.LJIJI = list14;
        this.LJIJJ = list15;
        this.LJIJJLI = i6;
        this.LJIL = i7;
        this.LJJ = i8;
        this.LJJI = i9;
        this.LJJIFFI = i10;
        this.LJJII = i11;
        this.LJJIII = i12;
        this.LJJIIJ = i13;
        this.LJJIIJZLJL = i14;
        this.LJJIIZ = i15;
        this.LJJIIZI = i16;
        this.LJJIJ = i17;
        this.LJJIJIIJI = i18;
        this.LJJIJIIJIL = i19;
        this.LJJIJIL = i20;
        this.LJJIJL = i21;
    }
}
