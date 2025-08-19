package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0AXq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final /* synthetic */ class C268550AXq {
    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public static void LIZ(InterfaceC268520AXn interfaceC268520AXn) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(interfaceC268520AXn);
        sb.append(":onCreate: ");
        ALogger.d("IComponentService", StringBuilderCache.release(sb));
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public static void LIZIZ(InterfaceC268520AXn interfaceC268520AXn) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(interfaceC268520AXn);
        sb.append(":onDestroy: ");
        ALogger.d("IComponentService", StringBuilderCache.release(sb));
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public static void LIZJ(InterfaceC268520AXn interfaceC268520AXn) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(interfaceC268520AXn);
        sb.append(":onPause: ");
        ALogger.d("IComponentService", StringBuilderCache.release(sb));
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public static void LIZLLL(InterfaceC268520AXn interfaceC268520AXn) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(interfaceC268520AXn);
        sb.append(":onResume: ");
        ALogger.d("IComponentService", StringBuilderCache.release(sb));
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public static void LJ(InterfaceC268520AXn interfaceC268520AXn) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(interfaceC268520AXn);
        sb.append(":onStart: ");
        ALogger.d("IComponentService", StringBuilderCache.release(sb));
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public static void LJFF(InterfaceC268520AXn interfaceC268520AXn) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(interfaceC268520AXn);
        sb.append(":onStop: ");
        ALogger.d("IComponentService", StringBuilderCache.release(sb));
    }
}
