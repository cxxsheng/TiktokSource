package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerElementAttribute;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.element.container.ContainerElement;
import com.bytedance.android.live.core.tetris.template.delegate.ITemplateDelagateHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Gp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1622006Gp extends AbstractC1622206Gr<ContainerElementAttribute> {
    public InterfaceC1622506Gu LIZIZ;
    public C068G LIZJ;
    public C067P LIZLLL;
    public ITemplateDelagateHolder LJ;

    @Override // X.AbstractC1622206Gr
    public final Element LIZ(InterfaceC16002068f interfaceC16002068f) {
        ContainerElementAttribute attribute = (ContainerElementAttribute) interfaceC16002068f;
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        InterfaceC1622506Gu interfaceC1622506Gu = this.LIZIZ;
        if (interfaceC1622506Gu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("elementFactory");
            interfaceC1622506Gu = null;
        }
        LayerContext layerContextLIZIZ = LIZIZ();
        ITemplateDelagateHolder iTemplateDelagateHolder = this.LJ;
        C067P c067p = this.LIZLLL;
        if (c067p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("processChains");
            c067p = null;
        }
        C068G c068g = this.LIZJ;
        if (c068g == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vmProvider");
            c068g = null;
        }
        return new ContainerElement(attribute, interfaceC1622506Gu, layerContextLIZIZ, iTemplateDelagateHolder, c067p, c068g);
    }
}
