package X;

import Y.ACListenerS40S0100000_2;
import Y.AObserverS238S0100000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.08tz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2306008tz extends LandscapeFragmentBasePresenter {
    public DmtStatusView u;
    public final CompositeDisposable v;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.v.clear();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2306008tz(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.v = new CompositeDisposable();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        DmtStatusView dmtStatusView = (DmtStatusView) view;
        this.u = dmtStatusView;
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getQContext().context());
        Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getQContext().context());
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 3082));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        dmtStatusView.setClickable(true);
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
        builderCreateDefaultBuilder.useDefaultLoadingView();
        DmtStatusView dmtStatusView2 = this.u;
        DmtStatusView dmtStatusView3 = null;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView2 = null;
        }
        dmtStatusView2.setBuilder(builderCreateDefaultBuilder);
        DmtStatusView dmtStatusView4 = this.u;
        if (dmtStatusView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            dmtStatusView3 = dmtStatusView4;
        }
        TimonTransmit.android_view_View_post(dmtStatusView3, new Runnable() { // from class: X.08u0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DmtStatusView dmtStatusView5 = this.a.u;
                if (dmtStatusView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statusView");
                    dmtStatusView5 = null;
                }
                dmtStatusView5.setForceDarkTheme(Boolean.TRUE);
            }
        });
        ViewExtensionsKt.makeGone(getQuery().view());
        LLJZ().G.observe(getQContext().lifecycleOwner(), new AObserverS238S0100000_4(this, 60), true);
    }
}
