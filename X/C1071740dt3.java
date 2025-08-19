package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.SuggestOneWord;
import com.ss.ugc.aweme.SuggestWord;
import com.ss.ugc.aweme.SuggestWords;
import java.util.List;
import kotlin.Triple;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dt3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1071740dt3 {
    public static C1074580dxd LIZ(String str) {
        if (str != null && str.length() != 0) {
            return (C1074580dxd) GsonUtil.fromJson(str, C1074580dxd.class);
        }
        return null;
    }

    public static List LIZIZ(Aweme aweme) {
        List<SuggestOneWord> list;
        SuggestOneWord suggestOneWord;
        String str;
        String str2;
        List<C965500b7h> listLIZLLL;
        List<SuggestOneWord> list2;
        SuggestOneWord suggestOneWord2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        SuggestWord suggestWord = (SuggestWord) LIZJ(aweme).getSecond();
        if (suggestWord == null || (list = suggestWord.words) == null || (suggestOneWord = (SuggestOneWord) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || (str = suggestOneWord.info) == null || str.length() == 0) {
            return null;
        }
        if (suggestWord != null && (list2 = suggestWord.words) != null && (suggestOneWord2 = (SuggestOneWord) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
            str2 = suggestOneWord2.info;
        } else {
            str2 = null;
        }
        C1074580dxd c1074580dxdLIZ = LIZ(str2);
        if (c1074580dxdLIZ == null || (listLIZLLL = c1074580dxdLIZ.LIZLLL()) == null || listLIZLLL.isEmpty() || c1074580dxdLIZ == null) {
            return null;
        }
        return c1074580dxdLIZ.LIZLLL();
    }

    public static Triple LIZJ(Aweme aweme) {
        List<SuggestWord> list;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        SuggestWords suggestWords = aweme.getSuggestWords();
        if (suggestWords != null && (list = suggestWords.suggestWords) != null) {
            for (SuggestWord suggestWord : list) {
                List<SuggestOneWord> list2 = suggestWord.words;
                if (list2 != null) {
                    for (SuggestOneWord suggestOneWord : list2) {
                        C1074580dxd c1074580dxdLIZ = LIZ(suggestOneWord.info);
                        if (c1074580dxdLIZ != null && Intrinsics.areEqual(c1074580dxdLIZ.LJIILIIL(), "common_bar") && StringUtilsKt.isNonNullOrEmpty(suggestOneWord.word)) {
                            return new Triple(suggestOneWord, suggestWord, c1074580dxdLIZ);
                        }
                    }
                }
            }
            return new Triple(null, null, null);
        }
        return new Triple(null, null, null);
    }
}
