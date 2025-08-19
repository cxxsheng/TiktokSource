package X;

import com.ss.android.ugc.aweme.ad.feed.monitor.AdFeedTraceMonitorKt;
import com.ss.android.ugc.aweme.ad.feed.monitor.IAdFeedTraceMonitor;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ja2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1290590ja2 implements IAdFeedTraceMonitor {
    public static final C1290590ja2 LIZIZ = new C1290590ja2();
    public final /* synthetic */ IAdFeedTraceMonitor LIZ;

    @Override // com.ss.android.ugc.aweme.ad.feed.monitor.IAdFeedTraceMonitor
    public final void LIZ(FeedItemList feedItemList) {
        this.LIZ.LIZ(feedItemList);
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.monitor.IAdFeedTraceMonitor
    public final void LIZIZ(Throwable th) {
        this.LIZ.LIZIZ(th);
    }

    public C1290590ja2() {
        Object value = AdFeedTraceMonitorKt.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.LIZ = (IAdFeedTraceMonitor) value;
    }
}
