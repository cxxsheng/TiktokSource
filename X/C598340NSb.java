package X;

import Y.AObjectS152S0100000_14;
import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.bytedance.android.ui.base.widget.tablayout.ECTabLayout;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NSb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C598340NSb extends ECShopBasePresenter implements C0BG7, ByteXGenericLifecycleObserver {
    public final InterfaceC603750NfO r;
    public ViewGroup s;

    @Override // X.C0BG7
    public final void LLLLLILLIL(ECTabLayout tabLayout) {
        Intrinsics.checkNotNullParameter(tabLayout, "tabLayout");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.C0BG7
    public final void LJJLJ(C603390Neo tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
    }

    @Override // X.C0BG7
    public final void LJLLL(C603390Neo tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
    }

    @Override // X.C0BG7
    public final void LLLZIL(C603390Neo tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C598340NSb(InterfaceC603750NfO interfaceC603750NfO) {
        Fragment fragment;
        if (interfaceC603750NfO instanceof Fragment) {
            fragment = (Fragment) interfaceC603750NfO;
        } else {
            fragment = null;
        }
        super(fragment);
        this.r = interfaceC603750NfO;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C603250Nea c603250NeaUH;
        i0().getLifecycle().addObserver(this);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.g82);
        Intrinsics.checkNotNull(viewGroup);
        C363000E4x.LJ(viewGroup, new ColorDrawable(C363000E4x.LIZLLL(R.color.__res_0x7f060b5b, getQContext().context())));
        this.s = viewGroup;
        d0().n4.LIZIZ(i0(), new Observer() { // from class: X.03Br
            @Override // androidx.lifecycle.Observer
            public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
            }
        }, false);
        InterfaceC603750NfO interfaceC603750NfO = this.r;
        if (interfaceC603750NfO != null && (c603250NeaUH = interfaceC603750NfO.uH()) != null) {
            c603250NeaUH.Yk1(this);
        }
        if (d0().Dl1()) {
            d0().y1.LIZIZ(i0(), new AObjectS152S0100000_14(this, 141), false);
        }
    }
}
