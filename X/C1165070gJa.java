package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.SearchTrendingClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.ugc.aweme.PlayProgressStruct;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gJa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1165070gJa extends ViewModel {
    public String a;
    public String b;
    public Function0<Integer> c;
    public String d;
    public SearchEnterParam e;

    public final void Yk1(TrendingWordsMobEvent baseMobEvent, SearchSugEntity searchSugEntity) {
        String poiId;
        PlayProgressStruct playProgressStruct;
        String poiLocationRecallLogId;
        SugExtraInfo sugExtraInfoLJ;
        SugExtraInfo sugExtraInfoLJ2;
        Intrinsics.checkNotNullParameter(baseMobEvent, "baseMobEvent");
        String groupId = null;
        if (searchSugEntity != null && (sugExtraInfoLJ2 = searchSugEntity.LJ()) != null) {
            poiId = sugExtraInfoLJ2.getPoiId();
        } else {
            poiId = null;
        }
        if (!C1020003s3.LIZIZ(poiId)) {
            baseMobEvent.LIZLLL("is_life_reach", ProfileManager.VERSION);
            if (searchSugEntity == null || (sugExtraInfoLJ = searchSugEntity.LJ()) == null || (poiLocationRecallLogId = sugExtraInfoLJ.getPoiLocationRecallLogId()) == null) {
                poiLocationRecallLogId = "";
            }
            baseMobEvent.LIZLLL("location_log_id", poiLocationRecallLogId);
        }
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        if (iAwemeServiceLJIJI != null) {
            SearchEnterParam searchEnterParam = this.e;
            if (searchEnterParam != null) {
                groupId = searchEnterParam.getGroupId();
            }
            Aweme awemeById = iAwemeServiceLJIJI.getAwemeById(groupId);
            if (awemeById != null && (playProgressStruct = awemeById.playProgress) != null) {
                baseMobEvent.LIZLLL("video_play_duration", String.valueOf(playProgressStruct.playProgress));
            }
        }
    }

    public final void Zk1(FragmentActivity fragmentActivity, Integer num, String str, SearchSugEntity searchSugEntity) {
        String id;
        int iIntValue;
        Intrinsics.checkNotNullParameter(searchSugEntity, "searchSugEntity");
        SearchTrendingClickMobEvent searchTrendingClickMobEvent = new SearchTrendingClickMobEvent();
        searchTrendingClickMobEvent.LJJIJIIJI(this.b);
        searchTrendingClickMobEvent.LJJZ(searchSugEntity.LIZ());
        Word wordLJI = searchSugEntity.LJI();
        if (wordLJI != null) {
            id = wordLJI.getId();
        } else {
            id = null;
        }
        searchTrendingClickMobEvent.LJJIJIL(id);
        searchTrendingClickMobEvent.LJJJLZIJ("sug");
        Function0<Integer> function0 = this.c;
        if (function0 != null) {
            iIntValue = function0.invoke().intValue();
        } else {
            iIntValue = C1165780gKj.LIZIZ;
        }
        searchTrendingClickMobEvent.LJLIIIL(C1164510gIg.LIZ(iIntValue, fragmentActivity));
        searchTrendingClickMobEvent.LLIILII("sug");
        searchTrendingClickMobEvent.LJJL(searchSugEntity.LIZJ());
        searchTrendingClickMobEvent.LJJJJI(str);
        searchTrendingClickMobEvent.LJJI("input_keyword", this.a);
        Intrinsics.checkNotNull(searchTrendingClickMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
        searchTrendingClickMobEvent.LJLJLJ();
        searchTrendingClickMobEvent.LJJLIIIJLJLI(num);
        Yk1(searchTrendingClickMobEvent, searchSugEntity);
        searchTrendingClickMobEvent.post();
    }
}
