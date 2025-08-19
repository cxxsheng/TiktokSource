package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.discover.model.suggest.CommentExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.Params;
import com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendData;
import com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendResponseData;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWordsParams;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.model.suggest.WordsExtraInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YiY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C885990YiY {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(PopularRecommendData popularRecommendData) {
        String hideWords;
        PopularRecommendResponseData popularRecommendResponseDataLIZIZ;
        TypeWords typeWordsLIZJ;
        TypeWordsParams typeWordsParamsLIZ;
        WordsExtraInfo wordsExtraInfo;
        if (popularRecommendData != null && (popularRecommendResponseDataLIZIZ = popularRecommendData.LIZIZ()) != null && (typeWordsLIZJ = popularRecommendResponseDataLIZIZ.LIZJ()) != null && (typeWordsParamsLIZ = typeWordsLIZJ.LIZ()) != null && (wordsExtraInfo = typeWordsParamsLIZ.getWordsExtraInfo()) != null) {
            hideWords = wordsExtraInfo.getHideWords();
        } else {
            hideWords = null;
        }
        return Intrinsics.areEqual(hideWords, ProfileManager.VERSION);
    }

    public static boolean LIZIZ(PopularRecommendData popularRecommendData) {
        PopularRecommendResponseData popularRecommendResponseDataLIZIZ;
        TypeWords typeWordsLIZJ;
        boolean z;
        int i;
        CommentExtraInfo extraInfo;
        String ecomCoverImageUrl;
        Word word;
        Params params;
        CommentExtraInfo extraInfo2;
        String ecomCoverImageUrl2;
        if (popularRecommendData == null || (popularRecommendResponseDataLIZIZ = popularRecommendData.LIZIZ()) == null || (typeWordsLIZJ = popularRecommendResponseDataLIZIZ.LIZJ()) == null) {
            return false;
        }
        List<Word> listLIZLLL = typeWordsLIZJ.LIZLLL();
        if (listLIZLLL != null && (word = (Word) CollectionsKt___CollectionsKt.getOrNull(listLIZLLL, 0)) != null && (params = word.getParams()) != null && (extraInfo2 = params.getExtraInfo()) != null && (ecomCoverImageUrl2 = extraInfo2.getEcomCoverImageUrl()) != null && ecomCoverImageUrl2.length() > 0) {
            z = true;
            i = 4;
        } else {
            z = false;
            i = 1;
        }
        List<Word> listLIZLLL2 = typeWordsLIZJ.LIZLLL();
        if (listLIZLLL2 == null || listLIZLLL2.size() < i) {
            return false;
        }
        if (z) {
            List<Word> listLIZLLL3 = typeWordsLIZJ.LIZLLL();
            if (listLIZLLL3 == null) {
                listLIZLLL3 = CollectionsKt__CollectionsKt.emptyList();
            }
            Iterator<Word> it = listLIZLLL3.iterator();
            while (it.hasNext()) {
                Params params2 = it.next().getParams();
                if (params2 == null || (extraInfo = params2.getExtraInfo()) == null || (ecomCoverImageUrl = extraInfo.getEcomCoverImageUrl()) == null || ecomCoverImageUrl.length() <= 0) {
                    return false;
                }
            }
        }
        return true;
    }
}
