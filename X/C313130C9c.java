package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C9c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C313130C9c implements C0C8G {
    public final /* synthetic */ C313140C9d a;

    @Override // X.C0C8G
    public final InterfaceC312040C4x Gh1() {
        return null;
    }

    @Override // X.C0C8G
    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.C0C8G, X.InterfaceC268520AXn
    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public /* bridge */ /* synthetic */ void onCreate() {
        C268550AXq.LIZ(this);
    }

    @Override // X.C0C8G, X.InterfaceC268520AXn
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public /* bridge */ /* synthetic */ void onDestroy() {
        C268550AXq.LIZIZ(this);
    }

    @Override // X.C0C8G, X.InterfaceC268520AXn
    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public /* bridge */ /* synthetic */ void onPause() {
        C268550AXq.LIZJ(this);
    }

    @Override // X.C0C8G, X.InterfaceC268520AXn
    public final void onResume() {
    }

    @Override // X.C0C8G, X.InterfaceC268520AXn
    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public /* bridge */ /* synthetic */ void onStart() {
        C268550AXq.LJ(this);
    }

    @Override // X.C0C8G, X.InterfaceC268520AXn
    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public /* bridge */ /* synthetic */ void onStop() {
        C268550AXq.LJFF(this);
    }

    @Override // X.C0C8G
    public final void release() {
    }

    @Override // X.C0C8G
    public final InterfaceC299080Bh9 DD() {
        return this.a.e;
    }

    @Override // X.C0C8G
    public final InterfaceC313180C9h Gh() {
        return this.a.d;
    }

    @Override // X.C0C8G
    public final C0CBI LJLJLJ() {
        return this.a.b;
    }

    @Override // X.C0C8G
    public final InterfaceC313400CAd mw() {
        return this.a.a;
    }

    @Override // X.C0C8G
    public final InterfaceC313210C9k r1() {
        return this.a.c;
    }

    public C313130C9c(C313140C9d c313140C9d) {
        this.a = c313140C9d;
    }
}
