package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.container.api.AppBarStateChangeListener;
import com.bytedance.locallife.aweme.groupon.container.api.NearbyC2HomepageScrollListener;
import com.ss.android.ugc.aweme.bizmodule.common.pendant.NearbyPendantFloatLayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0bie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C988410bie extends NearbyC2HomepageScrollListener {
    public final NearbyPendantFloatLayer e;
    public final RunnableC989240bjz f;
    public final RunnableC989260bk1 g;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0bjz] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0bk1] */
    public C988410bie(NearbyPendantFloatLayer nearbyPendantFloatLayer) {
        super(NearbyC2HomepageScrollListener.ScrollType.PAGE_SCROLL);
        this.e = nearbyPendantFloatLayer;
        this.f = new Runnable() { // from class: X.0bjz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyPendantFloatLayer nearbyPendantFloatLayer2 = this.a.e;
                if (nearbyPendantFloatLayer2 != null) {
                    nearbyPendantFloatLayer2.LLZZ();
                }
            }
        };
        this.g = new Runnable() { // from class: X.0bk1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NearbyPendantFloatLayer nearbyPendantFloatLayer2 = this.a.e;
                if (nearbyPendantFloatLayer2 != null) {
                    nearbyPendantFloatLayer2.LLZZJLIL();
                }
            }
        };
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.api.NearbyC2HomepageScrollListener
    public final void LLJJIJIL(AppBarStateChangeListener.State state) {
        C1002040c4d c1002040c4d;
        Intrinsics.checkNotNullParameter(state, "state");
        this.c = state;
        NearbyPendantFloatLayer nearbyPendantFloatLayer = this.e;
        if (nearbyPendantFloatLayer != null && (c1002040c4d = nearbyPendantFloatLayer.h) != null) {
            if (state != AppBarStateChangeListener.State.EXPANDED && state != AppBarStateChangeListener.State.COLLAPSED) {
                TimonTransmit.android_view_View_removeCallbacks(c1002040c4d, this.f);
                TimonTransmit.android_view_View_post(c1002040c4d, this.g);
            } else {
                TimonTransmit.android_view_View_postDelayed(c1002040c4d, this.f, 1000L);
            }
        }
    }

    @Override // com.bytedance.locallife.aweme.groupon.container.api.NearbyC2HomepageScrollListener, X.C981620bXh, androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        C1002040c4d c1002040c4d;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        NearbyPendantFloatLayer nearbyPendantFloatLayer = this.e;
        if (nearbyPendantFloatLayer != null && (c1002040c4d = nearbyPendantFloatLayer.h) != null) {
            if (i == 0) {
                TimonTransmit.android_view_View_postDelayed(c1002040c4d, this.f, 1000L);
            } else {
                TimonTransmit.android_view_View_removeCallbacks(c1002040c4d, this.f);
                TimonTransmit.android_view_View_post(c1002040c4d, this.g);
            }
        }
    }
}
