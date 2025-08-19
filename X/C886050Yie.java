package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.discover.model.suggest.AwemeVideoType;
import com.ss.android.ugc.aweme.discover.model.suggest.CommentExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.Params;
import com.ss.android.ugc.aweme.discover.model.suggest.RecomWordData;
import com.ss.android.ugc.aweme.discover.model.suggest.TrendingSource;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWordsParams;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.model.suggest.WordsExtraInfo;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.TrendingShowMaskedMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMobEvent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Yie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886050Yie {
    public static final String LIZ(RecomWordData recomWordData, ItemMobParam itemMobParam) {
        String strLJII;
        String str = null;
        if (recomWordData != null) {
            strLJII = recomWordData.LJII();
        } else {
            strLJII = null;
        }
        if (itemMobParam != null) {
            str = itemMobParam.LJIIJ;
        }
        if (strLJII == null || StringsKt__StringsKt.isBlank(strLJII)) {
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                return str;
            }
            return "general";
        }
        return strLJII;
    }

    public static final void LIZIZ(List<Word> list, RecomWordData recomWordData, TypeWords typeWords, ItemMobParam itemMobParam) {
        String value;
        String queryId;
        String maskType;
        WordsExtraInfo wordsExtraInfo;
        WordsExtraInfo wordsExtraInfo2;
        TypeWords typeWords2;
        TypeWordsParams typeWordsParamsLIZ;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(recomWordData, "recomWordData");
        Intrinsics.checkNotNullParameter(typeWords, "typeWords");
        if (recomWordData.getPerformDelete()) {
            return;
        }
        String strLIZLLL = C1176270gbe.LIZLLL();
        String strLIZIZ = C1972707hK.LIZ.LIZIZ(strLIZLLL);
        String imprExtra = null;
        if (recomWordData.LJIIIZ() == AwemeVideoType.AWEME_CUSTOM) {
            value = recomWordData.LJIIJ();
            if (value == null) {
                value = "";
            }
        } else {
            AwemeVideoType awemeVideoTypeLJIIIZ = recomWordData.LJIIIZ();
            if (awemeVideoTypeLJIIIZ != null) {
                value = awemeVideoTypeLJIIIZ.getValue();
            } else {
                value = null;
            }
        }
        TrendingShowMaskedMobEvent trendingShowMaskedMobEvent = new TrendingShowMaskedMobEvent();
        trendingShowMaskedMobEvent.LJJIIJ("a1128.b9768.c743664.d0");
        trendingShowMaskedMobEvent.LLIIL("click_recom");
        trendingShowMaskedMobEvent.LLIIJI(Integer.valueOf(list.size()));
        trendingShowMaskedMobEvent.LJJLL(strLIZLLL);
        trendingShowMaskedMobEvent.LJJLIIIJL(strLIZIZ);
        trendingShowMaskedMobEvent.LJJLIIIJ(strLIZLLL);
        trendingShowMaskedMobEvent.LJZ(recomWordData.LJ());
        trendingShowMaskedMobEvent.LJZI(LIZ(recomWordData, itemMobParam));
        trendingShowMaskedMobEvent.LJJLIIJ(-1);
        trendingShowMaskedMobEvent.LJLJLJ();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("trending_source", recomWordData.LJIIIIZZ().getKey());
        eventMapBuilderNewBuilder.appendParam("enter_group_type", value);
        eventMapBuilderNewBuilder.appendParam("enter_group_id", recomWordData.LIZLLL());
        C886340Yj7<TypeWords> c886340Yj7LJI = recomWordData.LJI();
        if (c886340Yj7LJI != null && (typeWords2 = c886340Yj7LJI.LIZ) != null && (typeWordsParamsLIZ = typeWords2.LIZ()) != null) {
            queryId = typeWordsParamsLIZ.getQueryId();
        } else {
            queryId = null;
        }
        eventMapBuilderNewBuilder.appendParam("query_id", queryId);
        eventMapBuilderNewBuilder.appendParam("doc_type", recomWordData.getDocType());
        eventMapBuilderNewBuilder.appendParam("ala_src", recomWordData.getAlaSrc());
        eventMapBuilderNewBuilder.appendParam("ad_style_type", recomWordData.getAdStyleType());
        trendingShowMaskedMobEvent.appendExtraParams(eventMapBuilderNewBuilder.builder());
        TrendingShowMaskedMobEvent trendingShowMaskedMobEvent2 = trendingShowMaskedMobEvent;
        TypeWordsParams typeWordsParamsLIZ2 = typeWords.LIZ();
        if (typeWordsParamsLIZ2 != null && (wordsExtraInfo2 = typeWordsParamsLIZ2.getWordsExtraInfo()) != null) {
            maskType = wordsExtraInfo2.getMaskType();
        } else {
            maskType = null;
        }
        trendingShowMaskedMobEvent2.LJJI("mask_type", maskType);
        TypeWordsParams typeWordsParamsLIZ3 = typeWords.LIZ();
        if (typeWordsParamsLIZ3 != null && (wordsExtraInfo = typeWordsParamsLIZ3.getWordsExtraInfo()) != null) {
            imprExtra = wordsExtraInfo.getImprExtra();
        }
        trendingShowMaskedMobEvent2.LJJI("impr_extra", imprExtra);
        trendingShowMaskedMobEvent2.post();
    }

    public static final void LIZLLL(List<Word> list, RecomWordData recomWordData, int i, ItemMobParam itemMobParam, String columnType) {
        String value;
        String str;
        TypeWords typeWords;
        TypeWordsParams typeWordsParamsLIZ;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(recomWordData, "recomWordData");
        Intrinsics.checkNotNullParameter(columnType, "columnType");
        if (recomWordData.getPerformDelete()) {
            return;
        }
        String strLIZLLL = C1176270gbe.LIZLLL();
        String strLIZIZ = C1972707hK.LIZ.LIZIZ(strLIZLLL);
        String queryId = null;
        if (recomWordData.LJIIIZ() == AwemeVideoType.AWEME_CUSTOM) {
            value = recomWordData.LJIIJ();
            if (value == null) {
                value = "";
            }
        } else {
            AwemeVideoType awemeVideoTypeLJIIIZ = recomWordData.LJIIIZ();
            if (awemeVideoTypeLJIIIZ != null) {
                value = awemeVideoTypeLJIIIZ.getValue();
            } else {
                value = null;
            }
        }
        if (i < 0) {
            i = list.size();
        }
        TrendingShowMobEvent trendingShowMobEvent = new TrendingShowMobEvent();
        trendingShowMobEvent.LJJIIJ("a1128.b9768.c743664.d0");
        trendingShowMobEvent.LLIIL("click_recom");
        trendingShowMobEvent.LLIIJI(Integer.valueOf(list.size()));
        trendingShowMobEvent.LJJI("words_num_first", String.valueOf(Integer.valueOf(i)));
        Intrinsics.checkNotNull(trendingShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
        trendingShowMobEvent.LJJLIIJ(-1);
        trendingShowMobEvent.LJJLL(strLIZLLL);
        trendingShowMobEvent.LJJLIIIJL(strLIZIZ);
        trendingShowMobEvent.LJJLIIIJ(strLIZLLL);
        trendingShowMobEvent.LJZ(recomWordData.LJ());
        trendingShowMobEvent.LJJIIZI(columnType);
        trendingShowMobEvent.LJZI(LIZ(recomWordData, itemMobParam));
        trendingShowMobEvent.LJLJLJ();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("trending_source", recomWordData.LJIIIIZZ().getKey());
        eventMapBuilderNewBuilder.appendParam("enter_group_type", value);
        eventMapBuilderNewBuilder.appendParam("enter_group_id", recomWordData.LIZLLL());
        C886340Yj7<TypeWords> c886340Yj7LJI = recomWordData.LJI();
        if (c886340Yj7LJI != null && (typeWords = c886340Yj7LJI.LIZ) != null && (typeWordsParamsLIZ = typeWords.LIZ()) != null) {
            queryId = typeWordsParamsLIZ.getQueryId();
        }
        eventMapBuilderNewBuilder.appendParam("query_id", queryId);
        eventMapBuilderNewBuilder.appendParam("doc_type", recomWordData.getDocType());
        eventMapBuilderNewBuilder.appendParam("ala_src", recomWordData.getAlaSrc());
        eventMapBuilderNewBuilder.appendParam("ad_style_type", recomWordData.getAdStyleType());
        eventMapBuilderNewBuilder.appendParam("card_id", recomWordData.LIZ());
        eventMapBuilderNewBuilder.appendParam("log_id", recomWordData.LJFF());
        if (C885830YiI.LIZIZ(list)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("include_pic", str);
        trendingShowMobEvent.appendExtraParams(eventMapBuilderNewBuilder.builder());
        trendingShowMobEvent.post();
    }

    public static final void LIZJ(Word word, int i, RecomWordData recomWordData, String columnType, ItemMobParam itemMobParam, boolean z, Integer num) {
        AwemeVideoType awemeVideoTypeLJIIIZ;
        String value;
        AwemeVideoType awemeVideoTypeLJIIIZ2;
        String strLJ;
        String string;
        String relatedWordsType;
        String key;
        String strLIZLLL;
        String queryId;
        Integer docType;
        String alaSrc;
        Integer adStyleType;
        String strLIZ;
        String str;
        C886340Yj7<TypeWords> c886340Yj7LJI;
        TypeWords typeWords;
        TypeWordsParams typeWordsParamsLIZ;
        TrendingSource trendingSourceLJIIIIZZ;
        CommentExtraInfo extraInfo;
        Intrinsics.checkNotNullParameter(word, "<this>");
        Intrinsics.checkNotNullParameter(columnType, "columnType");
        if (!z || !word.isShowed()) {
            if (recomWordData != null && recomWordData.getPerformDelete()) {
                return;
            }
            String strLIZLLL2 = C1176270gbe.LIZLLL();
            String strLIZIZ = C1972707hK.LIZ.LIZIZ(strLIZLLL2);
            String strLJFF = null;
            if (recomWordData != null) {
                awemeVideoTypeLJIIIZ = recomWordData.LJIIIZ();
            } else {
                awemeVideoTypeLJIIIZ = null;
            }
            if (awemeVideoTypeLJIIIZ == AwemeVideoType.AWEME_CUSTOM) {
                value = recomWordData.LJIIJ();
                if (value == null) {
                    value = "";
                }
            } else if (recomWordData != null && (awemeVideoTypeLJIIIZ2 = recomWordData.LJIIIZ()) != null) {
                value = awemeVideoTypeLJIIIZ2.getValue();
            } else {
                value = null;
            }
            TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
            trendingWordsShowMobEvent.LJJIIJ("a1128.b9768.c743664.d0");
            trendingWordsShowMobEvent.LJJIJIL(word.getId());
            trendingWordsShowMobEvent.LLIIL("click_recom");
            trendingWordsShowMobEvent.LLIIJLIL(Integer.valueOf(i));
            trendingWordsShowMobEvent.LJJLL(strLIZLLL2);
            trendingWordsShowMobEvent.LJJLIIIJL(strLIZIZ);
            trendingWordsShowMobEvent.LJJLIIIJ(strLIZLLL2);
            if (recomWordData != null) {
                strLJ = recomWordData.LJ();
            } else {
                strLJ = null;
            }
            trendingWordsShowMobEvent.LJZ(strLJ);
            trendingWordsShowMobEvent.LLIIIZ(word.getWord());
            trendingWordsShowMobEvent.LJZI(LIZ(recomWordData, itemMobParam));
            trendingWordsShowMobEvent.LJJLIIJ(-1);
            trendingWordsShowMobEvent.LJJIIZI(columnType);
            if (num != null) {
                string = num.toString();
            } else {
                string = null;
            }
            trendingWordsShowMobEvent.LJJI("words_line", string);
            Intrinsics.checkNotNull(trendingWordsShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
            Params params = word.getParams();
            if (params != null && (extraInfo = params.getExtraInfo()) != null) {
                relatedWordsType = extraInfo.getRelatedWordsType();
            } else {
                relatedWordsType = null;
            }
            trendingWordsShowMobEvent.LJLLILLLL(Integer.valueOf(Intrinsics.areEqual(relatedWordsType, "qrec_ecom_multi_prod") ? 1 : 0));
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (recomWordData != null && (trendingSourceLJIIIIZZ = recomWordData.LJIIIIZZ()) != null) {
                key = trendingSourceLJIIIIZZ.getKey();
            } else {
                key = null;
            }
            eventMapBuilderNewBuilder.appendParam("trending_source", key);
            eventMapBuilderNewBuilder.appendParam("enter_group_type", value);
            if (recomWordData != null) {
                strLIZLLL = recomWordData.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_group_id", strLIZLLL);
            if (recomWordData != null && (c886340Yj7LJI = recomWordData.LJI()) != null && (typeWords = c886340Yj7LJI.LIZ) != null && (typeWordsParamsLIZ = typeWords.LIZ()) != null) {
                queryId = typeWordsParamsLIZ.getQueryId();
            } else {
                queryId = null;
            }
            eventMapBuilderNewBuilder.appendParam("query_id", queryId);
            if (recomWordData != null) {
                docType = recomWordData.getDocType();
            } else {
                docType = null;
            }
            eventMapBuilderNewBuilder.appendParam("doc_type", docType);
            if (recomWordData != null) {
                alaSrc = recomWordData.getAlaSrc();
            } else {
                alaSrc = null;
            }
            eventMapBuilderNewBuilder.appendParam("ala_src", alaSrc);
            if (recomWordData != null) {
                adStyleType = recomWordData.getAdStyleType();
            } else {
                adStyleType = null;
            }
            eventMapBuilderNewBuilder.appendParam("ad_style_type", adStyleType);
            if (recomWordData != null) {
                strLIZ = recomWordData.LIZ();
            } else {
                strLIZ = null;
            }
            eventMapBuilderNewBuilder.appendParam("card_id", strLIZ);
            if (recomWordData != null) {
                strLJFF = recomWordData.LJFF();
            }
            eventMapBuilderNewBuilder.appendParam("log_id", strLJFF);
            if (C885830YiI.LIZ(word)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            eventMapBuilderNewBuilder.appendParam("include_pic", str);
            trendingWordsShowMobEvent.appendExtraParams(eventMapBuilderNewBuilder.builder());
            TrendingWordsShowMobEvent trendingWordsShowMobEvent2 = trendingWordsShowMobEvent;
            trendingWordsShowMobEvent2.LJLJLJ();
            trendingWordsShowMobEvent2.post();
            word.setShowed(true);
        }
    }
}
