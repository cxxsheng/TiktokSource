package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tTl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1671100tTl extends QPresenter implements ByteXGenericLifecycleObserver {
    public final View a;
    public final View b;
    public View c;
    public C1025120cfr d;
    public C094F e;
    public final ICastService f;
    public boolean g;
    public VideoItemParams h;
    public C1671110tTm i;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            unRegisterCastViewModel();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void unRegisterCastViewModel() {
        C094F c094f;
        C2264931DeC c2264931DeCLJII;
        C1671110tTm c1671110tTm = this.i;
        if (c1671110tTm != null && (c094f = this.e) != null && (c2264931DeCLJII = c094f.LJII()) != null) {
            c2264931DeCLJII.removeObserver(c1671110tTm);
        }
        this.i = null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        C094F c094f;
        C2264931DeC c2264931DeCLJII;
        Lifecycle lifecycle;
        super.onUnBind();
        FragmentActivity activity = QPresenterKt.getActivity(this);
        if (activity != null && (lifecycle = activity.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        C1671110tTm c1671110tTm = this.i;
        if (c1671110tTm != null && (c094f = this.e) != null && (c2264931DeCLJII = c094f.LJII()) != null) {
            c2264931DeCLJII.removeObserver(c1671110tTm);
        }
        this.i = null;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0tTm] */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        VideoItemParams videoItemParams;
        C2264931DeC c2264931DeCLJII;
        Lifecycle lifecycle;
        Lifecycle lifecycle2;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            this.h = videoItemParams;
            C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
            if (c1025120cfr != null) {
                this.d = c1025120cfr;
                if (this.i == null) {
                    this.i = new Observer() { // from class: X.0tTm
                        /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
                        @Override // androidx.lifecycle.Observer
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onChanged(java.lang.Object r14) {
                            /*
                                Method dump skipped, instructions count: 603
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1671110tTm.onChanged(java.lang.Object):void");
                        }
                    };
                }
                FragmentActivity activity = QPresenterKt.getActivity(this);
                if (activity != null && (lifecycle2 = activity.getLifecycle()) != null) {
                    lifecycle2.removeObserver(this);
                }
                FragmentActivity activity2 = QPresenterKt.getActivity(this);
                if (activity2 != null && (lifecycle = activity2.getLifecycle()) != null) {
                    lifecycle.addObserver(this);
                }
                C1025120cfr c1025120cfr2 = this.d;
                if (c1025120cfr2 == null) {
                    return;
                }
                C094F viewModel = ICastService.LIZ.getInstance().getViewModel();
                this.e = viewModel;
                C1671110tTm c1671110tTm = this.i;
                if (c1671110tTm != null && viewModel != null && (c2264931DeCLJII = viewModel.LJII()) != null) {
                    c2264931DeCLJII.observe(c1025120cfr2, c1671110tTm);
                }
            }
        }
    }

    public C1671100tTl(View rootContainerView, View containerView) {
        Intrinsics.checkNotNullParameter(rootContainerView, "rootContainerView");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.a = rootContainerView;
        this.b = containerView;
        this.f = ICastService.LIZ.getInstance();
    }
}
