package X;

import com.ss.android.ugc.aweme.collection.CollectionGood;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.cloudgame.CloudGameCollectStruct;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppInfo;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.NovelCollectStruct;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Sa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C632502Sa {
    public FeedItemList LIZ;
    public List<? extends MixStruct> LIZIZ;
    public List<C207535162w> LIZJ;
    public List<CollectionGood> LIZLLL;
    public List<? extends Challenge> LJ;
    public List<? extends Music> LJFF;
    public List<? extends NewFaceStickerBean> LJI;
    public List<C1030950cpG> LJII;
    public List<? extends MicroAppInfo> LJIIIIZZ;
    public List<SeriesStructV2> LJIIIZ;
    public List<? extends CloudGameCollectStruct> LJIIJ;
    public List<NovelCollectStruct> LJIIJJI;

    public C632502Sa() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C632502Sa)) {
            return false;
        }
        C632502Sa c632502Sa = (C632502Sa) obj;
        return Intrinsics.areEqual(this.LIZ, c632502Sa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c632502Sa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c632502Sa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c632502Sa.LIZLLL) && Intrinsics.areEqual(this.LJ, c632502Sa.LJ) && Intrinsics.areEqual(this.LJFF, c632502Sa.LJFF) && Intrinsics.areEqual(this.LJI, c632502Sa.LJI) && Intrinsics.areEqual(this.LJII, c632502Sa.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c632502Sa.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c632502Sa.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c632502Sa.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c632502Sa.LJIIJJI);
    }

    public final int hashCode() {
        FeedItemList feedItemList = this.LIZ;
        int iHashCode = (feedItemList == null ? 0 : feedItemList.hashCode()) * 31;
        List<? extends MixStruct> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<C207535162w> list2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<CollectionGood> list3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<? extends Challenge> list4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<? extends Music> list5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<? extends NewFaceStickerBean> list6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (list6 == null ? 0 : list6.hashCode())) * 31;
        List<C1030950cpG> list7 = this.LJII;
        int iHashCode8 = (iHashCode7 + (list7 == null ? 0 : list7.hashCode())) * 31;
        List<? extends MicroAppInfo> list8 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (list8 == null ? 0 : list8.hashCode())) * 31;
        List<SeriesStructV2> list9 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (list9 == null ? 0 : list9.hashCode())) * 31;
        List<? extends CloudGameCollectStruct> list10 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (list10 == null ? 0 : list10.hashCode())) * 31;
        List<NovelCollectStruct> list11 = this.LJIIJJI;
        return iHashCode11 + (list11 != null ? list11.hashCode() : 0);
    }

    public final String toString() {
        return "CombinerResultData(feedList=" + this.LIZ + ", mixList=" + this.LIZIZ + ", poiList=" + this.LIZJ + ", goodsList=" + this.LIZLLL + ", challengeList=" + this.LJ + ", musicList=" + this.LJFF + ", stickerList=" + this.LJI + ", videoList=" + this.LJII + ", microList=" + this.LJIIIIZZ + ", playletList=" + this.LJIIIZ + ", cloudGameList=" + this.LJIIJ + ", novelList=" + this.LJIIJJI + ')';
    }

    public C632502Sa(Object obj) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = null;
    }
}
