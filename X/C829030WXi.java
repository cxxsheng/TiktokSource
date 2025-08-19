package X;

import Y.AObjectS158S0100000_20;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarDataViewModel;
import com.ss.android.ugc.aweme.sidebar.component.weather.WeatherSideBarCachedExperiment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WXi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829030WXi extends C829010WXg {
    public HomeSideBarDataViewModel s;

    /* renamed from: t, reason: collision with root package name */
    public C0XGI f2370t;

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZ() {
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZI() {
        FragmentActivity activity = this.a.LIZ.getActivity();
        if (activity != null) {
            this.s = (HomeSideBarDataViewModel) ViewModelProviders.of(activity).get(HomeSideBarDataViewModel.class);
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        String strZk1;
        C0XGI c0xgi;
        if (((Boolean) WeatherSideBarCachedExperiment.LIZ.getValue()).booleanValue() && this.s != null && (strZk1 = HomeSideBarDataViewModel.Zk1(this.a.LIZJ)) != null && (c0xgi = this.f2370t) != null) {
            c0xgi.LIZLLL(strZk1);
        }
        HomeSideBarDataViewModel homeSideBarDataViewModel = this.s;
        if (homeSideBarDataViewModel != null) {
            homeSideBarDataViewModel.bl1(this.a.LIZJ, this, new AObjectS158S0100000_20(this, 126));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C829030WXi(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    @Override // X.C829010WXg
    public final InterfaceC828980WXd LJJJJL(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C849860XFl sCellContext = this.a;
        Intrinsics.checkNotNullParameter(sCellContext, "sCellContext");
        C0XGI c0xgi = new C0XGI(sCellContext);
        LayoutInflater.from(c0xgi.getContext()).inflate(R.layout.__res_0x7f0d15bf, c0xgi);
        c0xgi.LIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0xgi, new FrameLayout.LayoutParams(-2, -2));
        this.f2370t = c0xgi;
        return c0xgi;
    }
}
