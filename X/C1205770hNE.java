package X;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.input.copilotpanel.customview.FlowLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hNE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1205770hNE {
    public final QContext LIZ;
    public final ConstraintLayout LIZIZ;
    public final C1205480hMl LIZJ;
    public final InterfaceC1203140hIz LIZLLL;
    public final C1200530hEm LJ;
    public final Function2<View, String, Unit> LJFF;
    public final LayoutInflater LJI;
    public final FrameLayout LJII;
    public final TextView LJIIIIZZ;
    public final FlowLayout LJIIIZ;
    public final ConstraintLayout LJIIJ;
    public final View LJIIJJI;
    public final ConstraintLayout LJIIL;

    /* JADX WARN: Multi-variable type inference failed */
    public C1205770hNE(QContext qContext, ConstraintLayout rootView, C1205480hMl viewModel, InterfaceC1203140hIz inputProvider, C1200530hEm mobViewModel, Function2<? super View, ? super String, Unit> onClickListener) {
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(inputProvider, "inputProvider");
        Intrinsics.checkNotNullParameter(mobViewModel, "mobViewModel");
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.LIZ = qContext;
        this.LIZIZ = rootView;
        this.LIZJ = viewModel;
        this.LIZLLL = inputProvider;
        this.LJ = mobViewModel;
        this.LJFF = onClickListener;
        this.LJI = LayoutInflater.from(qContext.context());
        this.LJII = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.mq__res_0x7f0a55e0);
        this.LJIIIIZZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._2ty_res_0x7f0abb2f);
        this.LJIIIZ = (FlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.i3s);
        this.LJIIJ = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.content);
        this.LJIIJJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.e8b);
        this.LJIIL = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.e7__res_0x7f0a25cd);
    }
}
