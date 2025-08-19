package X;

import Y.ACListenerS53S0100000_16;
import Y.AConsumerS116S0100000_29;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.internal.functions.Functions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0la9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1367540la9 implements InterfaceC1367570laC {
    public final Context LIZ;
    public final InterfaceC1367450la0 LIZIZ;
    public View.OnClickListener LIZJ;
    public View LIZLLL;
    public final Object LJ;
    public final CompositeDisposable LJFF;

    @Override // X.InterfaceC1367570laC
    public final void LIZ() throws Throwable {
        FrameLayout frameLayout = new FrameLayout(this.LIZ);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d02ea, this.LIZIZ.LJI(), false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        frameLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new FrameLayout.LayoutParams(-2, -2, 17));
        this.LIZLLL = frameLayout;
        this.LIZIZ.LJIJI(frameLayout, this.LJ);
        this.LJFF.add(this.LIZIZ.LJJII().subscribe(new AConsumerS116S0100000_29(this, 70), Functions.LJ));
    }

    @Override // X.InterfaceC1367570laC
    public final void LIZIZ(ACListenerS53S0100000_16 clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.LIZJ = clickListener;
    }

    public C1367540la9(Context context, InterfaceC1367450la0 tabListView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabListView, "tabListView");
        this.LIZ = context;
        this.LIZIZ = tabListView;
        this.LJ = new Object();
        this.LJFF = new CompositeDisposable();
    }
}
