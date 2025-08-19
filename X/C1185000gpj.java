package X;

import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gpj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1185000gpj {
    public static final C1184960gpf LIZ = new C1184960gpf(new SearchResultParam());

    public static final String LIZ(SearchResultParam searchResultParam) {
        Intrinsics.checkNotNullParameter(searchResultParam, "<this>");
        String keyword = searchResultParam.getKeyword();
        if (keyword == null) {
            return "";
        }
        return keyword;
    }
}
