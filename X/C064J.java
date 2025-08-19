package X;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.livesdk.chatroom.event.LinkCrossRoomEvent;
import com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.AnchorPortraitPKAndMultiCompositeWidget;
import com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.AudiencePortraitPKAndMultiCompositeWidget;
import com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.PKAndMultiCompositeWidget;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.064J, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C064J extends AbstractC1621006Gf<C1567305y8> implements InterfaceC1621406Gj<C1567305y8>, C06A3<C1567305y8> {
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
        return C15909064q.LJLJJI;
    }

    @Override // X.InterfaceC1621406Gj
    public final Widget LJIIL(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(layerContext);
        if (interfaceC1540405tnLIZIZ != null) {
            if (interfaceC1540405tnLIZIZ.LP0()) {
                return new AnchorPortraitPKAndMultiCompositeWidget();
            }
            if (interfaceC1540405tnLIZIZ.isAudienceLandscape()) {
                return new PKAndMultiCompositeWidget() { // from class: X.05x3
                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.PKAndMultiCompositeWidget, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.PKAndMultiCompositeWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
                    public final void onCreate() {
                        super.onCreate();
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.PKAndMultiCompositeWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
                    public final void onDestroy() {
                        super.onDestroy();
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.PKAndMultiCompositeWidget
                    public final boolean th() {
                        return DigHoleScreenUtil.LIZIZ(getContext(), false, false);
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.PKAndMultiCompositeWidget
                    public final void Ah() {
                        View viewCz0;
                        Room room = getRoom();
                        if (room != null && room.isLiveTypeAudio() && (viewCz0 = Cz0()) != null) {
                            viewCz0.setVisibility(8);
                        }
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.PKAndMultiCompositeWidget
                    public final void xh() {
                        View viewCz0;
                        Room room = getRoom();
                        if (room != null && room.isLiveTypeAudio() && (viewCz0 = Cz0()) != null) {
                            viewCz0.setVisibility(0);
                        }
                    }

                    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate.PKAndMultiCompositeWidget
                    public final void onPkStateChanged(LinkCrossRoomEvent event) {
                        InterfaceC1572905z2 interfaceC1572905z2LIZ;
                        InterfaceC1560705x4 interfaceC1560705x4;
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (!Qj0()) {
                            return;
                        }
                        super.onPkStateChanged(event);
                        LayerContext componentContext = getComponentContext();
                        if (componentContext != null && (interfaceC1572905z2LIZ = componentContext.LIZ()) != null && (interfaceC1560705x4 = (InterfaceC1560705x4) interfaceC1572905z2LIZ.getAbility(InterfaceC1560705x4.class)) != null) {
                            interfaceC1560705x4.Mi0(event);
                        }
                    }
                };
            }
            if (interfaceC1540405tnLIZIZ.isAudiencePortrait()) {
                return new AudiencePortraitPKAndMultiCompositeWidget();
            }
        }
        return new AudiencePortraitPKAndMultiCompositeWidget();
    }
}
