package X;

import android.util.Range;
import android.view.View;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.play.INearbyC2PlayStateListener;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedLiveOptExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedSlowMethodExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2LiveCommonPresenter;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2LiveCoverPresenter;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2LivePreviewPresenter;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bwI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC996870bwI extends AbstractC988070bi6 {
    public NearbyC2LivePreviewPresenter q;
    public NearbyC2LiveCommonPresenter r;
    public NearbyC2LiveCoverPresenter s;

    @Override // X.AbstractC988070bi6, X.InterfaceC997190bwo
    public final InterfaceC997150bwk LLJILJILJ() {
        return this.q;
    }

    @Override // X.AbstractC988250biO
    public final void LJJIL() {
        NearbyC2LiveCommonPresenter nearbyC2LiveCommonPresenter = this.r;
        if (nearbyC2LiveCommonPresenter != null) {
            if (NearbyC2FeedSlowMethodExp.LIZ()) {
                ThreadPoolHelper.getIOExecutor().execute(new RunnableC997010bwW(nearbyC2LiveCommonPresenter));
            } else {
                nearbyC2LiveCommonPresenter.LJJIIZ();
            }
        }
    }

    @Override // X.AbstractC988070bi6, com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder
    public final void i2() {
        INearbyC2PlayStateListener iNearbyC2PlayStateListener;
        super.i2();
        NearbyC2LivePreviewPresenter nearbyC2LivePreviewPresenter = this.q;
        if (nearbyC2LivePreviewPresenter != null && (iNearbyC2PlayStateListener = this.h.LIZLLL) != null) {
            iNearbyC2PlayStateListener.LIZ(nearbyC2LivePreviewPresenter, new Range<>(Float.valueOf(0.0f), Float.valueOf(0.0f)));
        }
    }

    @Override // X.AbstractC988070bi6
    public void o2(C988080bi7 group) {
        Intrinsics.checkNotNullParameter(group, "group");
        NearbyC2LiveCoverPresenter nearbyC2LiveCoverPresenter = new NearbyC2LiveCoverPresenter(this);
        this.s = nearbyC2LiveCoverPresenter;
        group.LIZLLL(nearbyC2LiveCoverPresenter);
        NearbyC2LivePreviewPresenter nearbyC2LivePreviewPresenter = new NearbyC2LivePreviewPresenter(this);
        this.q = nearbyC2LivePreviewPresenter;
        group.LIZLLL(nearbyC2LivePreviewPresenter);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC996870bwI(View itemView, final C985910bec vhContext, AbsCard mDisplayListener) {
        super(itemView, vhContext, mDisplayListener);
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        if (NearbyC2FeedLiveOptExp.LIZ()) {
            itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0bwS
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View v) {
                    INearbyC2PlayStateListener iNearbyC2PlayStateListener;
                    Intrinsics.checkNotNullParameter(v, "v");
                    NearbyC2LivePreviewPresenter nearbyC2LivePreviewPresenter = this.a.q;
                    if (nearbyC2LivePreviewPresenter != null && (iNearbyC2PlayStateListener = vhContext.LIZLLL) != null) {
                        iNearbyC2PlayStateListener.LIZ(nearbyC2LivePreviewPresenter, new Range<>(Float.valueOf(0.0f), Float.valueOf(0.0f)));
                    }
                }
            });
        }
    }
}
