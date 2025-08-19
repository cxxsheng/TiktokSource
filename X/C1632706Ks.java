package X;

import com.bytedance.android.live.core.cmc.CMCIdentifyGen;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Ks, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1632706Ks {
    public final InterfaceC1634606Ll LIZ;
    public final InterfaceC1622506Gu LIZIZ;
    public final C06LG LIZJ;
    public final Lazy LIZLLL;

    public C1632706Ks(InterfaceC1634606Ll layerFactory, C1621806Gn elementFactory, C06LG c06lg) {
        Intrinsics.checkNotNullParameter(layerFactory, "layerFactory");
        Intrinsics.checkNotNullParameter(elementFactory, "elementFactory");
        this.LIZ = layerFactory;
        this.LIZIZ = elementFactory;
        this.LIZJ = c06lg;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(23));
    }

    public final void LIZIZ(final C1633006Kv layer, LayerContext layerContext, boolean z) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Set<Descriptor<LayerContext>> descriptorSet = layer.getDescriptorSet();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = descriptorSet.iterator();
        while (it.hasNext()) {
            Element elementLIZ = LIZ(layerContext, layer, (Descriptor) it.next());
            if (elementLIZ != null) {
                arrayList.add(elementLIZ);
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                final Element<?> element = (Element) it2.next();
                if (((Boolean) this.LIZLLL.getValue()).booleanValue() && z) {
                    GlobalHandler.insertFrontQueue(CMCIdentifyGen.genRoomIdentify(null), new Runnable() { // from class: X.06L0
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C06LG c06lg = this.a.LIZJ;
                            if (c06lg != null) {
                                c06lg.LJFF(element);
                            }
                            C1633006Kv c1633006Kv = layer;
                            Element<?> element2 = element;
                            c1633006Kv.getClass();
                            Intrinsics.checkNotNullParameter(element2, "element");
                            c1633006Kv.c.LIZIZ(element2);
                        }
                    });
                } else {
                    C06LG c06lg = this.LIZJ;
                    if (c06lg != null) {
                        c06lg.LJFF(element);
                    }
                    Intrinsics.checkNotNullParameter(element, "element");
                    layer.c.LIZIZ(element);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003d, code lost:
    
        if (r4 == null) goto L20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.live.core.tetris.layer.core.element.Element LIZ(com.bytedance.android.live.core.tetris.layer.LayerContext r7, X.C1633006Kv r8, com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor r9) {
        /*
            r6 = this;
            com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType r0 = r9.LJIILLIIL(r7)
            com.bytedance.android.live.core.tetris.layer.core.element.Element r0 = r8.Wg(r0)
            r5 = 0
            if (r0 == 0) goto Lc
            return r5
        Lc:
            boolean r0 = r9 instanceof X.AbstractC1621106Gg
            if (r0 == 0) goto L40
            r0 = r9
            X.06Gg r0 = (X.AbstractC1621106Gg) r0
            if (r0 == 0) goto L40
            X.064W r3 = r0.LJJ()
        L19:
            boolean r0 = r3 instanceof X.AnonymousClass0670
            if (r0 == 0) goto L3f
            X.0670 r3 = (X.AnonymousClass0670) r3
            if (r3 == 0) goto L3f
            java.lang.Integer r0 = r3.LJIIIZ(r7)
            if (r0 == 0) goto L39
            int r2 = r0.intValue()
            X.06Ll r1 = r6.LIZ
            com.bytedance.android.live.core.tetris.componentx.layout.LayerType r0 = r8.a
            android.view.ViewGroup r0 = r1.LIZ(r0)
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r2)
            if (r4 != 0) goto L42
        L39:
            android.view.ViewGroup r4 = r3.LJ(r7)
            if (r4 != 0) goto L42
        L3f:
            return r5
        L40:
            r3 = r5
            goto L19
        L42:
            X.06Gu r2 = r6.LIZIZ
            com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType r1 = r9.LJIILLIIL(r7)
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementAttribute"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9, r0)
            r0 = r9
            X.068f r0 = (X.InterfaceC16002068f) r0
            com.bytedance.android.live.core.tetris.layer.core.element.Element r3 = r2.LIZ(r1, r0)
            X.06LG r0 = r6.LIZJ
            if (r0 == 0) goto L5b
            r0.LIZ(r3)
        L5b:
            r3.c = r4
            boolean r0 = r9 instanceof com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            if (r0 == 0) goto L7e
            java.util.Map r2 = r3.getExtraInfo()
            if (r2 != 0) goto L6c
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
        L6c:
            com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor r9 = (com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor) r9
            double r0 = r9.audiencePortraitPriority(r7)
            java.lang.String r1 = X.C1635006Lp.LIZ(r0)
            java.lang.String r0 = "widget_level"
            r2.put(r0, r1)
            r3.setExtraInfo(r2)
        L7e:
            X.06LD r0 = r8.c
            r0.appendElement$tetris_release(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1632706Ks.LIZ(com.bytedance.android.live.core.tetris.layer.LayerContext, X.06Kv, com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor):com.bytedance.android.live.core.tetris.layer.core.element.Element");
    }
}
