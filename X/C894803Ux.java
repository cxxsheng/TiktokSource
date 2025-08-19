package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.03Ux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C894803Ux implements ByteXGenericLifecycleObserver {
    public final /* synthetic */ LifecycleOwner a;
    public final /* synthetic */ Function0<Unit> b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.a.getLifecycle().removeObserver(this);
        this.b.invoke();
    }

    public C894803Ux(LifecycleOwner lifecycleOwner, Function0<Unit> function0) {
        this.a = lifecycleOwner;
        this.b = function0;
    }
}
