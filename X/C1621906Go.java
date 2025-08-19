package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.element.ElementBuilderMap;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Go, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1621906Go implements InterfaceC1622506Gu {
    public final ElementBuilderMap LIZ;
    public final C1631206Kd LIZIZ;
    public final C067P LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public final Class<InterfaceC16002068f> LIZIZ(Class<?> cls) {
        if (!InterfaceC16002068f.class.isAssignableFrom(cls) || Intrinsics.areEqual(cls, Object.class)) {
            return null;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        Intrinsics.checkNotNullExpressionValue(interfaces, "getInterfaces(...)");
        for (Class<InterfaceC16002068f> cls2 : interfaces) {
            if (InterfaceC16002068f.class.isAssignableFrom(cls2)) {
                return cls2;
            }
        }
        Class<? super Object> superclass = cls.getSuperclass();
        Intrinsics.checkNotNull(superclass, "null cannot be cast to non-null type java.lang.Class<*>");
        return LIZIZ(superclass);
    }

    @Override // X.InterfaceC1622506Gu
    public final Element<?> LIZ(ElementType elementType, InterfaceC16002068f elementAttribute) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        Intrinsics.checkNotNullParameter(elementAttribute, "elementAttribute");
        Class<InterfaceC16002068f> clsLIZIZ = LIZIZ(elementAttribute.getClass());
        Intrinsics.checkNotNull(clsLIZIZ);
        AbstractC1622206Gr abstractC1622206Gr = (AbstractC1622206Gr) this.LIZ.get((Object) clsLIZIZ);
        if (abstractC1622206Gr != null) {
            Element<?> elementLIZ = abstractC1622206Gr.LIZ(elementAttribute);
            C1631206Kd c1631206Kd = this.LIZIZ;
            elementLIZ.getClass();
            Intrinsics.checkNotNullParameter(c1631206Kd, "<set-?>");
            elementLIZ.i = c1631206Kd;
            C067P c067p = this.LIZJ;
            Intrinsics.checkNotNullParameter(c067p, "<set-?>");
            elementLIZ.j = c067p;
            elementLIZ.e = elementType;
            return elementLIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("There is no ElementBuilder for ");
        sb.append(clsLIZIZ);
        sb.append(" .");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public C1621906Go(ElementBuilderMap elementBuilderMap, LayerContext layerContext, C1631206Kd layerEventDispatcher, C067P processChains) {
        Intrinsics.checkNotNullParameter(elementBuilderMap, "elementBuilderMap");
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(layerEventDispatcher, "layerEventDispatcher");
        Intrinsics.checkNotNullParameter(processChains, "processChains");
        this.LIZ = elementBuilderMap;
        this.LIZIZ = layerEventDispatcher;
        this.LIZJ = processChains;
        Iterator<Map.Entry<Class<? extends InterfaceC16002068f>, AbstractC1622206Gr<? extends InterfaceC16002068f>>> it = elementBuilderMap.entrySet().iterator();
        while (it.hasNext()) {
            AbstractC1622206Gr<? extends InterfaceC16002068f> value = it.next().getValue();
            value.getClass();
            value.LIZ = layerContext;
        }
    }
}
