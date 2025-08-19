package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03W7, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03W7 implements ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public final CompositeDisposable b;
    public final Map<Integer, C03W7> c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.a.getLifecycle().removeObserver(this);
        this.b.clear();
        if (this.c.remove(Integer.valueOf(this.a.hashCode())) == null) {
            this.c.values().remove(this);
        }
    }

    public C03W7(LifecycleOwner lifecycleOwner, CompositeDisposable compositeDisposable, Map<Integer, C03W7> map) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        Intrinsics.checkNotNullParameter(map, "map");
        this.a = lifecycleOwner;
        this.b = compositeDisposable;
        this.c = map;
        lifecycleOwner.getLifecycle().addObserver(this);
    }
}
