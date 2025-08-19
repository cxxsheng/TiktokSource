package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Azf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C285080Azf<T> implements ByteXGenericLifecycleObserver {
    public final T a;
    public final C08CQ b;
    public final Map<T, C285080Azf<T>> c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner = this.b.LIZ;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        this.c.remove(this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C285080Azf(C08CQ registerConfig, Object obj, Map map) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(registerConfig, "registerConfig");
        Intrinsics.checkNotNullParameter(map, "map");
        this.a = obj;
        this.b = registerConfig;
        this.c = map;
        LifecycleOwner lifecycleOwner = registerConfig.LIZ;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }
}
