package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.PopularCardIconModel;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdkapi.arch.CommonRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.Widget;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.064X, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C064X extends AbstractC1621006Gf<C1567305y8> implements InterfaceC1621406Gj<C1567305y8>, C06A3<C1567305y8> {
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

    @Override // X.C06A3
    public final boolean LIZJ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return true;
    }

    @Override // X.InterfaceC1621406Gj
    public final boolean LJIIIIZZ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return false;
    }

    @Override // X.InterfaceC15944065z
    public final ElementType LJIIJJI(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return C15909064q.LJZ;
    }

    @Override // X.InterfaceC1621406Gj
    public final Widget LJIIL(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return new MiddlewareRoomWidget() { // from class: X.05xw
            public InterfaceC1540405tn a;

            @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
            public final void onDestroy() {
                super.onDestroy();
                C1633706Lc.LIZLLL(this);
            }

            @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
            public final void onCreate() {
                CommonRoomContext commonRoomContext;
                InterfaceC1162204Zt<Room> room;
                Room value;
                MiddlewareRoomContext middlewareRoomContext;
                InterfaceC1702406ep<InterfaceC1627400sLH> interfaceC1702406epNm1;
                super.onCreate();
                C1633706Lc.LIZJ(this);
                InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(getComponentContext());
                this.a = interfaceC1540405tnLIZIZ;
                if (this.dataContext != null && interfaceC1540405tnLIZIZ != null && interfaceC1540405tnLIZIZ.LP0()) {
                    C1627510sLS c1627510sLS = this.dataContext;
                    InterfaceC1627400sLH value2 = null;
                    if ((c1627510sLS instanceof RoomContext) && (middlewareRoomContext = (MiddlewareRoomContext) c1627510sLS) != null && (interfaceC1702406epNm1 = middlewareRoomContext.Nm1()) != null) {
                        value2 = interfaceC1702406epNm1.getValue();
                    }
                    if (LiveFlavorUtils.isDylite) {
                        C1627510sLS c1627510sLS2 = this.dataContext;
                        if ((!(c1627510sLS2 instanceof RoomContext) || (commonRoomContext = (CommonRoomContext) c1627510sLS2) == null || (room = commonRoomContext.getRoom()) == null || (value = room.getValue()) == null || !value.isStar()) && value2 != null) {
                            value2.tB(PopularCardIconModel.class);
                        }
                    }
                }
                Gson gson = C937190aO2.LIZ;
            }
        };
    }
}
