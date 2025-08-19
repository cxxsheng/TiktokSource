package X;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B9N, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B9N implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public final /* synthetic */ boolean a = false;
    public final /* synthetic */ Observer<Integer> b;
    public final /* synthetic */ C2209361BSh c;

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
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observeTopPageSelectedWithNotify:");
        sb.append(this.a);
        sb.append(" remove topPageObservers by onDestroy, observer:");
        sb.append(this.b);
        sb.append(", this:");
        sb.append(this);
        C1AKA.LIZ("ScrollSwitchStateManagerForTetris", StringBuilderCache.release(sb));
        this.c.A.remove(this.b);
    }

    public C1B9N(Observer observer, C2209361BSh c2209361BSh) {
        this.b = observer;
        this.c = c2209361BSh;
    }
}
