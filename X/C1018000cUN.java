package X;

import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;

/* renamed from: X.0cUN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1018000cUN implements InterfaceC1017880cUB {
    public final InterfaceC1017880cUB a;

    @Override // X.InterfaceC1017880cUB
    public final boolean isRefreshing() {
        return this.a.isRefreshing();
    }

    public C1018000cUN(FeedSwipeRefreshLayout feedSwipeRefreshLayout) {
        this.a = feedSwipeRefreshLayout;
    }

    @Override // X.InterfaceC1017880cUB
    public final void setOnRefreshListener(SwipeRefreshLayout.OnRefreshListener onRefreshListener) {
        this.a.setOnRefreshListener(onRefreshListener);
    }

    @Override // X.InterfaceC1017880cUB
    public final void setRefreshing(boolean z) {
        this.a.setRefreshing(z);
        if (!z) {
            EventBusWrapper.post(new C1BU4(z));
        }
    }
}
