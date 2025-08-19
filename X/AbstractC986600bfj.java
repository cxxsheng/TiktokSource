package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model.DiamondCardContextState;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.presenter.GrouponDiamondCardPresenter;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bfj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC986600bfj extends AbstractC986720bfv implements InterfaceC986500bfZ, ByteXGenericLifecycleObserver {
    public final C986730bfw c;
    public Context d;
    public C986590bfi e;
    public C983400baZ f;
    public View g;
    public boolean h;
    public boolean i;

    public abstract void LJII(C986590bfi c986590bfi);

    public abstract void LJIIIIZZ(View view);

    public void LJIIIZ(Fragment fragment, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
    }

    public void LJIIJ() {
    }

    @Override // X.InterfaceC986500bfZ
    public void LLJJIJIL(DiamondCardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // X.InterfaceC986500bfZ
    public final void onViewAttachedToWindow() {
    }

    @Override // X.InterfaceC986500bfZ
    public final void onViewDetachedFromWindow() {
    }

    @Override // X.InterfaceC986500bfZ
    public void u0(DiamondCardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // X.AbstractC986720bfv
    public final void LJI() {
        if (this instanceof GrouponDiamondCardPresenter) {
            this.c.LIZ.getLifecycleOwner().c.removeObserver(this);
        }
        LJIIJ();
    }

    public AbstractC986600bfj(C986730bfw vhContext) {
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.c = vhContext;
    }

    @Override // X.AbstractC986720bfv
    public final void LJFF(InterfaceC986780bg1 interfaceC986780bg1) {
        Fragment fragment;
        C986590bfi c986590bfi;
        LifecycleOwner lifecycleOwner;
        if (!(interfaceC986780bg1 instanceof C986590bfi)) {
            return;
        }
        this.d = LIZLLL().getContext();
        C986590bfi c986590bfi2 = (C986590bfi) interfaceC986780bg1;
        this.e = c986590bfi2;
        this.f = c986590bfi2.c;
        View viewLIZLLL = LIZLLL();
        Intrinsics.checkNotNullParameter(viewLIZLLL, "<set-?>");
        this.g = viewLIZLLL;
        if (!this.h) {
            LJIIIIZZ(viewLIZLLL);
            this.h = true;
        }
        if (!this.i) {
            C986590bfi c986590bfi3 = this.e;
            if (c986590bfi3 != null && (fragment = c986590bfi3.a) != null && fragment.getActivity() != null && (c986590bfi = this.e) != null && (lifecycleOwner = c986590bfi.b) != null) {
                LJIIIZ(fragment, lifecycleOwner);
            }
            this.i = true;
        }
        if (this instanceof GrouponDiamondCardPresenter) {
            this.c.LIZ.getLifecycleOwner().c.addObserver(this);
        }
        C986590bfi c986590bfi4 = this.e;
        if (c986590bfi4 != null) {
            LJII(c986590bfi4);
        }
    }
}
