package X;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ymb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractCallableC888500Ymb implements Callable<Unit> {
    public final SearchMixFeed a;

    public AbstractCallableC888500Ymb(SearchMixFeed data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = data;
    }
}
