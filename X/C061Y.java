package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.plugin_api.LivePluginSPIManager;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.061Y, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C061Y extends MiddlewareRoomWidget implements InterfaceC15832061r {
    public InterfaceC1540405tn a;
    public InterfaceC1554905w8 b;
    public final C061Q c = new C061Q();

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.InterfaceC15832061r
    public final IMessage HV0() {
        IMessageManager iMessageManager;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
            iMessageManager.removeMessageListener(this.c);
        }
        return this.c.a;
    }

    public final void Ig() {
        InterfaceC1554905w8 interfaceC1554905w8;
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null && interfaceC1540405tn.Qj0() && (interfaceC1554905w8 = this.b) != null) {
            ElementType elementType = C15909064q.LIZ;
            interfaceC1554905w8.nB(C15909064q.LJJIJLIJ);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        C1572805z1.LJIILL(getComponentContext(), InterfaceC15832061r.class);
        this.a = null;
        this.b = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        IMessageManager iMessageManager;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        this.a = C1572805z1.LIZIZ(getComponentContext());
        this.b = C1572805z1.LIZ(getComponentContext());
        C1572805z1.LJIILJJIL(getComponentContext(), InterfaceC15832061r.class, this);
        LivePluginSPIManager.LJFF.getClass();
        if (LivePluginSPIManager.LIZIZ() && !LivePluginSPIManager.LIZJ()) {
            InterfaceC1540405tn interfaceC1540405tn = this.a;
            if (interfaceC1540405tn != null && interfaceC1540405tn.isAudienceLandscape()) {
                C2320471Fla c2320471Fla = (C2320471Fla) LivePluginSPIManager.LIZLLL(IBroadcastService.class);
                c2320471Fla.LJ(new C04QC<IBroadcastService>() { // from class: X.061f
                    @Override // X.C04QC
                    public final void onSuccess(IBroadcastService service, String track) {
                        Intrinsics.checkNotNullParameter(service, "service");
                        Intrinsics.checkNotNullParameter(track, "track");
                        this.LIZ.Ig();
                    }
                });
                c2320471Fla.LIZ.LIZ();
                c2320471Fla.LJI();
                c2320471Fla.LJFF("AudienceLandscapeInteractionFragment");
                return;
            }
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
                iMessageManager.addMessageListener(MessageType.LINKER.getIntType(), this.c);
            }
            LivePluginSPIManager.LJ(new C14NB() { // from class: X.061o
                @Override // X.C14NB
                public final void LIZ() {
                    this.LIZ.Ig();
                }
            });
            return;
        }
        Ig();
    }
}
