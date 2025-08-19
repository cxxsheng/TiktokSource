package com.bytedance.android.livesdk.chatroom.widget.landscape;

import X.AbstractC904960ZVj;
import X.C06FF;
import X.C06XK;
import X.C0XNL;
import X.C1567205y7;
import X.C1699506eM;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1162204Zt;
import X.InterfaceC1668106Yi;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.VSMediaUIConfigHelper;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.widget.LiveLoadingDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LandscapeRefreshTetris extends LiveTetris implements View.OnClickListener, InterfaceC1668106Yi {
    public AppCompatImageView o;
    public RoomContext p;
    public ILivePlayerClient q;
    public LiveLoadingDialog r;
    public Disposable s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f6420t = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 320));

    @Override // X.InterfaceC1668106Yi
    public final boolean canControlByPlayer(PlayerViewControl.KEY key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.s;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        this.p = ((C1567205y7) LJJIJIIJI()).LIZIZ();
        AppCompatImageView appCompatImageView = this.o;
        AppCompatImageView appCompatImageView2 = null;
        if (appCompatImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshView");
            appCompatImageView = null;
        }
        appCompatImageView.setImageResource(R.drawable.__res_0x7f086c92);
        AppCompatImageView appCompatImageView3 = this.o;
        if (appCompatImageView3 != null) {
            appCompatImageView2 = appCompatImageView3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("refreshView");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView2, this);
        this.q = LivePlatformPlayerManager.getCurrentClient();
        LJJJJ("livesdk_refresh_icon_show");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJJIL(this, view);
        } else {
            OperateMonitor.onClick(view, LandscapeRefreshTetris.class.getName());
            LJJJIL(this, view);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        IVSPlayerService iVSPlayerService;
        C06XK c06xkProvideVSPlayerViewControlService;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        AppCompatImageView appCompatImageView = (AppCompatImageView) inflater.LIZ(AppCompatImageView.class);
        Intrinsics.checkNotNullParameter(appCompatImageView, "<set-?>");
        this.o = appCompatImageView;
        if (VSMediaUIConfigHelper.LIZ((MiddlewareBaseLayerContext) LJJIJIIJI()) && (iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class)) != null && (c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter())) != null) {
            PlayerViewControl.KEY key = PlayerViewControl.KEY.LandscapeRefresh;
            PlayerViewControl.Type type = PlayerViewControl.Type.BOTTOM;
            PlayerViewControl.Style style = PlayerViewControl.Style.HIDE;
            AppCompatImageView appCompatImageView2 = this.o;
            if (appCompatImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("refreshView");
                appCompatImageView2 = null;
            }
            c06xkProvideVSPlayerViewControlService.LIZLLL(0.0f, appCompatImageView2, this, key, style, type, true, false, false);
        }
        AppCompatImageView appCompatImageView3 = this.o;
        if (appCompatImageView3 != null) {
            return appCompatImageView3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("refreshView");
        return null;
    }

    public final void LJJJJ(String str) {
        Room value;
        String idStr;
        String str2;
        int iIsGameRoom;
        long jLongValue;
        Long gameTagId;
        Map<String, String> map;
        InterfaceC1162204Zt<Room> room;
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        RoomContext roomContext = this.p;
        String ownerUserIdString = null;
        if (roomContext != null && (room = roomContext.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(Room.class);
        Pair[] pairArr = new Pair[8];
        if (value != null) {
            idStr = value.getIdStr();
        } else {
            idStr = null;
        }
        pairArr[0] = TuplesKt.to("room_id", String.valueOf(idStr));
        if (value != null) {
            ownerUserIdString = value.getOwnerUserIdString();
        }
        pairArr[1] = TuplesKt.to("anchor_id", ownerUserIdString);
        pairArr[2] = TuplesKt.to("enter_method", filter.getMap().get("enter_method"));
        pairArr[3] = TuplesKt.to("enter_from_merge", filter.getMap().get("enter_from_merge"));
        pairArr[4] = TuplesKt.to("action_type", filter.getMap().get("action_type"));
        if (filter2 == null || (map = filter2.getMap()) == null || (str2 = map.get("request_id")) == null) {
            str2 = "";
        }
        pairArr[5] = TuplesKt.to("request_id", str2);
        if (value != null) {
            iIsGameRoom = value.isGameRoom();
        } else {
            iIsGameRoom = 0;
        }
        pairArr[6] = TuplesKt.to("is_game_live", String.valueOf(iIsGameRoom));
        if (value != null && (gameTagId = value.getGameTagId()) != null) {
            jLongValue = gameTagId.longValue();
        } else {
            jLongValue = 0;
        }
        pairArr[7] = TuplesKt.to("game_tag_id", String.valueOf(jLongValue));
        C2359291HGy.LIZLLL().sendLog(str, MapsKt__MapsKt.mutableMapOf(pairArr), new Object[0]);
    }

    public static void LJJJIL(LandscapeRefreshTetris landscapeRefreshTetris, View view) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        AbstractC904960ZVj abstractC904960ZVjLJJLIIIJILLIZJL;
        LiveRequest liveRequest;
        RoomContext roomContext = landscapeRefreshTetris.p;
        String simpleName = null;
        if (roomContext != null && (room = roomContext.getRoom()) != null && (value = room.getValue()) != null) {
            long roomId = value.getRoomId();
            if (landscapeRefreshTetris.q != null) {
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS834S0100000_3(landscapeRefreshTetris, 321));
                ILivePlayerClient iLivePlayerClient = landscapeRefreshTetris.q;
                if (iLivePlayerClient != null && (abstractC904960ZVjLJJLIIIJILLIZJL = LivePlatformPlayerManager.curRoomPlayer(roomId, false).LJJLIIIJILLIZJL()) != null && (liveRequest = abstractC904960ZVjLJJLIIIJILLIZJL.LJJJJI) != null) {
                    liveRequest.LIZJ = "inroom_land_refresh_pull";
                    liveRequest.LJJIIJ = true;
                    liveRequest.LJJIJIL = true;
                    iLivePlayerClient.stream(liveRequest, new ALambdaS887S0100000_3(landscapeRefreshTetris, 727));
                    landscapeRefreshTetris.s = Observable.timer(5L, TimeUnit.SECONDS).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(landscapeRefreshTetris, 728), 473), new AConsumerS91S0100000_3((Function1) AFLambdaS354S0000000_2.get$arr$(53), 473));
                    ((C06FF) landscapeRefreshTetris.f6420t.getValue()).h.setValue(Boolean.TRUE);
                }
                landscapeRefreshTetris.LJJJJ("livesdk_refresh_icon_click");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(landscapeRefreshTetris.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.w.lan.LandscapeRefreshTetris", "com_bytedance_android_livesdk_chatroom_widget_landscape_LandscapeRefreshTetris_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
