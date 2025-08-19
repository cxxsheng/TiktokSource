package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.config.LIVE_RIGHT_CARD_CONTAINER_OPT;
import com.bytedance.android.livesdk.room.placeholder.widget.RightCardPlaceHolder;
import com.bytedance.android.livesdk.utils.landscape.LandscapeNewStyleUtils;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Dv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1614806Dv extends C067E<C1567205y7> {
    public static final int LIZLLL = C1621630sBy.LIZJ(54.0f);
    public final RightCardPlaceHolder LIZJ = new RightCardPlaceHolder();

    @Override // X.C06LK
    public final boolean loadAsync() {
        return false;
    }

    @Override // X.C06LK
    public final Class<? extends Widget> LIZIZ() {
        return RightCardPlaceHolder.class;
    }

    @Override // X.C067E, X.C06LK
    public final InterfaceC15965066u<C1567205y7> widgetFactory() {
        return new C15985067o(this.LIZJ, C1614906Dw.LIZ);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final ElementType LJIILLIIL(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        return layerContext2.getElementList().getRightExternalCardPlaceHolder();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    public final ElementConstraint LJIJI(LayerContext layerContext) {
        C1567205y7 layerContext2 = (C1567205y7) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        return C1614706Du.LIZ(layerContext2);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
    public final double audiencePortraitPriority(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return 0.1d;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final boolean LJIILL(LayerContext layerContext) {
        C1567205y7 layerContext2 = (C1567205y7) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        if (LandscapeNewStyleUtils.LIZIZ()) {
            return true;
        }
        return C1618306Fe.LJIIJ(layerContext2);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final LayerIndex LJIIZILJ(LayerContext layerContext) {
        C1567205y7 layerContext2 = (C1567205y7) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        if (C1618306Fe.LJII(layerContext2)) {
            return LayerIndex.INDEX_5;
        }
        return LayerIndex.INDEX_6;
    }

    @Override // X.C067E, X.C06LK
    public final ViewGroup widgetContainer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIVE_RIGHT_CARD_CONTAINER_OPT.INSTANCE.getValue().booleanValue()) {
            return new C1624230sGA(context);
        }
        return null;
    }
}
