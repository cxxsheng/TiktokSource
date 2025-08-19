package X;

import Y.AObserverS265S0100000_35;
import Y.AObserverS273S0100000_46;
import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendNewEntryLongPressDragExp;
import com.ss.android.ugc.aweme.c2recommend.helper.LeftSlideStatus;
import com.ss.android.ugc.aweme.c2recommend.helper.RightSlideStatus;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BM7, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BM7 extends FeedKtAsyncPresenter {
    public FrameLayout q;
    public FrameLayout r;
    public FrameLayout s;

    /* renamed from: t, reason: collision with root package name */
    public DuxTextView f4602t;
    public FrameLayout u;
    public FeedItemFragmentVM v;
    public ObjectAnimator w;
    public ObjectAnimator x;

    public final String LJJJJLI() {
        String strLJJIII;
        if (!C2RecommendNewEntryLongPressDragExp.LIZIZ() && !C2RecommendNewEntryLongPressDragExp.LIZ()) {
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f1119e4);
            Intrinsics.checkNotNull(strLJJIII2);
            return strLJJIII2;
        }
        Keva keva = C2207481BLb.LIZ;
        if (C2207481BLb.LJIIIIZZ()) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1119e1);
        } else {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1119e0);
        }
        Intrinsics.checkNotNull(strLJJIII);
        return strLJJIII;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter, X.InterfaceC791860Uv7, X.InterfaceC791880Uv9
    public void onLifecycleEvent(FluxComponentLifecycle.Event event) {
        View view;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onLifecycleEvent(event);
        if (event == FluxComponentLifecycle.Event.ON_BIND && (view = getView()) != null) {
            view.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<RightSlideStatus> qLiveData;
        FeedItemFragmentVM feedItemFragmentVM2;
        QLiveData<LeftSlideStatus> qLiveData2;
        QLiveData<Boolean> qLiveData3;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FeedItemFragmentVM feedItemFragmentVM3 = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        this.v = feedItemFragmentVM3;
        if (feedItemFragmentVM3 != null && (qLiveData3 = feedItemFragmentVM3.o4) != null) {
            qLiveData3.observe(fragment, new AObserverS273S0100000_46(this, 0));
        }
        if (C2RecommendNewEntryLongPressDragExp.LIZ() && (feedItemFragmentVM2 = this.v) != null && (qLiveData2 = feedItemFragmentVM2.p4) != null) {
            qLiveData2.observe(fragment, new AObserverS265S0100000_35(this, 0));
        }
        if (C2RecommendNewEntryLongPressDragExp.LIZIZ() && (feedItemFragmentVM = this.v) != null && (qLiveData = feedItemFragmentVM.q4) != null) {
            qLiveData.observe(fragment, new AObserverS265S0100000_35(this, 1));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        View viewRootView;
        FrameLayout frameLayout;
        this.q = (FrameLayout) getQuery().LJIIJ(R.id.cye).LJJIJL();
        this.r = (FrameLayout) getQuery().LJIIJ(R.id.cyi).LJJIJL();
        this.s = (FrameLayout) getQuery().LJIIJ(R.id.cyh).LJJIJL();
        this.f4602t = (DuxTextView) getQuery().LJIIJ(R.id.cyg).LJJIJL();
        InterfaceC818090VwK interfaceC818090VwK = this.f;
        if (interfaceC818090VwK != null) {
            viewRootView = interfaceC818090VwK.getRootView();
        } else {
            viewRootView = getQContext().getUiManager().rootView();
        }
        if (viewRootView != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRootView, R.id.cyk);
        } else {
            frameLayout = null;
        }
        this.u = frameLayout;
    }
}
