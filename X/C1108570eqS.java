package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.compat.nullable.Observer;

/* renamed from: X.0eqS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1108570eqS implements Observer<Object>, ByteXGenericLifecycleObserver {
    public final /* synthetic */ Observer<Object> a;
    public final /* synthetic */ C1108590eqU<Object> b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.b.LIZ.remove(this);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        this.a.onChanged(obj);
    }

    public C1108570eqS(LifecycleOwner lifecycleOwner, Observer<Object> observer, C1108590eqU<Object> c1108590eqU) {
        this.a = observer;
        this.b = c1108590eqU;
        lifecycleOwner.getLifecycle().addObserver(this);
    }
}
