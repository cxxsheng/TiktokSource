package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.transition.ITransition;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lnB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1375620lnB extends C0SKB implements InterfaceC1375630lnC {
    public final ViewGroup LIZ;
    public final View LIZIZ;
    public final InterfaceC1375630lnC LIZJ;

    @Override // X.InterfaceC1375630lnC
    public final void endTransition(ITransition iTransition) {
        this.LIZJ.endTransition(iTransition);
    }

    @Override // X.InterfaceC1375630lnC
    public final void setTransitionListener(InterfaceC696820REv listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ.setTransitionListener(listener);
    }

    @Override // X.InterfaceC1375630lnC
    public final void startTransition(ITransition iTransition) {
        ViewGroup viewGroup;
        ViewParent parent = this.LIZIZ.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.LIZIZ);
        }
        this.LIZ.addView(this.LIZIZ);
        this.LIZJ.startTransition(iTransition);
    }

    public C1375620lnB(ViewGroup root, View target, InterfaceC1375630lnC delegate) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LIZ = root;
        this.LIZIZ = target;
        this.LIZJ = delegate;
    }
}
