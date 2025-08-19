package com.bytedance.android.live.core.tetris.layer.core.delegate;

import X.C06EX;
import X.C06GW;
import X.C1632506Kq;
import X.InterfaceC1632306Ko;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.element.delegate.ElementDelegate;
import com.bytedance.android.live.core.tetris.layer.core.layout.LayoutManager;
import com.bytedance.android.live.core.tetris.layer.core.viewproxy.ViewProxy;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public abstract class ViewLayerDelegate<C extends LayerContext> extends LayerDelegate<C1632506Kq, C> implements C06GW {
    public static final Lazy<Boolean> l = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(17));
    public LayoutManager g;
    public InterfaceC1632306Ko h;
    public ViewProxy i;
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(18));
    public final Map<ElementType, ElementDelegate<C>> k = new LinkedHashMap();

    public void LJIIL() {
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final ViewProxy LJIIJJI() {
        ViewProxy viewProxy = this.i;
        if (viewProxy != null) {
            return viewProxy;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewProxy");
        return null;
    }

    public final LayoutManager getLayoutManager$tetris_release() {
        LayoutManager layoutManager = this.g;
        if (layoutManager != null) {
            return layoutManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
        return null;
    }

    public final HashMap<ElementType, ViewLayerDelegate<C>.b> getPostRunnableMap() {
        return (HashMap) this.j.getValue();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public void onDestroy() {
        super.onDestroy();
        getPostRunnableMap().clear();
    }

    public final class b implements Runnable {
        public CallbackRunnable _d_p;
        public final ElementType a;
        public final ElementConstraint b;
        public boolean c;
        public final /* synthetic */ ViewLayerDelegate<C> d;

        @Override // java.lang.Runnable
        public final void run() {
            if (!this.c) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Runnable[");
                sb.append(hashCode());
                sb.append("] is expired");
                ALogger.i("ShadowPlayerPosition", StringBuilderCache.release(sb));
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ViewLayerDelegate delay refresh in Runnable[");
            sb2.append(hashCode());
            sb2.append(']');
            ALogger.i("ShadowPlayerPosition", StringBuilderCache.release(sb2));
            if (this.d.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
                this.d.getLayoutManager$tetris_release().LIZIZ(this.a, this.b, this.d.getLayer$tetris_release(), this.d.LJFF());
            }
            this.d.getPostRunnableMap().remove(this.a);
        }

        public b(ViewLayerDelegate viewLayerDelegate, ElementType target, ElementConstraint elementConstraint) {
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(elementConstraint, "elementConstraint");
            this.d = viewLayerDelegate;
            this.a = target;
            this.b = elementConstraint;
            this.c = true;
        }
    }

    public final void setElementLoader$tetris_release(InterfaceC1632306Ko elementLoader) {
        Intrinsics.checkNotNullParameter(elementLoader, "elementLoader");
        this.h = elementLoader;
    }

    public final void setLayoutManager$tetris_release(LayoutManager layoutManager) {
        Intrinsics.checkNotNullParameter(layoutManager, "<set-?>");
        this.g = layoutManager;
    }

    public final void LJIIIIZZ(ElementDelegate<C> elementDelegate) {
        Intrinsics.checkNotNullParameter(elementDelegate, "elementDelegate");
        if (!this.k.containsKey(elementDelegate.a)) {
            this.k.put(elementDelegate.a, elementDelegate);
            elementDelegate.setConstraintRefresh$tetris_release(this);
        }
    }

    public final C06EX LJIIJ(ElementType elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        Element<?> elementWg = getLayer$tetris_release().Wg(elementType);
        if (elementWg != null) {
            return elementWg.LJII();
        }
        return null;
    }

    public final int findElementIdByType$tetris_release(ElementType elementType) {
        View view;
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        Element element = (Element) ((LinkedHashMap) this.d).get(elementType);
        if (element != null && (view = element.c) != null) {
            return view.getId();
        }
        return -1;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void LIZLLL(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        super.LIZLLL(element);
        if (this.k.containsKey(element.e)) {
            ElementDelegate elementDelegate = (ElementDelegate) ((LinkedHashMap) this.k).get(element.e);
            if (elementDelegate != null) {
                elementDelegate.LIZLLL();
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void LIZIZ(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        super.LIZIZ(element);
        if (this.k.containsKey(element.e)) {
            ElementDelegate elementDelegate = (ElementDelegate) ((LinkedHashMap) this.k).get(element.e);
            if (elementDelegate != null) {
                C cLJFF = LJFF();
                Intrinsics.checkNotNullParameter(cLJFF, "<set-?>");
                elementDelegate.b = cLJFF;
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

    @Override // X.C06GW
    public final void LIZ(ElementType target, ElementConstraint elementConstraint) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(elementConstraint, "elementConstraint");
        LJIIIZ(target, elementConstraint);
    }

    public final void LJIIIZ(ElementType target, ElementConstraint elementConstraint) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(elementConstraint, "elementConstraint");
        Boolean value = l.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (value.booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fixApplyConstraint ");
            sb.append(target);
            sb.append(" , layer isInLayout: ");
            sb.append(getLayer$tetris_release().i);
            ALogger.i("ShadowPlayerPosition", StringBuilderCache.release(sb));
            if (!getLayer$tetris_release().i) {
                ViewLayerDelegate<C>.b bVar = getPostRunnableMap().get(target);
                if (bVar != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ViewLayerDelegate remove delay refresh Runnable[");
                    sb2.append(bVar.hashCode());
                    sb2.append(']');
                    ALogger.i("ShadowPlayerPosition", StringBuilderCache.release(sb2));
                    bVar.c = false;
                    TimonTransmit.android_view_View_removeCallbacks(getLayer$tetris_release(), bVar);
                    getPostRunnableMap().remove(target);
                }
                getLayoutManager$tetris_release().LIZIZ(target, elementConstraint, getLayer$tetris_release(), LJFF());
                return;
            }
            ViewLayerDelegate<C>.b bVar2 = new b(this, target, elementConstraint);
            ViewLayerDelegate<C>.b bVar3 = getPostRunnableMap().get(target);
            if (bVar3 != null) {
                bVar3.c = false;
                TimonTransmit.android_view_View_removeCallbacks(getLayer$tetris_release(), bVar3);
            }
            getPostRunnableMap().put(target, bVar2);
            TimonTransmit.android_view_View_post(getLayer$tetris_release(), bVar2);
            return;
        }
        getLayoutManager$tetris_release().LIZIZ(target, elementConstraint, getLayer$tetris_release(), LJFF());
    }
}
