package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.element.tetris.RecyclableTetrisElement;
import com.bytedance.android.live.core.tetris.layer.core.element.tetris.ServiceTetrisElement;
import com.bytedance.android.live.core.tetris.layer.core.element.tetris.TetrisElement;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Gq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1622106Gq extends AbstractC1622206Gr<TetrisElementAttribute> {
    public InterfaceC1622506Gu LIZIZ;
    public C068G LIZJ;
    public C067P LIZLLL;

    @Override // X.AbstractC1622206Gr
    public final Element LIZ(InterfaceC16002068f interfaceC16002068f) {
        TetrisElementAttribute attribute = (TetrisElementAttribute) interfaceC16002068f;
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        C067P c067p = null;
        if (attribute.isServiceTetris()) {
            InterfaceC1622506Gu interfaceC1622506Gu = this.LIZIZ;
            if (interfaceC1622506Gu == null) {
                Intrinsics.throwUninitializedPropertyAccessException("elementFactory");
                interfaceC1622506Gu = null;
            }
            LayerContext layerContextLIZIZ = LIZIZ();
            C068G c068g = this.LIZJ;
            if (c068g == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vmProvider");
                c068g = null;
            }
            C067P c067p2 = this.LIZLLL;
            if (c067p2 != null) {
                c067p = c067p2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("processChains");
            }
            return new ServiceTetrisElement(attribute, interfaceC1622506Gu, layerContextLIZIZ, c067p, c068g);
        }
        if (attribute.recyclable()) {
            InterfaceC1622506Gu interfaceC1622506Gu2 = this.LIZIZ;
            if (interfaceC1622506Gu2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("elementFactory");
                interfaceC1622506Gu2 = null;
            }
            LayerContext layerContextLIZIZ2 = LIZIZ();
            C068G c068g2 = this.LIZJ;
            if (c068g2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vmProvider");
                c068g2 = null;
            }
            C067P c067p3 = this.LIZLLL;
            if (c067p3 != null) {
                c067p = c067p3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("processChains");
            }
            return new RecyclableTetrisElement(attribute, interfaceC1622506Gu2, layerContextLIZIZ2, c067p, c068g2);
        }
        InterfaceC1622506Gu interfaceC1622506Gu3 = this.LIZIZ;
        if (interfaceC1622506Gu3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("elementFactory");
            interfaceC1622506Gu3 = null;
        }
        LayerContext layerContextLIZIZ3 = LIZIZ();
        C068G c068g3 = this.LIZJ;
        if (c068g3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vmProvider");
            c068g3 = null;
        }
        C067P c067p4 = this.LIZLLL;
        if (c067p4 != null) {
            c067p = c067p4;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("processChains");
        }
        return new TetrisElement(attribute, interfaceC1622506Gu3, layerContextLIZIZ3, c067p, c068g3);
    }
}
