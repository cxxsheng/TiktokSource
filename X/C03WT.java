package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.03WT, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03WT implements ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public final Function1<Boolean, Unit> b;
    public final Function1<C03WT, Unit> c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.a.getLifecycle().removeObserver(this);
        this.c.invoke(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C03WT(LifecycleOwner lifecycleOwner, Function1<? super Boolean, Unit> function1, Function1<? super C03WT, Unit> function12) {
        this.a = lifecycleOwner;
        this.b = function1;
        this.c = function12;
        lifecycleOwner.getLifecycle().addObserver(this);
    }
}
