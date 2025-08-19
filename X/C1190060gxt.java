package X;

import com.ss.android.ugc.aweme.search.visualsearch.model.SuggestWord;

/* renamed from: X.0gxt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1190060gxt {
    public static String LIZ(SuggestWord suggestWord) {
        Integer type = suggestWord.getType();
        if (type != null) {
            if (type.intValue() == 0) {
                return "visual_search_history";
            }
            if (type.intValue() == 1) {
                return "visual_recom_search";
            }
            return "visual_sug";
        }
        return "visual_sug";
    }
}
