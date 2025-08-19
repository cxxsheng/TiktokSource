package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.mixfeed.DanmakuVideoInfo;
import com.ss.android.ugc.aweme.discover.model.BannerInfo;
import com.ss.android.ugc.aweme.discover.model.BlankInfo;
import com.ss.android.ugc.aweme.discover.model.KYAladdinSearchInfo;
import com.ss.android.ugc.aweme.discover.model.NavInfo;
import com.ss.android.ugc.aweme.discover.model.SearchMovieBannerInfo;
import com.ss.android.ugc.aweme.discover.model.SearchMusicAladdinPlayList;
import com.ss.android.ugc.aweme.discover.model.SearchOperationInfo;
import com.ss.android.ugc.aweme.discover.model.Stat;
import com.ss.android.ugc.aweme.discover.model.Tag;
import com.ss.android.ugc.aweme.discover.model.ViewMoreStat;
import com.ss.android.ugc.aweme.discover.model.VsInfo;
import com.ss.android.ugc.aweme.live.model.SpecialTopicLiveCardStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YlS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C887790YlS implements InterfaceC869200XwZ {

    @SerializedName("banner_info")
    public BannerInfo LIZ;

    @SerializedName("nav_info")
    public NavInfo LIZIZ;

    @SerializedName("tag_info")
    public List<Tag> LIZJ;

    @SerializedName("stats_info")
    public List<Stat> LIZLLL;

    @SerializedName("stats_title")
    public List<String> LJ;

    @SerializedName("stats_view_more")
    public ViewMoreStat LJFF;

    @SerializedName("update_time")
    public String LJI;

    @SerializedName("doc_id")
    public String LJII;

    @SerializedName("ala_src")
    public String LJIIIIZZ;

    @SerializedName("data")
    public List<C887800YlT> LJIIIZ;

    @SerializedName("bg_color")
    public String LJIIJ;

    @SerializedName("end_color")
    public String LJIIJJI;

    @SerializedName("epic_live_info")
    public SpecialTopicLiveCardStruct LJIIL;

    @SerializedName("douyin_hotspot_related_discuss_display")
    public C1073510dvu LJIILIIL;

    @SerializedName("douyin_hot_discuss_display")
    public C1073510dvu LJIILJJIL;

    @SerializedName("douyin_hotspot_related_user_display")
    public C887840YlX LJIILL;
    public int LJIILLIIL;
    public int LJIIZILJ;
    public final int LJIJ = -1;

    @SerializedName(alternate = {"douyin_movie_topic_display", "douyin_tv_topic_display", "douyin_series_topic_display"}, value = "douyin_topic_display")
    public C409380Fuf LJIJI;

    @SerializedName("douyin_movie_series_display")
    public C887800YlT LJIJJ;

    @SerializedName("dysshuodongv2_display")
    public SearchOperationInfo LJIJJLI;

    @SerializedName("douyin_videohall_banner_display")
    public SearchMovieBannerInfo LJIL;

    @SerializedName("douyin_daoju_v2_display")
    public C887820YlV LJJ;

    @SerializedName("douyin_yingji_v2_display")
    public C887810YlU LJJI;

    @SerializedName("douyin_barrage_video_display")
    public DanmakuVideoInfo LJJIFFI;

    @SerializedName("douyin_blank_card_display")
    public BlankInfo LJJII;

    @SerializedName("douyin_vs_video_player_display")
    public VsInfo LJJIII;

    @SerializedName("ky_album_info_card_display")
    public KYAladdinSearchInfo LJJIIJ;

    @SerializedName("toutiao_web_display")
    public C886870Yjy LJJIIJZLJL;

    @SerializedName("video_deepqa_display")
    public C865110Xpy LJJIIZ;

    @SerializedName("playlist_collect")
    public List<SearchMusicAladdinPlayList> LJJIIZI;

    @SerializedName("search_autoplay_business")
    public String LJJIJ;

    public final String LIZ() {
        return this.LJIIIIZZ;
    }

    public final String LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final BlankInfo LIZJ() {
        return this.LJJII;
    }

    public final DanmakuVideoInfo LIZLLL() {
        return this.LJJIFFI;
    }

    public final String LJFF() {
        return this.LJII;
    }

    public final KYAladdinSearchInfo LJI() {
        return this.LJJIIJ;
    }

    public final List<SearchMusicAladdinPlayList> LJII() {
        return this.LJJIIZI;
    }

    public final String LJIIIIZZ() {
        return this.LJJIJ;
    }

    public final C1073510dvu LJIIIZ() {
        return this.LJIILIIL;
    }

    public final SearchMovieBannerInfo LJIIJ() {
        return this.LJIL;
    }

    public final SearchOperationInfo LJIIJJI() {
        return this.LJIJJLI;
    }

    public final C409380Fuf LJIIL() {
        return this.LJIJI;
    }

    public final C886870Yjy LJIILIIL() {
        return this.LJJIIJZLJL;
    }

    public final C865110Xpy LJIILJJIL() {
        return this.LJJIIZ;
    }

    public final VsInfo LJIILL() {
        return this.LJJIII;
    }

    public final List<C887800YlT> LJ() {
        List<C887800YlT> list = this.LJIIIZ;
        if (list != null) {
            for (C887800YlT c887800YlT : list) {
                c887800YlT.LIZIZ = this.LJIILLIIL;
                String str = this.LJII;
                if (str == null) {
                    str = "";
                }
                c887800YlT.LIZJ = str;
                c887800YlT.LIZLLL = this.LJIIZILJ;
            }
        }
        return this.LJIIIZ;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        int iHashCode8;
        int iHashCode9;
        int iHashCode10;
        int iHashCode11;
        int iHashCode12;
        int iHashCode13;
        int iHashCode14;
        int iHashCode15;
        BannerInfo bannerInfo = this.LIZ;
        int iHashCode16 = 0;
        if (bannerInfo != null) {
            iHashCode = bannerInfo.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        NavInfo navInfo = this.LIZIZ;
        if (navInfo != null) {
            iHashCode2 = navInfo.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        List<Tag> list = this.LIZJ;
        if (list != null) {
            iHashCode3 = list.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        List<Stat> list2 = this.LIZLLL;
        if (list2 != null) {
            iHashCode4 = list2.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        List<String> list3 = this.LJ;
        if (list3 != null) {
            iHashCode5 = list3.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i5 = (i4 + iHashCode5) * 31;
        ViewMoreStat viewMoreStat = this.LJFF;
        if (viewMoreStat != null) {
            iHashCode6 = viewMoreStat.hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i6 = (i5 + iHashCode6) * 31;
        String str = this.LJI;
        if (str != null) {
            iHashCode7 = str.hashCode();
        } else {
            iHashCode7 = 0;
        }
        int i7 = (i6 + iHashCode7) * 31;
        String str2 = this.LJII;
        if (str2 != null) {
            iHashCode8 = str2.hashCode();
        } else {
            iHashCode8 = 0;
        }
        int i8 = (i7 + iHashCode8) * 31;
        String str3 = this.LJIIIIZZ;
        if (str3 != null) {
            iHashCode9 = str3.hashCode();
        } else {
            iHashCode9 = 0;
        }
        int i9 = (i8 + iHashCode9) * 31;
        String str4 = this.LJIIJ;
        if (str4 != null) {
            iHashCode10 = str4.hashCode();
        } else {
            iHashCode10 = 0;
        }
        int i10 = (i9 + iHashCode10) * 31;
        String str5 = this.LJIIJJI;
        if (str5 != null) {
            iHashCode11 = str5.hashCode();
        } else {
            iHashCode11 = 0;
        }
        int i11 = (((((((i10 + iHashCode11) * 31) + this.LJIILLIIL) * 31) + this.LJIIZILJ) * 31) + this.LJIJ) * 31;
        C409380Fuf c409380Fuf = this.LJIJI;
        if (c409380Fuf != null) {
            iHashCode12 = c409380Fuf.hashCode();
        } else {
            iHashCode12 = 0;
        }
        int i12 = (i11 + iHashCode12) * 31;
        C887800YlT c887800YlT = this.LJIJJ;
        if (c887800YlT != null) {
            iHashCode13 = c887800YlT.hashCode();
        } else {
            iHashCode13 = 0;
        }
        int i13 = (i12 + iHashCode13) * 31;
        SearchOperationInfo searchOperationInfo = this.LJIJJLI;
        if (searchOperationInfo != null) {
            iHashCode14 = searchOperationInfo.hashCode();
        } else {
            iHashCode14 = 0;
        }
        int i14 = (i13 + iHashCode14) * 31;
        C887820YlV c887820YlV = this.LJJ;
        if (c887820YlV != null) {
            iHashCode15 = c887820YlV.hashCode();
        } else {
            iHashCode15 = 0;
        }
        int i15 = (i14 + iHashCode15) * 31;
        C887810YlU c887810YlU = this.LJJI;
        if (c887810YlU != null) {
            iHashCode16 = c887810YlU.hashCode();
        }
        return i15 + iHashCode16;
    }

    public final void LJIILLIIL(C887800YlT c887800YlT) {
        this.LJIJJ = c887800YlT;
    }

    public final void LJIIZILJ(C409380Fuf c409380Fuf) {
        this.LJIJI = c409380Fuf;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C887790YlS.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.SearchCardInfo");
        C887790YlS c887790YlS = (C887790YlS) obj;
        if (Intrinsics.areEqual(this.LIZ, c887790YlS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c887790YlS.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c887790YlS.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c887790YlS.LIZLLL) && Intrinsics.areEqual(this.LJ, c887790YlS.LJ) && Intrinsics.areEqual(this.LJFF, c887790YlS.LJFF) && Intrinsics.areEqual(this.LJI, c887790YlS.LJI) && Intrinsics.areEqual(this.LJII, c887790YlS.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c887790YlS.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIJ, c887790YlS.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c887790YlS.LJIIJJI) && this.LJIILLIIL == c887790YlS.LJIILLIIL && this.LJIIZILJ == c887790YlS.LJIIZILJ && this.LJIJ == c887790YlS.LJIJ && Intrinsics.areEqual(this.LJIJI, c887790YlS.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c887790YlS.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c887790YlS.LJIJJLI) && Intrinsics.areEqual(this.LJJ, c887790YlS.LJJ) && Intrinsics.areEqual(this.LJJI, c887790YlS.LJJI)) {
            return true;
        }
        return false;
    }
}
