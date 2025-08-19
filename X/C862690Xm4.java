package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.music.choose.mob.SearchChooseVideoResultShowTestEvent;

/* renamed from: X.0Xm4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C862690Xm4 {
    public static SearchChooseVideoResultShowTestEvent LIZ(ItemMobParam itemMobParam) {
        SearchChooseVideoResultShowTestEvent searchChooseVideoResultShowTestEvent = new SearchChooseVideoResultShowTestEvent(itemMobParam);
        searchChooseVideoResultShowTestEvent.LJJIJIIJI(itemMobParam.LJII);
        searchChooseVideoResultShowTestEvent.LJJLIIIJ(itemMobParam.LJIILJJIL);
        searchChooseVideoResultShowTestEvent.LJJLIIIJL(itemMobParam.LJIILLIIL);
        searchChooseVideoResultShowTestEvent.LJJLIIJ(Integer.valueOf(itemMobParam.LJIIZILJ));
        searchChooseVideoResultShowTestEvent.LJJLL(itemMobParam.LJIIL);
        searchChooseVideoResultShowTestEvent.LJLLI(ProfileManager.VERSION);
        searchChooseVideoResultShowTestEvent.LJJZ(itemMobParam.LJFF);
        return searchChooseVideoResultShowTestEvent;
    }
}
