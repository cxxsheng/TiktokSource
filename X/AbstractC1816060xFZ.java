package X;

import X.InterfaceC969410bE0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.xr.fusion.AvCallViewDelegate;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xFZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1816060xFZ<V extends InterfaceC969410bE0<?>> implements ByteXGenericLifecycleObserver {
    public V a;
    public final List<Disposable> b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.a = null;
        Iterator<Disposable> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().dispose();
        }
    }

    public AbstractC1816060xFZ(AvCallViewDelegate view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.b = new ArrayList();
        this.a = view;
    }
}
