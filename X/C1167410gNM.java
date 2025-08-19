package X;

import android.util.LruCache;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gNM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1167410gNM {
    public static boolean LIZ;
    public static boolean LIZJ;
    public static final LruCache<String, Long> LIZIZ = new LruCache<>(20);
    public static final LruCache<String, Long> LIZLLL = new LruCache<>(20);
    public static final LruCache<String, Long> LJ = new LruCache<>(20);
    public static final LruCache<String, Long> LJFF = new LruCache<>(20);

    public static long LIZ(long j) {
        if (j <= 0) {
            return 0L;
        }
        return System.currentTimeMillis() - j;
    }

    public static Long LIZIZ(SearchEnterParam searchEnterParam) {
        long jLongValue;
        Long l;
        Intrinsics.checkNotNullParameter(searchEnterParam, "searchEnterParam");
        String awemeId = searchEnterParam.getAwemeId();
        if (awemeId != null && (l = LIZIZ.get(awemeId)) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        return Long.valueOf(jLongValue);
    }
}
