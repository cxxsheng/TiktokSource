package X;

import com.ss.android.ugc.aweme.ad.feed.monitor.FeedAdModelTraceMonitorKt;
import com.ss.android.ugc.aweme.ad.feed.monitor.IFeedAdModelTraceMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aPr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C938320aPr implements IFeedAdModelTraceMonitor {
    public static final C938320aPr LIZIZ = new C938320aPr();
    public final /* synthetic */ IFeedAdModelTraceMonitor LIZ;

    @Override // com.ss.android.ugc.aweme.ad.feed.monitor.IFeedAdModelTraceMonitor
    public final void LIZ(FeedItemList feedItemList, int i) {
        this.LIZ.LIZ(feedItemList, i);
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.monitor.IFeedAdModelTraceMonitor
    public final void LIZIZ(FeedItemList feedItemList, int i) {
        this.LIZ.LIZIZ(feedItemList, i);
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.monitor.IFeedAdModelTraceMonitor
    public final void LIZJ(int i, Aweme aweme) {
        this.LIZ.LIZJ(i, aweme);
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.monitor.IFeedAdModelTraceMonitor
    public final void LIZLLL(int i, List list) {
        this.LIZ.LIZLLL(i, list);
    }

    public C938320aPr() {
        Object value = FeedAdModelTraceMonitorKt.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.LIZ = (IFeedAdModelTraceMonitor) value;
    }
}
