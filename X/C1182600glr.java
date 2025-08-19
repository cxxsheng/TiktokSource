package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0glr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1182600glr {
    public static final C1182510gli LIZ = new C1182510gli(new SearchResultParam());

    public static final boolean LIZ(SearchResultParam searchResultParam) {
        Intrinsics.checkNotNullParameter(searchResultParam, "<this>");
        if (searchResultParam.activityCode != 0 && searchResultParam.tabName != null) {
            return true;
        }
        return false;
    }

    public static final String LIZIZ(SearchResultParam searchResultParam) {
        Intrinsics.checkNotNullParameter(searchResultParam, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(searchResultParam.activityCode);
        sb.append('#');
        sb.append(searchResultParam.tabName);
        return StringBuilderCache.release(sb);
    }
}
