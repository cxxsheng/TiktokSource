package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.liveinteract.component.MultiComponentManager;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C8D, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0C8D extends C0C8F {
    @Override // X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0C8F, X.C0C8C
    public <T extends InterfaceC271140AdB> T getScopeServiceOrNullInMultiLinkRoom(Class<T> serviceType) {
        Intrinsics.checkNotNullParameter(serviceType, "serviceType");
        if (!C668970Q5s.LJJJ()) {
            return (T) C0C8B.LIZIZ(serviceType);
        }
        return (T) super.getScopeServiceOrNullInMultiLinkRoom(serviceType);
    }

    @Override // X.C0C8F
    public <T extends InterfaceC271140AdB> T getScopeServiceInMultiLinkRoom(Class<T> serviceType) {
        T t2;
        Intrinsics.checkNotNullParameter(serviceType, "serviceType");
        if (!C668970Q5s.LJJJ()) {
            Lazy<MultiComponentManager> lazy = MultiComponentManager.e;
            InterfaceC268520AXn interfaceC268520AXnLIZ = C312660C7h.LIZ().LIZ(C0C8G.class);
            if (!(interfaceC268520AXnLIZ instanceof InterfaceC271140AdB) || (t2 = (T) interfaceC268520AXnLIZ) == null) {
                return new C0C8G() { // from class: X.0C8E
                    @Override // X.C0C8G
                    public final InterfaceC299080Bh9 DD() {
                        return null;
                    }

                    @Override // X.C0C8G
                    public final InterfaceC313180C9h Gh() {
                        return null;
                    }

                    @Override // X.C0C8G
                    public final InterfaceC312040C4x Gh1() {
                        return null;
                    }

                    @Override // X.C0C8G
                    public final C0CBI LJLJLJ() {
                        return null;
                    }

                    @Override // X.C0C8G
                    public final void init(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // X.C0C8G
                    public final InterfaceC313400CAd mw() {
                        return null;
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
                    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                    public /* bridge */ /* synthetic */ void onResume() {
                        C268570AXs.LIZLLL(this);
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
                    public final InterfaceC313210C9k r1() {
                        return null;
                    }

                    @Override // X.C0C8G
                    public final void release() {
                    }
                };
            }
            return t2;
        }
        return (T) super.getScopeServiceInMultiLinkRoom(serviceType);
    }
}
