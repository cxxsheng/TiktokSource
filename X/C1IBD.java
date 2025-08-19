package X;

import X.InterfaceC383470Ety;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.als.exceptions.ALSFrameworkInternalException;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IBD, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IBD<T extends InterfaceC383470Ety> implements InterfaceC709880RmB<T>, ByteXGenericLifecycleObserver {
    public final List<Class<? extends InterfaceC383470Ety>> a;
    public final ObjectContainer b;
    public final Lifecycle c;
    public final Function1<T, Unit> d;
    public final C2376801HuF e;
    public final C2376801HuF f;
    public final Function0<Unit> g;
    public final Function0<Unit> h;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        LIZIZ();
    }

    public final void LIZIZ() {
        this.c.removeObserver(this);
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            ObjectContainer objectContainer = this.b;
            Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<T of com.bytedance.als.lazy.MultipleInstanceCreatedCallbackWithLifecycleWrapper.clean$lambda$2>");
            objectContainer.getClass();
            if (!objectContainer.LJIIZILJ(new C550301yU(null, cls), this)) {
                throw new ALSFrameworkInternalException("unregisterInstanceCreatedCallbacks failed");
            }
        }
    }

    @Override // X.InterfaceC709880RmB
    public final void LIZ(Class clazz, Object instance, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(instance, "instance");
        if (!z) {
            C2376801HuF c2376801HuF = this.f;
            synchronized (c2376801HuF) {
                z2 = c2376801HuF.LIZ;
            }
            if (!z2) {
                this.e.LIZ();
                LIZIZ();
                this.g.invoke();
                this.d.invoke(instance);
                this.h.invoke();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1IBD(List<? extends Class<? extends InterfaceC383470Ety>> totalApiList, ObjectContainer diContainer, Lifecycle lifecycle, Function1<? super T, Unit> onReady, C2376801HuF cancelSingleSignal, C2376801HuF cancelMultiSignal, Function0<Unit> addSkipDispatch, Function0<Unit> removeSkipDispatch) {
        Intrinsics.checkNotNullParameter(totalApiList, "totalApiList");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(onReady, "onReady");
        Intrinsics.checkNotNullParameter(cancelSingleSignal, "cancelSingleSignal");
        Intrinsics.checkNotNullParameter(cancelMultiSignal, "cancelMultiSignal");
        Intrinsics.checkNotNullParameter(addSkipDispatch, "addSkipDispatch");
        Intrinsics.checkNotNullParameter(removeSkipDispatch, "removeSkipDispatch");
        this.a = totalApiList;
        this.b = diContainer;
        this.c = lifecycle;
        this.d = onReady;
        this.e = cancelSingleSignal;
        this.f = cancelMultiSignal;
        this.g = addSkipDispatch;
        this.h = removeSkipDispatch;
    }
}
