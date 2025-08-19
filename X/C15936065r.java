package X;

import android.util.SparseArray;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.AbsKtvControlWidget;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.065r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15936065r extends AbstractC1621006Gf<C1567305y8> implements InterfaceC1621406Gj<C1567305y8>, C06A3<C1567305y8> {
    @Override // X.InterfaceC1621406Gj
    public final Class<? extends Widget> LJII() {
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
    public final boolean LJIIIIZZ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return false;
    }

    @Override // X.InterfaceC15944065z
    public final ElementType LJIIJJI(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return C15909064q.LJJJJIZL;
    }

    @Override // X.InterfaceC1621406Gj
    public final Widget LJIIL(LayerContext layerContext) {
        final InterfaceC1554905w8 interfaceC1554905w8LIZ;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(layerContext);
        if (interfaceC1540405tnLIZIZ != null && (interfaceC1554905w8LIZ = C1572805z1.LIZ(layerContext)) != null) {
            InterfaceC639450Ovs liveStream = interfaceC1540405tnLIZIZ.getLiveStream();
            InterfaceC269770Aay interfaceC269770Aay = new InterfaceC269770Aay() { // from class: X.065s
                {
                    new SparseArray();
                }

                @Override // X.InterfaceC269770Aay
                public final void LLILLIZIL(Widget widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    interfaceC1554905w8LIZ.k10(widget);
                }

                @Override // X.InterfaceC269770Aay
                public final void LIZ(AbsKtvControlWidget.WidgetType type, Widget widget) {
                    Intrinsics.checkNotNullParameter(type, "type");
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    switch (C650670PXi.LIZ[type.ordinal()]) {
                        case 1:
                        case 2:
                        case 3:
                            interfaceC1554905w8LIZ.Uf0(R.id.nzi, widget, true, false);
                            break;
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                            interfaceC1554905w8LIZ.K11(widget, true, false);
                            break;
                    }
                }
            };
            IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
            if (iKtvService != null) {
                return iKtvService.getKtvControlWidget(interfaceC269770Aay, liveStream);
            }
            return null;
        }
        return null;
    }

    @Override // X.C06A3
    public final boolean LIZJ(LayerContext layerContext) {
        IRoom value;
        IRoom value2;
        IRoomSpecificSceneTypeInfo sceneTypeInfo;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        InterfaceC1162204Zt<IRoom> room = C313670CBe.LJ().getRoom();
        LiveMode liveMode = null;
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        if (!C1732906jk.LIZ(value, "KtvControl") || !Intrinsics.areEqual(C313670CBe.LJ().isAnchor(), Boolean.FALSE)) {
            InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(layerContext);
            if (interfaceC1540405tnLIZIZ != null) {
                liveMode = interfaceC1540405tnLIZIZ.getLiveMode();
            }
            if (liveMode != LiveMode.MEDIA) {
                InterfaceC1162204Zt<IRoom> room2 = C313670CBe.LJ().getRoom();
                if (room2 != null && (value2 = room2.getValue()) != null && (sceneTypeInfo = value2.getSceneTypeInfo()) != null && sceneTypeInfo.isLandscapeVerticalRoom() == 1) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }
}
