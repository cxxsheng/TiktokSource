package X;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Zt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1926607Zt extends LiveTetris implements Observer<KVData> {
    public ILivePlayerClient o;
    public final C1926707Zu p = new InterfaceC1927207Zz() { // from class: X.07Zu
        @Override // X.InterfaceC1927207Zz
        public final void LIZ(C903580ZQb c903580ZQb) {
            this.LIZ.LJJJIL(c903580ZQb);
        }

        @Override // X.InterfaceC1927207Zz
        public final void LIZIZ(C903580ZQb c903580ZQb) {
            this.LIZ.LJJJIL(c903580ZQb);
        }
    };

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        super.onDestroy();
        ILivePlayerClient iLivePlayerClient = this.o;
        if (iLivePlayerClient != null && (iLivePlayerExtraRenderControllerExtraRenderController = iLivePlayerClient.extraRenderController()) != null) {
            iLivePlayerExtraRenderControllerExtraRenderController.LJJIFFI();
        }
    }

    @Override // androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        ILivePlayerClient iLivePlayerClientCurPlayer;
        IPlayerLogger iPlayerLoggerLogger;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        InterfaceC1162204Zt<Room> room;
        Room value;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        RoomContext roomContextLIZIZ = ((C1567205y7) LJJIJIIJI()).LIZIZ();
        View viewLJFF = null;
        if (roomContextLIZIZ != null && (room = roomContextLIZIZ.getRoom()) != null && (value = room.getValue()) != null) {
            iLivePlayerClientCurPlayer = LivePlatformPlayerManager.curPlayer(value.getRoomId(), false);
        } else {
            iLivePlayerClientCurPlayer = null;
        }
        this.o = iLivePlayerClientCurPlayer;
        if (iLivePlayerClientCurPlayer != null && (iLivePlayerExtraRenderControllerExtraRenderController = iLivePlayerClientCurPlayer.extraRenderController()) != null) {
            viewLJFF = iLivePlayerExtraRenderControllerExtraRenderController.LJFF(LJJIJIIJI().LIZ, this.p);
            if (viewLJFF != null) {
                return viewLJFF;
            }
        }
        ILivePlayerClient iLivePlayerClient = this.o;
        if (iLivePlayerClient != null && (iPlayerLoggerLogger = iLivePlayerClient.logger()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createInteractShadowView failed! shadowView@");
            sb.append(viewLJFF);
            iPlayerLoggerLogger.logExtraRender(StringBuilderCache.release(sb));
        }
        View view = new View(LJJIJIIJI().LIZ);
        view.setVisibility(8);
        return view;
    }

    public final void LJJJIL(C903580ZQb c903580ZQb) {
        String strLJIJ;
        String strLJIJ2;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController2;
        IPlayerLogger iPlayerLoggerLogger;
        if (c903580ZQb == null) {
            ILivePlayerClient iLivePlayerClient = this.o;
            if (iLivePlayerClient != null && (iPlayerLoggerLogger = iLivePlayerClient.logger()) != null) {
                iPlayerLoggerLogger.logExtraRender("openUserProfile failed! info is null");
                return;
            }
            return;
        }
        UserProfileEvent userProfileEvent = new UserProfileEvent(c903580ZQb.LIZ);
        userProfileEvent.mSource = "player_extra_render";
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient == null || (iLivePlayerExtraRenderControllerExtraRenderController2 = currentClient.extraRenderController()) == null || (strLJIJ = iLivePlayerExtraRenderControllerExtraRenderController2.LJIJ()) == null) {
            strLJIJ = "";
        }
        userProfileEvent.setClickUserPosition(strLJIJ);
        ILivePlayerClient currentClient2 = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient2 == null || (iLivePlayerExtraRenderControllerExtraRenderController = currentClient2.extraRenderController()) == null || (strLJIJ2 = iLivePlayerExtraRenderControllerExtraRenderController.LJIJ()) == null) {
            strLJIJ2 = "personal_detail";
        }
        userProfileEvent.enterMethod = strLJIJ2;
        RxBus.LIZJ().LIZ(userProfileEvent);
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        map.put("operate_type", "click");
        iLiveLoggerLIZLLL.sendLog("livesdk_live_streaming_entrance_operate", map, Room.class);
    }
}
