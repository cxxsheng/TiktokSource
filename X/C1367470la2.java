package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.tools.view.base.BaseTransitionView;
import com.ss.android.ugc.tools.view.base.TransitionViewState;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0la2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1367470la2 implements InterfaceC1367460la1 {
    public final ViewGroup LIZ;
    public final View LIZIZ;
    public final InterfaceC1367460la1 LIZJ;

    @Override // X.InterfaceC1367460la1
    public final Observable<Boolean> LJI() {
        return this.LIZJ.LJI();
    }

    @Override // X.InterfaceC1367460la1
    public final Observable<TransitionViewState> LJII() {
        return this.LIZJ.LJII();
    }

    @Override // X.InterfaceC1367460la1
    public final void LJ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZ, this.LIZIZ);
        this.LIZJ.LJ();
    }

    @Override // X.InterfaceC1367460la1
    public final void LJFF() {
        ViewGroup viewGroup;
        ViewParent parent = this.LIZIZ.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.LIZIZ);
        }
        this.LIZ.addView(this.LIZIZ);
        this.LIZJ.LJFF();
    }

    @Override // X.InterfaceC1367460la1
    public final void LIZJ(Function0<Unit> function0) {
        this.LIZJ.LIZJ(function0);
    }

    @Override // X.InterfaceC1367460la1
    public final void LIZLLL(Function0<Unit> function0) {
        this.LIZJ.LIZLLL(function0);
    }

    public C1367470la2(ViewGroup root, View target, BaseTransitionView delegate) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LIZ = root;
        this.LIZIZ = target;
        this.LIZJ = delegate;
    }
}
