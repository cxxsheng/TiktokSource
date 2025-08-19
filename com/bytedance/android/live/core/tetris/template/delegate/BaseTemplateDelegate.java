package com.bytedance.android.live.core.tetris.template.delegate;

import X.C068G;
import X.C06EX;
import X.InterfaceC1429805bx;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.element.delegate.ElementDelegate;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class BaseTemplateDelegate<C extends LayerContext> implements InterfaceC1429805bx, C068G, ByteXGenericLifecycleObserver {
    public C068G a;
    public C b;
    public final Map<ElementType, Element<?>> c = new LinkedHashMap();
    public final Map<ElementType, ElementDelegate<C>> d = new LinkedHashMap();
    public LifecycleRegistry e = new LifecycleRegistry(this);

    public abstract void onElementAdded(Element<?> element);

    public abstract void onElementRemoved(Element<?> element);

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

    @Override // X.InterfaceC1429805bx
    public final Lifecycle getLifecycleCompat() {
        return this.e;
    }

    public final LifecycleRegistry getLifecycleRegistry() {
        return this.e;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        this.e.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.e.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        this.e.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        this.e.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart() {
        this.e.handleLifecycleEvent(Lifecycle.Event.ON_START);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        this.e.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
    }

    public final C getLayerContext() {
        C c = this.b;
        if (c != null) {
            return c;
        }
        Intrinsics.throwUninitializedPropertyAccessException("layerContext");
        return null;
    }

    public final C068G getVmProvider() {
        C068G c068g = this.a;
        if (c068g != null) {
            return c068g;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vmProvider");
        return null;
    }

    public final void setLayerContext(C c) {
        Intrinsics.checkNotNullParameter(c, "<set-?>");
        this.b = c;
    }

    public final void setLifecycleRegistry(LifecycleRegistry lifecycleRegistry) {
        Intrinsics.checkNotNullParameter(lifecycleRegistry, "<set-?>");
        this.e = lifecycleRegistry;
    }

    public final void setVmProvider(C068G c068g) {
        Intrinsics.checkNotNullParameter(c068g, "<set-?>");
        this.a = c068g;
    }

    public final Element<?> findElementByType$tetris_release(ElementType elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        return (Element) ((LinkedHashMap) this.c).get(elementType);
    }

    @Override // X.C068G
    public <T extends ViewModel> T getViewModel(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return (T) getVmProvider().getViewModel(modelClass);
    }

    public final void removeElement$tetris_release(ElementType elementType) {
        ElementDelegate elementDelegate;
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        if (this.c.containsKey(elementType)) {
            Element<?> elementFindElementByType$tetris_release = findElementByType$tetris_release(elementType);
            this.c.remove(elementType);
            if (elementFindElementByType$tetris_release != null) {
                onElementRemoved(elementFindElementByType$tetris_release);
            }
        }
        if (this.d.containsKey(elementType) && (elementDelegate = (ElementDelegate) ((LinkedHashMap) this.d).get(elementType)) != null) {
            elementDelegate.LIZLLL();
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T extends com.bytedance.android.live.core.tetris.layer.LayerContext, com.bytedance.android.live.core.tetris.layer.LayerContext, java.lang.Object] */
    public final void appendElement$tetris_release(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        this.c.put(element.e, element);
        onElementAdded(element);
        if (this.d.containsKey(element.e)) {
            ElementDelegate elementDelegate = (ElementDelegate) ((LinkedHashMap) this.d).get(element.e);
            if (elementDelegate != null) {
                ?? layerContext = getLayerContext();
                Intrinsics.checkNotNullParameter(layerContext, "<set-?>");
                elementDelegate.b = layerContext;
                elementDelegate.e = this;
                elementDelegate.d = this;
                C06EX c06exLJII = element.LJII();
                if (c06exLJII != null) {
                    elementDelegate.c = c06exLJII;
                    elementDelegate.LIZJ();
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(element.e);
                    sb.append(" is invalid.");
                    throw new RuntimeException(StringBuilderCache.release(sb));
                }
            }
        }
    }

    public <T> T getElementAbility(ElementType elementType, Class<T> clz) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        Intrinsics.checkNotNullParameter(clz, "clz");
        Element<?> elementFindElementByType$tetris_release = findElementByType$tetris_release(elementType);
        if (elementFindElementByType$tetris_release != null) {
            return (T) elementFindElementByType$tetris_release.LJFF(clz);
        }
        return null;
    }
}
