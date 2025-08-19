package com.bytedance.android.livesdk.chatroom.broadcast;

import X.AbstractC15943065y;
import X.C1448130ng8;
import X.C1553905vy;
import X.C1566205xx;
import X.C15868063b;
import X.C15913064u;
import X.InterfaceC15942065x;
import X.InterfaceC819210Vy8;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcastgame.api.opengame.qrcode.IQRCodeService;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.roommanage.admin.RoomIntroMediaHelpDialog;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveBroadcastSDKService;
import com.bytedance.ies.sdk.widgets.Widget;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class BroadcastSDKServiceImpl implements ILiveBroadcastSDKService {
    public static final C1448130ng8 Companion = new Object() { // from class: X.0ng8
    };

    @Override // com.bytedance.android.livesdkapi.service.ILiveBroadcastSDKService
    public Class<? extends Widget> getAnchorRoomManageWidget() {
        return C1553905vy.class;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveBroadcastSDKService
    public Class<? extends Widget> getStartZoomWidget() {
        return C15868063b.class;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveBroadcastSDKService
    public AbstractC15943065y<? extends LayerContext> getBroadcastMediaElementFilter() {
        return new C15913064u();
    }

    public BroadcastSDKServiceImpl() {
        ServiceManager.registerService(ILiveBroadcastSDKService.class, this);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveBroadcastSDKService
    public void showMediaIntroDialog(Context context) {
        if (context == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new RoomIntroMediaHelpDialog(context));
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveBroadcastSDKService
    public InterfaceC819210Vy8 createBgBroadcastFragment(Bundle bundle) {
        String string;
        if (bundle != null) {
            if (Intrinsics.areEqual(bundle.getString("ttlive_bg_fragment_type"), "mirror")) {
                return ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).createBgMirrorFragment(bundle);
            }
            string = bundle.getString("ttlive_bg_fragment_type");
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, "LiveBroadcastGameQRCodeActivity")) {
            return ((IQRCodeService) ServiceManager.LJIIJ(IQRCodeService.class)).createQRCodeFragment(bundle);
        }
        if (bundle != null && Intrinsics.areEqual(bundle.getString("ttlive_bg_fragment_type"), "browse")) {
            return ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).createBgBrowseFragment(bundle);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBundle(MiPushMessage.KEY_EXTRA, bundle);
        LiveBgBroadcastShellFragment liveBgBroadcastShellFragment = new LiveBgBroadcastShellFragment();
        liveBgBroadcastShellFragment.setArguments(bundle2);
        if (bundle != null && bundle.getBoolean("extra_start_live_multi_process_restart")) {
            Room restartContinueRoom = ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).getRestartContinueRoom();
            ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class);
            iLiveRoomService.setCurrentRoom(restartContinueRoom);
            iLiveRoomService.setStreamerRoom(restartContinueRoom);
        }
        return liveBgBroadcastShellFragment;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveBroadcastSDKService
    public Fragment createLiveSubBroadcastFragment(InterfaceC15942065x interfaceC15942065x, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putBundle(MiPushMessage.KEY_EXTRA, bundle);
        LiveSubBroadcastShellFragment liveSubBroadcastShellFragment = new LiveSubBroadcastShellFragment();
        liveSubBroadcastShellFragment.setArguments(bundle2);
        return liveSubBroadcastShellFragment;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01a2  */
    @Override // com.bytedance.android.livesdkapi.service.ILiveBroadcastSDKService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.fragment.app.Fragment createLiveBroadcastFragment(X.InterfaceC15942065x r17, android.os.Bundle r18) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.broadcast.BroadcastSDKServiceImpl.createLiveBroadcastFragment(X.065x, android.os.Bundle):androidx.fragment.app.Fragment");
    }
}
