package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.SavedStateHandle;
import androidx.savedstate.SavedStateRegistry;
import java.io.Closeable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AJx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2181701AJx implements LifecycleEventObserver, Closeable {
    public final String a;
    public final SavedStateHandle b;
    public boolean c;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    public C2181701AJx(SavedStateHandle handle, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(handle, "handle");
        this.a = key;
        this.b = handle;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.c = false;
            source.getLifecycle().removeObserver(this);
        }
    }

    public final void LIZ(Lifecycle lifecycle, SavedStateRegistry registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        if (!this.c) {
            this.c = true;
            lifecycle.addObserver(this);
            registry.LIZIZ(this.a, this.b.LJ);
            return;
        }
        "Already attached to lifecycleOwner".toString();
        throw new IllegalStateException("Already attached to lifecycleOwner");
    }
}
