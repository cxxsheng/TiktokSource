package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.0C9Z, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C9Z extends C1627510sLS {
    public static final /* synthetic */ int c = 0;
    public DataCenter b;

    public static boolean al1() {
        return ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isCurrentUserIsSinger();
    }

    public final int Zk1() {
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            return iInteractService.getCurrentScene();
        }
        return 0;
    }

    public final IRoom getMRoom() {
        IRoom value;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room == null || (value = room.getValue()) == null) {
            return (IRoom) C21248617yr.LIZLLL(IRoom.class);
        }
        return value;
    }

    public final boolean isAnchor() {
        Boolean boolIsAnchor = C309360Bxj.LJIIJ().isAnchor();
        if (boolIsAnchor != null) {
            return boolIsAnchor.booleanValue();
        }
        return false;
    }
}
