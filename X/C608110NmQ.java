package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.window.base.utils.playable.controller.WindowRestrictMarginAreaProcessor;
import com.bytedance.android.ec.window.base.utils.playable.controller.playcontrol.WindowPlayControlStrategy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NmQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C608110NmQ implements InterfaceC607970NmC, LifecycleEventObserver {
    public final RecyclerView a;
    public final LifecycleOwner b;
    public final WindowRestrictMarginAreaProcessor c;
    public C608120NmR d;

    @Override // X.InterfaceC607970NmC
    public final void LIZ() {
        C608120NmR c608120NmR = this.d;
        if (c608120NmR != null) {
            c608120NmR.LIZ.LIZJ();
        }
        this.b.getLifecycle().removeObserver(this);
    }

    @Override // X.InterfaceC607970NmC
    public final void LIZJ() {
        this.b.getLifecycle().addObserver(this);
        C608120NmR c608120NmR = new C608120NmR(new C611360Nrf(), new C597000NMx(this.a), this.c, WindowPlayControlStrategy.KEEP_LAST);
        RecyclerView recyclerView = this.a;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        c608120NmR.LJ = recyclerView;
        recyclerView.addOnScrollListener(c608120NmR.LJII);
        this.d = c608120NmR;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        C608120NmR c608120NmR;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C277450AnM.LIZ[event.ordinal()];
        if (i != 1) {
            if (i == 2 && (c608120NmR = this.d) != null) {
                c608120NmR.LIZ.LIZLLL();
                return;
            }
            return;
        }
        C608120NmR c608120NmR2 = this.d;
        if (c608120NmR2 == null) {
            return;
        }
        c608120NmR2.LIZ.LIZIZ();
    }

    public C608110NmQ(RecyclerView recyclerView, Fragment lifecycleOwner, WindowRestrictMarginAreaProcessor windowRestrictMarginAreaProcessor) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = recyclerView;
        this.b = lifecycleOwner;
        this.c = windowRestrictMarginAreaProcessor;
    }
}
