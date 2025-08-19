package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.099I, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C099I {
    public static String LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(C1695870u7i.LIZLLL(aweme));
        sb.append('-');
        sb.append(aweme.getSeriesCurrentEpisode());
        sb.append("](");
        sb.append(aweme.getAid());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
