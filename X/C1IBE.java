package X;

import X.InterfaceC383470Ety;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.exceptions.ALSFrameworkInternalException;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IBE, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IBE<T extends InterfaceC383470Ety> implements InterfaceC709880RmB<LogicComponent<T>>, ByteXGenericLifecycleObserver {
    public final Class<?> a;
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
        ObjectContainer objectContainer = this.b;
        Class<?> cls = this.a;
        Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<com.bytedance.als.LogicComponent<T of com.bytedance.als.lazy.SingleInstanceCreatedCallbackWithLifecycleWrapper>>");
        objectContainer.getClass();
        if (objectContainer.LJIIZILJ(new C550301yU(null, cls), this)) {
        } else {
            throw new ALSFrameworkInternalException("unregisterInstanceCreatedCallbacks failed");
        }
    }

    @Override // X.InterfaceC709880RmB
    public final void LIZ(Class clazz, Object obj, boolean z) {
        boolean z2;
        LogicComponent instance = (LogicComponent) obj;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(instance, "instance");
        if (!z) {
            C2376801HuF c2376801HuF = this.e;
            synchronized (c2376801HuF) {
                z2 = c2376801HuF.LIZ;
            }
            if (!z2) {
                this.f.LIZ();
                LIZIZ();
                this.g.invoke();
                this.d.invoke(instance.getApiComponent());
                this.h.invoke();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1IBE(Class<?> componentClazz, ObjectContainer diContainer, Lifecycle lifecycle, Function1<? super T, Unit> onReady, C2376801HuF cancelSingleSignal, C2376801HuF cancelMultiSignal, Function0<Unit> addSkipDispatch, Function0<Unit> removeSkipDispatch) {
        Intrinsics.checkNotNullParameter(componentClazz, "componentClazz");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(onReady, "onReady");
        Intrinsics.checkNotNullParameter(cancelSingleSignal, "cancelSingleSignal");
        Intrinsics.checkNotNullParameter(cancelMultiSignal, "cancelMultiSignal");
        Intrinsics.checkNotNullParameter(addSkipDispatch, "addSkipDispatch");
        Intrinsics.checkNotNullParameter(removeSkipDispatch, "removeSkipDispatch");
        this.a = componentClazz;
        this.b = diContainer;
        this.c = lifecycle;
        this.d = onReady;
        this.e = cancelSingleSignal;
        this.f = cancelMultiSignal;
        this.g = addSkipDispatch;
        this.h = removeSkipDispatch;
    }
}
