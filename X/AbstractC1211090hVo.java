package X;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0hVo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1211090hVo {
    public final int LIZ;
    public final boolean LIZIZ;
    public final LogPbBean LIZJ;
    public final String LIZLLL;

    public final List<SearchMixFeed> LIZ() {
        C1211110hVq c1211110hVq;
        List<SearchMixFeed> list;
        if (!(this instanceof C1211110hVq) || (c1211110hVq = (C1211110hVq) this) == null || (list = c1211110hVq.LJ) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    public AbstractC1211090hVo(int i, boolean z, LogPbBean logPbBean, String str) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = logPbBean;
        this.LIZLLL = str;
    }
}
