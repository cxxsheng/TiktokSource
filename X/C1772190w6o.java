package X;

import Y.AConsumerS115S0100000_28;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.alligator.tools.now.camera.shoot.NowSourceType;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w6o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1772190w6o implements InterfaceC1772680w7b {
    public final CompositeDisposable LIZ;

    @Override // X.InterfaceC1772680w7b
    public final void LIZ() {
    }

    @Override // X.InterfaceC1772680w7b
    public final void LIZIZ(NowSourceType nowSourceType) {
    }

    @Override // X.InterfaceC1772680w7b
    public final boolean LIZJ(NowSourceType nowSourceType) {
        return false;
    }

    @Override // X.InterfaceC1772680w7b
    public final void hide() {
    }

    @Override // X.InterfaceC1772680w7b
    public final void onDetachedFromWindow() {
    }

    @Override // X.InterfaceC1772680w7b
    public final void onAttachedToWindow() {
        C1772180w6n c1772180w6n = C1772180w6n.LIZ;
        C1772180w6n.LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1772190w6o(Context context) {
        LifecycleOwner lifecycleOwner;
        final Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(context, "context");
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LIZ = compositeDisposable;
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null && !C1795780wir.LIZ().LJIIIIZZ().LIZLLL()) {
            Disposable disposableSubscribe = C1795780wir.LIZ().getRelationService().LJIIIIZZ().subscribe(new AConsumerS115S0100000_28((Function1) AFLambdaS393S0000000_35.get$arr$(3), 0), new AConsumerS115S0100000_28((Function1) AFLambdaS393S0000000_35.get$arr$(4), 0));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            compositeDisposable.add(disposableSubscribe);
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0jqM
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    lifecycle.removeObserver(this);
                    this.LIZ.dispose();
                }
            });
        }
    }
}
