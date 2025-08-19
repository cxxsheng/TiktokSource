package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UqN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C788920UqN implements InterfaceC788930UqO {
    public final List<InterfaceC788940UqP> a = new ArrayList();

    public final void LIZ() {
        Iterator<InterfaceC788940UqP> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onClose();
        }
    }

    public final void LIZIZ() {
        Iterator<InterfaceC788940UqP> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onOpen();
        }
    }

    @Override // X.InterfaceC788930UqO
    public final void t51(final LifecycleOwner lifecycleOwner, C2266131Dg8 c2266131Dg8) {
        Lifecycle.State currentState;
        Lifecycle lifecycle;
        Lifecycle lifecycle2;
        Lifecycle.State currentState2 = null;
        if (lifecycleOwner != null && (lifecycle2 = lifecycleOwner.getLifecycle()) != null) {
            currentState = lifecycle2.getCurrentState();
        } else {
            currentState = null;
        }
        if (currentState != Lifecycle.State.DESTROYED && !CollectionsKt___CollectionsKt.contains(this.a, c2266131Dg8)) {
            ((ArrayList) this.a).add(c2266131Dg8);
            if (lifecycleOwner != null) {
                final WeakReference weakReference = new WeakReference(c2266131Dg8);
                lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver(this, lifecycleOwner, weakReference) { // from class: X.0UqM
                    public final LifecycleOwner a;
                    public final WeakReference<InterfaceC788940UqP> b;
                    public final /* synthetic */ C788920UqN c;

                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner p0, Lifecycle.Event p1) {
                        InterfaceC788940UqP interfaceC788940UqP;
                        Intrinsics.checkNotNullParameter(p0, "p0");
                        Intrinsics.checkNotNullParameter(p1, "p1");
                        if (this.a.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED && (interfaceC788940UqP = this.b.get()) != null) {
                            ((ArrayList) this.c.a).remove(interfaceC788940UqP);
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(lifecycleOwner, "mOwner");
                        Intrinsics.checkNotNullParameter(weakReference, "mWrapped");
                        this.c = this;
                        this.a = lifecycleOwner;
                        this.b = weakReference;
                    }
                });
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current lifecycle state:");
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            currentState2 = lifecycle.getCurrentState();
        }
        sb.append(currentState2);
        sb.append(", or has contained this listener");
        ALog.e("SkyLightAbility", StringBuilderCache.release(sb));
    }
}
