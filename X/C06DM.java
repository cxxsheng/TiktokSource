package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.ChatTabPadLandscapePlaceHolder;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.MultiTabManagerImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06DM, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06DM extends TetrisDescriptor<MiddlewareBaseLayerContext> {
    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute
    public final Tetris LIZ() {
        return new ChatTabPadLandscapePlaceHolder();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final ElementType LJIILLIIL(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return C06D6.LIZLLL;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final LayerIndex LJIIZILJ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LayerIndex.INDEX_10;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final boolean LJIILL(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        if (PadConfigUtils.LIZJ() && MultiTabManagerImpl.LIZ.LJI(layerContext2.getDataCenter())) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    public final ElementConstraint LJIJI(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        ElementConstraint elementConstraint = new ElementConstraint(-1.0f, 370.0f);
        elementConstraint.LIZ(ElementType.LIZLLL, null);
        return elementConstraint;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    public final C1627306Iq LJIJJ(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        C1627306Iq c1627306Iq = new C1627306Iq();
        c1627306Iq.LIZIZ(layerContext2.getElementList().getChannelLinkFloatWindow());
        return c1627306Iq;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
    public final double audiencePortraitPriority(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        if (C06DN.LIZLLL(layerContext2)) {
            return 0.1d;
        }
        return super.audiencePortraitPriority(layerContext2);
    }
}
