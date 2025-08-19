package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerType;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.livesdk.vscore_api.tab.MultiTabType;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Cu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1612106Cu extends C06D2 implements InterfaceC16047069y<C1567305y8> {
    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerElementAttribute
    public final int customizeContainerId() {
        return R.id._1e__res_0x7f0ab292;
    }

    @Override // X.C06IA
    public final ContainerType LJJIFFI() {
        Map<String, ContainerType> map = C1612306Cw.LIZ;
        return C1612306Cw.LJIILJJIL;
    }

    @Override // X.InterfaceC16047069y
    public final MultiTabType LJFF(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return MultiTabType.PUBLIC_INTERACT_TAB;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final LayerIndex LJIIZILJ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LayerIndex.INDEX_2;
    }

    @Override // X.InterfaceC16039069q
    public final boolean LJI(LayerContext layerContext) {
        C1567305y8 layerContext2 = (C1567305y8) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        return C06BO.LIZ(layerContext2);
    }

    @Override // X.C06IA
    public final ElementConstraint LJJI(C1567305y8 layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return C15961066q.LIZ();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
    public final double anchorPriority(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return 0.1d;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
    public final double audiencePortraitPriority(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return 0.2d;
    }
}
