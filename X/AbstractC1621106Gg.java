package X;

import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Gg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public abstract class AbstractC1621106Gg<T extends LayerContext> extends LayerDescriptor<T> implements InterfaceC16002068f {
    public abstract C064W<T> LJJ();

    public abstract C06A3<T> LJJI();

    public abstract InterfaceC15944065z<T> LJJIFFI();

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    @Deprecated(message = "no more use")
    public final LayerType LJIJJLI() {
        C064W<T> c064wLJJ = LJJ();
        if (c064wLJJ instanceof InterfaceC1621206Gh) {
            return ((InterfaceC1621206Gh) c064wLJJ).getLayerType();
        }
        if (c064wLJJ instanceof AnonymousClass0670) {
            return ((AnonymousClass0670) c064wLJJ).getLayerType();
        }
        return LayerType.LIZJ;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    @Deprecated(message = "no more use", replaceWith = @ReplaceWith(expression = "getLoadConfig().needLoad(layerContext)", imports = {}))
    public final boolean LJIILL(T layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LJJI().LIZJ(layerContext);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    @Deprecated(message = "no more use", replaceWith = @ReplaceWith(expression = "getComponentConfig().elementType(layerContext)", imports = {}))
    public final ElementType LJIILLIIL(T layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LJJIFFI().LJIIJJI(layerContext);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    @Deprecated(message = "no more use")
    public final LayerIndex LJIIZILJ(T layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        C064W<T> c064wLJJ = LJJ();
        if (c064wLJJ instanceof InterfaceC1621206Gh) {
            return ((InterfaceC1621206Gh) c064wLJJ).getLayerIndex();
        }
        if (c064wLJJ instanceof AnonymousClass0670) {
            return LayerIndex.INDEX_XML;
        }
        return LayerIndex.INDEX_SERVICE;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    @Deprecated(message = "no more use")
    public final ElementConstraint LJIJI(T layerContext) {
        InterfaceC1621206Gh interfaceC1621206Gh;
        ElementConstraint elementConstraintLIZLLL;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        C064W<T> c064wLJJ = LJJ();
        if (!(c064wLJJ instanceof InterfaceC1621206Gh) || (interfaceC1621206Gh = (InterfaceC1621206Gh) c064wLJJ) == null || (elementConstraintLIZLLL = interfaceC1621206Gh.LIZLLL()) == null) {
            return new ElementConstraint(0.0f, 3);
        }
        return elementConstraintLIZLLL;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    @Deprecated(message = "no more use")
    public final C1627306Iq LJIJJ(T layerContext) {
        InterfaceC1621206Gh interfaceC1621206Gh;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        C064W<T> c064wLJJ = LJJ();
        if (!(c064wLJJ instanceof InterfaceC1621206Gh) || (interfaceC1621206Gh = (InterfaceC1621206Gh) c064wLJJ) == null) {
            return null;
        }
        return interfaceC1621206Gh.LJIIJ();
    }
}
