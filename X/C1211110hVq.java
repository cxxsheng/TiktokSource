package X;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hVq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1211110hVq extends AbstractC1211090hVo {
    public final List<SearchMixFeed> LJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1211110hVq(int i, boolean z, String requestId, List items, LogPbBean logPbBean) {
        super(i, z, logPbBean, requestId);
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        this.LJ = items;
    }
}
