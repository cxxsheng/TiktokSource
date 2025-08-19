package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Dx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1615006Dx extends C067E<C1567305y8> {
    public static final /* synthetic */ int LIZJ = 0;

    @Override // X.C06LK
    public final boolean loadAsync() {
        return false;
    }

    @Override // X.C06LK
    public final Class<? extends Widget> LIZIZ() {
        return C06JX.class;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final LayerIndex LJIIZILJ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LayerIndex.INDEX_0;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final boolean LJIILL(LayerContext layerContext) {
        C1567205y7 layerContext2 = (C1567205y7) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        return !C1618306Fe.LIZJ(layerContext2);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final ElementType LJIILLIIL(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        return layerContext2.getElementList().getShadowPlayer();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
    public final double audienceLandscapePriority(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return 0.1d;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
    public final double audiencePortraitPriority(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return 0.1d;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    public final ElementConstraint LJIJI(LayerContext layerContext) {
        float fLJIIJJI;
        C1567305y8 layerContext2 = (C1567305y8) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        DataCenter dataCenter = layerContext2.getDataCenter();
        VideoViewParams videoViewParams = null;
        if (dataCenter != null) {
            videoViewParams = (VideoViewParams) dataCenter.get("live_render_view_params", (String) null);
        }
        if (C1618306Fe.LJIIL(layerContext2)) {
            if (videoViewParams == null) {
                return C1615106Dy.LIZ(layerContext2);
            }
        } else if (videoViewParams == null) {
            ElementConstraint elementConstraint = new ElementConstraint(0.0f, 3);
            elementConstraint.LJIIJ = 8;
            return elementConstraint;
        }
        if (PadConfigUtils.LIZJ() && C1618306Fe.LJIIL(layerContext2) && OrientationUtils.LJIIL()) {
            fLJIIJJI = -1.0f;
        } else {
            fLJIIJJI = UtilityKotlinExtentionsKt.LJIIJJI(videoViewParams.b);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShadowPlayerTetrisDescriptor: generateConstraint,using param:");
        sb.append(videoViewParams);
        sb.append(",height = ");
        sb.append(fLJIIJJI);
        C06FP.LIZ(StringBuilderCache.release(sb));
        ElementConstraint elementConstraint2 = new ElementConstraint(UtilityKotlinExtentionsKt.LJIIJJI(videoViewParams.a), fLJIIJJI);
        ElementConstraint.Side side = ElementConstraint.Side.TOP;
        elementConstraint2.LJFF(side, side, videoViewParams.c);
        ElementConstraint.Side side2 = ElementConstraint.Side.LEFT;
        elementConstraint2.LJFF(side2, side2, 0);
        ElementConstraint.Side side3 = ElementConstraint.Side.RIGHT;
        elementConstraint2.LJFF(side3, side3, 0);
        return elementConstraint2;
    }
}
