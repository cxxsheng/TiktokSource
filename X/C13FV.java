package X;

import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.model.SimilarAdModel;
import com.ss.android.ugc.aweme.feed.model.SimilarAdQueryInfo;
import com.ss.android.ugc.aweme.rank.api.feed.FeedAsyncFetchConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13FV, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13FV {
    public final int LIZ;
    public final FeedAsyncFetchConfig LIZIZ;
    public long LIZJ;
    public final Map<String, String> LIZLLL;
    public SimilarAdQueryInfo LJ;
    public final JsonObject LJFF;
    public SimilarAdModel LJI;

    public C13FV(int i, FeedAsyncFetchConfig fetchConfig) {
        Intrinsics.checkNotNullParameter(fetchConfig, "fetchConfig");
        this.LIZ = i;
        this.LIZIZ = fetchConfig;
        this.LIZJ = -1L;
        this.LIZLLL = new LinkedHashMap();
        this.LJFF = new JsonObject();
    }
}
