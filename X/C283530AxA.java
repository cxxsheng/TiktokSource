package X;

import X.InterfaceC283550AxC;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AxA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C283530AxA<T extends InterfaceC283550AxC> implements ByteXGenericLifecycleObserver {
    public final Class<T> a;
    public final T b;
    public final String c;
    public final LifecycleOwner d;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        C283520Ax9.LIZ.unbind(this.a, this.c);
    }

    public C283530AxA(Class<T> clazz, T ability, String key, LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.a = clazz;
        this.b = ability;
        this.c = key;
        this.d = owner;
    }
}
