package X;

import Y.AObjectS186S0100000_51;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HPI, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HPI extends C818150VwQ {
    public C1HPH a;

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        super.unBindSafe();
        C1HPH c1hph = this.a;
        if (c1hph != null) {
            c1hph.LIZ.j.removeObserver(c1hph.LJIIIIZZ);
            c1hph.LIZ.c.removeObserver(c1hph.LJIIIZ);
            c1hph.LIZ.v.removeObserver(c1hph.LJIIJ);
            c1hph.LIZ.w.removeObserver(c1hph.LJIIJJI);
            c1hph.LIZ.f10002m.removeObserver(c1hph.LJIIL);
            c1hph.LIZ.x.removeObserver(c1hph.LJIILIIL);
            c1hph.LIZ.g.removeObserver(c1hph.LJIILJJIL);
            c1hph.LIZIZ = false;
        }
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        super.observeVM(fragment);
        if (fragment != null && (feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)) != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.observe(fragment, new AObjectS186S0100000_51(this, 8));
        }
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        super.onBindSafe(qModel);
        if (getView() instanceof FrameLayout) {
            if (this.a == null) {
                Context context = getQContext().context();
                View view = getView();
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.FrameLayout");
                this.a = new C1HPH(context, (FrameLayout) view, this.videoItemParams.fragment);
            }
            C1HPH c1hph = this.a;
            if (c1hph != null) {
                VideoItemParams videoItemParams = this.videoItemParams;
                C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
                videoItemParams.getAweme().getAid();
                c1hph.LIZJ(c1025120cfr);
            }
        }
    }
}
