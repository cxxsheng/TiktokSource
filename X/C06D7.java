package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.vscore_api.tab.MultiTabType;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.MultiTabManagerImpl;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06D7, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06D7 extends C067E<MiddlewareBaseLayerContext> implements InterfaceC16047069y<MiddlewareBaseLayerContext> {
    @Override // X.C06LK
    public final Class<? extends Widget> LIZIZ() {
        return null;
    }

    @Override // X.C06LK
    public final boolean loadAsync() {
        return true;
    }

    @Override // X.C067E, X.C06LK
    public final InterfaceC15965066u<? extends LayerContext> widgetFactory() {
        return new InterfaceC15965066u<MiddlewareBaseLayerContext>() { // from class: X.06F0
            @Override // X.InterfaceC15965066u
            public final Widget LIZ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                AnonymousClass0701.LJIJI(null, null);
                Object objProvideService = VSScopeUtil.INSTANCE.provideService(C06FA.class);
                Intrinsics.checkNotNull(objProvideService);
                return ((C06FA) objProvideService).LIZ();
            }
        };
    }

    @Override // X.InterfaceC16047069y
    public final MultiTabType LJFF(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return MultiTabType.PUBLIC_INTERACT_TAB;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final ElementType LJIILLIIL(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return C06D6.LIZ;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final LayerIndex LJIIZILJ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LayerIndex.INDEX_3;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    public final ElementConstraint LJIJI(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return C15961066q.LIZ();
    }

    @Override // X.InterfaceC16039069q
    public final boolean LJI(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        return MultiTabManagerImpl.LIZ.LJI(layerContext2.getDataCenter());
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final boolean LJIILL(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        if (C06DN.LIZJ(layerContext2) && MultiTabManagerImpl.LIZ.LJI(layerContext2.getDataCenter())) {
            return true;
        }
        return false;
    }
}
