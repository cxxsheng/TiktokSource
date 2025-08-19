package com.bytedance.android.live.core.tetris.layer.view;

import X.AbstractC1555705wG;
import X.AbstractC15943065y;
import X.AbstractC16046069x;
import X.C069L;
import X.C06LZ;
import X.C06MG;
import X.C1528405rr;
import X.C1631206Kd;
import X.C1632506Kq;
import X.C1633106Kw;
import X.InterfaceC1429805bx;
import X.InterfaceC1564405xf;
import X.InterfaceC1566005xv;
import X.InterfaceC16039069q;
import X.InterfaceC1631406Kf;
import X.InterfaceC1632306Ko;
import X.InterfaceC1633206Kx;
import Y.AComparatorS57S0000000_3;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.core.cmc.CMCIdentifyGen;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.componentx.schedule.BatchTogetherConditionManager;
import com.bytedance.android.live.core.tetris.componentx.schedule.ComponentLoadStrategyInfo;
import com.bytedance.android.live.core.tetris.componentx.schedule.ComponentSchedulingManager;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate;
import com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.element.ElementBuilderMap;
import com.bytedance.android.live.core.tetris.layer.core.engine.ServiceLayerEngine;
import com.bytedance.android.live.core.tetris.layer.core.engine.ViewLayerEngine;
import com.bytedance.android.live.core.tetris.layer.core.layout.LayoutManager;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.LayerConfig;
import com.bytedance.android.live.core.tetris.layer.view.LayerManager;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.api.WidgetService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LayerManager implements InterfaceC1429805bx, InterfaceC1632306Ko, InterfaceC1564405xf, ByteXGenericLifecycleObserver {
    public final FrameLayout a;
    public final LifecycleOwner b;
    public final Lazy c;
    public final Lazy d;
    public ServiceLayerEngine e;
    public ViewLayerEngine f;
    public final List<InterfaceC1633206Kx> g;
    public LayerConfig h;
    public boolean i;
    public final Context j;
    public final LifecycleRegistry k;
    public DataCenter l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f5752m;

    @Override // X.InterfaceC1564405xf
    public final void CA0(BatchTogetherConditionManager.BatchLoadConditionType batchLoadConditionType) {
    }

    @Override // X.InterfaceC1564405xf
    public final void MM0(C1528405rr conditionConfig, ComponentSchedulingManager.ScenInfo scene, Map<LayerType, LayerDescriptorList> descriptorList, LayerContext layerContext, ComponentLoadStrategyInfo componentLoadStrategyInfo, C06MG c06mg) {
        Intrinsics.checkNotNullParameter(conditionConfig, "conditionConfig");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(descriptorList, "descriptorList");
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
    }

    @Override // X.InterfaceC1564405xf
    public final C069L config() {
        return null;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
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

    @Override // X.InterfaceC1564405xf
    public final void sf(List<? extends ElementType> refreshFreeComponents, Map<LayerType, List<ElementType>> map) {
        Intrinsics.checkNotNullParameter(refreshFreeComponents, "refreshFreeComponents");
    }

    @Override // X.InterfaceC1429805bx
    public final Lifecycle getLifecycleCompat() {
        return this.k;
    }

    @Override // X.InterfaceC1564405xf
    public final void release() {
        onDestroy();
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        this.k.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        this.k.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
        this.k.handleLifecycleEvent(Lifecycle.Event.ON_START);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        if (this.k.getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        this.k.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        if (this.k.getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        this.k.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        if (this.k.getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        this.e = null;
        ViewLayerEngine viewLayerEngine = this.f;
        if (viewLayerEngine != null) {
            viewLayerEngine.LJIIIIZZ = null;
        }
        this.f = null;
        this.l = null;
        ((ArrayList) this.g).clear();
        this.k.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
    }

    @Override // X.InterfaceC1564405xf
    public final void Mm0(LayerDescriptorList descriptorList) {
        Intrinsics.checkNotNullParameter(descriptorList, "descriptorList");
        D4(descriptorList, true, true, false);
    }

    @Override // X.InterfaceC1564405xf
    public final Element<?> Wg(ElementType elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        Iterator<InterfaceC1633206Kx> it = this.g.iterator();
        while (it.hasNext()) {
            Element<?> elementWg = it.next().Wg(elementType);
            if (elementWg != null) {
                return elementWg;
            }
        }
        return null;
    }

    @Override // X.InterfaceC1564405xf
    public final void Ha1(ElementType elementType) {
        Object next;
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        Iterator it = ((ArrayList) this.g).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((InterfaceC1633206Kx) next).Wg(elementType) != null) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC1633206Kx interfaceC1633206Kx = (InterfaceC1633206Kx) next;
        if (interfaceC1633206Kx != null) {
            if (interfaceC1633206Kx instanceof C1633106Kw) {
                if (this.e != null) {
                    C1633106Kw layer = (C1633106Kw) interfaceC1633206Kx;
                    Intrinsics.checkNotNullParameter(layer, "layer");
                    layer.c.removeElement$tetris_release(elementType);
                    return;
                }
                return;
            }
            if (!(interfaceC1633206Kx instanceof C1632506Kq) || this.f == null) {
                return;
            }
            C1632506Kq layer2 = (C1632506Kq) interfaceC1633206Kx;
            Intrinsics.checkNotNullParameter(layer2, "layer");
            layer2.I1(elementType);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(LayerDelegate<? extends InterfaceC1633206Kx, ? extends LayerContext> layerDelegate) {
        LayerConfig layerConfig = this.h;
        LayerConfig layerConfig2 = null;
        if (layerConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layerConfig");
            layerConfig = null;
        }
        layerDelegate.setVmProvider$tetris_release(layerConfig.LJIIJ);
        if (layerDelegate instanceof InterfaceC1631406Kf) {
            LayerConfig layerConfig3 = this.h;
            if (layerConfig3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layerConfig");
            } else {
                layerConfig2 = layerConfig3;
            }
            layerConfig2.LJFF().LIZ((InterfaceC1631406Kf) layerDelegate);
        }
        if (layerDelegate instanceof ViewLayerDelegate) {
            ViewLayerDelegate viewLayerDelegate = (ViewLayerDelegate) layerDelegate;
            viewLayerDelegate.setLayoutManager$tetris_release((LayoutManager) this.d.getValue());
            viewLayerDelegate.setElementLoader$tetris_release(this);
        }
        getLifecycle().addObserver(layerDelegate);
    }

    @Override // X.InterfaceC1632306Ko
    public final void Fi(LayerDescriptor<? extends LayerContext> layerDescriptor) {
        Object next;
        Intrinsics.checkNotNullParameter(layerDescriptor, "layerDescriptor");
        Context context = this.j;
        LayerConfig layerConfig = this.h;
        LayerConfig layerConfig2 = null;
        if (layerConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layerConfig");
            layerConfig = null;
        }
        LayerContext layerContext = layerConfig.LJ();
        LayerConfig layerConfig3 = this.h;
        if (layerConfig3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layerConfig");
            layerConfig3 = null;
        }
        InterfaceC1566005xv<LayerContext> layerDelegateConfig = layerConfig3.LIZ;
        if (layerDelegateConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layerDelegateConfig");
            layerDelegateConfig = null;
        }
        List<InterfaceC1633206Kx> layers = this.g;
        LayerConfig layerConfig4 = this.h;
        if (layerConfig4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layerConfig");
            layerConfig4 = null;
        }
        AbstractC1555705wG<LayerContext> abstractC1555705wG = layerConfig4.LJFF;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(layerDelegateConfig, "layerDelegateConfig");
        Intrinsics.checkNotNullParameter(layers, "layers");
        if (layerDescriptor.innerCanLoad(layerContext)) {
            if (abstractC1555705wG != null && abstractC1555705wG.LIZ(layerDescriptor.LJIILLIIL(layerContext), layerContext)) {
                return;
            }
            LayerIndex layerIndexLJIIZILJ = layerDescriptor.LJIIZILJ(layerContext);
            ArrayList arrayList = (ArrayList) layers;
            Iterator it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((InterfaceC1633206Kx) next).getLayerIndex() == layerIndexLJIIZILJ) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InterfaceC1633206Kx c1632506Kq = (InterfaceC1633206Kx) next;
            if (c1632506Kq == null) {
                Class<? extends LayerDelegate<? extends InterfaceC1633206Kx, ? extends LayerContext>> clsLIZ = layerDelegateConfig.LIZ(layerIndexLJIIZILJ, layerContext);
                if (layerIndexLJIIZILJ == LayerIndex.INDEX_SERVICE) {
                    c1632506Kq = new C1633106Kw(LayerType.LIZJ, layerIndexLJIIZILJ, layerContext, clsLIZ);
                } else {
                    c1632506Kq = new C1632506Kq(LayerType.LIZJ, layerIndexLJIIZILJ, layerContext, context, clsLIZ);
                }
                arrayList.add(c1632506Kq);
            }
            c1632506Kq.LJLJI(layerDescriptor);
            if (arrayList.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS57S0000000_3(17));
            }
            LIZ(c1632506Kq.getLayerDelegate());
            if (c1632506Kq instanceof C1633106Kw) {
                ServiceLayerEngine serviceLayerEngine = this.e;
                if (serviceLayerEngine == null) {
                    return;
                }
                C1633106Kw c1633106Kw = (C1633106Kw) c1632506Kq;
                LayerConfig layerConfig5 = this.h;
                if (layerConfig5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layerConfig");
                } else {
                    layerConfig2 = layerConfig5;
                }
                serviceLayerEngine.LIZ(c1633106Kw, layerDescriptor, layerConfig2.LJ());
                return;
            }
            if (!(c1632506Kq instanceof C1632506Kq)) {
                return;
            }
            C1632506Kq c1632506Kq2 = (C1632506Kq) c1632506Kq;
            c1632506Kq2.setLayoutListener$tetris_release((C06LZ) this.c.getValue());
            c1632506Kq2.setGlobalElementCenter$tetris_release((C06LZ) this.c.getValue());
            ViewLayerEngine viewLayerEngine = this.f;
            if (viewLayerEngine == null) {
                return;
            }
            LayerConfig layerConfig6 = this.h;
            if (layerConfig6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layerConfig");
            } else {
                layerConfig2 = layerConfig6;
            }
            LayerContext layerContext2 = layerConfig2.LJ();
            Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
            if (c1632506Kq2.Wg(layerDescriptor.LJIILLIIL(layerContext2)) != null) {
                return;
            }
            if (viewLayerEngine.LIZJ.indexOfChild(c1632506Kq2) == -1) {
                viewLayerEngine.LIZJ.addView(c1632506Kq2, viewLayerEngine.LIZIZ(c1632506Kq2), new FrameLayout.LayoutParams(-1, -1));
            }
            Element<?> elementLIZ = viewLayerEngine.LIZ(c1632506Kq2, layerDescriptor, layerContext2);
            c1632506Kq2.D1(elementLIZ);
            c1632506Kq2.H1(layerContext2);
            View view = elementLIZ.c;
            if (view != null && view.getParent() == null) {
                ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
                if (((Boolean) viewLayerEngine.LJII.getValue()).booleanValue()) {
                    c1632506Kq2.addView(elementLIZ.c, layoutParams);
                } else if (layerDescriptor.LIZ <= c1632506Kq2.getChildCount()) {
                    c1632506Kq2.addView(elementLIZ.c, layerDescriptor.LIZ, layoutParams);
                }
            }
            viewLayerEngine.LIZ.LIZJ(c1632506Kq2, viewLayerEngine.LJ.LJ());
            c1632506Kq2.E1(elementLIZ);
        }
    }

    @Override // X.InterfaceC1564405xf
    public final <T extends LayerDelegate<? extends InterfaceC1633206Kx, ? extends LayerContext>> T kj(LayerType layerType, LayerIndex layerIndex) {
        InterfaceC1633206Kx next;
        Intrinsics.checkNotNullParameter(layerType, "layerType");
        Intrinsics.checkNotNullParameter(layerIndex, "layerIndex");
        Iterator<InterfaceC1633206Kx> it = this.g.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.getLayerIndex() == layerIndex) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC1633206Kx interfaceC1633206Kx = next;
        if (interfaceC1633206Kx == null) {
            return null;
        }
        return (T) interfaceC1633206Kx.getLayerDelegate();
    }

    public LayerManager(FrameLayout masterView, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(masterView, "masterView");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = masterView;
        this.b = lifecycleOwner;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(26));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 37));
        this.g = new ArrayList();
        masterView.setClipChildren(false);
        masterView.setClipToPadding(false);
        Context context = masterView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.j = context;
        this.k = new LifecycleRegistry(this);
        lifecycleOwner.getLifecycle().addObserver(this);
        this.f5752m = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(25));
    }

    public final void LIZIZ(LayerConfig layerConfig, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(layerConfig, "layerConfig");
        if (this.i) {
            return;
        }
        this.h = layerConfig;
        this.l = dataCenter;
        ElementBuilderMap elementBuilderMap = layerConfig.LIZIZ;
        if (elementBuilderMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("elementBuilderMap");
            elementBuilderMap = null;
        }
        this.e = new ServiceLayerEngine(elementBuilderMap, layerConfig.LJ(), layerConfig);
        LayoutManager layoutManager = (LayoutManager) this.d.getValue();
        ElementBuilderMap elementBuilderMap2 = layerConfig.LIZIZ;
        if (elementBuilderMap2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("elementBuilderMap");
            elementBuilderMap2 = null;
        }
        ViewLayerEngine viewLayerEngine = new ViewLayerEngine(layoutManager, elementBuilderMap2, this.a, layerConfig.LJ(), layerConfig);
        this.f = viewLayerEngine;
        viewLayerEngine.LJIIIIZZ = dataCenter;
        this.i = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17, types: [X.06Kx] */
    /* JADX WARN: Type inference failed for: r1v23, types: [X.06Kw] */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r2v15, types: [T extends com.bytedance.android.live.core.tetris.layer.LayerContext, com.bytedance.android.live.core.tetris.layer.LayerContext, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r30v0, types: [com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList, java.lang.Object, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v6, types: [com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, java.lang.Object] */
    @Override // X.InterfaceC1564405xf
    public final void D4(LayerDescriptorList descriptorList, boolean z, boolean z2, boolean z3) {
        boolean z4;
        LinkedHashMap linkedHashMap;
        List<ElementType> listLIZ;
        ?? r1;
        Set<Map.Entry> setEntrySet;
        C1632506Kq c1633106Kw;
        Intrinsics.checkNotNullParameter(descriptorList, "descriptorList");
        ArrayList arrayList = new ArrayList();
        Iterator it = descriptorList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (WidgetService.getInstance().isLayerLoaded(next.getClass().getCanonicalName())) {
                arrayList.add(next);
            }
        }
        if (arrayList.size() != 0) {
            descriptorList.removeAll(arrayList);
        }
        LayerConfig layerConfig = this.h;
        if (layerConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layerConfig");
            layerConfig = null;
        }
        C1631206Kd c1631206KdLJFF = layerConfig.LJFF();
        LayerConfig layerConfig2 = this.h;
        if (layerConfig2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layerConfig");
            layerConfig2 = null;
        }
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) layerConfig2.LJI;
        for (AbstractC16046069x abstractC16046069x : linkedHashMap2.values()) {
            LayerConfig layerConfig3 = this.h;
            if (layerConfig3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layerConfig");
                layerConfig3 = null;
            }
            ?? LJ = layerConfig3.LJ();
            abstractC16046069x.getClass();
            Intrinsics.checkNotNullParameter(LJ, "<set-?>");
            abstractC16046069x.LIZ = LJ;
        }
        LayerConfig layerConfig4 = this.h;
        if (layerConfig4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layerConfig");
            layerConfig4 = null;
        }
        AbstractC15943065y<LayerContext> abstractC15943065y = layerConfig4.LJ;
        LayerConfig layerConfig5 = this.h;
        if (layerConfig5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layerConfig");
            layerConfig5 = null;
        }
        LayerContext layerContext = layerConfig5.LJ();
        Context context = this.j;
        LayerConfig layerConfig6 = this.h;
        if (layerConfig6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layerConfig");
            layerConfig6 = null;
        }
        InterfaceC1566005xv<LayerContext> layerDelegateConfig = layerConfig6.LIZ;
        if (layerDelegateConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layerDelegateConfig");
            layerDelegateConfig = null;
        }
        List<InterfaceC1633206Kx> layers = this.g;
        LayerConfig layerConfig7 = this.h;
        if (layerConfig7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layerConfig");
            layerConfig7 = null;
        }
        Map<LayerIndex, Integer> map = layerConfig7.LJIIIIZZ;
        LayerConfig layerConfig8 = this.h;
        if (layerConfig8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layerConfig");
            layerConfig8 = null;
        }
        AbstractC1555705wG<LayerContext> abstractC1555705wG = layerConfig8.LJFF;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layerDelegateConfig, "layerDelegateConfig");
        Intrinsics.checkNotNullParameter(layers, "layers");
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        ArrayList arrayList2 = (ArrayList) layers;
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            InterfaceC1633206Kx interfaceC1633206Kx = (InterfaceC1633206Kx) it2.next();
            linkedHashMap3.put(interfaceC1633206Kx.getLayerIndex(), interfaceC1633206Kx);
        }
        if (!linkedHashMap2.isEmpty()) {
            z4 = true;
            linkedHashMap = new LinkedHashMap();
        } else {
            z4 = false;
            linkedHashMap = null;
        }
        if (abstractC15943065y != null) {
            listLIZ = abstractC15943065y.LIZ(layerContext);
        } else {
            listLIZ = null;
        }
        Iterator it3 = descriptorList.iterator();
        while (it3.hasNext()) {
            ?? r4 = (LayerDescriptor) it3.next();
            Intrinsics.checkNotNull(r4, "null cannot be cast to non-null type com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor<com.bytedance.android.live.core.tetris.layer.LayerContext>");
            ElementType elementTypeLJIILLIIL = r4.LJIILLIIL(layerContext);
            if (listLIZ == null || listLIZ.contains(elementTypeLJIILLIIL)) {
                if (r4.innerCanLoad(layerContext) && (abstractC1555705wG == null || !abstractC1555705wG.LIZ(elementTypeLJIILLIIL, layerContext))) {
                    Intrinsics.checkNotNullExpressionValue(r4.getClass().getSimpleName(), "getSimpleName(...)");
                    LayerIndex layerIndexLJIIZILJ = r4.LJIIZILJ(layerContext);
                    if (!linkedHashMap3.containsKey(layerIndexLJIIZILJ)) {
                        Class<? extends LayerDelegate<? extends InterfaceC1633206Kx, ? extends LayerContext>> clsLIZ = layerDelegateConfig.LIZ(layerIndexLJIIZILJ, layerContext);
                        if (layerIndexLJIIZILJ == LayerIndex.INDEX_SERVICE) {
                            c1633106Kw = new C1633106Kw(LayerType.LIZJ, layerIndexLJIIZILJ, layerContext, clsLIZ);
                        } else {
                            C1632506Kq c1632506Kq = c1632506Kq;
                            context = context;
                            C1632506Kq c1632506Kq2 = new C1632506Kq(LayerType.LIZJ, layerIndexLJIIZILJ, layerContext, context, clsLIZ);
                            c1633106Kw = c1632506Kq;
                            if (map != null) {
                                Integer num = map.get(layerIndexLJIIZILJ);
                                c1633106Kw = c1632506Kq;
                                if (num != null) {
                                    int iIntValue = num.intValue();
                                    c1633106Kw = c1632506Kq;
                                    if (iIntValue > 0) {
                                        c1632506Kq.setId(iIntValue);
                                        SceneContextHookUtil.setViewInvokePoint(c1632506Kq, "com.bytedance.android.live.core.tetris.layer.core.factory.LayerFactory.createLayer()");
                                        c1633106Kw = c1632506Kq;
                                    }
                                }
                            }
                        }
                        linkedHashMap3.put(layerIndexLJIIZILJ, c1633106Kw);
                        r1 = c1633106Kw;
                    } else {
                        Object obj = linkedHashMap3.get(layerIndexLJIIZILJ);
                        Intrinsics.checkNotNull(obj);
                        r1 = (InterfaceC1633206Kx) obj;
                    }
                    if (z4 && (r4 instanceof InterfaceC16039069q)) {
                        InterfaceC16039069q interfaceC16039069q = (InterfaceC16039069q) r4;
                        if (interfaceC16039069q.LJI(layerContext) && (setEntrySet = linkedHashMap2.entrySet()) != null) {
                            boolean z5 = false;
                            for (Map.Entry entry : setEntrySet) {
                                if (((Class) entry.getKey()).isAssignableFrom(interfaceC16039069q.getClass())) {
                                    if (linkedHashMap != null) {
                                        Object key = entry.getKey();
                                        Object arrayList3 = linkedHashMap.get(key);
                                        if (arrayList3 == null) {
                                            arrayList3 = new ArrayList();
                                            linkedHashMap.put(key, arrayList3);
                                        }
                                        ArrayList arrayList4 = (ArrayList) arrayList3;
                                        if (arrayList4 != null) {
                                            arrayList4.add(interfaceC16039069q);
                                        }
                                    }
                                    z5 = true;
                                }
                            }
                            if (z5) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(elementTypeLJIILLIIL);
                                sb.append(" should be pending.");
                                ALogger.i("Layer", StringBuilderCache.release(sb));
                            }
                        }
                    }
                    r1.LJLJI(r4);
                }
            }
        }
        for (Object obj2 : linkedHashMap3.values()) {
            if (!arrayList2.contains(obj2)) {
                arrayList2.add(obj2);
            }
        }
        if (z && arrayList2.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList2, new AComparatorS57S0000000_3(16));
        }
        if (linkedHashMap != null) {
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                Object key2 = entry2.getKey();
                ArrayList arrayList5 = (ArrayList) entry2.getValue();
                AbstractC16046069x abstractC16046069x2 = (AbstractC16046069x) linkedHashMap2.get(key2);
                if (abstractC16046069x2 != null) {
                    Intrinsics.checkNotNull(arrayList5, "null cannot be cast to non-null type java.util.ArrayList<com.bytedance.android.live.core.tetris.layer.core.pending.PendingFlag<com.bytedance.android.live.core.tetris.layer.LayerContext>>");
                    abstractC16046069x2.LIZ(arrayList5);
                }
            }
        }
        Iterator it4 = ((ArrayList) this.g).iterator();
        while (it4.hasNext()) {
            final InterfaceC1633206Kx interfaceC1633206Kx2 = (InterfaceC1633206Kx) it4.next();
            LIZ(interfaceC1633206Kx2.getLayerDelegate());
            if (interfaceC1633206Kx2 instanceof C1633106Kw) {
                if (((Boolean) this.f5752m.getValue()).booleanValue() && z2) {
                    GlobalHandler.insertFrontQueue(CMCIdentifyGen.genRoomIdentify(this.l), new Runnable() { // from class: X.06L3
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            LayerManager layerManager = this.a;
                            ServiceLayerEngine serviceLayerEngine = layerManager.e;
                            if (serviceLayerEngine != null) {
                                InterfaceC1633206Kx interfaceC1633206Kx3 = interfaceC1633206Kx2;
                                LayerConfig layerConfig9 = layerManager.h;
                                if (layerConfig9 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("layerConfig");
                                    layerConfig9 = null;
                                }
                                serviceLayerEngine.LIZIZ(interfaceC1633206Kx3, layerConfig9.LJ(), true);
                            }
                        }
                    });
                } else {
                    ServiceLayerEngine serviceLayerEngine = this.e;
                    if (serviceLayerEngine != null) {
                        C1633106Kw c1633106Kw2 = (C1633106Kw) interfaceC1633206Kx2;
                        LayerConfig layerConfig9 = this.h;
                        if (layerConfig9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("layerConfig");
                            layerConfig9 = null;
                        }
                        serviceLayerEngine.LIZJ(c1633106Kw2, layerConfig9.LJ());
                    }
                }
            } else if (interfaceC1633206Kx2 instanceof C1632506Kq) {
                C1632506Kq c1632506Kq3 = (C1632506Kq) interfaceC1633206Kx2;
                c1632506Kq3.setLayoutListener$tetris_release((C06LZ) this.c.getValue());
                c1632506Kq3.setGlobalElementCenter$tetris_release((C06LZ) this.c.getValue());
                if (((Boolean) this.f5752m.getValue()).booleanValue() && z2) {
                    GlobalHandler.insertFrontQueue(CMCIdentifyGen.genRoomIdentify(this.l), new Runnable() { // from class: X.06L4
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            LayerManager layerManager = this.a;
                            ViewLayerEngine viewLayerEngine = layerManager.f;
                            if (viewLayerEngine != null) {
                                InterfaceC1633206Kx interfaceC1633206Kx3 = interfaceC1633206Kx2;
                                LayerConfig layerConfig10 = layerManager.h;
                                if (layerConfig10 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("layerConfig");
                                    layerConfig10 = null;
                                }
                                viewLayerEngine.LIZJ(interfaceC1633206Kx3, layerConfig10.LJ(), true);
                            }
                        }
                    });
                } else {
                    ViewLayerEngine viewLayerEngine = this.f;
                    if (viewLayerEngine != null) {
                        LayerConfig layerConfig10 = this.h;
                        if (layerConfig10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("layerConfig");
                            layerConfig10 = null;
                        }
                        viewLayerEngine.LIZJ(c1632506Kq3, layerConfig10.LJ(), z2);
                    }
                }
            }
        }
        getLifecycle().addObserver(c1631206KdLJFF);
    }
}
