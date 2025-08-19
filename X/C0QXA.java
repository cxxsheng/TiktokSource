package X;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QXA, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QXA implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public final /* synthetic */ C0QV1 a;
    public final /* synthetic */ LifecycleOwner b;

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        C0QV1 c0qv1 = this.a;
        Iterator<String> it = c0qv1.LIZIZ.iterator();
        while (it.hasNext()) {
            c0qv1.LIZ.LIZJ(it.next());
        }
        Iterator<String> it2 = c0qv1.LIZJ.iterator();
        while (it2.hasNext()) {
            c0qv1.LIZ.LJII(it2.next());
        }
        c0qv1.LIZIZ.clear();
        c0qv1.LIZJ.clear();
        this.b.getLifecycle().removeObserver(this);
    }

    public C0QXA(C0QV1 c0qv1, LifecycleOwner lifecycleOwner) {
        this.a = c0qv1;
        this.b = lifecycleOwner;
    }
}
