package X;

import Y.AObjectS144S0100000_4;
import Y.AObjectS66S0200000_4;
import android.app.Dialog;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.gyf.barlibrary.BarHide;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.08v9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2313208v9 extends LandscapeFragmentBasePresenter implements InterfaceC2238708j8<C21629419e5> {
    public Dialog u;
    public LandscapeFeedItem v;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        EventBusWrapper.unregister(this);
        this.u = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2313208v9(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLIIII(boolean z) {
        Dialog dialog;
        if (!z && (dialog = this.u) != null && dialog.isShowing()) {
            LLJZIJLIL().j.setValue(Boolean.FALSE);
        }
    }

    @Subscribe
    public final void handleShareChildPanelEvent(C20658115lo event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.b) {
            return;
        }
        LLJZIJLIL().x.setValue(Boolean.valueOf(event.LIZ));
        if (event.LIZ) {
            LLJLLL().Yk1();
        } else {
            LLJLLL().al1();
        }
    }

    @Override // X.InterfaceC2238708j8
    public void onInternalEvent(C21629419e5 c21629419e5) {
        if (c21629419e5 != null && 28 == c21629419e5.LIZ) {
            ImmersionBar immersionBarWith = ImmersionBar.with(getQContext().activity());
            immersionBarWith.hideBar(BarHide.FLAG_HIDE_BAR);
            immersionBarWith.init();
            LLJZIJLIL().k.postValue(Boolean.FALSE);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
        this.v = (LandscapeFeedItem) qModel;
        LLJZIJLIL().j.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 161));
        LLJZ().f11116X.observe(getQContext().lifecycleOwner(), new AObjectS66S0200000_4(qModel, this, 16));
        EventBusWrapper.register(this);
    }
}
