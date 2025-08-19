package X;

import androidx.core.app.NotificationManagerCompat;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import kotlin.Pair;

/* renamed from: X.0a5B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925500a5B implements InterfaceC947170ae8 {
    @Override // X.InterfaceC947170ae8
    public final void isSaas() {
    }

    @Override // X.InterfaceC947170ae8
    public final boolean LIZ() {
        return LiveFlavorUtils.LIZIZ;
    }

    @Override // X.InterfaceC947170ae8
    public final String getLivePushOpenType() {
        Pair<Integer, String> livePushOpenType;
        String second;
        IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
        if (iMiddlewareHostBusiness == null || (livePushOpenType = iMiddlewareHostBusiness.getLivePushOpenType()) == null || (second = livePushOpenType.getSecond()) == null) {
            return "";
        }
        return second;
    }

    @Override // X.InterfaceC947170ae8
    public final boolean isMultiTabAvailable() {
        Boolean boolIsMultiTabAvailable;
        IMiddlewareHostAction iMiddlewareHostAction = (IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class);
        if (iMiddlewareHostAction != null && (boolIsMultiTabAvailable = iMiddlewareHostAction.isMultiTabAvailable()) != null) {
            return boolIsMultiTabAvailable.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC947170ae8
    public final boolean LJI() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJI;
        MiddlewareRoomContext.y8.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, null);
        if (middlewareRoomContextLIZ != null && (interfaceC1162204ZtLJI = middlewareRoomContextLIZ.LJI()) != null) {
            return interfaceC1162204ZtLJI.getValue().booleanValue();
        }
        return false;
    }

    public C925500a5B() {
        Pair<Integer, String> livePushOpenType;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJI;
        Boolean boolIsMultiTabAvailable;
        IMiddlewareHostAction iMiddlewareHostAction = (IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class);
        if (iMiddlewareHostAction != null && (boolIsMultiTabAvailable = iMiddlewareHostAction.isMultiTabAvailable()) != null) {
            boolIsMultiTabAvailable.booleanValue();
        }
        MiddlewareRoomContext.y8.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, null);
        if (middlewareRoomContextLIZ != null && (interfaceC1162204ZtLJI = middlewareRoomContextLIZ.LJI()) != null) {
            interfaceC1162204ZtLJI.getValue().booleanValue();
        }
        IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
        if (iMiddlewareHostBusiness != null && (livePushOpenType = iMiddlewareHostBusiness.getLivePushOpenType()) != null) {
            livePushOpenType.getSecond();
        }
        NotificationManagerCompat.from(C442650HHg.LIZ()).areNotificationsEnabled();
        boolean z = LiveFlavorUtils.isDouyin;
    }
}
