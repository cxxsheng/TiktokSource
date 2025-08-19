package androidx.compose.ui.platform;

import X.C0F5S;
import X.C1IOU;
import X.InterfaceC391560FGt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS481S0200000_8;

/* loaded from: classes54.dex */
public final class WrappedComposition implements InterfaceC391560FGt, LifecycleEventObserver {
    public final AndroidComposeView a;
    public final InterfaceC391560FGt b;
    public boolean c;
    public Lifecycle d;
    public Function2<? super C0F5S, ? super Integer, Unit> e = ComposableSingletons$Wrapper_androidKt.LIZ;

    @Override // X.InterfaceC391560FGt
    public final void dispose() {
        if (!this.c) {
            this.c = true;
            AndroidComposeView androidComposeView = this.a;
            androidComposeView.getView();
            androidComposeView.setTag(R.id._5ae_res_0x7f0acb0b, null);
            Lifecycle lifecycle = this.d;
            if (lifecycle != null) {
                lifecycle.removeObserver(this);
            }
        }
        this.b.dispose();
    }

    @Override // X.InterfaceC391560FGt
    public final void LJ(Function2<? super C0F5S, ? super Integer, Unit> function2) {
        this.a.setOnViewTreeOwnersAvailable(new ALambdaS481S0200000_8(this, (WrappedComposition) function2, (Function2<? super C0F5S, ? super Integer, Unit>) 35));
    }

    public WrappedComposition(AndroidComposeView androidComposeView, C1IOU c1iou) {
        this.a = androidComposeView;
        this.b = c1iou;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            dispose();
        } else {
            if (event != Lifecycle.Event.ON_CREATE || this.c) {
                return;
            }
            LJ(this.e);
        }
    }
}
