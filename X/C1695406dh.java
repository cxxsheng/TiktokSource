package X;

import com.bytedance.android.live.room.IExternalFunctionInjector;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.room.service.ExternalFunctionInjectorService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06dh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1695406dh implements InterfaceC1706306fS, C07VH {
    @Override // X.InterfaceC1706306fS
    public final void LIZIZ() {
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1706306fS
    public final void LIZJ() {
        ExternalFunctionInjectorService.Companion.getClass();
        C1772406q7.LIZLLL(false);
    }

    @Override // X.InterfaceC1706306fS
    public final C1617280s4x LIZ(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new C1617280s4x(dataCenter);
    }

    @Override // X.InterfaceC1706306fS
    public final C06KX createLiveRoomMessageHandler(IMessageManager messageManager) {
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        return new C06KX(messageManager);
    }

    @Override // X.InterfaceC1706306fS
    public final void clearLiveRoomController(String roomId, int i) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        IExternalFunctionInjector iExternalFunctionInjector = (IExternalFunctionInjector) ServiceManager.getService(IExternalFunctionInjector.class);
        if (iExternalFunctionInjector != null) {
            iExternalFunctionInjector.clearLiveRoomController(roomId, i);
        }
    }
}
