package X;

import Y.AObjectS500S0100000_20;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XJr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C850960XJr implements LifecycleEventObserver, LifecycleOwner {
    public final EzViewHolder<?> a;
    public final LifecycleOwner b;
    public boolean c;
    public final Lazy d;

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return getLifecycleRegistry();
    }

    public final LifecycleRegistry getLifecycleRegistry() {
        return (LifecycleRegistry) this.d.getValue();
    }

    public final void LIZIZ() {
        if (this.c) {
            this.a.onResume();
            getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        }
    }

    public final void LIZLLL() {
        if (this.c) {
            this.a.onStop();
            getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        }
    }

    public final void LIZ() {
        int i = C09BE.LIZ[getLifecycleRegistry().getCurrentState().ordinal()];
        if (i != 1) {
            if (i == 2 || i == 3) {
                LIZLLL();
            }
        } else {
            if (this.c) {
                this.a.onPause();
                getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
            }
            LIZLLL();
        }
        this.c = false;
    }

    public C850960XJr(EzViewHolder<?> holder, LifecycleOwner parentLifecycleOwner) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(parentLifecycleOwner, "parentLifecycleOwner");
        this.a = holder;
        this.b = parentLifecycleOwner;
        this.d = LazyKt__LazyJVMKt.lazy(new AObjectS500S0100000_20(this, 8));
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        switch (C09BE.LIZIZ[event.ordinal()]) {
            case 1:
                this.a.onCreate();
                getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
                break;
            case 2:
                if (this.c) {
                    this.a.onStart();
                    getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_START);
                    break;
                }
                break;
            case 3:
                LIZIZ();
                break;
            case 4:
                if (this.c) {
                    this.a.onPause();
                    getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
                    break;
                }
                break;
            case 5:
                LIZLLL();
                break;
            case 6:
                this.a.onDestroy();
                this.b.getLifecycle().removeObserver(this);
                LIZ();
                getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
                break;
        }
    }
}
