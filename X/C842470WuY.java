package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0WuY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C842470WuY extends AbstractC843410Ww4 {

    /* renamed from: m, reason: collision with root package name */
    public DmtStatusView f2407m;

    @Override // X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._0_o_res_0x7f0ab1b4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f2407m = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getQContext().context());
        builderCreateDefaultBuilder.setColorMode(1);
        getView().setClickable(true);
        builderCreateDefaultBuilder.useDefaultLoadingView();
        DmtStatusView dmtStatusView = this.f2407m;
        DmtStatusView dmtStatusView2 = null;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        DmtStatusView dmtStatusView3 = this.f2407m;
        if (dmtStatusView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView3 = null;
        }
        TimonTransmit.android_view_View_post(dmtStatusView3, new Runnable() { // from class: X.0WuZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DmtStatusView dmtStatusView4 = this.a.f2407m;
                if (dmtStatusView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statusView");
                    dmtStatusView4 = null;
                }
                dmtStatusView4.setForceDarkTheme(Boolean.TRUE);
            }
        });
        DmtStatusView dmtStatusView4 = this.f2407m;
        if (dmtStatusView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            dmtStatusView2 = dmtStatusView4;
        }
        dmtStatusView2.showLoading();
    }
}
