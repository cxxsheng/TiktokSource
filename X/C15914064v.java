package X;

import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.064v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15914064v extends AbstractC1621006Gf<C1567305y8> implements InterfaceC1621406Gj<C1567305y8>, C06A3<C1567305y8> {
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

    @Override // X.AbstractC1621006Gf
    public final C06A3 LJJ() {
        return this;
    }

    @Override // X.AbstractC1621006Gf
    public final InterfaceC15944065z LJJI() {
        return this;
    }

    @Override // X.InterfaceC1621406Gj
    public final Class<? extends Widget> LJII() {
        InterfaceC15807060s interfaceC15807060s = (InterfaceC15807060s) C1713006gX.LIZLLL().LIZIZ().LIZ(InterfaceC15807060s.class);
        if (interfaceC15807060s != null) {
            return interfaceC15807060s.LIZIZ();
        }
        return null;
    }

    @Override // X.InterfaceC1621406Gj
    public final boolean LJIIIIZZ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return true;
    }

    @Override // X.InterfaceC15944065z
    public final ElementType LJIIJJI(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return C15909064q.LJIIZILJ;
    }

    @Override // X.C06A3
    public final boolean LIZJ(LayerContext layerContext) {
        Room roomLJIJ;
        C1567205y7 layerContext2 = (C1567205y7) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        Boolean value = LiveInfraSettingKeys.LIVE_INTERACTION_FRAMEWORK_USELESS_WIDGET_OPT_.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (value.booleanValue() || (roomLJIJ = C1618306Fe.LJIJ(layerContext2)) == null || !roomLJIJ.isStar() || C1713006gX.LIZLLL().LIZIZ().LIZ(InterfaceC15807060s.class) == null) {
            return false;
        }
        return true;
    }
}
