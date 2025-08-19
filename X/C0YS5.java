package X;

import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.music.choose.mob.SearchChooseAddMusicEvent;
import com.ss.android.ugc.aweme.search.music.choose.mob.SearchChooseMusicPlayEvent;
import com.ss.android.ugc.aweme.search.music.choose.mob.SearchChooseMusicResultClickEvent;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YS5, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YS5 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Music music, ItemMobParam itemMobParam) {
        Intrinsics.checkNotNullParameter(music, "music");
        SearchChooseMusicResultClickEvent searchChooseMusicResultClickEventLIZ = C0YQV.LIZ(itemMobParam);
        searchChooseMusicResultClickEventLIZ.LL("click_play_music", music);
        searchChooseMusicResultClickEventLIZ.post();
        SearchChooseMusicPlayEvent searchChooseMusicPlayEvent = new SearchChooseMusicPlayEvent(itemMobParam);
        searchChooseMusicPlayEvent.LJJIJIIJI(itemMobParam.LJII);
        searchChooseMusicPlayEvent.LJJLIIIJ(itemMobParam.LJIILJJIL);
        searchChooseMusicPlayEvent.LJJLIIIJL(itemMobParam.LJIILLIIL);
        searchChooseMusicPlayEvent.LJJLIIIJLJLI(Integer.valueOf(itemMobParam.LJIIZILJ));
        searchChooseMusicPlayEvent.LJJLL(itemMobParam.LJIIL);
        searchChooseMusicPlayEvent.LJJZ(itemMobParam.LJFF);
        searchChooseMusicPlayEvent.LJJI("creation_id", itemMobParam.LJJJI);
        searchChooseMusicPlayEvent.LJJIL(music.getMid());
        searchChooseMusicPlayEvent.post();
    }

    public static void LIZ(Music music, ItemMobParam itemMobParam, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(music, "music");
        if (jSONObject != null) {
            SearchChooseMusicResultClickEvent searchChooseMusicResultClickEventLIZ = C0YQV.LIZ(itemMobParam);
            searchChooseMusicResultClickEventLIZ.LLD("click_cancel_edit", jSONObject);
            searchChooseMusicResultClickEventLIZ.post();
        } else {
            SearchChooseMusicResultClickEvent searchChooseMusicResultClickEventLIZ2 = C0YQV.LIZ(itemMobParam);
            searchChooseMusicResultClickEventLIZ2.LL("click_cancel_edit", music);
            searchChooseMusicResultClickEventLIZ2.post();
        }
    }

    public static void LIZJ(Music music, ItemMobParam itemMobParam, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(music, "music");
        SearchChooseAddMusicEvent searchChooseAddMusicEvent = new SearchChooseAddMusicEvent(itemMobParam);
        if (itemMobParam != null) {
            searchChooseAddMusicEvent.LJJIJIIJI(itemMobParam.LJII);
            searchChooseAddMusicEvent.LJJLIIIJ(itemMobParam.LJIILJJIL);
            searchChooseAddMusicEvent.LJJLIIIJL(itemMobParam.LJIILLIIL);
            searchChooseAddMusicEvent.LJJLIIIJLJLI(Integer.valueOf(itemMobParam.LJIIZILJ));
            searchChooseAddMusicEvent.LJJLL(itemMobParam.LJIIL);
            searchChooseAddMusicEvent.LJJI("creation_id", itemMobParam.LJJJI);
        }
        searchChooseAddMusicEvent.LJJIL(music.getMid());
        searchChooseAddMusicEvent.LJJI("search_params", String.valueOf(jSONObject));
        searchChooseAddMusicEvent.post();
        if (jSONObject != null) {
            SearchChooseMusicResultClickEvent searchChooseMusicResultClickEventLIZ = C0YQV.LIZ(itemMobParam);
            searchChooseMusicResultClickEventLIZ.LLD("click_add_music", jSONObject);
            searchChooseMusicResultClickEventLIZ.post();
        } else {
            SearchChooseMusicResultClickEvent searchChooseMusicResultClickEventLIZ2 = C0YQV.LIZ(itemMobParam);
            searchChooseMusicResultClickEventLIZ2.LL("click_add_music", music);
            searchChooseMusicResultClickEventLIZ2.post();
        }
    }
}
