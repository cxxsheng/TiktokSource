package X;

import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.vscore_api.tab.MultiTabType;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06BN, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06BN extends C067E<C1567305y8> implements InterfaceC16047069y<C1567305y8> {
    @Override // X.C06LK
    public final Class<? extends Widget> LIZIZ() {
        return LiveToolbarWidget.class;
    }

    @Override // X.C067E, X.C06LK
    public final boolean isHighPriorityAsyncLoad() {
        return WidgetFrameworkOptHelper.LJ();
    }

    @Override // X.C06LK
    public final boolean loadAsync() {
        return WidgetFrameworkOptHelper.LJ();
    }

    @Override // X.InterfaceC16047069y
    public final MultiTabType LJFF(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return MultiTabType.PUBLIC_INTERACT_TAB;
    }

    @Override // X.InterfaceC16039069q
    public final boolean LJI(LayerContext layerContext) {
        C1567305y8 layerContext2 = (C1567305y8) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        return C06BO.LIZ(layerContext2);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final ElementType LJIILLIIL(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        return layerContext2.getElementList().getToolbar();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
    public final double audiencePortraitPriority(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return 0.1d;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final LayerIndex LJIIZILJ(LayerContext layerContext) {
        C1567205y7 layerContext2 = (C1567205y7) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        if (C1618306Fe.LJIIJ(layerContext2)) {
            return LayerIndex.INDEX_5;
        }
        return LayerIndex.INDEX_4;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final boolean LJIILL(LayerContext layerContext) {
        C1567205y7 layerContext2 = (C1567205y7) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        if ((C1618306Fe.LJII(layerContext2) && C06AF.LIZJ(layerContext2)) || C06AF.LIZ(layerContext2) || C06AF.LIZIZ(layerContext2)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    public final ElementConstraint LJIJI(LayerContext layerContext) {
        C1567205y7 layerContext2 = (C1567205y7) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        float f = 8.0f;
        float f2 = 20.0f;
        if (C1618306Fe.LJIIJ(layerContext2)) {
            ElementConstraint elementConstraint = new ElementConstraint(0.0f, 3);
            if (PadConfigUtils.LIZJ()) {
                f = 20.0f;
            }
            if (!PadConfigUtils.LIZJ()) {
                f2 = 12.0f;
            }
            ElementConstraint.Side side = ElementConstraint.Side.BOTTOM;
            elementConstraint.LJ(side, side, f);
            ElementConstraint.Side side2 = ElementConstraint.Side.RIGHT;
            elementConstraint.LJ(side2, side2, f2);
            return elementConstraint;
        }
        if (!PadConfigUtils.LIZJ()) {
            f2 = 10.0f;
        }
        if (!C1618306Fe.LJ(layerContext2)) {
            f = 0.0f;
        }
        ElementConstraint elementConstraint2 = new ElementConstraint(-2.0f, 36.0f);
        ElementConstraint.Side side3 = ElementConstraint.Side.RIGHT;
        elementConstraint2.LJ(side3, side3, f);
        ElementConstraint.Side side4 = ElementConstraint.Side.BOTTOM;
        elementConstraint2.LJ(side4, side4, f2);
        elementConstraint2.LJIIIIZZ = false;
        return elementConstraint2;
    }
}
