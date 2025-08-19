package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.room.api.screenrotation.entrance.checker.LandscapeEntranceChecker;
import com.bytedance.android.livesdk.chatroom.utils.VSMediaUIConfigHelper;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06FT, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06FT extends C06EF {
    public LandscapeEntranceChecker LIZJ;

    @Override // com.bytedance.android.live.core.tetris.template.config.IWidgetElementConfig, X.C06LK
    public final boolean loadAsync() {
        return false;
    }

    @Override // X.C06LK
    public final Class<? extends Widget> LIZIZ() {
        return C079M.class;
    }

    @Override // com.bytedance.android.live.core.tetris.template.config.IWidgetElementConfig, X.C06LK
    public final InterfaceC15965066u<? extends LayerContext> widgetFactory() {
        return new InterfaceC15965066u<LayerContext>() { // from class: X.06FV
            @Override // X.InterfaceC15965066u
            public final Widget LIZ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                C079M c079m = new C079M();
                LandscapeEntranceChecker landscapeEntranceChecker = this.LIZ.LIZJ;
                if (landscapeEntranceChecker != null) {
                    c079m.y = landscapeEntranceChecker;
                }
                return c079m;
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C06FT(C1567305y8 layerContext) {
        super(layerContext);
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
    }

    @Override // com.bytedance.android.live.core.tetris.template.config.IElementConfig
    public final ElementConstraint constraintToContainer(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return C15961066q.LIZ();
    }

    @Override // com.bytedance.android.live.core.tetris.template.config.IElementConfig
    public final ElementType elementType(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        return layerContext2.getElementList().getFullScreen();
    }

    @Override // com.bytedance.android.live.core.tetris.template.config.IElementConfig
    public final boolean canLoad(LayerContext layerContext) {
        C1567205y7 layerContext2 = (C1567205y7) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        if (PadConfigUtils.LIZJ()) {
            return false;
        }
        LandscapeEntranceChecker landscapeEntranceChecker = new LandscapeEntranceChecker(layerContext2.LIZIZ(), layerContext2.getDataCenter());
        this.LIZJ = landscapeEntranceChecker;
        if (!landscapeEntranceChecker.LIZIZ(C079Q.LIZ) || VSMediaUIConfigHelper.LIZJ(layerContext2.getDataCenter())) {
            return false;
        }
        return true;
    }
}
