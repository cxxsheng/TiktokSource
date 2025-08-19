package com.bytedance.android.livesdk.authorize;

import X.C1621630sBy;
import X.C1634230sWI;
import X.InterfaceC918970Zue;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS117S0100000_30;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.authorize.AuthorizeGuideService;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public abstract class BaseAuthorizeGuideItem {
    public final AuthorizeGuideViewModel LIZ;
    public final LifecycleOwner LIZIZ;
    public ViewGroup LIZJ;
    public TextView LIZLLL;
    public TextView LJ;
    public TextView LJFF;
    public TextView LJI;

    public abstract void LIZ();

    public abstract int LIZLLL();

    public abstract int LJ();

    public abstract int LJFF();

    public abstract int LJI();

    public final void LJII(boolean z) {
        int iLIZLLL;
        TextView textView = this.LJFF;
        if (textView != null) {
            textView.setEnabled(!z);
            if (!z) {
                iLIZLLL = LJ();
            } else {
                iLIZLLL = LIZLLL();
            }
            textView.setText(C1621630sBy.LJJIII(iLIZLLL));
        }
    }

    public final void LIZIZ(Observable<Boolean> observable) {
        Intrinsics.checkNotNullParameter(observable, "observable");
        ((InterfaceC918970Zue) observable.as(C1634230sWI.LJFF(this.LIZIZ))).LIZ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1052), 452));
    }

    public BaseAuthorizeGuideItem(AuthorizeGuideViewModel authorizeGuideViewModel, AuthorizeGuideService.AuthorizeGuideDialog authorizeGuideDialog) {
        this.LIZ = authorizeGuideViewModel;
        this.LIZIZ = authorizeGuideDialog;
    }

    public final View LIZJ(LayoutInflater layoutInflater, ViewGroup container) throws Throwable {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d3c90, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.LIZJ = viewGroup;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.title);
        textView.setText(C1621630sBy.LJJIII(LJI()));
        this.LIZLLL = textView;
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.content);
        textView2.setText(C1621630sBy.LJJIII(LJFF()));
        this.LJ = textView2;
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.button);
        textView3.setText(C1621630sBy.LJJIII(LJ()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS40S0100000_2(this, 539));
        this.LJFF = textView3;
        this.LJI = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._3r4_res_0x7f0ac136);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
