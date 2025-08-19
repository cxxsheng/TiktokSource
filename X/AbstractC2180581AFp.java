package X;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryOwner;
import com.bytedance.ies.fluent.lifecycle.FluentType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AFp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2180581AFp implements LifecycleEventObserver {
    public final LifecycleOwner a;
    public boolean b;

    public AbstractC2180581AFp(LifecycleOwner lifecycleOwner, String key) {
        SavedStateRegistryOwner savedStateRegistryOwner;
        SavedStateRegistry savedStateRegistry;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(key, "key");
        this.a = lifecycleOwner;
        if ((lifecycleOwner instanceof SavedStateRegistryOwner) && (savedStateRegistryOwner = (SavedStateRegistryOwner) lifecycleOwner) != null && (savedStateRegistry = savedStateRegistryOwner.getSavedStateRegistry()) != null) {
            savedStateRegistry.LIZIZ(key, new InterfaceC1303250juS() { // from class: X.1AFv
                @Override // X.InterfaceC1303250juS
                public final Bundle saveState() {
                    AbstractC2180581AFp this$0 = this.a;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    this$0.getClass();
                    this$0.b = true;
                    return new Bundle();
                }
            });
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        boolean zIsFinishing;
        FragmentActivity activity;
        C2180481AFf<Object, Object, Object> c2180481AFf;
        FluentType fluentType;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C277750Anq.LIZ[event.ordinal()];
        boolean z = true;
        if (i != 1) {
            if (i == 2) {
                Object obj = this.a;
                if (obj instanceof Activity) {
                    zIsFinishing = ((Activity) obj).isFinishing();
                } else if ((obj instanceof Fragment) && (activity = ((Fragment) obj).getActivity()) != null) {
                    zIsFinishing = activity.isFinishing();
                } else {
                    zIsFinishing = true;
                }
                if (!this.b || zIsFinishing) {
                    z = false;
                }
                C2180621AFt c2180621AFt = (C2180621AFt) this;
                if (!z && ((fluentType = (c2180481AFf = c2180621AFt.c).LJ) == FluentType.ORIGINAL || fluentType == FluentType.RESTORED)) {
                    c2180481AFf.LIZJ.getClass();
                    c2180481AFf.LIZJ.getClass();
                }
                c2180621AFt.c.LJI.dispose();
                this.b = false;
                return;
            }
            return;
        }
        C2180481AFf<Object, Object, Object> c2180481AFf2 = ((C2180621AFt) this).c;
        c2180481AFf2.getClass();
        c2180481AFf2.LIZJ.getClass();
        c2180481AFf2.LIZJ.getClass();
    }
}
