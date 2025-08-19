package X;

import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.music.choose.mob.SearchChooseMusicResultClickEvent;

/* renamed from: X.0YQV, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YQV {
    public static SearchChooseMusicResultClickEvent LIZ(ItemMobParam itemMobParam) {
        SearchChooseMusicResultClickEvent searchChooseMusicResultClickEvent = new SearchChooseMusicResultClickEvent(itemMobParam);
        if (itemMobParam != null) {
            if (itemMobParam.LJIJJ == "lyricsticker_song_search") {
                searchChooseMusicResultClickEvent.LJJIJIIJI("lyricsticker_song_search");
            } else {
                searchChooseMusicResultClickEvent.LJJIJIIJI(itemMobParam.LJII);
            }
            searchChooseMusicResultClickEvent.LJJLIIIJ(itemMobParam.LJIILJJIL);
            searchChooseMusicResultClickEvent.LJJLIIIJL(itemMobParam.LJIILLIIL);
            searchChooseMusicResultClickEvent.LJJLIIJ(Integer.valueOf(itemMobParam.LJIIZILJ));
            searchChooseMusicResultClickEvent.LJJLL(itemMobParam.LJIIL);
            searchChooseMusicResultClickEvent.LJJZ(itemMobParam.LJFF);
        }
        return searchChooseMusicResultClickEvent;
    }
}
