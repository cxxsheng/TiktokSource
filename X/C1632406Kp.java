package X;

import X.C06LT;
import Y.AComparatorS57S0000000_3;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.ComponentManagerABHelper;
import com.bytedance.android.live.core.tetris.componentx.component.ComponentCenter;
import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.componentx.schedule.BatchTogetherConditionManager;
import com.bytedance.android.live.core.tetris.componentx.schedule.ComponentBatchBaseLoadState;
import com.bytedance.android.live.core.tetris.componentx.schedule.ComponentLoadStrategyInfo;
import com.bytedance.android.live.core.tetris.componentx.schedule.ComponentSchedulingManager;
import com.bytedance.android.live.core.tetris.componentx.schedule.InnerComponentListener;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate;
import com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.layout.LayoutManager;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.ies.sdk.widgets.api.WidgetService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Kp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1632406Kp implements InterfaceC1564405xf, InterfaceC1632306Ko, InterfaceC1429805bx, ByteXGenericLifecycleObserver {
    public final C069L a;
    public final String b;
    public final LinkedHashMap<C06L2, InterfaceC1633206Kx> c;
    public final C16040069r d;
    public final Lazy e;
    public final Lazy f;
    public ComponentCenter g;
    public ComponentSchedulingManager h;
    public InnerComponentListener i;
    public C1632806Kt j;
    public C1632606Kr k;
    public C1632706Ks l;

    /* renamed from: m, reason: collision with root package name */
    public final C1636906Mi f1199m;
    public final InterfaceC16043069u n;
    public int o;
    public final Lazy p;
    public final Lazy q;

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
    public final C069L config() {
        return this.a;
    }

    @Override // X.InterfaceC1429805bx
    public final Lifecycle getLifecycleCompat() {
        return this.f1199m;
    }

    @Override // X.InterfaceC1564405xf
    public final void release() {
        onDestroy();
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        this.f1199m.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        this.f1199m.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
        this.f1199m.handleLifecycleEvent(Lifecycle.Event.ON_START);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        if (this.f1199m.getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        this.f1199m.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        if (this.f1199m.getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        this.f1199m.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        InterfaceC16043069u interfaceC16043069u = this.n;
        String identifyId = this.a.getIdentifyId();
        Intrinsics.checkNotNullParameter(interfaceC16043069u, "<this>");
        Intrinsics.checkNotNullParameter(identifyId, "identifyId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(interfaceC16043069u.hashCode());
        sb.append("]destroy component manager, identifyId is [");
        sb.append(identifyId);
        sb.append(']');
        interfaceC16043069u.log(StringBuilderCache.release(sb));
        if (this.f1199m.getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        ComponentSchedulingManager componentSchedulingManager = this.h;
        if (componentSchedulingManager != null) {
            componentSchedulingManager.LJII();
        }
        this.h = null;
        ComponentCenter componentCenter = this.g;
        if (componentCenter != null) {
            componentCenter.LJII();
        }
        this.g = null;
        this.k = null;
        this.j = null;
        this.l = null;
        this.c.clear();
        this.f1199m.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
    }

    @Override // X.InterfaceC1564405xf
    public final void CA0(BatchTogetherConditionManager.BatchLoadConditionType batchLoadConditionType) {
        ComponentBatchBaseLoadState componentBatchBaseLoadState;
        ComponentSchedulingManager componentSchedulingManager = this.h;
        if (componentSchedulingManager != null && (componentBatchBaseLoadState = componentSchedulingManager.LJII) != null) {
            componentBatchBaseLoadState.LIZJ(batchLoadConditionType);
        }
    }

    @Override // X.InterfaceC1564405xf
    public final void Mm0(LayerDescriptorList descriptorList) {
        Intrinsics.checkNotNullParameter(descriptorList, "descriptorList");
        D4(descriptorList, true, true, false);
    }

    @Override // X.InterfaceC1564405xf
    public final void Ha1(ElementType elementType) {
        Object next;
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        ComponentCenter componentCenter = this.g;
        if (componentCenter != null) {
            componentCenter.LJIIJ(elementType);
        }
        Collection<InterfaceC1633206Kx> collectionValues = this.c.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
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
            LJFF(interfaceC1633206Kx, elementType);
        }
    }

    public final C06L2 LIZIZ(LayerDescriptor<LayerContext> layerDescriptor) {
        LayerType layerTypeLJIJJLI = layerDescriptor.LJIJJLI();
        LayerIndex layerIndexLJIIZILJ = layerDescriptor.LJIIZILJ(this.a.getComponentContext());
        int i = C1616706Eo.LIZ[layerIndexLJIIZILJ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return new C06L2(layerTypeLJIJJLI, layerIndexLJIIZILJ);
            }
            return new C06L2(layerTypeLJIJJLI, LayerIndex.INDEX_XML);
        }
        return new C06L2(LayerType.LIZJ, LayerIndex.INDEX_SERVICE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(LayerDelegate<? extends InterfaceC1633206Kx, ? extends LayerContext> layerDelegate) {
        layerDelegate.setVmProvider$tetris_release(this.a.LIZ().LIZIZ.LJIIJ);
        if (layerDelegate instanceof InterfaceC1631406Kf) {
            this.a.LIZ().LIZIZ().LIZ((InterfaceC1631406Kf) layerDelegate);
        }
        if (layerDelegate instanceof ViewLayerDelegate) {
            ViewLayerDelegate viewLayerDelegate = (ViewLayerDelegate) layerDelegate;
            viewLayerDelegate.setElementLoader$tetris_release(this);
            viewLayerDelegate.setLayoutManager$tetris_release((LayoutManager) this.f.getValue());
        }
        this.f1199m.addObserver(layerDelegate);
    }

    @Override // X.InterfaceC1564405xf
    public final Element<?> Wg(ElementType elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        Collection<InterfaceC1633206Kx> collectionValues = this.c.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            Element<?> elementWg = ((InterfaceC1633206Kx) it.next()).Wg(elementType);
            if (elementWg != null) {
                return elementWg;
            }
        }
        return null;
    }

    public C1632406Kp(C069J config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.b = "ComponentManager";
        this.c = new LinkedHashMap<>();
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(16));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 29));
        this.f = lazy;
        C1564605xh c1564605xh = config.LJIIIIZZ;
        this.n = c1564605xh;
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(14));
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(15));
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1636906Mi c1636906Mi = new C1636906Mi(this);
        this.f1199m = c1636906Mi;
        if (ComponentManagerABHelper.LIZLLL() && ComponentManagerABHelper.LIZJ()) {
            this.i = new InnerComponentListener();
        }
        this.g = new ComponentCenter(config, this.i);
        this.d = new C16040069r(config);
        C1621806Gn c1621806Gn = new C1621806Gn(config);
        InterfaceC1634606Ll interfaceC1634606Ll = config.LJFF.LIZ.LJ;
        this.k = new C1632606Kr(interfaceC1634606Ll, (LayoutManager) lazy.getValue(), c1621806Gn, this.g);
        this.j = new C1632806Kt(c1621806Gn, this.g);
        this.l = new C1632706Ks(interfaceC1634606Ll, c1621806Gn, this.g);
        config.LIZ.getLifecycle().addObserver(this);
        c1636906Mi.addObserver(config.LJI.LIZIZ());
        ComponentCenter componentCenter = this.g;
        if (componentCenter != null) {
            componentCenter.LJIIIIZZ();
        }
        String identifyId = config.LIZLLL;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(c1564605xh, "<this>");
        Intrinsics.checkNotNullParameter(identifyId, "identifyId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(c1564605xh.hashCode());
        sb.append("]create component manager, identifyId is [");
        sb.append(identifyId);
        sb.append("], cost time is ");
        sb.append(jCurrentTimeMillis2);
        c1564605xh.log(StringBuilderCache.release(sb));
    }

    public final InterfaceC1633206Kx LIZ(C06L2 c06l2) {
        Class<? extends LayerDelegate<? extends InterfaceC1633206Kx, ? extends LayerContext>> clsLIZ;
        InterfaceC1633206Kx c1633106Kw;
        Integer num;
        Context context = this.a.getContext();
        LayerContext componentContext = this.a.getComponentContext();
        LayerType layerType = c06l2.LIZ;
        LayerIndex layerIndex = c06l2.LIZIZ;
        InterfaceC1566005xv<LayerContext> interfaceC1566005xvLIZ = this.a.LIZIZ().LIZ();
        Class<? extends LayerDelegate<? extends InterfaceC1633206Kx, ? extends LayerContext>> cls = null;
        if (interfaceC1566005xvLIZ != null) {
            clsLIZ = interfaceC1566005xvLIZ.LIZ(layerIndex, componentContext);
        } else {
            clsLIZ = null;
        }
        int i = C1616706Eo.LIZ[layerIndex.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (clsLIZ != null) {
                    cls = clsLIZ;
                }
                c1633106Kw = new C1632506Kq(layerType, layerIndex, componentContext, context, cls);
            } else {
                if (clsLIZ != null) {
                    cls = clsLIZ;
                }
                c1633106Kw = new C1633006Kv(layerType, layerIndex, componentContext, context, cls);
            }
        } else {
            if (clsLIZ == null) {
                clsLIZ = null;
            }
            c1633106Kw = new C1633106Kw(layerType, layerIndex, componentContext, clsLIZ);
        }
        if (c1633106Kw instanceof C1632506Kq) {
            Map<LayerIndex, Integer> map = this.a.LIZIZ().LIZIZ.LJIIIIZZ;
            if (map != null && (num = map.get(layerIndex)) != null && num.intValue() > 0) {
                int iIntValue = num.intValue();
                ConstraintLayout constraintLayout = (ConstraintLayout) c1633106Kw;
                constraintLayout.setId(iIntValue);
                SceneContextHookUtil.setViewInvokePoint(constraintLayout, "com.bytedance.android.live.core.tetris.componentx.ComponentManager.createNewLayer()");
            }
            C1632506Kq c1632506Kq = (C1632506Kq) c1633106Kw;
            c1632506Kq.setLayoutListener$tetris_release((C06LZ) this.e.getValue());
            c1632506Kq.setGlobalElementCenter$tetris_release((C06LZ) this.e.getValue());
        }
        InterfaceC16043069u interfaceC16043069u = this.n;
        Intrinsics.checkNotNullParameter(interfaceC16043069u, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(interfaceC16043069u.hashCode());
        sb.append("]create new layer, layerType is ");
        sb.append(c1633106Kw.getLayerTypeV2());
        sb.append(", layerIndex is ");
        sb.append(c1633106Kw.getLayerIndex());
        sb.append(", layerClass is ");
        sb.append(c1633106Kw.getClass().getSimpleName());
        interfaceC16043069u.log(StringBuilderCache.release(sb));
        return c1633106Kw;
    }

    @Override // X.InterfaceC1564405xf, X.InterfaceC1632306Ko
    public final void Fi(LayerDescriptor<? extends LayerContext> layerDescriptor) {
        boolean z;
        C1632706Ks c1632706Ks;
        Pair<InterfaceC16039069q<LayerContext>, AbstractC16046069x<InterfaceC16039069q<LayerContext>, LayerContext>> pairLIZ;
        Intrinsics.checkNotNullParameter(layerDescriptor, "layerDescriptor");
        if (ComponentManagerABHelper.LIZ() && ComponentManagerABHelper.LJ().getEnableLoadElementFilter()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C16040069r c16040069r = this.d;
            c16040069r.getClass();
            ElementType elementTypeLJIILLIIL = layerDescriptor.LJIILLIIL(c16040069r.LJFF);
            c16040069r.LIZ.getClass();
            if (WidgetService.getInstance().isLayerLoaded(layerDescriptor.getClass().getCanonicalName())) {
                C16044069v.LIZ(c16040069r.LJI, elementTypeLJIILLIIL, c16040069r.LIZ.LIZ);
                return;
            }
            if (c16040069r.LIZIZ.LIZ(layerDescriptor)) {
                C16044069v.LIZ(c16040069r.LJI, elementTypeLJIILLIIL, c16040069r.LIZIZ.LIZLLL);
                return;
            }
            C16041069s c16041069s = c16040069r.LIZJ;
            c16041069s.getClass();
            if (true ^ layerDescriptor.innerCanLoad(c16041069s.LIZ)) {
                C16044069v.LIZ(c16040069r.LJI, elementTypeLJIILLIIL, c16040069r.LIZJ.LIZIZ);
                return;
            }
            C16038069p c16038069p = c16040069r.LJ;
            if (c16038069p != null && (pairLIZ = c16038069p.LIZ(layerDescriptor)) != null) {
                AbstractC16046069x<InterfaceC16039069q<LayerContext>, LayerContext> second = pairLIZ.getSecond();
                ArrayList arrayList = new ArrayList();
                arrayList.add(pairLIZ.getFirst());
                second.LIZ(arrayList);
                C16044069v.LIZ(c16040069r.LJI, elementTypeLJIILLIIL, c16040069r.LJ.LIZIZ);
                return;
            }
        }
        ComponentCenter componentCenter = this.g;
        if (componentCenter != null) {
            LayerDescriptorList layerDescriptorList = new LayerDescriptorList();
            layerDescriptorList.add(layerDescriptor);
            componentCenter.LJIIIZ(layerDescriptorList);
        }
        InterfaceC16043069u interfaceC16043069u = this.n;
        LayerContext layerContext = this.a.getComponentContext();
        Intrinsics.checkNotNullParameter(interfaceC16043069u, "<this>");
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(interfaceC16043069u.hashCode());
        sb.append("]load descriptor, element is ");
        sb.append(layerDescriptor.LJIILLIIL(layerContext));
        interfaceC16043069u.log(StringBuilderCache.release(sb));
        C06L2 c06l2LIZIZ = LIZIZ(layerDescriptor);
        LinkedHashMap<C06L2, InterfaceC1633206Kx> linkedHashMap = this.c;
        InterfaceC1633206Kx interfaceC1633206KxLIZ = linkedHashMap.get(c06l2LIZIZ);
        if (interfaceC1633206KxLIZ == null) {
            interfaceC1633206KxLIZ = LIZ(c06l2LIZIZ);
            LIZLLL(interfaceC1633206KxLIZ.getLayerDelegate());
            linkedHashMap.put(c06l2LIZIZ, interfaceC1633206KxLIZ);
        }
        InterfaceC1633206Kx interfaceC1633206Kx = interfaceC1633206KxLIZ;
        interfaceC1633206Kx.LJLJI(layerDescriptor);
        LayerContext layerContext2 = this.a.getComponentContext();
        InterfaceC16043069u interfaceC16043069u2 = this.n;
        Intrinsics.checkNotNullParameter(interfaceC16043069u2, "<this>");
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('[');
        sb2.append(interfaceC16043069u2.hashCode());
        sb2.append("]load layer element, layerType is ");
        sb2.append(interfaceC1633206Kx.getLayerTypeV2());
        sb2.append(", layerIndex is ");
        sb2.append(interfaceC1633206Kx.getLayerIndex());
        sb2.append(", element is ");
        sb2.append(layerDescriptor.LJIILLIIL(layerContext2));
        interfaceC16043069u2.log(StringBuilderCache.release(sb2));
        if (interfaceC1633206Kx instanceof C1633106Kw) {
            C1632806Kt c1632806Kt = this.j;
            if (c1632806Kt != null) {
                c1632806Kt.LIZ((C1633106Kw) interfaceC1633206Kx, layerDescriptor, layerContext2);
                return;
            }
            return;
        }
        if (interfaceC1633206Kx instanceof C1632506Kq) {
            C1632606Kr c1632606Kr = this.k;
            if (c1632606Kr == null) {
                return;
            }
            C1632506Kq layer = (C1632506Kq) interfaceC1633206Kx;
            Intrinsics.checkNotNullParameter(layer, "layer");
            if (layer.Wg(layerDescriptor.LJIILLIIL(layerContext2)) != null) {
                return;
            }
            ViewGroup viewGroupLIZ = c1632606Kr.LIZ.LIZ(layer.getLayerTypeV2());
            if (viewGroupLIZ.indexOfChild(layer) == -1) {
                viewGroupLIZ.addView(layer, C1632606Kr.LIZIZ(viewGroupLIZ, layer), new FrameLayout.LayoutParams(-1, -1));
            }
            Element<?> elementLIZ = c1632606Kr.LIZ(layer, layerDescriptor, layerContext2);
            layer.D1(elementLIZ);
            layer.H1(layerContext2);
            View view = elementLIZ.c;
            if (view != null && view.getParent() == null) {
                ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
                if (((Boolean) c1632606Kr.LJFF.getValue()).booleanValue()) {
                    layer.addView(elementLIZ.c, layoutParams);
                } else if (layerDescriptor.LIZ <= layer.getChildCount()) {
                    layer.addView(elementLIZ.c, layerDescriptor.LIZ, layoutParams);
                }
            }
            c1632606Kr.LIZIZ.LIZJ(layer, layerContext2);
            C06LG c06lg = c1632606Kr.LIZLLL;
            if (c06lg != null) {
                c06lg.LJFF(elementLIZ);
            }
            layer.E1(elementLIZ);
            return;
        }
        if (!(interfaceC1633206Kx instanceof C1633006Kv) || (c1632706Ks = this.l) == null) {
            return;
        }
        C1633006Kv layer2 = (C1633006Kv) interfaceC1633206Kx;
        Intrinsics.checkNotNullParameter(layer2, "layer");
        Element<?> elementLIZ2 = c1632706Ks.LIZ(layerContext2, layer2, layerDescriptor);
        if (elementLIZ2 == null) {
            return;
        }
        C06LG c06lg2 = c1632706Ks.LIZJ;
        if (c06lg2 != null) {
            c06lg2.LJFF(elementLIZ2);
        }
        layer2.c.LIZIZ(elementLIZ2);
    }

    @Override // X.InterfaceC1564405xf
    public final <T extends LayerDelegate<? extends InterfaceC1633206Kx, ? extends LayerContext>> T kj(LayerType layerType, LayerIndex layerIndex) {
        Object next;
        Intrinsics.checkNotNullParameter(layerType, "layerType");
        Intrinsics.checkNotNullParameter(layerIndex, "layerIndex");
        if (layerIndex == LayerIndex.INDEX_XML || layerIndex == LayerIndex.INDEX_SERVICE) {
            return null;
        }
        Collection<InterfaceC1633206Kx> collectionValues = this.c.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                InterfaceC1633206Kx interfaceC1633206Kx = (InterfaceC1633206Kx) next;
                if (interfaceC1633206Kx.getLayerIndex() == layerIndex && Intrinsics.areEqual(interfaceC1633206Kx.getLayerTypeV2(), layerType)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC1633206Kx interfaceC1633206Kx2 = (InterfaceC1633206Kx) next;
        if (interfaceC1633206Kx2 == null) {
            return null;
        }
        return (T) interfaceC1633206Kx2.getLayerDelegate();
    }

    public final void LJ(InterfaceC1633206Kx layer, boolean z) {
        C1632706Ks c1632706Ks;
        LayerContext layerContext = this.a.getComponentContext();
        InterfaceC16043069u interfaceC16043069u = this.n;
        Intrinsics.checkNotNullParameter(interfaceC16043069u, "<this>");
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(layer, "layer");
        if (interfaceC16043069u.supportDebugInfo()) {
            Set<Descriptor<LayerContext>> descriptorSet = layer.getDescriptorSet();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(descriptorSet, 10));
            Iterator<T> it = descriptorSet.iterator();
            while (it.hasNext()) {
                arrayList.add(((Descriptor) it.next()).LJIILLIIL(layerContext));
            }
            List list = CollectionsKt___CollectionsKt.toList(arrayList);
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(interfaceC16043069u.hashCode());
            sb.append("]load layer, layerType is ");
            sb.append(layer.getLayerTypeV2());
            sb.append(", layerIndex is ");
            sb.append(layer.getLayerIndex());
            sb.append(", size is ");
            sb.append(list.size());
            sb.append(", elements is ");
            sb.append(list);
            interfaceC16043069u.log(StringBuilderCache.release(sb));
        }
        if (layer instanceof C1633106Kw) {
            C1632806Kt c1632806Kt = this.j;
            if (c1632806Kt != null) {
                c1632806Kt.LIZIZ((C1633106Kw) layer, layerContext);
                return;
            }
            return;
        }
        if (layer instanceof C1632506Kq) {
            C1632606Kr c1632606Kr = this.k;
            if (c1632606Kr == null) {
                return;
            }
            c1632606Kr.LIZJ((C1632506Kq) layer, layerContext, z);
            return;
        }
        if (!(layer instanceof C1633006Kv) || (c1632706Ks = this.l) == null) {
            return;
        }
        c1632706Ks.LIZIZ((C1633006Kv) layer, layerContext, z);
    }

    public final void LJFF(InterfaceC1633206Kx interfaceC1633206Kx, ElementType elementType) {
        C1632706Ks c1632706Ks;
        ViewGroup viewGroup;
        if (interfaceC1633206Kx instanceof C1633106Kw) {
            C1632806Kt c1632806Kt = this.j;
            if (c1632806Kt != null) {
                C1633106Kw layer = (C1633106Kw) interfaceC1633206Kx;
                Intrinsics.checkNotNullParameter(layer, "layer");
                Intrinsics.checkNotNullParameter(elementType, "elementType");
                Element<?> elementWg = layer.Wg(elementType);
                if (elementWg != null) {
                    layer.c.removeElement$tetris_release(elementType);
                    C06LG c06lg = c1632806Kt.LIZIZ;
                    if (c06lg != null) {
                        c06lg.LIZIZ(elementWg);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (interfaceC1633206Kx instanceof C1632506Kq) {
            C1632606Kr c1632606Kr = this.k;
            if (c1632606Kr == null) {
                return;
            }
            C1632506Kq layer2 = (C1632506Kq) interfaceC1633206Kx;
            Intrinsics.checkNotNullParameter(layer2, "layer");
            Intrinsics.checkNotNullParameter(elementType, "elementType");
            Element<?> elementWg2 = layer2.Wg(elementType);
            if (elementWg2 == null) {
                return;
            }
            layer2.I1(elementType);
            C06LG c06lg2 = c1632606Kr.LIZLLL;
            if (c06lg2 == null) {
                return;
            }
            c06lg2.LIZIZ(elementWg2);
            return;
        }
        if (!(interfaceC1633206Kx instanceof C1633006Kv) || (c1632706Ks = this.l) == null) {
            return;
        }
        C1633006Kv layer3 = (C1633006Kv) interfaceC1633206Kx;
        Intrinsics.checkNotNullParameter(layer3, "layer");
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        Element<?> elementWg3 = layer3.Wg(elementType);
        if (elementWg3 == null) {
            return;
        }
        Element<?> elementWg4 = layer3.Wg(elementType);
        if (elementWg4 != null) {
            layer3.c.removeElement$tetris_release(elementType);
            View view = elementWg4.c;
            if (view != null) {
                ViewParent parent = view.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                }
            }
        }
        C06LG c06lg3 = c1632706Ks.LIZJ;
        if (c06lg3 == null) {
            return;
        }
        c06lg3.LIZIZ(elementWg3);
    }

    @Override // X.InterfaceC1564405xf
    public final void sf(List<? extends ElementType> refreshFreeComponents, Map<LayerType, List<ElementType>> map) {
        Map<LayerType, LayerDescriptorList> map2;
        Object objValueOf;
        Intrinsics.checkNotNullParameter(refreshFreeComponents, "refreshFreeComponents");
        List<ElementType> listLIZJ = null;
        if (map == null) {
            ComponentSchedulingManager componentSchedulingManager = this.h;
            if (componentSchedulingManager != null) {
                Iterator it = ((ArrayList) componentSchedulingManager.LIZJ()).iterator();
                while (it.hasNext()) {
                    ElementType elementType = (ElementType) it.next();
                    if (!refreshFreeComponents.contains(elementType)) {
                        String str = this.b;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("unload name = ");
                        sb.append(elementType.getTag());
                        sb.append(" ___  ");
                        sb.append(elementType.LIZ);
                        ALogger.i(str, StringBuilderCache.release(sb));
                        Ha1(elementType);
                    }
                }
            }
            ComponentSchedulingManager componentSchedulingManager2 = this.h;
            if (componentSchedulingManager2 != null) {
                componentSchedulingManager2.LJII();
            }
            ComponentSchedulingManager componentSchedulingManager3 = this.h;
            if (componentSchedulingManager3 != null) {
                if (componentSchedulingManager3.LIZLLL != null && (map2 = componentSchedulingManager3.LJ) != null && componentSchedulingManager3.LJFF != null) {
                    Intrinsics.checkNotNull(map2);
                    componentSchedulingManager3.LJFF(map2);
                    LinkedHashMap<Integer, C06LT> linkedHashMap = componentSchedulingManager3.LJIILIIL;
                    if (linkedHashMap != null) {
                        for (Map.Entry<Integer, C06LT> entry : linkedHashMap.entrySet()) {
                            InterfaceC1634406Lj interfaceC1634406Lj = componentSchedulingManager3.LJFF;
                            if (interfaceC1634406Lj != null) {
                                interfaceC1634406Lj.LIZ(entry.getKey().intValue(), entry.getValue(), true);
                            }
                            C06MG c06mg = componentSchedulingManager3.LJI;
                            if (c06mg != null) {
                                if (entry != null) {
                                    objValueOf = Integer.valueOf(entry.getKey().intValue());
                                } else {
                                    objValueOf = "0";
                                }
                                c06mg.LIZIZ(null, objValueOf.toString());
                            }
                        }
                    }
                }
                ALogger.i(componentSchedulingManager3.LIZ, "reloadScheduling结束");
                return;
            }
            return;
        }
        ComponentSchedulingManager componentSchedulingManager4 = this.h;
        if (componentSchedulingManager4 != null) {
            listLIZJ = componentSchedulingManager4.LIZJ();
        }
        Iterator it2 = ((LinkedHashMap) map).entrySet().iterator();
        while (it2.hasNext()) {
            List<ElementType> list = (List) ((Map.Entry) it2.next()).getValue();
            if (list != null) {
                for (ElementType elementType2 : list) {
                    if (elementType2 != null && listLIZJ != null && listLIZJ.contains(elementType2)) {
                        ComponentCenter componentCenter = this.g;
                        if (componentCenter != null) {
                            componentCenter.LJIIJ(elementType2);
                        }
                        Collection<InterfaceC1633206Kx> collectionValues = this.c.values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                        for (InterfaceC1633206Kx interfaceC1633206Kx : collectionValues) {
                            if (interfaceC1633206Kx.Wg(elementType2) != null) {
                                Intrinsics.checkNotNull(interfaceC1633206Kx);
                                LJFF(interfaceC1633206Kx, elementType2);
                            }
                        }
                    }
                }
            }
        }
        ComponentSchedulingManager componentSchedulingManager5 = this.h;
        if (componentSchedulingManager5 != null) {
            LayerDescriptorList layerDescriptorList = (LayerDescriptorList) ((LinkedHashMap) componentSchedulingManager5.LJ(map)).get(C15821061g.LIZJ);
            if (layerDescriptorList != null) {
                Mm0(layerDescriptorList);
            }
        }
        ComponentSchedulingManager componentSchedulingManager6 = this.h;
        if (componentSchedulingManager6 != null) {
            LayerDescriptorList layerDescriptorList2 = (LayerDescriptorList) ((LinkedHashMap) componentSchedulingManager6.LJ(map)).get(C15821061g.LJ);
            if (layerDescriptorList2 != null) {
                Mm0(layerDescriptorList2);
            }
        }
    }

    @Override // X.InterfaceC1564405xf
    public final void D4(LayerDescriptorList descriptorList, boolean z, boolean z2, boolean z3) {
        Collection<InterfaceC1633206Kx> collectionValues;
        Intrinsics.checkNotNullParameter(descriptorList, "descriptorList");
        if (!z3) {
            descriptorList = this.d.LIZ(descriptorList);
        }
        ComponentCenter componentCenter = this.g;
        if (componentCenter != null) {
            componentCenter.LJIIIZ(descriptorList);
        }
        InterfaceC16043069u interfaceC16043069u = this.n;
        LayerContext layerContext = this.a.getComponentContext();
        Intrinsics.checkNotNullParameter(interfaceC16043069u, "<this>");
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(descriptorList, "descriptorList");
        if (interfaceC16043069u.supportDebugInfo()) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(descriptorList, 10));
            Iterator<LayerDescriptor<? extends LayerContext>> it = descriptorList.iterator();
            while (it.hasNext()) {
                LayerDescriptor<? extends LayerContext> next = it.next();
                Intrinsics.checkNotNullParameter(next, "<this>");
                arrayList.add(next.LJIILLIIL(layerContext));
            }
            List list = CollectionsKt___CollectionsKt.toList(arrayList);
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(interfaceC16043069u.hashCode());
            sb.append("]load descriptors, size is ");
            sb.append(descriptorList.size());
            sb.append(", elements is ");
            sb.append(list);
            interfaceC16043069u.log(StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('[');
            sb2.append(interfaceC16043069u.hashCode());
            sb2.append("]load descriptors, size is ");
            sb2.append(descriptorList.size());
            interfaceC16043069u.log(StringBuilderCache.release(sb2));
        }
        LinkedHashMap<C06L2, InterfaceC1633206Kx> linkedHashMap = new LinkedHashMap<>();
        Iterator<LayerDescriptor<? extends LayerContext>> it2 = descriptorList.iterator();
        while (it2.hasNext()) {
            LayerDescriptor<LayerContext> layerDescriptor = (LayerDescriptor) it2.next();
            Intrinsics.checkNotNullParameter(layerDescriptor, "<this>");
            C06L2 c06l2LIZIZ = LIZIZ(layerDescriptor);
            LinkedHashMap<C06L2, InterfaceC1633206Kx> linkedHashMap2 = this.c;
            InterfaceC1633206Kx interfaceC1633206KxLIZ = linkedHashMap2.get(c06l2LIZIZ);
            if (interfaceC1633206KxLIZ == null) {
                interfaceC1633206KxLIZ = LIZ(c06l2LIZIZ);
                LIZLLL(interfaceC1633206KxLIZ.getLayerDelegate());
                linkedHashMap2.put(c06l2LIZIZ, interfaceC1633206KxLIZ);
            }
            InterfaceC1633206Kx interfaceC1633206Kx = interfaceC1633206KxLIZ;
            interfaceC1633206Kx.LJLJI(layerDescriptor);
            linkedHashMap.put(c06l2LIZIZ, interfaceC1633206Kx);
            Intrinsics.checkNotNullExpressionValue(layerDescriptor.getClass().getSimpleName(), "getSimpleName(...)");
        }
        if (!((Boolean) this.q.getValue()).booleanValue()) {
            linkedHashMap = this.c;
        }
        if (z) {
            Collection<InterfaceC1633206Kx> collectionValues2 = linkedHashMap.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
            collectionValues = CollectionsKt___CollectionsKt.sortedWith(collectionValues2, new AComparatorS57S0000000_3(4));
        } else {
            collectionValues = linkedHashMap.values();
            Intrinsics.checkNotNull(collectionValues);
        }
        for (final InterfaceC1633206Kx interfaceC1633206Kx2 : collectionValues) {
            if (((Boolean) this.p.getValue()).booleanValue() && z2) {
                this.a.LIZJ().invoke(new Runnable() { // from class: X.06LV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1632406Kp c1632406Kp = this.a;
                        InterfaceC1633206Kx interfaceC1633206Kx3 = interfaceC1633206Kx2;
                        Intrinsics.checkNotNull(interfaceC1633206Kx3);
                        c1632406Kp.LJ(interfaceC1633206Kx3, true);
                    }
                });
            } else {
                Intrinsics.checkNotNull(interfaceC1633206Kx2);
                LJ(interfaceC1633206Kx2, z2);
            }
        }
        String groupKey = String.valueOf(this.o);
        Intrinsics.checkNotNullParameter(groupKey, "groupKey");
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [X.06L9] */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.06LA] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.06Ky, X.06Lj] */
    @Override // X.InterfaceC1564405xf
    public final void MM0(C1528405rr conditionConfig, ComponentSchedulingManager.ScenInfo scene, Map<LayerType, LayerDescriptorList> descriptorList, LayerContext layerContext, ComponentLoadStrategyInfo componentLoadStrategyInfo, C06MG c06mg) {
        Intrinsics.checkNotNullParameter(conditionConfig, "conditionConfig");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(descriptorList, "descriptorList");
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        this.h = new ComponentSchedulingManager();
        InnerComponentListener innerComponentListener = this.i;
        if (innerComponentListener != null) {
            innerComponentListener.LJIIIZ = layerContext;
        }
        InnerComponentListener innerComponentListener2 = this.i;
        if (innerComponentListener2 != null) {
            ComponentSchedulingManager componentSchedulingManager = this.h;
            Intrinsics.checkNotNull(componentSchedulingManager);
            Intrinsics.checkNotNullParameter(componentSchedulingManager, "componentSchedulingManager");
            innerComponentListener2.LIZIZ = componentSchedulingManager;
        }
        ComponentSchedulingManager componentSchedulingManager2 = this.h;
        if (componentSchedulingManager2 != null) {
            componentSchedulingManager2.LJIIJJI = layerContext;
        }
        ComponentSchedulingManager componentSchedulingManager3 = this.h;
        if (componentSchedulingManager3 != null) {
            componentSchedulingManager3.LIZIZ = componentLoadStrategyInfo;
            ComponentSchedulingManager.SchedueType.Companion.getClass();
            ComponentSchedulingManager.SchedueType[] schedueTypeArrValues = ComponentSchedulingManager.SchedueType.values();
            int length = schedueTypeArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                ComponentSchedulingManager.SchedueType schedueType = schedueTypeArrValues[i];
                if (Intrinsics.areEqual(schedueType.getKey(), "together")) {
                    componentSchedulingManager3.LIZJ = schedueType;
                    break;
                }
                i++;
            }
        }
        ComponentSchedulingManager componentSchedulingManager4 = this.h;
        if (componentSchedulingManager4 != null) {
            componentSchedulingManager4.LJIIJ = scene;
        }
        final ComponentSchedulingManager componentSchedulingManager5 = this.h;
        if (componentSchedulingManager5 != null) {
            C16040069r descriptorFilter = this.d;
            final ?? r4 = new InterfaceC1634406Lj() { // from class: X.06Ky
                @Override // X.InterfaceC1634406Lj
                public final void LIZ(int i2, final C06LT c06lt, final boolean z) {
                    boolean z2;
                    if (c06lt != null) {
                        C1632406Kp c1632406Kp = this.LIZ;
                        c1632406Kp.o = i2;
                        String str = c1632406Kp.b;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Execute load batch ");
                        sb.append(i2);
                        ALogger.i(str, StringBuilderCache.release(sb));
                        final C1632406Kp c1632406Kp2 = this.LIZ;
                        if (ComponentManagerABHelper.LIZ() && ComponentManagerABHelper.LJ().LJFF()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            InnerComponentListener innerComponentListener3 = c1632406Kp2.i;
                            if (innerComponentListener3 != null) {
                                long schedulerLoadResultTimeout = ComponentManagerABHelper.LJ().getSchedulerLoadResultTimeout();
                                innerComponentListener3.LIZJ = i2;
                                innerComponentListener3.LJIILL(c06lt);
                                innerComponentListener3.LJIILLIIL(schedulerLoadResultTimeout);
                                String str2 = innerComponentListener3.LJ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("批次");
                                sb2.append(i2);
                                sb2.append(" 一共有 ");
                                sb2.append(innerComponentListener3.LJII.size());
                                sb2.append((char) 20010);
                                ALogger.i(str2, StringBuilderCache.release(sb2));
                                LayerDescriptorList layerDescriptorListLJIIL = innerComponentListener3.LJIIL(c06lt);
                                if (layerDescriptorListLJIIL != null) {
                                    c1632406Kp2.D4(layerDescriptorListLJIIL, true, true, z);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        InnerComponentListener innerComponentListener4 = c1632406Kp2.i;
                        if (innerComponentListener4 == null) {
                            return;
                        }
                        long schedulerLoadResultTimeout2 = ComponentManagerABHelper.LJ().getSchedulerLoadResultTimeout();
                        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.live.core.tetris.componentx.ComponentManager$loadComponentsWithScheduler$1$onExecutorNotify$1$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                LayerDescriptorList layerDescriptorList;
                                C06LT c06lt2 = c06lt;
                                if (c06lt2 != null && (layerDescriptorList = c06lt2.LIZIZ) != null) {
                                    c1632406Kp2.D4(layerDescriptorList, true, true, z);
                                    return Unit.INSTANCE;
                                }
                                return null;
                            }
                        };
                        innerComponentListener4.LIZJ = i2;
                        innerComponentListener4.LJIILL(c06lt);
                        innerComponentListener4.LJIILLIIL(schedulerLoadResultTimeout2);
                        innerComponentListener4.LJIIL(c06lt);
                        String str3 = innerComponentListener4.LJ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("批次");
                        sb3.append(i2);
                        sb3.append(" 一共有 ");
                        sb3.append(innerComponentListener4.LJII.size());
                        sb3.append((char) 20010);
                        ALogger.i(str3, StringBuilderCache.release(sb3));
                        function0.invoke();
                    }
                }
            };
            Intrinsics.checkNotNullParameter(descriptorFilter, "descriptorFilter");
            componentSchedulingManager5.LIZLLL = descriptorFilter;
            componentSchedulingManager5.LJ = descriptorList;
            componentSchedulingManager5.LJFF = r4;
            componentSchedulingManager5.LJI = c06mg;
            componentSchedulingManager5.LJFF(descriptorList);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            BatchTogetherConditionManager.BatchLoadConditionType batchLoadConditionType = BatchTogetherConditionManager.BatchLoadConditionType.END_DELAY_TIME;
            BatchTogetherConditionManager.BatchLoadConditionType batchLoadConditionType2 = BatchTogetherConditionManager.BatchLoadConditionType.END_BATCH_ONLOAD;
            linkedHashMap.put(0, SetsKt__SetsKt.mutableSetOf(batchLoadConditionType, batchLoadConditionType2));
            if (conditionConfig.LIZ) {
                linkedHashMap.put(1, SetsKt__SetsKt.mutableSetOf(batchLoadConditionType, batchLoadConditionType2, BatchTogetherConditionManager.BatchLoadConditionType.END_ROOM_ENTER));
            } else {
                linkedHashMap.put(1, SetsKt__SetsKt.mutableSetOf(batchLoadConditionType, batchLoadConditionType2));
            }
            linkedHashMap.put(2, SetsKt__SetsKt.mutableSetOf(batchLoadConditionType, batchLoadConditionType2));
            linkedHashMap.put(3, SetsKt__SetsKt.mutableSetOf(batchLoadConditionType, batchLoadConditionType2));
            int i2 = C1568205yH.LIZ[componentSchedulingManager5.LIZJ.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    C06M9 c06m9 = new C06M9(componentSchedulingManager5.LJIIL, componentSchedulingManager5.LIZIZ, c06mg, new InterfaceC1634306Li() { // from class: X.06LA
                        @Override // X.InterfaceC1634306Li
                        public final void LIZ(LayerType layerType, int i3, C06LT c06lt) {
                            ComponentSchedulingManager componentSchedulingManager6 = componentSchedulingManager5;
                            InterfaceC1634406Lj interfaceC1634406Lj = r4;
                            componentSchedulingManager6.getClass();
                            if (c06lt != null && c06lt.LIZIZ != null && interfaceC1634406Lj != null) {
                                interfaceC1634406Lj.LIZ(i3, c06lt, componentSchedulingManager6.LJIIIIZZ);
                            }
                        }
                    });
                    componentSchedulingManager5.LJII = c06m9;
                    c06m9.LJIIIZ.transition(new C06MJ(), null);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            C06M8 c06m8 = new C06M8(componentSchedulingManager5.LJIILIIL, componentSchedulingManager5.LIZIZ, c06mg, new InterfaceC1634306Li() { // from class: X.06L9
                @Override // X.InterfaceC1634306Li
                public final void LIZ(LayerType layerType, int i3, C06LT c06lt) {
                    ComponentSchedulingManager componentSchedulingManager6 = componentSchedulingManager5;
                    InterfaceC1634406Lj interfaceC1634406Lj = r4;
                    componentSchedulingManager6.getClass();
                    if (c06lt != null && c06lt.LIZIZ != null && interfaceC1634406Lj != null) {
                        interfaceC1634406Lj.LIZ(i3, c06lt, componentSchedulingManager6.LJIIIIZZ);
                    }
                }
            });
            componentSchedulingManager5.LJII = c06m8;
            C06LR c06lrLIZIZ = c06m8.LIZIZ();
            if (c06lrLIZIZ != null) {
                c06lrLIZIZ.LIZ(linkedHashMap);
            }
            c06m8.LJIIIIZZ.transition(new C06MJ(), null);
        }
    }
}
