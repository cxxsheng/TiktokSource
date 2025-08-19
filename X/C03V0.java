package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03V0, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03V0 implements ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public final Observer<Boolean> b;
    public final Function1<C03V0, Unit> c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner = this.a;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        this.c.invoke(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C03V0(LifecycleOwner lifecycleOwner, Observer<Boolean> listener, Function1<? super C03V0, Unit> mRemoveWrapperAction) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(mRemoveWrapperAction, "mRemoveWrapperAction");
        this.a = lifecycleOwner;
        this.b = listener;
        this.c = mRemoveWrapperAction;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }
}
