package X;

import Y.AConsumerS91S0100000_3;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.vs.model.VSRoomAuthStatus;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06H2, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06H2 extends LiveTetris implements Observer<KVData> {
    public final float o = 84.0f;
    public View p;
    public FrameLayout q;

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final DataCenter getDataCenter() {
        return ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
    }

    public final void LJJJIL() {
        C06H3 c06h3LJIIL;
        Class<? extends Widget> clsLIZ;
        Room room;
        RoomAuthStatus roomAuthStatus;
        VSRoomAuthStatus vSRoomAuthStatus;
        DataCenter dataCenter = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
        if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null && (roomAuthStatus = room.getRoomAuthStatus()) != null && (vSRoomAuthStatus = (VSRoomAuthStatus) roomAuthStatus.castToOrNull(VSRoomAuthStatus.class)) != null && !vSRoomAuthStatus.isEnableEpisodeInteractive()) {
            ALogger.i("LiveInteractive", "canInteractiveComponentShow false, roomauth isEnableEpisodeInteractive is not enable");
            return;
        }
        FrameLayout frameLayout = this.q;
        if (frameLayout != null) {
            UtilityKotlinExtentionsKt.LJIL(frameLayout);
        }
        UIUtils.updateLayout(this.q, C1621630sBy.LIZJ(130.0f), C1621630sBy.LIZJ(175.0f));
        FrameLayout frameLayout2 = this.q;
        if (frameLayout2 != null && (c06h3LJIIL = C1756906nc.LJIIL()) != null && (clsLIZ = c06h3LJIIL.LIZ()) != null) {
            LJJIL(frameLayout2, clsLIZ, true, false, null);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        IVSPlayerService iVSPlayerService;
        IPlayerProgressService iPlayerProgressServiceProvideVSProgressService;
        C1718006hL c1718006hLProvideContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        Observable<Boolean> observableOnValueChanged;
        InterfaceC918970Zue interfaceC918970Zue;
        DataCenter dataCenter = getDataCenter();
        if (dataCenter != null && DataCenterExtensionsKt.isPortrait(dataCenter, true)) {
            if (C07NN.LIZLLL(getDataCenter()).Dg(PaidSceneEnum.PAID_ROOM, null)) {
                LJJJIL();
                FrameLayout frameLayout = this.q;
                if (frameLayout != null) {
                    LJJJJ(frameLayout, PlayerViewControl.KEY.InteractiveWidget);
                }
            } else {
                DataCenter dataCenter2 = getDataCenter();
                if (dataCenter2 != null) {
                    dataCenter2.observe("paid_live_paid_info_update", this);
                }
            }
            DataCenter dataCenter3 = getDataCenter();
            if (dataCenter3 != null) {
                dataCenter3.observe("data_live_interactive_component_show", this);
                dataCenter3.observe("data_promotion_right_card_container_show", this);
            }
            DataCenter dataCenter4 = getDataCenter();
            if (dataCenter4 != null && (iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class)) != null && (iPlayerProgressServiceProvideVSProgressService = iVSPlayerService.provideVSProgressService(dataCenter4)) != null && (c1718006hLProvideContext = iPlayerProgressServiceProvideVSProgressService.provideContext(dataCenter4)) != null && (interfaceC1162204ZtQl1 = c1718006hLProvideContext.ql1()) != null && (observableOnValueChanged = interfaceC1162204ZtQl1.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged.as(C1634230sWI.LJFF(this))) != null) {
                interfaceC918970Zue.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(dataCenter4, this, 59), 223));
                return;
            }
            return;
        }
        LJJJIL();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DataCenter dataCenter = getDataCenter();
        FrameLayout frameLayout = null;
        if (dataCenter != null && DataCenterExtensionsKt.isPortrait(dataCenter, true)) {
            i = R.layout.__res_0x7f0d3ecc;
        } else {
            i = R.layout.__res_0x7f0d3ecd;
        }
        View viewLIZJ = inflater.LIZJ(i);
        this.p = viewLIZJ;
        if (viewLIZJ != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.hus);
        }
        this.q = frameLayout;
        return viewLIZJ;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        FrameLayout frameLayout;
        KVData kVData = (KVData) obj;
        if (kVData != null && !TextUtils.isEmpty(kVData.getKey())) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            Object obj2 = null;
            if (iHashCode != -1518101862) {
                if (iHashCode != -1381247050) {
                    if (iHashCode == -1060623801 && key.equals("paid_live_paid_info_update") && C07NN.LIZLLL(getDataCenter()).Dg(PaidSceneEnum.PAID_ROOM, null)) {
                        LJJJIL();
                        return;
                    }
                    return;
                }
                if (!key.equals("data_promotion_right_card_container_show")) {
                    return;
                }
                Object data = kVData.getData();
                if (data instanceof Boolean) {
                    obj2 = data;
                }
                Boolean bool = (Boolean) obj2;
                if (bool == null) {
                    return;
                }
                if (bool.booleanValue()) {
                    FrameLayout frameLayout2 = this.q;
                    if (frameLayout2 == null) {
                        return;
                    }
                    UtilityKotlinExtentionsKt.LJIJI(frameLayout2);
                    return;
                }
                FrameLayout frameLayout3 = this.q;
                if (frameLayout3 == null) {
                    return;
                }
                UtilityKotlinExtentionsKt.LJIL(frameLayout3);
                return;
            }
            if (!key.equals("data_live_interactive_component_show")) {
                return;
            }
            Object data2 = kVData.getData();
            if (data2 instanceof Boolean) {
                obj2 = data2;
            }
            Boolean bool2 = (Boolean) obj2;
            if (bool2 == null) {
                return;
            }
            boolean zBooleanValue = bool2.booleanValue();
            if (C07YC.LIZLLL() || !zBooleanValue || (frameLayout = this.q) == null) {
                return;
            }
            UtilityKotlinExtentionsKt.LJIL(frameLayout);
        }
    }

    public final void LJJJJ(View view, PlayerViewControl.KEY key) {
        boolean zBooleanValue;
        boolean z;
        int iLJIIIIZZ;
        C06XK c06xkProvideVSPlayerViewControlService;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        float f;
        IVSPlayerService iVSPlayerService;
        IPlayerProgressService iPlayerProgressServiceProvideVSProgressService;
        C1718006hL c1718006hLProvideContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        DataCenter dataCenter = getDataCenter();
        int i = 0;
        if (dataCenter != null && (iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class)) != null && (iPlayerProgressServiceProvideVSProgressService = iVSPlayerService.provideVSProgressService(dataCenter)) != null && (c1718006hLProvideContext = iPlayerProgressServiceProvideVSProgressService.provideContext(dataCenter)) != null && (interfaceC1162204ZtQl1 = c1718006hLProvideContext.ql1()) != null) {
            zBooleanValue = interfaceC1162204ZtQl1.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        RoomContext roomContextLIZIZ = ((C1567205y7) LJJIJIIJI()).LIZIZ();
        if (roomContextLIZIZ != null && roomContextLIZIZ.LLJJIJIIJIL()) {
            z = true;
        } else {
            z = false;
        }
        float f2 = 0.0f;
        if (z && zBooleanValue) {
            int iLIZJ = C1621630sBy.LIZJ(this.o);
            RoomContext roomContextLIZIZ2 = ((C1567205y7) LJJIJIIJI()).LIZIZ();
            if (roomContextLIZIZ2 != null) {
                f = roomContextLIZIZ2.P;
            } else {
                f = 0.0f;
            }
            iLJIIIIZZ = iLIZJ + C1621630sBy.LIZJ(f);
        } else {
            iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c3e);
        }
        UIUtils.updateLayoutMargin(view, -3, -3, -3, iLJIIIIZZ);
        RoomContext roomContextLIZIZ3 = ((C1567205y7) LJJIJIIJI()).LIZIZ();
        if (roomContextLIZIZ3 != null && roomContextLIZIZ3.LLJJIJIIJIL()) {
            IVSPlayerService iVSPlayerService2 = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
            ViewGroup.LayoutParams layoutParams = null;
            if (iVSPlayerService2 != null) {
                c06xkProvideVSPlayerViewControlService = iVSPlayerService2.provideVSPlayerViewControlService(getDataCenter());
            } else {
                c06xkProvideVSPlayerViewControlService = null;
            }
            if (zBooleanValue) {
                if (c06xkProvideVSPlayerViewControlService != null) {
                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, getDataCenter(), 0L, 2);
                    FrameLayout frameLayout = this.q;
                    if (frameLayout != null) {
                        layoutParams = frameLayout.getLayoutParams();
                    }
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        i = marginLayoutParams.bottomMargin;
                    }
                    PlayerViewControl.Type type = PlayerViewControl.Type.BOTTOM;
                    PlayerViewControl.Style style = PlayerViewControl.Style.ATTACH;
                    float fLJJIJ = C1621630sBy.LJJIJ(i);
                    if (roomContextLIZLLL != null) {
                        f2 = roomContextLIZLLL.P;
                    }
                    c06xkProvideVSPlayerViewControlService.LIZLLL(fLJJIJ - f2, view, null, key, style, type, false, false, false);
                    return;
                }
                return;
            }
            if (c06xkProvideVSPlayerViewControlService == null) {
                return;
            }
            c06xkProvideVSPlayerViewControlService.LJ(key);
        }
    }
}
