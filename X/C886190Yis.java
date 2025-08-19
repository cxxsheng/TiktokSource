package X;

import com.ss.android.ugc.aweme.discover.model.suggest.TrendingSource;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.mob.TrendingShowStatusMobEvent;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;

/* renamed from: X.0Yis, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886190Yis {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ(List list) {
        JSONArray jSONArray = new JSONArray();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String word = ((Word) it.next()).getWord();
                if (word != null) {
                    jSONArray.put(word);
                }
            }
        }
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static void LIZ(String str, String str2, String str3, String str4, String str5, String str6, ItemMobParam itemMobParam, String str7, String str8, String str9, String str10, String str11, String str12, String btm) {
        String str13;
        String str14;
        SearchCommonMobParam searchCommonMobParamLIZ;
        Intrinsics.checkNotNullParameter(btm, "btm");
        String strLIZLLL = C1176270gbe.LIZLLL();
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        String str15 = null;
        if (iSearchCommonMobParamProviderLIZ != null && (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ()) != null) {
            str13 = searchCommonMobParamLIZ.LJIIIIZZ;
        } else {
            str13 = null;
        }
        TrendingShowStatusMobEvent trendingShowStatusMobEvent = new TrendingShowStatusMobEvent();
        trendingShowStatusMobEvent.LJJI("card_id", str);
        trendingShowStatusMobEvent.LJJIIZI(str2);
        trendingShowStatusMobEvent.LJJIJIIJI(str13);
        trendingShowStatusMobEvent.LJJI("doc_type", str3);
        trendingShowStatusMobEvent.LJJIJIIJIL(str4);
        trendingShowStatusMobEvent.LJJLIIIJ(strLIZLLL);
        trendingShowStatusMobEvent.LJJI("raw_query", str5);
        trendingShowStatusMobEvent.LJJLL(strLIZLLL);
        if (itemMobParam != null) {
            str14 = itemMobParam.LJIIJ;
        } else {
            str14 = null;
        }
        if (str6 != null && !StringsKt__StringsKt.isBlank(str6)) {
            str14 = str6;
        } else if (str14 == null || StringsKt__StringsKt.isBlank(str14)) {
            str14 = "general";
        }
        trendingShowStatusMobEvent.LJJI("search_position", str14);
        trendingShowStatusMobEvent.LJJI("state", str7);
        if (str8 != null) {
            if (str8.equals(TrendingSource.CLICK_VIDEO_BACK.getKey())) {
                str15 = "click";
            } else if (str8.equals(TrendingSource.VIDEO_AUTOPLAY.getKey())) {
                str15 = "video_autoplay";
            }
        }
        trendingShowStatusMobEvent.LJJI("trigger_way", str15);
        trendingShowStatusMobEvent.LJJI("words_source", "click_recom");
        trendingShowStatusMobEvent.LJJIIJ(btm);
        trendingShowStatusMobEvent.LJJI("fail_reason", str9);
        trendingShowStatusMobEvent.LJJI("get_words", str10);
        trendingShowStatusMobEvent.LJJI("get_words_num", str11);
        trendingShowStatusMobEvent.LJJI("log_id", str12);
        trendingShowStatusMobEvent.post();
    }
}
