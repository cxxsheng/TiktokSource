package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;

/* renamed from: X.0C8G, reason: invalid class name */
/* loaded from: classes52.dex */
public interface C0C8G extends InterfaceC271140AdB, InterfaceC268520AXn {
    InterfaceC299080Bh9 DD();

    InterfaceC313180C9h Gh();

    InterfaceC312040C4x Gh1();

    C0CBI LJLJLJ();

    void init(Context context);

    InterfaceC313400CAd mw();

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    /* bridge */ /* synthetic */ void onCreate();

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    /* bridge */ /* synthetic */ void onDestroy();

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    /* bridge */ /* synthetic */ void onPause();

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    void onResume();

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    /* bridge */ /* synthetic */ void onStart();

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    /* bridge */ /* synthetic */ void onStop();

    InterfaceC313210C9k r1();

    void release();
}
