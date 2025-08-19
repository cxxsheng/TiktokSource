package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03AB, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03AB {
    public static final String LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aweme.getSeriesId());
        sb.append('-');
        sb.append(aweme.getAid());
        sb.append('-');
        sb.append(aweme.getSeriesCurrentEpisode());
        return StringBuilderCache.release(sb);
    }
}
