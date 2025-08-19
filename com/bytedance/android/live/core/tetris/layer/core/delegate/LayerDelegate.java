package com.bytedance.android.live.core.tetris.layer.core.delegate;

import X.C068G;
import X.InterfaceC1429805bx;
import X.InterfaceC1633206Kx;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class LayerDelegate<T extends InterfaceC1633206Kx, C extends LayerContext> implements InterfaceC1429805bx, C068G, ByteXGenericLifecycleObserver {
    public T a;
    public C068G b;
    public C c;
    public final Map<ElementType, Element<?>> d = new LinkedHashMap();
    public final Set<Descriptor<LayerContext>> e = new LinkedHashSet();
    public final LifecycleRegistry f = new LifecycleRegistry(this);

    public abstract void LJI(Element<?> element);

    public abstract void LJII(Element<?> element);

    public void beforeElementAdded(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
            return;
        }
        if (event == Lifecycle.Event.ON_START) {
            onStart();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
            return;
        }
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final Set<Descriptor<LayerContext>> getDescriptorSet$tetris_release() {
        return this.e;
    }

    @Override // X.InterfaceC1429805bx
    public final Lifecycle getLifecycleCompat() {
        return this.f;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        this.f.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.f.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        this.f.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        this.f.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart() {
        this.f.handleLifecycleEvent(Lifecycle.Event.ON_START);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        this.f.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
    }

    public final C LJFF() {
        C c = this.c;
        if (c != null) {
            return c;
        }
        Intrinsics.throwUninitializedPropertyAccessException("layerContext");
        return null;
    }

    public final T getLayer$tetris_release() {
        T t2 = this.a;
        if (t2 != null) {
            return t2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("layer");
        return null;
    }

    public final C068G getVmProvider$tetris_release() {
        C068G c068g = this.b;
        if (c068g != null) {
            return c068g;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vmProvider");
        return null;
    }

    public final void setLayer$tetris_release(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<set-?>");
        this.a = t2;
    }

    public final void setVmProvider$tetris_release(C068G c068g) {
        Intrinsics.checkNotNullParameter(c068g, "<set-?>");
        this.b = c068g;
    }

    public final void addDescriptor$tetris_release(Descriptor<LayerContext> descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.e.add(descriptor);
    }

    public final void appendElement$tetris_release(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        this.d.put(element.e, element);
    }

    public final Element<?> findElementByType$tetris_release(ElementType elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        return (Element) ((LinkedHashMap) this.d).get(elementType);
    }

    /* JADX WARN: Incorrect return type in method signature: <T:Landroidx/lifecycle/ViewModel;>(Ljava/lang/Class<TT;>;)TT; */
    @Override // X.C068G
    public final ViewModel getViewModel(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return getVmProvider$tetris_release().getViewModel(modelClass);
    }

    public void LIZIZ(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        if (this.d.containsKey(element.e)) {
            beforeElementAdded(element);
            getLifecycle().addObserver(element);
            LJI(element);
        }
    }

    public void LIZLLL(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        getLifecycle().removeObserver(element);
        element.LJ();
        LJII(element);
    }

    public final void removeElement$tetris_release(ElementType elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        if (this.d.containsKey(elementType)) {
            Element<?> elementFindElementByType$tetris_release = findElementByType$tetris_release(elementType);
            Intrinsics.checkNotNull(elementFindElementByType$tetris_release);
            LIZLLL(elementFindElementByType$tetris_release);
            this.d.remove(elementType);
            for (Descriptor<LayerContext> descriptor : this.e) {
                if (Intrinsics.areEqual(descriptor.LJIILLIIL(LJFF()), elementType)) {
                    if (descriptor != null) {
                        this.e.remove(descriptor);
                        return;
                    }
                    return;
                }
            }
        }
    }

    public final <T> T LJ(ElementType elementType, Class<T> clz) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        Intrinsics.checkNotNullParameter(clz, "clz");
        Element<?> elementWg = getLayer$tetris_release().Wg(elementType);
        if (elementWg != null) {
            return (T) elementWg.LJFF(clz);
        }
        return null;
    }
}
