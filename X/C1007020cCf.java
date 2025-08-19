package X;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.Queue;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS548S0200000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0cCf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1007020cCf implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public final Queue<C1007030cCg> b;
    public InterfaceC1007060cCj<?> c;
    public final HandlerC276560Alv d;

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

    public final C1007030cCg LIZ(C1007030cCg c1007030cCg) {
        if (c1007030cCg == null || c1007030cCg.a.getProps().LIZLLL || !((PriorityQueue) this.b).remove(c1007030cCg)) {
            return null;
        }
        return c1007030cCg;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        ((PriorityQueue) this.b).clear();
        QmiHandler.removeCallbacksAndMessages2(this.d, null);
    }

    public C1007020cCf(C990460blx lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = lifecycleOwner;
        lifecycleOwner.c.addObserver(this);
        this.b = new PriorityQueue();
        HandlerC276560Alv handlerC276560Alv = new HandlerC276560Alv(lifecycleOwner);
        QmiHandler.setName2(handlerC276560Alv, "NearbyGuideManager_<init>_handler");
        this.d = handlerC276560Alv;
    }

    public final void LIZIZ(final C1007030cCg c1007030cCg, C1007030cCg c1007030cCg2) {
        long jCurrentTimeMillis = System.currentTimeMillis() - c1007030cCg2.b;
        long j = c1007030cCg2.a.getProps().LIZJ;
        if (jCurrentTimeMillis >= j) {
            InterfaceC1007060cCj<?> interfaceC1007060cCj = c1007030cCg2.a;
            interfaceC1007060cCj.LLJJJ(new ALambdaS548S0200000_23(this, (C1007020cCf) interfaceC1007060cCj, (InterfaceC1007060cCj<?>) 8), new ALambdaS854S0100000_23(this, 73));
            ((PriorityQueue) this.b).remove(c1007030cCg2);
            LIZ(c1007030cCg);
            return;
        }
        this.d.postDelayed(new Runnable() { // from class: X.0cCk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1007060cCj<?> interfaceC1007060cCj2;
                C1007030cCg c1007030cCgLIZ = this.a.LIZ(c1007030cCg);
                C1007020cCf c1007020cCf = this.a;
                Long lValueOf = null;
                if (c1007030cCgLIZ != null) {
                    interfaceC1007060cCj2 = c1007030cCgLIZ.a;
                    lValueOf = Long.valueOf(c1007030cCgLIZ.b);
                } else {
                    interfaceC1007060cCj2 = null;
                }
                c1007020cCf.LIZJ(interfaceC1007060cCj2, lValueOf);
            }
        }, j - jCurrentTimeMillis);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [T, X.0cCg, java.lang.Object] */
    public final void LIZJ(InterfaceC1007060cCj<?> interfaceC1007060cCj, Long l) {
        C1007040cCh props;
        long jCurrentTimeMillis;
        Queue<C1007030cCg> queue = this.b;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(queue, 10));
        Iterator it = ((PriorityQueue) queue).iterator();
        while (it.hasNext()) {
            arrayList.add(((C1007030cCg) it.next()).a.getProps());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show , sourceGuide : ");
        if (interfaceC1007060cCj != null) {
            props = interfaceC1007060cCj.getProps();
        } else {
            props = null;
        }
        sb.append(props);
        StringBuilderCache.release(sb);
        QmiHandler.removeCallbacksAndMessages2(this.d, null);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (interfaceC1007060cCj != null) {
            if (l != null) {
                jCurrentTimeMillis = l.longValue();
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            ?? c1007030cCg = new C1007030cCg(interfaceC1007060cCj, jCurrentTimeMillis);
            if (Intrinsics.areEqual(c1007030cCg.a, this.c)) {
                return;
            }
            ((PriorityQueue) this.b).remove(c1007030cCg);
            ((PriorityQueue) this.b).offer(c1007030cCg);
            objectRef.element = c1007030cCg;
        }
        C1007030cCg c1007030cCg2 = (C1007030cCg) ((PriorityQueue) this.b).peek();
        if (c1007030cCg2 == null) {
            return;
        }
        InterfaceC1007060cCj<?> interfaceC1007060cCj2 = this.c;
        if (interfaceC1007060cCj2 != null) {
            if (c1007030cCg2.a.getProps().LJFF && c1007030cCg2.a.getProps().LIZIZ > interfaceC1007060cCj2.getProps().LIZIZ) {
                if (c1007030cCg2.a.getProps().LJI) {
                    interfaceC1007060cCj2.hide();
                }
                LIZIZ((C1007030cCg) objectRef.element, c1007030cCg2);
                return;
            }
            LIZ((C1007030cCg) objectRef.element);
            return;
        }
        LIZIZ((C1007030cCg) objectRef.element, c1007030cCg2);
        Queue<C1007030cCg> queue2 = this.b;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(queue2, 10));
        Iterator it2 = ((PriorityQueue) queue2).iterator();
        while (it2.hasNext()) {
            arrayList2.add(((C1007030cCg) it2.next()).a.getProps());
        }
    }
}
