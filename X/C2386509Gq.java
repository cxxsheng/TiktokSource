package X;

import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Gq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2386509Gq {
    public static final LruCache<String, C2386609Gr> LIZ = new LruCache<>(50);
    public static final QArchLiveData<Pair<String, String>> LIZIZ = new QArchLiveData<>();

    public static C2386609Gr LIZ(String awemeId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        LruCache<String, C2386609Gr> lruCache = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("awemeId:");
        sb.append(awemeId);
        return lruCache.get(StringBuilderCache.release(sb));
    }

    public static C2386609Gr LIZIZ(String albumId, String episodeId) {
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        Intrinsics.checkNotNullParameter(episodeId, "episodeId");
        LruCache<String, C2386609Gr> lruCache = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(albumId);
        sb.append(':');
        sb.append(episodeId);
        return lruCache.get(StringBuilderCache.release(sb));
    }

    public static void LIZJ(long j, Aweme aweme, String albumId, String episodeId, boolean z) {
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        Intrinsics.checkNotNullParameter(episodeId, "episodeId");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LruCache<String, C2386609Gr> lruCache = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(albumId);
        sb.append(':');
        sb.append(episodeId);
        lruCache.put(StringBuilderCache.release(sb), new C2386609Gr(j, aweme, z));
        LIZIZ.setValue(new Pair<>(albumId, episodeId));
    }
}
