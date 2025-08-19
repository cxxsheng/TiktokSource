package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.discover.model.suggest.RecomWordData;
import com.ss.android.ugc.aweme.discover.model.suggest.TrendingSource;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWordsParams;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMobEvent;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yig, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886070Yig {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(Word word, int i, RecomWordData recomWordData, int i2, String columnType) {
        String strLJ;
        String strLJII;
        String strLJII2;
        String key;
        String strLIZLLL;
        C886340Yj7<TypeWords> c886340Yj7LJI;
        TypeWords typeWords;
        TypeWordsParams typeWordsParamsLIZ;
        TrendingSource trendingSourceLJIIIIZZ;
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(columnType, "columnType");
        if (word.isShowed()) {
            return;
        }
        String strLIZLLL2 = C1176270gbe.LIZLLL();
        String strLIZIZ = C1972707hK.LIZ.LIZIZ(strLIZLLL2);
        TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
        trendingWordsShowMobEvent.LJJIJIL(word.getId());
        trendingWordsShowMobEvent.LLIIL("ecom_aweme_recom");
        trendingWordsShowMobEvent.LLIIJLIL(Integer.valueOf(i));
        trendingWordsShowMobEvent.LJJLL(strLIZLLL2);
        trendingWordsShowMobEvent.LJJLIIIJL(strLIZIZ);
        trendingWordsShowMobEvent.LJJLIIIJ(strLIZLLL2);
        String queryId = null;
        if (recomWordData != null) {
            strLJ = recomWordData.LJ();
        } else {
            strLJ = null;
        }
        trendingWordsShowMobEvent.LJZ(strLJ);
        trendingWordsShowMobEvent.LLIIIZ(word.getWord());
        if (recomWordData != null) {
            strLJII = recomWordData.LJII();
        } else {
            strLJII = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(strLJII)) {
            if (recomWordData != null) {
                strLJII2 = recomWordData.LJII();
            } else {
                strLJII2 = null;
            }
        } else {
            strLJII2 = "general";
        }
        trendingWordsShowMobEvent.LJZI(strLJII2);
        trendingWordsShowMobEvent.LJJLIIJ(Integer.valueOf(i2));
        trendingWordsShowMobEvent.LJJIIZI(columnType);
        trendingWordsShowMobEvent.LJLLILLLL(1);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (recomWordData != null && (trendingSourceLJIIIIZZ = recomWordData.LJIIIIZZ()) != null) {
            key = trendingSourceLJIIIIZZ.getKey();
        } else {
            key = null;
        }
        eventMapBuilderNewBuilder.appendParam("trending_source", key);
        eventMapBuilderNewBuilder.appendParam("enter_group_type", "aweme_ecom_recom");
        if (recomWordData != null) {
            strLIZLLL = recomWordData.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_group_id", strLIZLLL);
        if (recomWordData != null && (c886340Yj7LJI = recomWordData.LJI()) != null && (typeWords = c886340Yj7LJI.LIZ) != null && (typeWordsParamsLIZ = typeWords.LIZ()) != null) {
            queryId = typeWordsParamsLIZ.getQueryId();
        }
        eventMapBuilderNewBuilder.appendParam("query_id", queryId);
        trendingWordsShowMobEvent.appendExtraParams(eventMapBuilderNewBuilder.builder());
        TrendingWordsShowMobEvent trendingWordsShowMobEvent2 = trendingWordsShowMobEvent;
        trendingWordsShowMobEvent2.LJLJLJ();
        trendingWordsShowMobEvent2.post();
        word.setShowed(true);
    }
}
