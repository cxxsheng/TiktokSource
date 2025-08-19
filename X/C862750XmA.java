package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XmA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C862750XmA {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final SearchResultClickMobEvent LIZIZ(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        SearchResultClickMobEvent searchResultClickMobEvent = new SearchResultClickMobEvent(param);
        LIZ(searchResultClickMobEvent, param);
        return searchResultClickMobEvent;
    }

    @JvmStatic
    public static final SearchResultShowMobEvent LIZJ(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        SearchResultShowMobEvent searchResultShowMobEvent = new SearchResultShowMobEvent(param);
        LIZ(searchResultShowMobEvent, param);
        return searchResultShowMobEvent;
    }

    public static void LIZ(BaseSearchResultMobEvent baseSearchResultMobEvent, ItemMobParam itemMobParam) {
        String str = itemMobParam.LJIILLIIL;
        String str2 = itemMobParam.LJIILJJIL;
        String str3 = itemMobParam.LJIIL;
        String str4 = itemMobParam.LJFF;
        String str5 = itemMobParam.LJII;
        int i = itemMobParam.LJIIZILJ;
        baseSearchResultMobEvent.LJJLL(str3);
        baseSearchResultMobEvent.LJJZ(str4);
        baseSearchResultMobEvent.LJJLIIIJL(str);
        baseSearchResultMobEvent.LJJI("sentence_id", itemMobParam.LJJIJIL);
        Intrinsics.checkNotNull(baseSearchResultMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
        baseSearchResultMobEvent.LJJLIIIJ(str2);
        baseSearchResultMobEvent.LJJIJIIJI(str5);
        baseSearchResultMobEvent.LJLLI(ProfileManager.VERSION);
        baseSearchResultMobEvent.LJJLIIJ(Integer.valueOf(i));
        baseSearchResultMobEvent.appendExtraParams(itemMobParam.LJJJIL);
    }
}
