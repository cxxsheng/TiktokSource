package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.utils.AwemeMaterialUtil;
import com.ss.android.ugc.aweme.music.model.LunaAuthorStruct;
import com.ss.android.ugc.aweme.music.model.MatchedSongStruct;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicDiversion;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.trends.presenter.TrendsDetailCardSightChecker$trigger$1;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailViewModel;
import com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailBaseViewHolder;
import com.ss.ugc.aweme.TrendsInfo;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0kjp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1335100kjp extends AbstractC1335090kjo<C1334990kje> implements C1BES {
    public C1BEO h;
    public final OwnerViewModelLazy i;

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        C1BEO c1beo = this.h;
        if (c1beo != null) {
            CoroutinesUtilsKt.LJIILIIL(c1beo.LIZLLL, new TrendsDetailCardSightChecker$trigger$1(null));
        }
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        this.h = new C1BEO(LJJIFFI(), "music", this);
    }

    @Override // X.C1BES
    public final Object LIZ() {
        Long lValueOf;
        C1334990kje c1334990kjeLJJI;
        C1334990kje c1334990kjeLJJI2;
        C1335010kjg c1335010kjg;
        Music music;
        Boolean boolValueOf = null;
        if (this.e && (c1334990kjeLJJI2 = LJJI()) != null && (c1335010kjg = c1334990kjeLJJI2.LIZ) != null && (music = c1335010kjg.LIZ) != null) {
            lValueOf = Long.valueOf(music.getId());
        } else {
            lValueOf = null;
        }
        Long lValueOf2 = Long.valueOf(C0G0D.LJII(lValueOf));
        if (this.e && (c1334990kjeLJJI = LJJI()) != null) {
            boolValueOf = Boolean.valueOf(c1334990kjeLJJI.LIZIZ);
        }
        return TuplesKt.to(lValueOf2, boolValueOf);
    }

    @Override // X.C1BES
    public final void LIZJ(boolean z) {
        C1334990kje c1334990kjeLJJI;
        Music music;
        MatchedSongStruct matchedSongStructValid;
        String songId;
        MatchedSongStruct matchedSongStructValid2;
        String author;
        String awemeId;
        String str;
        String str2;
        TrendsInfo trendsInfo;
        Map<String, String> mobParam;
        LunaAuthorStruct lunaAuthorInfo;
        if (!z) {
            return;
        }
        Boolean boolValueOf = null;
        if (!this.e || (c1334990kjeLJJI = LJJI()) == null || c1334990kjeLJJI.LIZIZ || (music = c1334990kjeLJJI.LIZ.LIZ) == null) {
            return;
        }
        if (!((TrendsDetailViewModel) this.i.getValue()).g.add(Long.valueOf(C0G0D.LJII(Long.valueOf(music.getId()))))) {
            return;
        }
        Lazy lazy = TrendsDetailMobUtils.LIZ;
        TrendsDetailActivityPageData trendsDetailActivityPageData = this.g;
        IAVMobService iAVMobServiceLIZIZ = TrendsDetailMobUtils.LIZIZ();
        if (iAVMobServiceLIZIZ != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String mid = music.getMid();
            String str3 = "";
            if (mid == null) {
                mid = "";
            }
            String strLJI = "music_id";
            eventMapBuilderNewBuilder.appendParam("music_id", mid);
            String ownerId = music.getOwnerId();
            if (ownerId == null) {
                ownerId = "";
            }
            eventMapBuilderNewBuilder.appendParam("music_author_id", ownerId);
            MusicDiversion musicDiversion = music.musicDiversion;
            if ((musicDiversion == null || (songId = musicDiversion.getLunaSongId()) == null) && ((matchedSongStructValid = music.getMatchedSongStructValid()) == null || (songId = matchedSongStructValid.getSongId()) == null)) {
                songId = "";
            }
            eventMapBuilderNewBuilder.appendParam("meta_song_id", songId);
            MusicDiversion musicDiversion2 = music.musicDiversion;
            if ((musicDiversion2 == null || (lunaAuthorInfo = musicDiversion2.getLunaAuthorInfo()) == null || (author = lunaAuthorInfo.getAuthorUid()) == null) && ((matchedSongStructValid2 = music.getMatchedSongStructValid()) == null || (author = matchedSongStructValid2.getAuthor()) == null)) {
                author = "";
            }
            eventMapBuilderNewBuilder.appendParam("meta_song_author_id", author);
            if (trendsDetailActivityPageData == null || (awemeId = trendsDetailActivityPageData.getAwemeId()) == null) {
                awemeId = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", awemeId);
            MusicDiversion musicDiversion3 = music.musicDiversion;
            if (musicDiversion3 != null) {
                boolValueOf = Boolean.valueOf(musicDiversion3.isSameMusic());
            }
            eventMapBuilderNewBuilder.appendParam("is_same", boolValueOf);
            String str4 = "0";
            if (music.musicDiversion == null) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_matched_song", str);
            if (music.musicDiversion == null) {
                str4 = "2";
            }
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, str4);
            if (trendsDetailActivityPageData == null || (mobParam = trendsDetailActivityPageData.getMobParam()) == null || (str2 = mobParam.get("enter_method")) == null) {
                str2 = "";
            }
            eventMapBuilderNewBuilder.appendParam("enter_method", str2);
            if (trendsDetailActivityPageData != null && (trendsInfo = trendsDetailActivityPageData.getTrendsInfo()) != null) {
                strLJI = TrendsDetailMobUtils.LJI(trendsInfo);
            }
            eventMapBuilderNewBuilder.appendParam("trends_type", strLJI);
            Lazy lazy2 = AwemeMaterialUtil.LIZ;
            String strLIZ = AwemeMaterialUtil.LIZ(Integer.valueOf(music.materialSource));
            if (strLIZ != null) {
                str3 = strLIZ;
            }
            eventMapBuilderNewBuilder.appendParam("music_type", str3);
            iAVMobServiceLIZIZ.onEventV3("trends_page_maininfo_show", eventMapBuilderNewBuilder.builder());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1335100kjp(TrendsDetailBaseViewHolder owner, TrendsDetailActivityPageData pageData) {
        super(owner, pageData);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        this.i = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(TrendsDetailViewModel.class), new ALambdaS859S0100000_28(this, 998), null);
    }
}
