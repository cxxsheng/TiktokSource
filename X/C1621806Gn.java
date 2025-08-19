package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerElementAttribute;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute;
import com.bytedance.android.live.core.tetris.layer.core.element.ElementBuilderMap;
import com.bytedance.android.live.core.tetris.layer.view.LayerConfig;
import com.bytedance.android.live.core.tetris.template.delegate.ITemplateDelagateHolder;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Gn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1621806Gn implements InterfaceC1622506Gu {
    public final Map<Class<? extends InterfaceC16002068f>, AbstractC1622206Gr<? extends InterfaceC16002068f>> LIZ;
    public final LayerContext LIZIZ;
    public final C067P LIZJ;
    public final C1631206Kd LIZLLL;
    public final ITemplateDelagateHolder LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public final Class<? extends InterfaceC16002068f> LIZIZ(Class<?> cls) {
        if (!InterfaceC16002068f.class.isAssignableFrom(cls) || Intrinsics.areEqual(cls, Object.class)) {
            return null;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        Intrinsics.checkNotNullExpressionValue(interfaces, "getInterfaces(...)");
        for (Class<? extends InterfaceC16002068f> cls2 : interfaces) {
            if (InterfaceC16002068f.class.isAssignableFrom(cls2)) {
                return cls2;
            }
        }
        Class<? super Object> superclass = cls.getSuperclass();
        Intrinsics.checkNotNull(superclass, "null cannot be cast to non-null type java.lang.Class<*>");
        return LIZIZ(superclass);
    }

    public C1621806Gn(C069J config) {
        Intrinsics.checkNotNullParameter(config, "config");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZ = linkedHashMap;
        this.LIZIZ = config.LIZIZ;
        C069M c069m = config.LJI;
        LayerConfig layerConfig = c069m.LIZIZ;
        C067P c067p = layerConfig.LJIIJJI;
        c067p = c067p == null ? new C067P() : c067p;
        this.LIZJ = c067p;
        C066T c066t = layerConfig.LJIIJ;
        this.LIZLLL = c069m.LIZIZ();
        ITemplateDelagateHolder iTemplateDelagateHolder = config.LJI.LIZIZ.LJII;
        this.LJ = iTemplateDelagateHolder;
        C1622106Gq c1622106Gq = new C1622106Gq();
        c1622106Gq.LIZIZ = this;
        Intrinsics.checkNotNullParameter(c066t, "<set-?>");
        c1622106Gq.LIZJ = c066t;
        c1622106Gq.LIZLLL = c067p;
        linkedHashMap.put(TetrisElementAttribute.class, c1622106Gq);
        C1622006Gp c1622006Gp = new C1622006Gp();
        c1622006Gp.LIZIZ = this;
        c1622006Gp.LIZJ = c066t;
        c1622006Gp.LIZLLL = c067p;
        c1622006Gp.LJ = iTemplateDelagateHolder;
        linkedHashMap.put(ContainerElementAttribute.class, c1622006Gp);
        linkedHashMap.put(InterfaceC16001068e.class, new C1622306Gs());
        ElementBuilderMap elementBuilderMapLIZ = config.LJI.LIZ();
        if (elementBuilderMapLIZ != null && !elementBuilderMapLIZ.isEmpty()) {
            linkedHashMap.putAll(elementBuilderMapLIZ);
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            AbstractC1622206Gr abstractC1622206Gr = (AbstractC1622206Gr) ((Map.Entry) it.next()).getValue();
            LayerContext layerContext = this.LIZIZ;
            abstractC1622206Gr.getClass();
            Intrinsics.checkNotNullParameter(layerContext, "<set-?>");
            abstractC1622206Gr.LIZ = layerContext;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008a  */
    @Override // X.InterfaceC1622506Gu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.live.core.tetris.layer.core.element.Element<?> LIZ(com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType r8, X.InterfaceC16002068f r9) {
        /*
            r7 = this;
            java.lang.String r0 = "elementType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "elementAttribute"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            boolean r0 = r9 instanceof X.AbstractC1621106Gg
            r3 = 0
            java.lang.String r1 = "<this>"
            if (r0 == 0) goto L67
            r0 = r9
            X.06Gg r0 = (X.AbstractC1621106Gg) r0
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            X.065z r2 = r0.LJJIFFI()
            boolean r0 = r2 instanceof X.InterfaceC1621406Gj
            r1 = 0
            if (r0 == 0) goto L5d
            X.06Gk r6 = new X.06Gk
            r6.<init>()
        L25:
            java.lang.String r5 = " ."
            if (r6 == 0) goto La7
            java.lang.Class r0 = r6.getClass()
            java.lang.Class r4 = r7.LIZIZ(r0)
            if (r4 == 0) goto L3d
            java.util.Map<java.lang.Class<? extends X.068f>, X.06Gr<? extends X.068f>> r0 = r7.LIZ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r3 = r0.get(r4)
            X.06Gr r3 = (X.AbstractC1622206Gr) r3
        L3d:
            boolean r0 = r3 instanceof X.AbstractC1622206Gr
            if (r0 == 0) goto L8e
            if (r3 == 0) goto L8e
            com.bytedance.android.live.core.tetris.layer.core.element.Element r2 = r3.LIZ(r6)
            r2.getClass()
            java.lang.String r1 = "<set-?>"
            r2.e = r8
            X.06Kd r0 = r7.LIZLLL
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r2.i = r0
            X.067P r0 = r7.LIZJ
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r2.j = r0
            return r2
        L5d:
            boolean r0 = r2 instanceof X.InterfaceC1621606Gl
            if (r0 == 0) goto L8a
            X.06Gm r6 = new X.06Gm
            r6.<init>()
            goto L25
        L67:
            boolean r0 = r9 instanceof X.AbstractC1621006Gf
            if (r0 == 0) goto L8c
            r0 = r9
            X.06Gf r0 = (X.AbstractC1621006Gf) r0
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            X.065z r2 = r0.LJJI()
            boolean r0 = r2 instanceof X.InterfaceC1621406Gj
            r1 = 1
            if (r0 == 0) goto L80
            X.06Gk r6 = new X.06Gk
            r6.<init>()
            goto L25
        L80:
            boolean r0 = r2 instanceof X.InterfaceC1621606Gl
            if (r0 == 0) goto L8a
            X.06Gm r6 = new X.06Gm
            r6.<init>()
            goto L25
        L8a:
            r6 = r3
            goto L25
        L8c:
            r6 = r9
            goto L25
        L8e:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "There is no ElementBuilder for "
            r1.append(r0)
            r1.append(r4)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        La7:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "There is no ElementAttribute for "
            r1.append(r0)
            r1.append(r9)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1621806Gn.LIZ(com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType, X.068f):com.bytedance.android.live.core.tetris.layer.core.element.Element");
    }
}
