package com.bytedance.android.live.core.tetris.componentx.component;

import X.C069J;
import X.C069L;
import X.C06L7;
import X.C06LG;
import X.C06LS;
import X.C06LU;
import X.C06LY;
import X.InterfaceC1625206Hv;
import X.InterfaceC1637106Mk;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import com.bytedance.android.live.core.tetris.componentx.component.ComponentCenter;
import com.bytedance.android.live.core.tetris.componentx.schedule.InnerComponentListener;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ComponentCenter implements C06LG {
    public final C069L LIZ;
    public final C06LS LIZIZ;
    public final LayerContext LIZJ;
    public final List<C06LS> LIZLLL;
    public final Map<String, WeakReference<LayerDescriptor<LayerContext>>> LJ;
    public final Map<String, WeakReference<InterfaceC1625206Hv<LayerContext>>> LJFF;
    public final Map<String, C06L7<C06LY>> LJI;
    public final C06LU LJII;

    @Override // X.C06LG
    public final void LIZLLL(Element<?> element, Object originComponent) {
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(originComponent, "originComponent");
    }

    @Override // X.C06LG
    public final void LJFF(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
    }

    public final void LJIIIIZZ() {
        C06LS c06ls = this.LIZIZ;
        if (c06ls != null) {
            ((ArrayList) this.LIZLLL).add(c06ls);
        }
        List<C06LS> list = this.LIZ.LIZ().LIZ;
        if (list != null) {
            ((ArrayList) this.LIZLLL).addAll(list);
        }
        LJI(new ALambdaS887S0100000_3(this, 76));
    }

    public final void LJII() {
        LJI(AFLambdaS355S0000000_3.get$arr$(37));
        Iterator it = ((LinkedHashMap) this.LJI).entrySet().iterator();
        while (it.hasNext()) {
            C06LY c06ly = (C06LY) ((Reference) ((Map.Entry) it.next()).getValue()).get();
            if (c06ly != null) {
                c06ly.LIZIZ(this.LJII);
            }
        }
        ((LinkedHashMap) this.LJI).clear();
        Iterator it2 = ((LinkedHashMap) this.LJFF).entrySet().iterator();
        while (it2.hasNext()) {
            InterfaceC1625206Hv interfaceC1625206Hv = (InterfaceC1625206Hv) ((Reference) ((Map.Entry) it2.next()).getValue()).get();
            if (interfaceC1625206Hv != null && Intrinsics.areEqual(interfaceC1625206Hv.getComponentContext(), this.LIZJ)) {
                interfaceC1625206Hv.setComponentContext(null);
                interfaceC1625206Hv.setElementType(null);
            }
        }
        ((LinkedHashMap) this.LJ).clear();
        ((LinkedHashMap) this.LJFF).clear();
        ((ArrayList) this.LIZLLL).clear();
    }

    public static InterfaceC1625206Hv LJIIJJI(Object obj) {
        if (obj instanceof InterfaceC1625206Hv) {
            return (InterfaceC1625206Hv) obj;
        }
        return null;
    }

    @Override // X.C06LG
    public final void LIZ(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        element.d = this;
        LJI(new ALambdaS887S0100000_3(element, (Element<?>) 75));
    }

    @Override // X.C06LG
    public final void LIZIZ(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        element.d = null;
        LJI(new ALambdaS887S0100000_3(element, (Element<?>) 78));
    }

    public final void LJI(Function1<? super C06LS, Unit> function1) {
        Iterator it = ((ArrayList) this.LIZLLL).iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }

    public final void LJIIIZ(LayerDescriptorList descriptors) {
        Intrinsics.checkNotNullParameter(descriptors, "descriptors");
        Iterator<LayerDescriptor<? extends LayerContext>> it = descriptors.iterator();
        while (it.hasNext()) {
            LayerDescriptor<? extends LayerContext> next = it.next();
            this.LJ.put(next.toString(), new WeakReference<>(next));
        }
        LJI(new ALambdaS476S0200000_3(this, descriptors, 8));
    }

    public final void LJIIJ(ElementType elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        Iterator it = ((LinkedHashMap) this.LJ).entrySet().iterator();
        while (true) {
            ElementType elementTypeLJIILLIIL = null;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Descriptor descriptor = (Descriptor) ((Reference) entry.getValue()).get();
            if (descriptor != null) {
                elementTypeLJIILLIIL = descriptor.LJIILLIIL(this.LIZJ);
            }
            if (Intrinsics.areEqual(elementTypeLJIILLIIL, elementType)) {
                Object obj = ((Reference) entry.getValue()).get();
                if (obj != null) {
                    this.LJ.remove(obj.toString());
                }
            }
        }
        LJI(new ALambdaS887S0100000_3(elementType, 77));
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.06LU] */
    public ComponentCenter(C069J config, InnerComponentListener innerComponentListener) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = innerComponentListener;
        this.LIZJ = config.LIZIZ;
        this.LIZLLL = new ArrayList();
        this.LJ = new LinkedHashMap();
        this.LJFF = new LinkedHashMap();
        this.LJI = new LinkedHashMap();
        this.LJII = new InterfaceC1637106Mk() { // from class: X.06LU
            @Override // X.InterfaceC1637106Mk
            public final void LIZ(LifecycleObserver observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                ComponentCenter componentCenter = this.LIZ;
                componentCenter.getClass();
                InterfaceC1625206Hv interfaceC1625206HvLJIIJJI = ComponentCenter.LJIIJJI(observer);
                if (interfaceC1625206HvLJIIJJI != null) {
                    componentCenter.LJI(new ALambdaS887S0100000_3(interfaceC1625206HvLJIIJJI, (InterfaceC1625206Hv<LayerContext>) 74));
                }
            }

            @Override // X.InterfaceC1637106Mk
            public final void LIZIZ(LifecycleObserver observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                ComponentCenter componentCenter = this.LIZ;
                componentCenter.getClass();
                InterfaceC1625206Hv interfaceC1625206HvLJIIJJI = ComponentCenter.LJIIJJI(observer);
                if (interfaceC1625206HvLJIIJJI != null) {
                    componentCenter.LJI(new ALambdaS887S0100000_3(interfaceC1625206HvLJIIJJI, (InterfaceC1625206Hv<LayerContext>) 73));
                }
            }

            @Override // X.InterfaceC1637106Mk
            public final void LIZJ(LifecycleObserver observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                ComponentCenter componentCenter = this.LIZ;
                componentCenter.getClass();
                InterfaceC1625206Hv interfaceC1625206HvLJIIJJI = ComponentCenter.LJIIJJI(observer);
                if (interfaceC1625206HvLJIIJJI != null) {
                    componentCenter.LJI(new ALambdaS887S0100000_3(interfaceC1625206HvLJIIJJI, (InterfaceC1625206Hv<LayerContext>) 71));
                }
            }

            @Override // X.InterfaceC1637106Mk
            public final void LIZLLL(LifecycleObserver observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                ComponentCenter componentCenter = this.LIZ;
                componentCenter.getClass();
                InterfaceC1625206Hv interfaceC1625206HvLJIIJJI = ComponentCenter.LJIIJJI(observer);
                if (interfaceC1625206HvLJIIJJI != null) {
                    componentCenter.LJI(new ALambdaS887S0100000_3(interfaceC1625206HvLJIIJJI, (InterfaceC1625206Hv<LayerContext>) 72));
                }
            }
        };
    }

    @Override // X.C06LG
    public final void LIZJ(Element<?> element, Object originComponent) {
        C06L7<C06LY> c06l7Remove;
        C06LY c06ly;
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(originComponent, "originComponent");
        InterfaceC1625206Hv interfaceC1625206HvLJIIJJI = LJIIJJI(originComponent);
        if (interfaceC1625206HvLJIIJJI == null) {
            return;
        }
        LJI(new ALambdaS476S0200000_3(element, (Element<?>) interfaceC1625206HvLJIIJJI, (InterfaceC1625206Hv<LayerContext>) 9));
        if (Intrinsics.areEqual(interfaceC1625206HvLJIIJJI.getComponentContext(), this.LIZJ)) {
            interfaceC1625206HvLJIIJJI.setComponentContext(null);
            interfaceC1625206HvLJIIJJI.setElementType(null);
        }
        Lifecycle lifecycleLJI = element.LJI();
        if ((lifecycleLJI instanceof C06LY) && lifecycleLJI != null) {
            String string = lifecycleLJI.toString();
            C06L7 c06l7 = (C06L7) ((LinkedHashMap) this.LJI).get(string);
            if (c06l7 != null) {
                int i = c06l7.LIZ - 1;
                c06l7.LIZ = i;
                if (i <= 0 && (c06l7Remove = this.LJI.remove(string)) != null && (c06ly = c06l7Remove.get()) != null) {
                    c06ly.LIZIZ(this.LJII);
                }
            }
        }
        this.LJFF.remove(interfaceC1625206HvLJIIJJI.toString());
    }

    @Override // X.C06LG
    public final void LJ(Element<?> element, Object originComponent) {
        C06LY c06ly;
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(originComponent, "originComponent");
        InterfaceC1625206Hv interfaceC1625206HvLJIIJJI = LJIIJJI(originComponent);
        if (interfaceC1625206HvLJIIJJI == null) {
            return;
        }
        interfaceC1625206HvLJIIJJI.setElementType(element.e);
        interfaceC1625206HvLJIIJJI.setComponentContext(this.LIZJ);
        Object objLJI = element.LJI();
        if ((objLJI instanceof C06LY) && (c06ly = (C06LY) objLJI) != null) {
            String string = c06ly.toString();
            if (!this.LJI.containsKey(string)) {
                c06ly.LIZ(this.LJII);
                this.LJI.put(string, new C06L7<>(c06ly));
                C06L7 c06l7 = (C06L7) ((LinkedHashMap) this.LJI).get(string);
                if (c06l7 != null) {
                    c06l7.LIZ++;
                }
            } else {
                C06L7 c06l72 = (C06L7) ((LinkedHashMap) this.LJI).get(string);
                if (c06l72 != null) {
                    c06l72.LIZ++;
                }
            }
        }
        this.LJFF.put(interfaceC1625206HvLJIIJJI.toString(), new WeakReference<>(interfaceC1625206HvLJIIJJI));
        LJI(new ALambdaS476S0200000_3(element, (Element<?>) interfaceC1625206HvLJIIJJI, (InterfaceC1625206Hv<LayerContext>) 7));
    }
}
