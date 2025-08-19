package X;

import android.content.Context;
import android.view.KeyEvent;
import com.bytedance.android.livehostapi.business.IHostLiveByteCast;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastLiveScreenMode;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIHelper;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIManager;
import com.bytedance.android.livesdk.castscreen.views.bytecast.PortraitCastScreenServiceWidgetForByteCast;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;

/* renamed from: X.06s3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1784406s3 implements InterfaceC1785106sA {
    public final /* synthetic */ PortraitCastScreenServiceWidgetForByteCast LIZ;

    @Override // X.InterfaceC1785106sA
    public final /* synthetic */ void LIZLLL(int i, boolean z) {
    }

    @Override // X.InterfaceC1785106sA
    public final /* synthetic */ Integer LJI() {
        return null;
    }

    @Override // X.InterfaceC1785106sA
    public final /* synthetic */ Integer LJII() {
        return null;
    }

    @Override // X.InterfaceC1785106sA
    public final LiveCastLiveScreenMode LIZJ() {
        return LiveCastLiveScreenMode.PORTRAIT_SCREEN;
    }

    @Override // X.InterfaceC1785106sA
    public final Room LJIIIIZZ() {
        return this.LIZ.e;
    }

    @Override // X.InterfaceC1785106sA
    public final Integer LIZIZ() {
        PortraitCastScreenServiceWidgetForByteCast portraitCastScreenServiceWidgetForByteCast = this.LIZ;
        portraitCastScreenServiceWidgetForByteCast.getClass();
        ArrayList<String> arrayList = C1163004a1.LIZ;
        DataCenter dataCenter = portraitCastScreenServiceWidgetForByteCast.dataCenter;
        return Integer.valueOf(C1163004a1.LIZIZ(C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2), dataCenter));
    }

    @Override // X.InterfaceC1785106sA
    public final void LIZ() {
        IHostLiveByteCast iHostLiveByteCastLJIIIIZZ;
        PortraitCastScreenServiceWidgetForByteCast portraitCastScreenServiceWidgetForByteCast = this.LIZ;
        portraitCastScreenServiceWidgetForByteCast.Jg(true);
        portraitCastScreenServiceWidgetForByteCast.vh();
        DataCenter dataCenter = portraitCastScreenServiceWidgetForByteCast.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("live_cast_screen_connect_status_bg_change", 1);
        }
        String str = LiveByteCastUIManager.LIZ;
        Context context = portraitCastScreenServiceWidgetForByteCast.context;
        if (context != null && (iHostLiveByteCastLJIIIIZZ = LiveByteCastUIManager.LJIIIIZZ()) != null) {
            iHostLiveByteCastLJIIIIZZ.startCastControlActivity(context, LiveByteCastUIManager.LIZLLL);
        }
        portraitCastScreenServiceWidgetForByteCast.a.LIZIZ();
    }

    @Override // X.InterfaceC1785106sA
    public final void LJFF() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        DataCenter dataCenter = this.LIZ.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("live_cast_screen_connect_status_bg_change", 1);
        }
        C1640706Nu c1640706Nu = this.LIZ.b;
        if (c1640706Nu != null && (interfaceC1162204ZtZk1 = c1640706Nu.Zk1()) != null) {
            interfaceC1162204ZtZk1.setValue(Boolean.FALSE);
        }
    }

    @Override // X.InterfaceC1785106sA
    public final void onError() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        DataCenter dataCenter = this.LIZ.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("live_cast_screen_connect_status_bg_change", 3);
        }
        LiveByteCastUIHelper.LJIILLIIL();
        C1640706Nu c1640706Nu = this.LIZ.b;
        if (c1640706Nu != null && (interfaceC1162204ZtZk1 = c1640706Nu.Zk1()) != null) {
            interfaceC1162204ZtZk1.setValue(Boolean.FALSE);
        }
    }

    @Override // X.InterfaceC1785106sA
    public final void onVideoPlay() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        this.LIZ.vh();
        DataCenter dataCenter = this.LIZ.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("live_cast_screen_connect_status_bg_change", 2);
        }
        C1640706Nu c1640706Nu = this.LIZ.b;
        if (c1640706Nu != null && (interfaceC1162204ZtZk1 = c1640706Nu.Zk1()) != null) {
            interfaceC1162204ZtZk1.setValue(Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC1785106sA
    public final void LJ() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        PortraitCastScreenServiceWidgetForByteCast portraitCastScreenServiceWidgetForByteCast = this.LIZ;
        portraitCastScreenServiceWidgetForByteCast.Jg(false);
        LiveByteCastUIManager.LIZLLL();
        DataCenter dataCenter = portraitCastScreenServiceWidgetForByteCast.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("live_cast_screen_connect_status_bg_change", 0);
        }
        ILivePlayerClient iLivePlayerClient = portraitCastScreenServiceWidgetForByteCast.f;
        if (iLivePlayerClient != null) {
            iLivePlayerClient.unmute("PortraitCastScreenServiceWidgetForByteCast.resumeLive");
        }
        if (portraitCastScreenServiceWidgetForByteCast.d) {
            ILivePlayerClient iLivePlayerClient2 = portraitCastScreenServiceWidgetForByteCast.f;
            if ((iLivePlayerClient2 instanceof InterfaceC1784906s8) && iLivePlayerClient2 != null) {
                iLivePlayerClient2.pause();
            }
        }
        portraitCastScreenServiceWidgetForByteCast.j = false;
        LiveByteCastUIHelper.LJIILLIIL();
        portraitCastScreenServiceWidgetForByteCast.a.LIZJ();
        C1640706Nu c1640706Nu = this.LIZ.b;
        if (c1640706Nu != null && (interfaceC1162204ZtZk1 = c1640706Nu.Zk1()) != null) {
            interfaceC1162204ZtZk1.setValue(Boolean.FALSE);
        }
    }

    public C1784406s3(PortraitCastScreenServiceWidgetForByteCast portraitCastScreenServiceWidgetForByteCast) {
        this.LIZ = portraitCastScreenServiceWidgetForByteCast;
    }

    @Override // X.InterfaceC1785106sA
    public final void onKeyEvent(KeyEvent keyEvent) {
        this.LIZ.th(keyEvent);
    }
}
