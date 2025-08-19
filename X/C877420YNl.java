package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.SearchData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YNl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C877420YNl {
    public static final SearchData LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        SearchData searchData = aweme.getSearchData();
        if (searchData == null) {
            searchData = new SearchData();
        }
        aweme.setSearchData(searchData);
        return searchData;
    }
}
