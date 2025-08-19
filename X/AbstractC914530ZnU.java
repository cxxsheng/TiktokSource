package X;

import Y.AObjectS160S0100000_22;
import android.view.View;
import com.bytedance.livesdk.profile.viewmodel.VSProgramViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZnU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC914530ZnU extends AbstractViewOnAttachStateChangeListenerC930770aDg {
    public final VSProgramViewModel a;
    public final AObjectS160S0100000_22 b;

    public abstract void stop();

    @Override // X.AbstractViewOnAttachStateChangeListenerC930770aDg, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        VSProgramViewModel vSProgramViewModel = this.a;
        AObjectS160S0100000_22 observer = this.b;
        vSProgramViewModel.getClass();
        Intrinsics.checkNotNullParameter(observer, "observer");
        vSProgramViewModel.f.observe(vSProgramViewModel.a, observer);
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC930770aDg, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        stop();
        VSProgramViewModel vSProgramViewModel = this.a;
        AObjectS160S0100000_22 observer = this.b;
        vSProgramViewModel.getClass();
        Intrinsics.checkNotNullParameter(observer, "observer");
        vSProgramViewModel.f.removeObserver(observer);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC914530ZnU(View itemView, VSProgramViewModel vm) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.a = vm;
        this.b = new AObjectS160S0100000_22(this, 195);
    }
}
