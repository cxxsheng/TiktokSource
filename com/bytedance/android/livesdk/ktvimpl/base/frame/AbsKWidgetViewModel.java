package com.bytedance.android.livesdk.ktvimpl.base.frame;

import X.C442650HHg;
import X.InterfaceC1429805bx;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS846S0100000_15;

/* loaded from: classes8.dex */
public abstract class AbsKWidgetViewModel extends ViewModel implements InterfaceC1429805bx {
    public final CompositeDisposable a = new CompositeDisposable();
    public final Lazy b;
    public final WeakReference<Context> c;

    public abstract void Yk1();

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // X.InterfaceC1429805bx
    public final Lifecycle getLifecycleCompat() {
        return (Lifecycle) this.b.getValue();
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        ((LifecycleRegistry) this.b.getValue()).markState(Lifecycle.State.DESTROYED);
        this.a.dispose();
        Yk1();
    }

    public AbsKWidgetViewModel() {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 271));
        this.b = lazy;
        Context context = ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).context();
        this.c = new WeakReference<>(context == null ? C442650HHg.LIZ().getApplicationContext() : context);
        ((LifecycleRegistry) lazy.getValue()).markState(Lifecycle.State.STARTED);
        Yk1();
    }
}
