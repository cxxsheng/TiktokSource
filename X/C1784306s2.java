package X;

import android.view.KeyEvent;
import android.view.ViewGroup;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastLiveScreenMode;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIHelper;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIManager;
import com.bytedance.android.livesdk.castscreen.views.bytecast.GameCastScreenLiveConnectWidgetForByteCast;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;

/* renamed from: X.06s2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1784306s2 implements InterfaceC1785106sA {
    public final /* synthetic */ GameCastScreenLiveConnectWidgetForByteCast LIZ;

    @Override // X.InterfaceC1785106sA
    public final /* synthetic */ void onKeyEvent(KeyEvent keyEvent) {
    }

    @Override // X.InterfaceC1785106sA
    public final LiveCastLiveScreenMode LIZJ() {
        return this.LIZ.uh();
    }

    @Override // X.InterfaceC1785106sA
    public final Room LJIIIIZZ() {
        return this.LIZ.d;
    }

    @Override // X.InterfaceC1785106sA
    public final Integer LIZIZ() {
        GameCastScreenLiveConnectWidgetForByteCast gameCastScreenLiveConnectWidgetForByteCast = this.LIZ;
        gameCastScreenLiveConnectWidgetForByteCast.getClass();
        ArrayList<String> arrayList = C1163004a1.LIZ;
        DataCenter dataCenter = gameCastScreenLiveConnectWidgetForByteCast.dataCenter;
        return Integer.valueOf(C1163004a1.LIZIZ(C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2), dataCenter));
    }

    @Override // X.InterfaceC1785106sA
    public final Integer LJI() {
        ViewGroup viewGroup = this.LIZ.containerView;
        if (viewGroup != null) {
            return Integer.valueOf(viewGroup.getWidth());
        }
        return null;
    }

    @Override // X.InterfaceC1785106sA
    public final Integer LJII() {
        ViewGroup viewGroup = this.LIZ.containerView;
        if (viewGroup != null) {
            return Integer.valueOf(viewGroup.getHeight());
        }
        return null;
    }

    @Override // X.InterfaceC1785106sA
    public final void LIZ() {
        GameCastScreenLiveConnectWidgetForByteCast gameCastScreenLiveConnectWidgetForByteCast = this.LIZ;
        gameCastScreenLiveConnectWidgetForByteCast.Jg(true);
        if (LiveByteCastUIManager.LJIILLIIL()) {
            gameCastScreenLiveConnectWidgetForByteCast.vh();
        } else {
            ILivePlayerClient iLivePlayerClient = gameCastScreenLiveConnectWidgetForByteCast.e;
            if (iLivePlayerClient != null) {
                iLivePlayerClient.mute("GameCastScreenLiveConnectWidgetForByteCast.playerMute");
            }
        }
        gameCastScreenLiveConnectWidgetForByteCast.zh();
        gameCastScreenLiveConnectWidgetForByteCast.a.LIZIZ();
    }

    @Override // X.InterfaceC1785106sA
    public final void LJFF() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        DataCenter dataCenter = this.LIZ.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("live_cast_screen_connect_status_bg_change", 1);
        }
        C1629006Jh c1629006Jh = C1640706Nu.c;
        DataCenter dataCenter2 = this.LIZ.dataCenter;
        c1629006Jh.getClass();
        C1640706Nu c1640706NuLIZ = C1629006Jh.LIZ(dataCenter2);
        if (c1640706NuLIZ != null && (interfaceC1162204ZtZk1 = c1640706NuLIZ.Zk1()) != null) {
            interfaceC1162204ZtZk1.setValue(Boolean.FALSE);
        }
    }

    @Override // X.InterfaceC1785106sA
    public final void onError() {
        boolean z;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        DataCenter dataCenter = this.LIZ.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("live_cast_screen_connect_status_bg_change", 3);
        }
        LiveByteCastUIHelper.LJIILLIIL();
        if (LIZJ() == LiveCastLiveScreenMode.FULL_SCREEN) {
            z = true;
        } else {
            z = false;
        }
        C1629006Jh c1629006Jh = C1640706Nu.c;
        DataCenter dataCenter2 = this.LIZ.dataCenter;
        c1629006Jh.getClass();
        C1640706Nu c1640706NuLIZ = C1629006Jh.LIZ(dataCenter2);
        if (c1640706NuLIZ != null && (interfaceC1162204ZtZk1 = c1640706NuLIZ.Zk1()) != null) {
            interfaceC1162204ZtZk1.setValue(Boolean.valueOf(z));
        }
    }

    @Override // X.InterfaceC1785106sA
    public final void onVideoPlay() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        DataCenter dataCenter = this.LIZ.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("live_cast_screen_connect_status_bg_change", 2);
        }
        C1629006Jh c1629006Jh = C1640706Nu.c;
        DataCenter dataCenter2 = this.LIZ.dataCenter;
        c1629006Jh.getClass();
        C1640706Nu c1640706NuLIZ = C1629006Jh.LIZ(dataCenter2);
        if (c1640706NuLIZ != null && (interfaceC1162204ZtZk1 = c1640706NuLIZ.Zk1()) != null) {
            interfaceC1162204ZtZk1.setValue(Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC1785106sA
    public final void LJ() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        LiveRequest liveRequest;
        GameCastScreenLiveConnectWidgetForByteCast gameCastScreenLiveConnectWidgetForByteCast = this.LIZ;
        gameCastScreenLiveConnectWidgetForByteCast.Jg(false);
        LiveByteCastUIManager.LIZLLL();
        if (LiveByteCastUIManager.LJIILLIIL()) {
            ILivePlayerClient iLivePlayerClient = gameCastScreenLiveConnectWidgetForByteCast.e;
            if (iLivePlayerClient != null && (liveRequest = iLivePlayerClient.getLiveRequest()) != null) {
                ILivePlayerClient iLivePlayerClient2 = gameCastScreenLiveConnectWidgetForByteCast.e;
                if (iLivePlayerClient2 != null) {
                    iLivePlayerClient2.stream(liveRequest, null);
                }
                ILivePlayerClient iLivePlayerClient3 = gameCastScreenLiveConnectWidgetForByteCast.e;
                if (iLivePlayerClient3 != null) {
                    iLivePlayerClient3.unmute("GameCastScreenLiveConnectWidgetForByteCast.playerStart");
                }
            }
        } else {
            ILivePlayerClient iLivePlayerClient4 = gameCastScreenLiveConnectWidgetForByteCast.e;
            if (iLivePlayerClient4 != null) {
                iLivePlayerClient4.unmute("GameCastScreenLiveConnectWidgetForByteCast.resumeLive");
            }
        }
        RxBus.LIZJ().LIZ(new C1564205xd(false));
        gameCastScreenLiveConnectWidgetForByteCast.xh();
        LiveByteCastUIHelper.LJIILLIIL();
        gameCastScreenLiveConnectWidgetForByteCast.a.LIZJ();
        C1629006Jh c1629006Jh = C1640706Nu.c;
        DataCenter dataCenter = this.LIZ.dataCenter;
        c1629006Jh.getClass();
        C1640706Nu c1640706NuLIZ = C1629006Jh.LIZ(dataCenter);
        if (c1640706NuLIZ != null && (interfaceC1162204ZtZk1 = c1640706NuLIZ.Zk1()) != null) {
            interfaceC1162204ZtZk1.setValue(Boolean.FALSE);
        }
    }

    public C1784306s2(GameCastScreenLiveConnectWidgetForByteCast gameCastScreenLiveConnectWidgetForByteCast) {
        this.LIZ = gameCastScreenLiveConnectWidgetForByteCast;
    }

    @Override // X.InterfaceC1785106sA
    public final void LIZLLL(int i, boolean z) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        if (z) {
            RxBus.LIZJ().LIZ(new C1139804Rd(1, 0));
            LiveByteCastUIManager.LIZLLL();
            if (i != 1) {
                if (i == 3) {
                    C1641006Nx.h.getClass();
                    C1641006Nx c1641006NxLIZ = C06HH.LIZ();
                    if (c1641006NxLIZ != null && (interfaceC1162204ZtBl1 = c1641006NxLIZ.bl1()) != null) {
                        interfaceC1162204ZtBl1.setValue(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                return;
            }
            C1641006Nx.h.getClass();
            C1641006Nx c1641006NxLIZ2 = C06HH.LIZ();
            if (c1641006NxLIZ2 == null || (interfaceC1162204ZtCl1 = c1641006NxLIZ2.cl1()) == null) {
                return;
            }
            interfaceC1162204ZtCl1.setValue(Boolean.TRUE);
        }
    }
}
