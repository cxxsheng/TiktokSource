package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0dxB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1074300dxB implements ByteXGenericLifecycleObserver {
    public LifecycleOwner a;
    public Function0<Unit> b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Lifecycle lifecycle;
        Function0<Unit> function0 = this.b;
        if (function0 != null) {
            function0.invoke();
        }
        this.b = null;
        LifecycleOwner lifecycleOwner = this.a;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        this.a = null;
    }

    public C1074300dxB(LifecycleOwner lifecycleOwner, Function0<Unit> function0) {
        this.a = lifecycleOwner;
        this.b = function0;
    }
}
