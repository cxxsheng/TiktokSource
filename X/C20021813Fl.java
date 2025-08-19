package X;

import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.rank.api.feed.FeedAsyncFetchConfig;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Fl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20021813Fl {
    public final int LIZ;
    public final FeedAsyncFetchConfig LIZIZ;
    public final List<Aweme> LIZJ;
    public final boolean LIZLLL;
    public final long LJ;
    public final int LJFF;
    public final boolean LJI;
    public final int LJII;
    public long LJIIIIZZ;
    public FeedItemList LJIIIZ;
    public List<? extends Aweme> LJIIJ;
    public int LJIIJJI;
    public final Map<String, String> LJIIL;
    public boolean LJIILIIL;
    public long LJIILJJIL;
    public final JsonObject LJIILL;
    public boolean LJIILLIIL;

    public C20021813Fl(int i, FeedAsyncFetchConfig fetchConfig, List<Aweme> unshowList, boolean z, long j, int i2, boolean z2, int i3) {
        Intrinsics.checkNotNullParameter(fetchConfig, "fetchConfig");
        Intrinsics.checkNotNullParameter(unshowList, "unshowList");
        this.LIZ = i;
        this.LIZIZ = fetchConfig;
        this.LIZJ = unshowList;
        this.LIZLLL = z;
        this.LJ = j;
        this.LJFF = i2;
        this.LJI = z2;
        this.LJII = i3;
        this.LJIIIIZZ = -1L;
        this.LJIIJJI = -1;
        this.LJIIL = new LinkedHashMap();
        this.LJIILJJIL = -1L;
        this.LJIILL = new JsonObject();
    }
}
