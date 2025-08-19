package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.optimize.preload.SearchPreloadKevaKeyOptExperiment;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z7u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C898830Z7u {
    public static final String LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Lazy lazy = SearchPreloadKevaKeyOptExperiment.LIZ;
        if (((Boolean) SearchPreloadKevaKeyOptExperiment.LIZ.getValue()).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("search_preload_");
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return str;
    }
}
