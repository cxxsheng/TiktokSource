package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c1Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1000050c1Q implements LifecycleOwner, DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public final LifecycleRegistry b;
    public boolean c;
    public boolean d;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.b;
    }

    public final void LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doResume ; parentState : ");
        sb.append(this.a.getLifecycle().getCurrentState());
        sb.append(" ; isNearbyPage : ");
        sb.append(this.c);
        sb.append(" ; isCleanMode : ");
        sb.append(this.d);
        CrashlyticsWrapper.log("NearbyPagePinTopLifecycleOwner", StringBuilderCache.release(sb));
        if (this.c && !this.d && this.a.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            this.b.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("doResume curState : ");
        sb2.append(this.b.getCurrentState());
        CrashlyticsWrapper.log("NearbyPagePinTopLifecycleOwner", StringBuilderCache.release(sb2));
    }

    public C1000050c1Q(Fragment parentOwner) {
        Intrinsics.checkNotNullParameter(parentOwner, "parentOwner");
        this.a = parentOwner;
        this.b = new LifecycleRegistry(this);
        this.c = true;
        parentOwner.getLifecycle().addObserver(this);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onCreate(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        CrashlyticsWrapper.log("NearbyPagePinTopLifecycleOwner", "onCreate");
        this.b.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate curState : ");
        sb.append(this.b.getCurrentState());
        CrashlyticsWrapper.log("NearbyPagePinTopLifecycleOwner", StringBuilderCache.release(sb));
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        CrashlyticsWrapper.log("NearbyPagePinTopLifecycleOwner", "onDestroy");
        this.b.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy curState : ");
        sb.append(this.b.getCurrentState());
        CrashlyticsWrapper.log("NearbyPagePinTopLifecycleOwner", StringBuilderCache.release(sb));
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        CrashlyticsWrapper.log("NearbyPagePinTopLifecycleOwner", "onPause");
        this.b.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPause curState : ");
        sb.append(this.b.getCurrentState());
        CrashlyticsWrapper.log("NearbyPagePinTopLifecycleOwner", StringBuilderCache.release(sb));
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        CrashlyticsWrapper.log("NearbyPagePinTopLifecycleOwner", "onResume");
        LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResume curState : ");
        sb.append(this.b.getCurrentState());
        CrashlyticsWrapper.log("NearbyPagePinTopLifecycleOwner", StringBuilderCache.release(sb));
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        CrashlyticsWrapper.log("NearbyPagePinTopLifecycleOwner", "onStart");
        this.b.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStart curState : ");
        sb.append(this.b.getCurrentState());
        CrashlyticsWrapper.log("NearbyPagePinTopLifecycleOwner", StringBuilderCache.release(sb));
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        CrashlyticsWrapper.log("NearbyPagePinTopLifecycleOwner", "onStop");
        this.b.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStop curState : ");
        sb.append(this.b.getCurrentState());
        CrashlyticsWrapper.log("NearbyPagePinTopLifecycleOwner", StringBuilderCache.release(sb));
    }
}
