package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.ktvimpl.base.frame.AbsKWidgetViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvStageWidget;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PYg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC650910PYg<T extends AbsKWidgetViewModel> extends AbstractC650900PYf<T> {
    public Integer g;

    public boolean LJIIIZ() {
        return false;
    }

    public void LJIIJ(InterfaceC650650PXg outFuncProvider) {
        Intrinsics.checkNotNullParameter(outFuncProvider, "outFuncProvider");
    }

    @Override // X.AbstractC650900PYf, X.AbstractC650920PYh, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC650910PYg(KtvStageWidget owner, ViewGroup containerView, InterfaceC650650PXg interfaceC650650PXg) {
        super(owner, containerView, interfaceC650650PXg);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.g = 0;
    }

    public void LJIIJJI(LifecycleOwner lifecycleOwner, ViewGroup newContainer, InterfaceC650650PXg interfaceC650650PXg, Function1<? super Boolean, Unit> function1) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(newContainer, "newContainer");
        if (Intrinsics.areEqual(this.b, newContainer)) {
            return;
        }
        ViewGroup viewGroup2 = this.e;
        Intrinsics.checkNotNull(viewGroup2, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewParent parent = viewGroup2.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            ViewGroup viewGroup3 = this.e;
            Intrinsics.checkNotNull(viewGroup3, "null cannot be cast to non-null type android.view.View");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewGroup3);
        }
        this.b = newContainer;
        View viewLJ = this.e;
        if (viewLJ == null) {
            viewLJ = LJ();
        }
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        newContainer.addView(viewLJ, LIZLLL());
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        if (lifecycleOwner != null) {
            this.a.getLifecycle().removeObserver(this);
            lifecycleOwner.getLifecycle().addObserver(this);
        }
        this.c = interfaceC650650PXg;
        if (interfaceC650650PXg != null) {
            LJIIJ(interfaceC650650PXg);
        }
        LIZJ();
    }
}
