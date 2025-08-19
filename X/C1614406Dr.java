package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.tetris.template.ITemplateContext;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.IBaseDiggService;
import com.bytedance.android.livesdk.interactivity.api.IDiggService;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Dr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1614406Dr extends C067E<C1567305y8> {
    @Override // X.C06LK
    public final boolean loadAsync() {
        return true;
    }

    @Override // X.C06LK
    public final Class<? extends Widget> LIZIZ() {
        IBaseDiggService iBaseDiggService = (IBaseDiggService) ServiceManager.getService(IDiggService.class);
        if (iBaseDiggService != null) {
            return iBaseDiggService.digAccessibilityWidget();
        }
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final LayerIndex LJIIZILJ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LayerIndex.INDEX_2;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final ElementType LJIILLIIL(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        return layerContext2.getElementList().getDigAccessibility();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
    public final double audiencePortraitPriority(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return 1.1d;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    public final ElementConstraint LJIJI(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LJIJ(AFLambdaS355S0000000_3.get$arr$(614));
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final boolean LJIILL(LayerContext layerContext) {
        ITemplateContext templateContext;
        C1567205y7 layerContext2 = (C1567205y7) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        if (C06AF.LIZ(layerContext2) || !C1618306Fe.LJIIJ(layerContext2)) {
            return false;
        }
        ITemplateContext templateContext2 = layerContext2.getTemplateContext();
        if ((templateContext2 == null || !templateContext2.canTemplateElementLoad("anchor_avatar")) && ((templateContext = layerContext2.getTemplateContext()) == null || !templateContext.canTemplateElementLoad("media_title"))) {
            return false;
        }
        return true;
    }
}
