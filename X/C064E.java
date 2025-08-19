package X;

import android.view.ViewGroup;
import com.bytedance.android.live.core.performance.layer.LayerFrameworkOptHelper;
import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.template.ITemplateContext;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.utils.landscape.LandscapeNewStyleUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.064E, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C064E extends AbstractC1621106Gg<C1567305y8> implements InterfaceC1621406Gj<C1567305y8>, C06A3<C1567305y8>, AnonymousClass0670<C1567305y8> {
    @Override // X.AnonymousClass0670
    public final ViewGroup LJ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return null;
    }

    @Override // X.InterfaceC1621406Gj
    public final Widget LJIIL(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return null;
    }

    @Override // X.C06A3
    public final /* synthetic */ void LJIILIIL() {
    }

    @Override // X.InterfaceC1621406Gj
    public final void LJIILJJIL(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
    }

    @Override // X.AbstractC1621106Gg
    public final C064W LJJ() {
        return this;
    }

    @Override // X.AbstractC1621106Gg
    public final C06A3 LJJI() {
        return this;
    }

    @Override // X.AbstractC1621106Gg
    public final InterfaceC15944065z LJJIFFI() {
        return this;
    }

    @Override // X.InterfaceC1621406Gj
    public final Class<? extends Widget> LJII() {
        return C1627540sLV.class;
    }

    @Override // X.AnonymousClass0670
    public final LayerType getLayerType() {
        return C15821061g.LJI;
    }

    @Override // X.InterfaceC15944065z
    public final ElementType LJIIJJI(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return C15909064q.LJIIIIZZ;
    }

    @Override // X.InterfaceC1621406Gj
    public final boolean LJIIIIZZ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        LayerFrameworkOptHelper.LIZ.getClass();
        return LayerFrameworkOptHelper.LIZIZ();
    }

    @Override // X.AnonymousClass0670
    public final Integer LJIIIZ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return Integer.valueOf(R.id.x_2_res_0x7f0a9e9e);
    }

    @Override // X.C06A3
    public final boolean LIZJ(LayerContext layerContext) {
        Room room;
        RoomAuthStatus roomAuthStatus;
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        DataCenter dataCenter = layerContext2.getDataCenter();
        if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null) {
            RoomAuthStatus roomAuthStatus2 = room.getRoomAuthStatus();
            if (((roomAuthStatus2 != null && roomAuthStatus2.enableShortTouch()) || ((roomAuthStatus = room.getRoomAuthStatus()) != null && roomAuthStatus.enableEnhancedTouch())) && !LandscapeNewStyleUtils.LIZIZ() && !C064U.LIZ(layerContext2.getDataCenter())) {
                ITemplateContext templateContext = layerContext2.getTemplateContext();
                if (templateContext == null || !templateContext.canUseTemplate() || !templateContext.needHideOldElement(layerContext2.getElementList().getLandscapeTopRightBanner())) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
