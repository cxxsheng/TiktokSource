package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.music.ab.MusicMultiCardStyle;
import com.ss.android.ugc.aweme.music.model.LunaAuthorStruct;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import com.ss.android.ugc.aweme.music.model.MusicDiversion;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.utils.MusicDetailClickArea;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.ugc.aweme.UnifiedMusicGroupStruct;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kmj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1336900kmj {
    public static final /* synthetic */ int LIZ = 0;

    public static HashMap LIZ(MusicDetail musicDetail, MusicDetailFragmentData musicDetailFragmentData) {
        boolean z;
        boolean z2;
        boolean z3;
        String authorUid;
        HashMap map = new HashMap();
        map.put("process_id", musicDetailFragmentData.getProcessId());
        String groupId = musicDetailFragmentData.getGroupId();
        if (groupId != null) {
            map.put("group_id", groupId);
        }
        String searchParams = musicDetailFragmentData.getSearchParams();
        if (searchParams != null) {
            map.put("search_params", searchParams);
        }
        if (musicDetail == null) {
            return map;
        }
        if (musicDetail.LJJJJJL() != null) {
            z = true;
        } else {
            z = false;
        }
        map.put("is_hot_chart", C404380Fmb.LJFF(z));
        MDMusic mDMusicLJJLIIIJLJLI = musicDetail.LJJLIIIJLJLI();
        if (mDMusicLJJLIIIJLJLI == null) {
            map.put("is_matched_song", "0");
            return map;
        }
        map.putAll(C633002Sf.LIZLLL(mDMusicLJJLIIIJLJLI));
        String mid = mDMusicLJJLIIIJLJLI.getMid();
        if (mid != null) {
            map.put("music_id", mid);
        }
        String ownerId = mDMusicLJJLIIIJLJLI.getOwnerId();
        if (ownerId != null) {
            map.put("music_author_id", ownerId);
        }
        MusicDiversion musicDiversion = mDMusicLJJLIIIJLJLI.musicDiversion;
        if (musicDiversion != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        map.put("is_matched_song", C404380Fmb.LJFF(z2));
        if (musicDiversion != null) {
            String lunaSongId = musicDiversion.getLunaSongId();
            if (lunaSongId != null) {
                map.put("meta_song_id", lunaSongId);
            }
            LunaAuthorStruct lunaAuthorInfo = musicDiversion.getLunaAuthorInfo();
            if (lunaAuthorInfo != null && (authorUid = lunaAuthorInfo.getAuthorUid()) != null) {
                map.put("meta_song_author_id", authorUid);
            }
        }
        if (musicDetail.LJJJJJ() != null && !MusicMultiCardStyle.LIZJ(musicDetailFragmentData)) {
            z3 = true;
        } else {
            z3 = false;
        }
        map.put("is_promote", C404380Fmb.LJFF(z3));
        map.put("is_high_follow", C404380Fmb.LJFF(C1336800kmZ.LJII(mDMusicLJJLIIIJLJLI)));
        Long lValueOf = Long.valueOf(mDMusicLJJLIIIJLJLI.clipMaterialId);
        if (lValueOf.longValue() > 0) {
            map.put("material_id", String.valueOf(lValueOf.longValue()));
        }
        UnifiedMusicGroupStruct unifiedMusicGroupStructLJJI = musicDetail.LJJI();
        if (unifiedMusicGroupStructLJJI != null) {
            map.put("unified_music_group", String.valueOf(C399680Ff1.LIZIZ(unifiedMusicGroupStructLJJI)));
        }
        String musicUnavailableReason = musicDetailFragmentData.getMusicUnavailableReason();
        if (musicUnavailableReason != null) {
            map.put("not_available_reason", musicUnavailableReason);
        }
        String strLJJLIIJ = musicDetail.LJJLIIJ();
        if (strLJJLIIJ != null) {
            map.put("recall_source", strLJJLIIJ);
        }
        String from = musicDetailFragmentData.getFrom();
        if (from != null) {
            map.put("enter_from", from);
        }
        map.put("single_song_enter_from", C1336800kmZ.LIZIZ(musicDetailFragmentData));
        return map;
    }

    public static void LIZIZ(MusicDetail musicDetail, MusicDetailClickArea clickArea, MusicDetailFragmentData pageData) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        HashMap mapLIZ = LIZ(musicDetail, pageData);
        mapLIZ.put("click_area", clickArea.getValue());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("music_detail_maininfo_click", mapLIZ, "com.ss.android.ugc.aweme.music.utils.MusicDetailHeaderUtils", "com.ss.android.ugc.aweme.music.utils.MusicDetailHeaderUtils", "mobMusicDetailMainInfoClick", "(Lcom/ss/android/ugc/aweme/music/model/MusicDetail;Lcom/ss/android/ugc/aweme/music/utils/MusicDetailClickArea;Lcom/ss/android/ugc/aweme/music/pagedata/MusicDetailFragmentData;)V", "0");
    }
}
