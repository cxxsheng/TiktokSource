package X;

import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cU9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1017860cU9 implements InterfaceC1017880cUB {
    public final InterfaceC1017880cUB a;

    @Override // X.InterfaceC1017880cUB
    public final boolean isRefreshing() {
        InterfaceC1017880cUB interfaceC1017880cUB = this.a;
        if (interfaceC1017880cUB != null) {
            return interfaceC1017880cUB.isRefreshing();
        }
        return false;
    }

    public C1017860cU9(DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout) {
        this.a = doubleBallSwipeRefreshLayout;
    }

    @Override // X.InterfaceC1017880cUB
    public final void setRefreshing(boolean z) {
        InterfaceC1017880cUB interfaceC1017880cUB = this.a;
        if (interfaceC1017880cUB != null) {
            interfaceC1017880cUB.setRefreshing(z);
        }
    }

    @Override // X.InterfaceC1017880cUB
    public final void setOnRefreshListener(SwipeRefreshLayout.OnRefreshListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC1017880cUB interfaceC1017880cUB = this.a;
        if (interfaceC1017880cUB != null) {
            interfaceC1017880cUB.setOnRefreshListener(listener);
        }
    }
}
