package X;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.savedstate.SavedStateRegistry;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AJw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2181691AJw {
    public static void LIZJ(final Lifecycle lifecycle, final SavedStateRegistry savedStateRegistry) throws NoSuchMethodException, SecurityException {
        Lifecycle.State currentState = lifecycle.getCurrentState();
        if (currentState != Lifecycle.State.INITIALIZED && !currentState.isAtLeast(Lifecycle.State.STARTED)) {
            lifecycle.addObserver(new LifecycleEventObserver() { // from class: X.1AJs
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) throws NoSuchMethodException, SecurityException {
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event == Lifecycle.Event.ON_START) {
                        lifecycle.removeObserver(this);
                        savedStateRegistry.LIZJ(C2181641AJr.class);
                    }
                }
            });
        } else {
            savedStateRegistry.LIZJ(C2181641AJr.class);
        }
    }

    @JvmStatic
    public static final void LIZ(ViewModel viewModel, SavedStateRegistry registry, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        C2181701AJx c2181701AJx = (C2181701AJx) viewModel.getCloseable("androidx.lifecycle.savedstate.vm.tag");
        if (c2181701AJx != null && !c2181701AJx.c) {
            c2181701AJx.LIZ(lifecycle, registry);
            LIZJ(lifecycle, registry);
        }
    }

    @JvmStatic
    public static final C2181701AJx LIZIZ(SavedStateRegistry registry, Lifecycle lifecycle, String str, Bundle bundle) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNull(str);
        C2181701AJx c2181701AJx = new C2181701AJx(C0H96.LIZ(registry.consumeRestoredStateForKey(str), bundle), str);
        c2181701AJx.LIZ(lifecycle, registry);
        LIZJ(lifecycle, registry);
        return c2181701AJx;
    }
}
