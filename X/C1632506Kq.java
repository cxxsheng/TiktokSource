package X;

import android.content.res.Resources;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate;
import com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.GlobalElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.layout.CircleDependException;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Kq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1632506Kq extends C1637406Mn implements InterfaceC1633206Kx {
    public final LayerType d;
    public final LayerIndex e;
    public ViewLayerDelegate<LayerContext> f;
    public InterfaceC1634706Lm g;
    public C06L6 h;
    public boolean i;

    public final C06L6 getGlobalElementCenter$tetris_release() {
        return this.h;
    }

    @Override // X.InterfaceC1633206Kx
    public LayerDelegate<? extends InterfaceC1633206Kx, ? extends LayerContext> getLayerDelegate() {
        return this.f;
    }

    public final ViewLayerDelegate<LayerContext> getLayerDelegate$tetris_release() {
        return this.f;
    }

    @Override // X.InterfaceC1633206Kx
    public LayerIndex getLayerIndex() {
        return this.e;
    }

    @Override // X.InterfaceC1633206Kx
    public LayerType getLayerTypeV2() {
        return this.d;
    }

    public final InterfaceC1634706Lm getLayoutListener$tetris_release() {
        return this.g;
    }

    @Override // X.InterfaceC1633206Kx
    public Set<LayerDescriptor<LayerContext>> getDescriptorSet() {
        Set descriptorSet$tetris_release = this.f.getDescriptorSet$tetris_release();
        Intrinsics.checkNotNull(descriptorSet$tetris_release, "null cannot be cast to non-null type kotlin.collections.Set<com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor<com.bytedance.android.live.core.tetris.layer.LayerContext>>");
        return descriptorSet$tetris_release;
    }

    public final void setGlobalElementCenter$tetris_release(C06L6 c06l6) {
        this.h = c06l6;
    }

    public final void setInLayout$tetris_release(boolean z) {
        this.i = z;
    }

    public final void setLayoutListener$tetris_release(InterfaceC1634706Lm interfaceC1634706Lm) {
        this.g = interfaceC1634706Lm;
    }

    public final void setLayerDelegate$tetris_release(ViewLayerDelegate<LayerContext> viewLayerDelegate) {
        Intrinsics.checkNotNullParameter(viewLayerDelegate, "<set-?>");
        this.f = viewLayerDelegate;
    }

    public final void E1(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        this.f.LIZIZ(element);
    }

    @Override // X.InterfaceC1633206Kx
    public final void LJLJI(Descriptor<LayerContext> descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.f.addDescriptor$tetris_release(descriptor);
    }

    @Override // X.InterfaceC1633206Kx
    public final Element<?> Wg(ElementType elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        return this.f.findElementByType$tetris_release(elementType);
    }

    public final void D1(Element<?> element) {
        C06L6 c06l6;
        Intrinsics.checkNotNullParameter(element, "element");
        if ((element.e instanceof GlobalElementType) && (c06l6 = this.h) != null) {
            c06l6.LIZ(this, element);
        }
        this.f.appendElement$tetris_release(element);
    }

    public final void I1(ElementType elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        Element<?> elementWg = Wg(elementType);
        if (elementWg != null) {
            C06L6 c06l6 = this.h;
            if (c06l6 != null) {
                c06l6.LJI(this, elementWg);
            }
            this.f.removeElement$tetris_release(elementType);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, elementWg.c);
        }
    }

    @Override // X.C1637406Mn, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.tet.lay1.co.ViewLayer", "com_bytedance_android_live_core_tetris_layer_core_ViewLayer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final List<LayerDescriptor<LayerContext>> H1(LayerContext layerContext) {
        int i;
        Object next;
        boolean z;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(this, "layer");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator<T> it = getDescriptorSet().iterator();
        while (it.hasNext()) {
            LayerDescriptor layerDescriptor = (LayerDescriptor) it.next();
            C1627306Iq c1627306IqLJIJJ = layerDescriptor.LJIJJ(layerContext);
            if (c1627306IqLJIJJ != null) {
                ElementType elementTypeLJIILLIIL = layerDescriptor.LJIILLIIL(layerContext);
                Iterator it2 = ((ArrayList) c1627306IqLJIJJ.LIZ).iterator();
                while (it2.hasNext()) {
                    ElementType elementType = (ElementType) it2.next();
                    if (!Intrinsics.areEqual(elementTypeLJIILLIIL, elementType)) {
                        try {
                            C804602yP.LIZIZ(linkedHashMap, linkedHashMap2, elementTypeLJIILLIIL, elementType);
                        } catch (CircleDependException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.co.tet.lay1.co.lay.lay9", "ordlay1el", "com/bytedance/android/live/core/tetris/layer/core/layout/CircleDependException", ProfileManager.VERSION);
                        }
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(layerDescriptor.getClass().getSimpleName());
                        sb.append(" zOrder 中不能对自己作比较");
                        throw new RuntimeException(StringBuilderCache.release(sb));
                    }
                }
                Iterator it3 = ((ArrayList) c1627306IqLJIJJ.LIZIZ).iterator();
                while (it3.hasNext()) {
                    ElementType elementType2 = (ElementType) it3.next();
                    if (!Intrinsics.areEqual(elementTypeLJIILLIIL, elementType2)) {
                        try {
                            C804602yP.LIZIZ(linkedHashMap, linkedHashMap2, elementType2, elementTypeLJIILLIIL);
                        } catch (CircleDependException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.l.co.tet.lay1.co.lay.lay9", "ordlay1el", "com/bytedance/android/live/core/tetris/layer/core/layout/CircleDependException", ProfileManager.VERSION);
                        }
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(layerDescriptor.getClass().getSimpleName());
                        sb2.append(" zOrder 中不能对自己作比较");
                        throw new RuntimeException(StringBuilderCache.release(sb2));
                    }
                }
            }
        }
        Set<LayerDescriptor<LayerContext>> descriptorSet = getDescriptorSet();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it4 = descriptorSet.iterator();
        while (true) {
            boolean z2 = true;
            i = 0;
            if (!it4.hasNext()) {
                break;
            }
            Object next2 = it4.next();
            C1627306Iq c1627306IqLJIJJ2 = ((LayerDescriptor) next2).LJIJJ(layerContext);
            if (c1627306IqLJIJJ2 == null || !c1627306IqLJIJJ2.LIZJ) {
                z2 = false;
            }
            if (z2) {
                arrayList.add(next2);
            }
        }
        Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) arrayList);
        Set<LayerDescriptor<LayerContext>> descriptorSet2 = getDescriptorSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : descriptorSet2) {
            C1627306Iq c1627306IqLJIJJ3 = ((LayerDescriptor) obj).LJIJJ(layerContext);
            if (c1627306IqLJIJJ3 != null && c1627306IqLJIJJ3.LIZLLL) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                arrayList2.add(obj);
            }
        }
        Object objFirstOrNull2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) arrayList2);
        ArrayList arrayList3 = new ArrayList();
        for (Pair pair : CollectionsKt___CollectionsKt.sortedWith(MapsKt___MapsKt.toList(linkedHashMap2), new Comparator() { // from class: X.02Bf
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues((Integer) ((Pair) t2).getSecond(), (Integer) ((Pair) t3).getSecond());
            }
        })) {
            Iterator<T> it5 = getDescriptorSet().iterator();
            while (true) {
                if (it5.hasNext()) {
                    next = it5.next();
                    if (Intrinsics.areEqual(((Descriptor) next).LJIILLIIL(layerContext), pair.getFirst())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next != null && !arrayList3.contains(next) && !Intrinsics.areEqual(next, objFirstOrNull) && !Intrinsics.areEqual(next, objFirstOrNull2)) {
                arrayList3.add(next);
            }
        }
        for (Object obj2 : getDescriptorSet()) {
            if (!arrayList3.contains(obj2) && !Intrinsics.areEqual(obj2, objFirstOrNull) && !Intrinsics.areEqual(obj2, objFirstOrNull2)) {
                arrayList3.add(obj2);
            }
        }
        if (objFirstOrNull != null) {
            arrayList3.add(0, objFirstOrNull);
        }
        if (objFirstOrNull2 != null) {
            arrayList3.add(objFirstOrNull2);
        }
        Iterator it6 = arrayList3.iterator();
        while (it6.hasNext()) {
            ((LayerDescriptor) it6.next()).LIZ = i;
            i++;
        }
        return arrayList3;
    }

    @Override // X.C1637406Mn, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException, NumberFormatException {
        InterfaceC1634706Lm interfaceC1634706Lm;
        InterfaceC1634706Lm interfaceC1634706Lm2;
        this.i = true;
        C06L6 c06l6 = this.h;
        if (c06l6 != null && c06l6.LJFF(this) && (interfaceC1634706Lm2 = this.g) != null) {
            interfaceC1634706Lm2.LIZIZ(this);
        }
        super.onMeasure(i, i2);
        C06L6 c06l62 = this.h;
        if (c06l62 != null && c06l62.LIZJ(this) && (interfaceC1634706Lm = this.g) != null) {
            interfaceC1634706Lm.LIZLLL(this);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.i = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1632506Kq(com.bytedance.android.live.core.tetris.componentx.layout.LayerType r3, com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex r4, com.bytedance.android.live.core.tetris.layer.LayerContext r5, android.content.Context r6, java.lang.Class<com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate<com.bytedance.android.live.core.tetris.layer.LayerContext>> r7) throws java.lang.IllegalAccessException, java.lang.InstantiationException {
        /*
            r2 = this;
            java.lang.String r0 = "layerType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "layerIndex"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "layerContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r2.<init>(r6)
            r2.d = r3
            r2.e = r4
            r0 = 0
            r2.setClipChildren(r0)
            r2.setClipToPadding(r0)
            if (r7 == 0) goto L31
            java.lang.Object r1 = r7.newInstance()
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate<com.bytedance.android.live.core.tetris.layer.LayerContext>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate r1 = (com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate) r1
            if (r1 != 0) goto L36
        L31:
            X.06Gd r1 = new X.06Gd
            r1.<init>()
        L36:
            r1.setLayer$tetris_release(r2)
            X.06EX r0 = new X.06EX
            r0.<init>(r2)
            r1.i = r0
            r1.c = r5
            r1.LJIIL()
            r2.f = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1632506Kq.<init>(com.bytedance.android.live.core.tetris.componentx.layout.LayerType, com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex, com.bytedance.android.live.core.tetris.layer.LayerContext, android.content.Context, java.lang.Class):void");
    }
}
