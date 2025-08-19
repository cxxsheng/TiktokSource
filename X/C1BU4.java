package X;

import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;

/* renamed from: X.1BU4, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1BU4 extends AbstractC1893110zFq {
    public final /* synthetic */ boolean LIZ;

    public C1BU4(boolean z) {
        this.LIZ = z;
    }

    @Override // com.ss.android.ugc.aweme.base.fp.compat.ConsumerC
    public final void accept(SwipeRefreshLayout swipeRefreshLayout) {
        swipeRefreshLayout.setRefreshing(this.LIZ);
    }
}
