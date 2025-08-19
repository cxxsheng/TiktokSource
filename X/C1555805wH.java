package X;

import com.bytedance.android.live.core.tetris.componentx.component.ComponentCenter;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05wH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1555805wH implements C06LS {
    public final C1555105wA LIZ;
    public final Map<String, Long> LIZIZ;
    public final Map<String, Long> LIZJ;

    @Override // X.C06LS
    public final void LIZ(Element element) {
        Intrinsics.checkNotNullParameter(element, "element");
    }

    @Override // X.C06LS
    public final void LIZIZ(Element element) {
        Intrinsics.checkNotNullParameter(element, "element");
    }

    @Override // X.C06LS
    public final void LIZJ(ComponentCenter componentCenter) {
        Intrinsics.checkNotNullParameter(componentCenter, "componentCenter");
    }

    @Override // X.C06LS
    public final void LJ(Element element, InterfaceC1625206Hv component) {
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(component, "component");
    }

    @Override // X.C06LS
    public final void LJI(ElementType elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
    }

    @Override // X.C06LS
    public final void LJII(InterfaceC1625206Hv<LayerContext> component) {
        Intrinsics.checkNotNullParameter(component, "component");
    }

    @Override // X.C06LS
    public final void LJIIIIZZ(LayerDescriptorList descriptors) {
        Intrinsics.checkNotNullParameter(descriptors, "descriptors");
    }

    @Override // X.C06LS
    public final void LJIIIZ(Element element, InterfaceC1625206Hv component) {
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(component, "component");
    }

    @Override // X.C06LS
    public final void LJIIJ(InterfaceC1625206Hv<LayerContext> component) {
        Intrinsics.checkNotNullParameter(component, "component");
    }

    @Override // X.C06LS
    public final void onDestroy() {
    }

    public C1555805wH(C1555105wA config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = new LinkedHashMap();
    }

    @Override // X.C06LS
    public final void LJFF(InterfaceC1625206Hv<LayerContext> component) {
        List<String> listLIZLLL;
        Intrinsics.checkNotNullParameter(component, "component");
        ElementType elementType = component.getElementType();
        if (elementType != null && (listLIZLLL = this.LIZ.LIZLLL()) != null && listLIZLLL.contains(elementType.getTag())) {
            this.LIZIZ.put(elementType.getTag(), Long.valueOf(System.currentTimeMillis()));
        }
    }

    @Override // X.C06LS
    public final void LIZLLL(InterfaceC1625206Hv<LayerContext> component) {
        List<String> listLIZLLL;
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(component, "component");
        ElementType elementType = component.getElementType();
        if (elementType != null && (listLIZLLL = this.LIZ.LIZLLL()) != null && listLIZLLL.contains(elementType.getTag())) {
            Long l = (Long) ((LinkedHashMap) this.LIZIZ).get(elementType.getTag());
            if (l != null) {
                jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
            } else {
                jCurrentTimeMillis = -1;
            }
            this.LIZJ.put(elementType.getTag(), Long.valueOf(jCurrentTimeMillis));
        }
    }
}
