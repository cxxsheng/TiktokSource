package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.compat.nullable.Observer;

/* JADX INFO: Add missing generic type declarations: [T] */
/* renamed from: X.0YgL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C884620YgL<T> implements Observer<T>, ByteXGenericLifecycleObserver {
    public final /* synthetic */ Observer<T> a;
    public final /* synthetic */ C1196770h8i<T> b;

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
    public final void onChanged(T t2) {
        this.a.onChanged(t2);
    }

    public C884620YgL(LifecycleOwner lifecycleOwner, Observer<T> observer, C1196770h8i<T> c1196770h8i) {
        this.a = observer;
        this.b = c1196770h8i;
        lifecycleOwner.getLifecycle().addObserver(this);
    }
}
