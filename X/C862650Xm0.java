package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.abtest.experiment.VideoSearchCardRevisionVideo;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowVideoMobEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xm0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C862650Xm0 {
    @JvmStatic
    public static final void LIZ(ItemMobParam itemMobParam, Aweme aweme, String enterFrom, Integer num, String str, Map<String, String> extraParams) {
        String aid;
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        String str2 = itemMobParam.LJIILLIIL;
        SearchResultShowVideoMobEvent searchResultShowVideoMobEvent = new SearchResultShowVideoMobEvent(aweme, itemMobParam);
        searchResultShowVideoMobEvent.LJLIL(str);
        searchResultShowVideoMobEvent.LJJIJIIJI(enterFrom);
        searchResultShowVideoMobEvent.LJJLIIIJ(itemMobParam.LJIILJJIL);
        searchResultShowVideoMobEvent.LJJLL(itemMobParam.LJIIL);
        searchResultShowVideoMobEvent.LJJLIIIJL(str2);
        searchResultShowVideoMobEvent.LJJIFFI(C16EO.LIZJ(aweme));
        searchResultShowVideoMobEvent.LJJIJIL(C16EO.LIZIZ(aweme));
        searchResultShowVideoMobEvent.LJJLIIJ(num);
        searchResultShowVideoMobEvent.LJJIIZI("dual");
        String strLIZJ = C874000YAh.LIZJ(aweme);
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        searchResultShowVideoMobEvent.LJ("mix_pic_type", strLIZJ, c8398039t);
        searchResultShowVideoMobEvent.LJ("is_jump", C405220Fnx.LIZJ(aweme), c8398039t);
        String str3 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        searchResultShowVideoMobEvent.LJ("search_result_id", aid, c8398039t);
        searchResultShowVideoMobEvent.LJ("aladdin_filter", (String) ((LinkedHashMap) itemMobParam.LJJJIL).get("aladdin_filter"), c8398039t);
        searchResultShowVideoMobEvent.appendExtraParams(extraParams);
        if (VideoSearchCardRevisionVideo.LIZ() && Intrinsics.areEqual(itemMobParam.LJIIJ, UGCMonitor.TYPE_VIDEO)) {
            Lazy lazy = SearchCardMobHelper.LIZ;
            if (C21629519e6.LJJLIIJ(aweme) && VideoSearchCardRevisionVideo.LIZ()) {
                str3 = "aweme_video";
            }
            searchResultShowVideoMobEvent.LIZLLL("token_type", str3);
        }
        searchResultShowVideoMobEvent.post();
    }
}
