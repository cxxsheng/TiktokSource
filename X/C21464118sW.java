package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.OnLifecycleEvent;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18sW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21464118sW implements LifecycleOwner {
    public final LifecycleOwner a;
    public final LifecycleRegistry b;
    public final AtomicBoolean c;
    public final C21464218sX d;

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.18sX, androidx.lifecycle.LifecycleObserver] */
    public C21464118sW(LifecycleOwner originalLifeCycleOwner) {
        Intrinsics.checkNotNullParameter(originalLifeCycleOwner, "originalLifeCycleOwner");
        this.a = originalLifeCycleOwner;
        this.b = new LifecycleRegistry(this);
        this.c = new AtomicBoolean(false);
        ?? r2 = new LifecycleObserver() { // from class: X.18sX
            @OnLifecycleEvent(Lifecycle.Event.ON_ANY)
            public final void onStateChange(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (!this.a.c.get()) {
                    this.a.b.setCurrentState(source.getLifecycle().getCurrentState());
                }
            }
        };
        this.d = r2;
        this.b.setCurrentState(originalLifeCycleOwner.getLifecycle().getCurrentState());
        originalLifeCycleOwner.getLifecycle().addObserver(r2);
    }
}
