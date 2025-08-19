package X;

import com.ss.android.ugc.aweme.discover.model.global.BottomBarConfig;
import com.ss.android.ugc.aweme.discover.model.global.ButtonInfo;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import java.util.Map;

/* renamed from: X.0hdJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1215740hdJ {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        int iLIZIZ = C1165780gKj.LIZIZ("general");
        if (iSearchCommonMobParamProviderLIZ != null) {
            return iSearchCommonMobParamProviderLIZ.LJII(iLIZIZ).LIZ;
        }
        return "";
    }

    public static String LIZIZ() {
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        int iLIZIZ = C1165780gKj.LIZIZ("general");
        if (iSearchCommonMobParamProviderLIZ != null) {
            return iSearchCommonMobParamProviderLIZ.LJII(iLIZIZ).LIZIZ;
        }
        return "";
    }

    public static void LIZJ(BottomBarConfig bottomBarConfig) {
        String logParams;
        Map<String, String> clickTrackParams;
        String hotspotSentence = null;
        SearchResultClickMobEvent searchResultClickMobEvent = new SearchResultClickMobEvent(null);
        searchResultClickMobEvent.LJJI("button_type", "click_shoot");
        searchResultClickMobEvent.LJJIJIIJI("general_search");
        searchResultClickMobEvent.LJJLIIIJ(LIZ());
        searchResultClickMobEvent.LJJLL(LIZ());
        searchResultClickMobEvent.LJJZ(LIZIZ());
        if (bottomBarConfig != null) {
            hotspotSentence = bottomBarConfig.getHotspotSentence();
        }
        searchResultClickMobEvent.LJ("trending_topic_connect_words", hotspotSentence, InterfaceC1992507kW.LIZ);
        if (bottomBarConfig != null) {
            ButtonInfo buttonInfo = bottomBarConfig.getButtonInfo();
            if (buttonInfo != null && (clickTrackParams = buttonInfo.getClickTrackParams()) != null) {
                for (Map.Entry<String, String> entry : clickTrackParams.entrySet()) {
                    searchResultClickMobEvent.LIZLLL(entry.getKey(), entry.getValue());
                }
            }
            ButtonInfo buttonInfo2 = bottomBarConfig.getButtonInfo();
            if (buttonInfo2 != null && (logParams = buttonInfo2.getLogParams()) != null) {
                searchResultClickMobEvent.LIZLLL("hotspot_params", logParams);
            }
        }
        searchResultClickMobEvent.post();
    }
}
