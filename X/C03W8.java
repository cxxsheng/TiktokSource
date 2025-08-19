package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03W8, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03W8 implements ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public final CompositeDisposable b;
    public final Map<LifecycleOwner, C03W8> c;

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
        this.c.remove(this.a);
    }

    public C03W8(LifecycleOwner lifecycleOwner, CompositeDisposable compositeDisposable, Map<LifecycleOwner, C03W8> map) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        Intrinsics.checkNotNullParameter(map, "map");
        this.a = lifecycleOwner;
        this.b = compositeDisposable;
        this.c = map;
        lifecycleOwner.getLifecycle().addObserver(this);
    }
}
