package X;

import Y.AObserverS238S0100000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.ml.video.format.viewmodel.LVideoFormatViewModel;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08uE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2307508uE extends LandscapeFragmentBasePresenter {
    public LandscapeFeedItem u;
    public final ICastService v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2307508uE(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.v = ICastService.LIZ.getInstance();
    }

    public final void LLLIILIL(boolean z) {
        if (Intrinsics.areEqual(LLJLLL().a.getValue(), Boolean.TRUE)) {
            return;
        }
        if (z) {
            getView().animate().alpha(0.0f).withEndAction(new Runnable() { // from class: X.08uF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewExtensionsKt.makeGone(this.a.getView());
                }
            }).setDuration(300L).start();
            return;
        }
        getView().animate().cancel();
        getView().setAlpha(0.0f);
        ViewExtensionsKt.makeGone(getView());
    }

    public final void LLLIL(boolean z) {
        QLiveData<Boolean> qLiveData;
        Boolean value = LLJZ().q4.getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value, bool)) {
            ICastService iCastService = this.v;
            LandscapeFeedItem landscapeFeedItem = this.u;
            String aid = null;
            if (landscapeFeedItem == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                landscapeFeedItem = null;
            }
            Aweme aweme = landscapeFeedItem.getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            }
            if (iCastService.LJIIL(aid) || Intrinsics.areEqual(LLJZIJLIL().x2.getValue(), bool)) {
                return;
            }
            LVideoFormatViewModel lVideoFormatViewModelLIZ = LVideoFormatViewModel.Companion.LIZ(getFragment());
            if (lVideoFormatViewModelLIZ != null && (qLiveData = lVideoFormatViewModelLIZ.b) != null && Intrinsics.areEqual(qLiveData.getValue(), bool)) {
                return;
            }
            if (z) {
                getView().animate().alpha(1.0f).setDuration(300L).withStartAction(new Runnable() { // from class: X.08uG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewExtensionsKt.LJIIIIZZ(this.a.getView());
                    }
                }).start();
                return;
            }
            getView().animate().cancel();
            ViewExtensionsKt.LJIIIIZZ(getView());
            getView().setAlpha(1.0f);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        C094F viewModel;
        C2264931DeC c2264931DeCLJII;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
        this.u = (LandscapeFeedItem) qModel;
        LLJLLL().B.observe(getQContext().lifecycleOwner(), new C2301208tD(new ALambdaS888S0100000_4(this, 417)));
        LLJZIJLIL().v1.observe(getQContext().lifecycleOwner(), new C2301208tD(new ALambdaS888S0100000_4(this, 418)));
        LLJZIJLIL().i.observe(getQContext().lifecycleOwner(), new C2301208tD(new ALambdaS888S0100000_4(this, 419)));
        LLJZIJLIL().x2.observe(getQContext().lifecycleOwner(), new C2301208tD(new ALambdaS888S0100000_4(this, 420)));
        LLJZIJLIL().v.observe(getQContext().lifecycleOwner(), new C2301208tD(new ALambdaS888S0100000_4(this, 421)));
        LVideoFormatViewModel lVideoFormatViewModelLIZ = LVideoFormatViewModel.Companion.LIZ(getFragment());
        if (lVideoFormatViewModelLIZ != null && (qLiveData = lVideoFormatViewModelLIZ.b) != null) {
            qLiveData.observe(getFragment(), new AObserverS238S0100000_4(this, 55));
        }
        C2307808uH.LIZ(getQuery().find(R.id.n71), C2297808sf.LJIIIIZZ);
        ICastService iCastService = this.v;
        LandscapeFeedItem landscapeFeedItem = this.u;
        if (landscapeFeedItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem = null;
        }
        if (iCastService.LJIIJ(landscapeFeedItem.getAweme(), LLJZ().y1, true) && (viewModel = this.v.getViewModel()) != null && (c2264931DeCLJII = viewModel.LJII()) != null) {
            c2264931DeCLJII.observe(getQContext().lifecycleOwner(), new C2301208tD(new ALambdaS888S0100000_4(this, 422)));
        }
    }
}
