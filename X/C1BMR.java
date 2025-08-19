package X;

import Y.ACallableS104S0200000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.avatar_entrance.FeedAvatarEntranceIdentify;
import com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceService;
import com.ss.android.ugc.aweme.feed.avatar_entrance.impl.FeedAvatarEntranceImpl;
import com.ss.android.ugc.aweme.feed.avatar_entrance.ui.FeedAvatarEntranceRootLayout;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BMR, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BMR extends FeedKtAsyncPresenter {
    public FeedAvatarEntranceRootLayout q;
    public final C1BMV r = new InterfaceC1017703rg() { // from class: X.1BMV
        @Override // X.InterfaceC1017703rg
        public final void LIZ(boolean z) {
            if (!z) {
                FeedAvatarEntranceRootLayout feedAvatarEntranceRootLayout = this.LIZ.q;
                if (feedAvatarEntranceRootLayout != null) {
                    ViewExtensionsKt.makeGone(feedAvatarEntranceRootLayout);
                    return;
                }
                return;
            }
            FeedAvatarEntranceRootLayout feedAvatarEntranceRootLayout2 = this.LIZ.q;
            if (feedAvatarEntranceRootLayout2 == null) {
                return;
            }
            ViewExtensionsKt.LJIIIIZZ(feedAvatarEntranceRootLayout2);
        }
    };
    public final IFeedAvatarEntranceService s = FeedAvatarEntranceImpl.LJII();

    /* renamed from: t, reason: collision with root package name */
    public FeedAvatarEntranceIdentify f4604t;
    public C1BMS u;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        getQuery().LJJ(new ALambdaS877S0100000_46(this, 401));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        IFeedAvatarEntranceService iFeedAvatarEntranceService = this.s;
        if (iFeedAvatarEntranceService != null) {
            FeedAvatarEntranceIdentify feedAvatarEntranceIdentify = this.f4604t;
            if (feedAvatarEntranceIdentify == null) {
                return;
            } else {
                iFeedAvatarEntranceService.LJI(feedAvatarEntranceIdentify, this.r);
            }
        }
        getQuery().LJJ(new ALambdaS877S0100000_46(this, 401));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        FeedAvatarEntranceIdentify feedAvatarEntranceIdentify;
        FeedAvatarEntranceRootLayout feedAvatarEntranceRootLayout = this.q;
        if (feedAvatarEntranceRootLayout == null || feedAvatarEntranceRootLayout.getVisibility() != 0 || (feedAvatarEntranceIdentify = this.f4604t) == null) {
            return;
        }
        VideoItemParams videoItemParams = LJJIZ();
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Task.callInBackground(new ACallableS104S0200000_4(feedAvatarEntranceIdentify, videoItemParams, 8));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJI(int i) {
        getQuery().LJJ(new ALambdaS877S0100000_46(this, 401));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        FeedAvatarEntranceRootLayout feedAvatarEntranceRootLayout = (FeedAvatarEntranceRootLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ek0);
        this.q = feedAvatarEntranceRootLayout;
        if (feedAvatarEntranceRootLayout != null) {
            ViewExtensionsKt.makeGone(feedAvatarEntranceRootLayout);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.q == null) {
            this.q = (FeedAvatarEntranceRootLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ek0);
        }
        getQuery().LJJ(new ALambdaS571S0200000_46(this, view, 44));
    }
}
