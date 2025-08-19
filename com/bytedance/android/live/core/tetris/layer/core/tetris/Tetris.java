package com.bytedance.android.live.core.tetris.layer.core.tetris;

import X.C067P;
import X.C068G;
import X.C06LK;
import X.C06LL;
import X.C06LM;
import X.C0PBC;
import X.C1699506eM;
import X.C1909807Th;
import X.InterfaceC1429805bx;
import X.InterfaceC16002068f;
import X.InterfaceC1622506Gu;
import X.InterfaceC1625206Hv;
import X.InterfaceC1634206Lh;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.template.IExtraInfo;
import com.bytedance.android.live.core.tetris.template.TemplateLogger;
import com.bytedance.android.live.core.tetris.template.config.IElementConfig;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.room.api.ITetrisDSLComponent;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class Tetris implements InterfaceC1429805bx, IExtraInfo, IDSLTetrisProvider, InterfaceC1625206Hv, ByteXGenericLifecycleObserver {
    public InterfaceC1622506Gu b;
    public LayerContext c;
    public InterfaceC1634206Lh d;
    public C068G e;
    public C067P f;
    public View h;
    public Map<String, String> i;
    public ITetrisDSLComponent j;
    public ElementType n;
    public final List<Element<?>> a = new ArrayList();
    public final LifecycleRegistry g = new LifecycleRegistry(this);
    public final HashMap<String, Function1<ViewGroup, Unit>> k = new HashMap<>();
    public final PropertyOwner<Integer> l = new PropertyOwner<>(1);

    /* renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f5750m = new CompositeDisposable();

    public abstract View LJJIIZ(C1699506eM c1699506eM);

    public abstract void LJJIJLIJ();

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

    public final ITetrisDSLComponent getDslComponentHelper() {
        return this.j;
    }

    @Override // X.InterfaceC1625206Hv
    public final ElementType getElementType() {
        return this.n;
    }

    @Override // com.bytedance.android.live.core.tetris.template.IExtraInfo
    public Map<String, String> getExtraInfo() {
        return this.i;
    }

    @Override // X.InterfaceC1429805bx
    public final Lifecycle getLifecycleCompat() {
        return this.g;
    }

    public final HashMap<String, Function1<ViewGroup, Unit>> getOnViewCreatedCallMap() {
        return this.k;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.IDSLContainerProvider
    public HashMap<String, Function1<ViewGroup, Unit>> getOnViewCreatedMap() {
        return this.k;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.IDSLTetrisProvider
    public Map<String, String> getTetrisExtraInfo() {
        return this.i;
    }

    @Override // X.InterfaceC1625206Hv
    public final LayerContext getComponentContext() {
        return LJJIJIIJI();
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        this.g.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        this.g.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart() {
        this.g.handleLifecycleEvent(Lifecycle.Event.ON_START);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        this.g.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
    }

    public final LayerContext LJJIJIIJI() {
        LayerContext layerContext = this.c;
        if (layerContext != null) {
            return layerContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("layerContext");
        return null;
    }

    public final View LJJIJIIJIL() {
        View view = this.h;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tetrisView");
        return null;
    }

    public final InterfaceC1622506Gu getElementFactory$tetris_release() {
        InterfaceC1622506Gu interfaceC1622506Gu = this.b;
        if (interfaceC1622506Gu != null) {
            return interfaceC1622506Gu;
        }
        Intrinsics.throwUninitializedPropertyAccessException("elementFactory");
        return null;
    }

    public final InterfaceC1634206Lh getElementGroup$tetris_release() {
        InterfaceC1634206Lh interfaceC1634206Lh = this.d;
        if (interfaceC1634206Lh != null) {
            return interfaceC1634206Lh;
        }
        Intrinsics.throwUninitializedPropertyAccessException("elementGroup");
        return null;
    }

    public final C067P getProcessChains$tetris_release() {
        C067P c067p = this.f;
        if (c067p != null) {
            return c067p;
        }
        Intrinsics.throwUninitializedPropertyAccessException("processChains");
        return null;
    }

    public final C068G getVmProvider$tetris_release() {
        C068G c068g = this.e;
        if (c068g != null) {
            return c068g;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vmProvider");
        return null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.g.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        this.i = null;
        ITetrisDSLComponent iTetrisDSLComponent = this.j;
        if (iTetrisDSLComponent != null) {
            iTetrisDSLComponent.release();
        }
        this.f5750m.clear();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        this.g.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        RxUtilKt.LIZIZ(C0PBC.LIZJ(this.l).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, (Tetris) 81), 35)), this.f5750m);
    }

    public final void LJJIJ() {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            Element<?> element = (Element) it.next();
            getElementGroup$tetris_release().LIZ(element);
            getLifecycle().removeObserver(element);
            element.LJ();
        }
        int i = C1909807Th.LIZ[getLifecycle().getCurrentState().ordinal()];
        if (i != 3) {
            if (i != 4) {
                if (i == 5) {
                    onPause();
                    onStop();
                    onDestroy();
                }
            } else {
                onStop();
                onDestroy();
            }
        } else {
            onDestroy();
        }
        ((ArrayList) this.a).clear();
    }

    public final void setDslComponentHelper(ITetrisDSLComponent iTetrisDSLComponent) {
        this.j = iTetrisDSLComponent;
    }

    @Override // X.InterfaceC1625206Hv
    public final void setElementType(ElementType elementType) {
        this.n = elementType;
    }

    @Override // X.InterfaceC1625206Hv
    public final void setComponentContext(LayerContext layerContext) {
        if (layerContext != null) {
            this.c = layerContext;
        }
    }

    public final void setElementFactory$tetris_release(InterfaceC1622506Gu interfaceC1622506Gu) {
        Intrinsics.checkNotNullParameter(interfaceC1622506Gu, "<set-?>");
        this.b = interfaceC1622506Gu;
    }

    public final void setElementGroup$tetris_release(InterfaceC1634206Lh interfaceC1634206Lh) {
        Intrinsics.checkNotNullParameter(interfaceC1634206Lh, "<set-?>");
        this.d = interfaceC1634206Lh;
    }

    public final void setProcessChains$tetris_release(C067P c067p) {
        Intrinsics.checkNotNullParameter(c067p, "<set-?>");
        this.f = c067p;
    }

    public final void setVmProvider$tetris_release(C068G c068g) {
        Intrinsics.checkNotNullParameter(c068g, "<set-?>");
        this.e = c068g;
    }

    public final <T extends ViewModel> T LJJIJIL(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) getVmProvider$tetris_release().getViewModel(clazz);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.IDSLContainerProvider
    public void setAllViewCreatedStatus(int i) {
        this.l.LIZJ(Integer.valueOf(i));
    }

    @Override // com.bytedance.android.live.core.tetris.template.IExtraInfo
    public void setExtraInfo(Map<String, String> map) {
        Map<String, String> map2 = this.i;
        if (map2 == null) {
            this.i = map;
        } else {
            if (map == null) {
                return;
            }
            map2.putAll(map);
        }
    }

    public void LJJIIZI(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        ((ArrayList) this.a).remove(element);
        getElementGroup$tetris_release().LIZIZ(element);
        element.LJ();
    }

    public final Element LJJIIJ(C06LK elementAttribute) {
        Intrinsics.checkNotNullParameter(elementAttribute, "elementAttribute");
        Element<?> elementLIZ = getElementFactory$tetris_release().LIZ(ElementType.LIZJ, elementAttribute);
        if (elementLIZ instanceof C06LM) {
            ((ArrayList) this.a).add(elementLIZ);
            getLifecycle().addObserver(elementLIZ);
            getElementGroup$tetris_release().LIZIZ(elementLIZ);
            return elementLIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(elementAttribute);
        sb.append(" should be defined for ServiceElement.");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.IDSLTetrisProvider
    public Element<?> attachDescriptor(Descriptor<LayerContext> descriptor, ViewGroup container) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(container, "container");
        Element<?> elementLIZ = getElementFactory$tetris_release().LIZ(descriptor.LJIILLIIL(LJJIJIIJI()), (InterfaceC16002068f) descriptor);
        LJJIJL(elementLIZ, container);
        return elementLIZ;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.IDSLTetrisProvider
    public Element<?> attachElement(IElementConfig<LayerContext> config, ViewGroup container) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(container, "container");
        Element<?> elementLIZ = getElementFactory$tetris_release().LIZ(config.elementType(LJJIJIIJI()), config.getElementAttribute());
        ((ArrayList) this.a).add(elementLIZ);
        Map<String, String> extraInfo = config.getExtraInfo();
        if (extraInfo != null) {
            elementLIZ.setExtraInfo(extraInfo);
        }
        LJJIJL(elementLIZ, container);
        return elementLIZ;
    }

    public final Element LJJIIJZLJL(C06LK elementAttribute, ViewGroup elementView) {
        Intrinsics.checkNotNullParameter(elementAttribute, "elementAttribute");
        Intrinsics.checkNotNullParameter(elementView, "elementView");
        Element<?> elementLIZ = getElementFactory$tetris_release().LIZ(ElementType.LIZJ, elementAttribute);
        ((ArrayList) this.a).add(elementLIZ);
        Map<String, String> extraInfo = getExtraInfo();
        if (extraInfo != null) {
            elementLIZ.setExtraInfo(extraInfo);
        }
        if (elementLIZ.b) {
            View viewLIZLLL = elementLIZ.LIZLLL(LJJIJIIJI().LIZ, elementView);
            if (viewLIZLLL != null) {
                elementView.addView(viewLIZLLL);
                elementView = viewLIZLLL;
            } else {
                throw new IllegalStateException("buildView here shouldn't be null.");
            }
        }
        elementLIZ.c = elementView;
        getLifecycle().addObserver(elementLIZ);
        getElementGroup$tetris_release().LIZIZ(elementLIZ);
        return elementLIZ;
    }

    public final void LJJIJL(Element<?> element, ViewGroup viewGroup) {
        View viewLIZLLL = element.LIZLLL(LJJIJIIJI().LIZ, viewGroup);
        if (viewLIZLLL != null) {
            if (viewLIZLLL.getId() == -1) {
                viewLIZLLL.setId(ViewCompat.generateViewId());
                SceneContextHookUtil.setViewInvokePoint(viewLIZLLL, "com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris.loadElement()");
            }
            viewGroup.addView(viewLIZLLL);
            element.c = viewLIZLLL;
            getLifecycle().addObserver(element);
            getElementGroup$tetris_release().LIZIZ(element);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dsl template element added, func_id = ");
            sb.append(element.e.getTag());
            TemplateLogger.log(StringBuilderCache.release(sb));
            return;
        }
        throw new IllegalStateException("buildView here shouldn't be null.");
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.IDSLTetrisProvider
    public void loadWidget(Class<? extends Widget> widgetClass, ViewGroup elementView, boolean z, Object[] objArr, boolean z2) {
        Intrinsics.checkNotNullParameter(widgetClass, "widgetClass");
        Intrinsics.checkNotNullParameter(elementView, "elementView");
        C06LL c06ll = new C06LL(z, z2, widgetClass);
        if (objArr != null) {
            c06ll.LIZJ(objArr);
        }
        LJJIIJZLJL(c06ll, elementView);
    }
}
