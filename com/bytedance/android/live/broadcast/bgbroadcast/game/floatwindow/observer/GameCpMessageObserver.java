package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.observer;

import X.AbstractC1443570nYm;
import X.AbstractC1452790nne;
import X.C04YG;
import X.C1452940nnt;
import X.C1457080nuZ;
import X.C289910BHu;
import X.C934340aJR;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import Y.AConsumerS117S0100000_30;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowDebugLog;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.GamePromoteMessageHistory;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.gamecp.AnchorFloatBallGamePromoteNoticeData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.livetrace.ILiveGameTraceMonitor;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class GameCpMessageObserver extends AbstractC1452790nne {
    public boolean b;
    public boolean c;

    @Override // X.AbstractC1452790nne
    public final void LIZ() {
        this.a.clear();
    }

    public static void LJIIJ() {
        int iIntValue;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        PluginProperty<GamePromoteMessageHistory> pluginProperty = LivePluginProperties.LIVE_GAME_PROMOTE_MESSAGE_HISTORY;
        GamePromoteMessageHistory gamePromoteMessageHistoryLIZ = pluginProperty.LIZ();
        C289910BHu.LJ(pluginProperty, GamePromoteMessageHistory.copy$default(gamePromoteMessageHistoryLIZ, gamePromoteMessageHistoryLIZ.getShowCount() + 1, System.currentTimeMillis(), 0, 0L, 12, null));
        C1457080nuZ c1457080nuZLIZ = C1452940nnt.LIZ();
        if (c1457080nuZLIZ != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) c1457080nuZLIZ.z.LIZ(c1457080nuZLIZ, C1457080nuZ.E[24])) != null) {
            iIntValue = ((Number) interfaceC1162304Zu2.getValue()).intValue();
        } else {
            iIntValue = 0;
        }
        C1457080nuZ c1457080nuZLIZ2 = C1452940nnt.LIZ();
        if (c1457080nuZLIZ2 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1457080nuZLIZ2.z.LIZ(c1457080nuZLIZ2, C1457080nuZ.E[24])) != null) {
            interfaceC1162304Zu.setValue(Integer.valueOf(iIntValue + 1));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recordShowHistory:");
        sb.append(pluginProperty.LIZ());
        FloatWindowDebugLog.LIZIZ("GameCpMessageObserver", StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC1452790nne
    public final void LIZJ() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtNl1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162704Zy<AnchorFloatBallGamePromoteNoticeData> interfaceC1162704ZyVn1;
        Observable<AbstractC1443570nYm<AnchorFloatBallGamePromoteNoticeData>> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        InterfaceC1162204Zt interfaceC1162204Zt;
        Observable observableOnValueChanged3;
        Disposable disposableSubscribe3;
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204Zt = (InterfaceC1162204Zt) roomContextLIZLLL.j9.LIZ(roomContextLIZLLL, RoomContext.S9[33])) != null && (observableOnValueChanged3 = interfaceC1162204Zt.onValueChanged()) != null && (disposableSubscribe3 = observableOnValueChanged3.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 31), 32))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, this.a);
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (interfaceC1162704ZyVn1 = roomContextLIZLLL2.Vn1()) != null && (observableOnValueChanged2 = interfaceC1162704ZyVn1.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 32), 32))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.a);
        }
        RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL3 != null && (interfaceC1162204ZtNl1 = roomContextLIZLLL3.Nl1()) != null && (observableOnValueChanged = interfaceC1162204ZtNl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(15), 32))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.a);
        }
    }

    public static void LJIIIZ(boolean z) {
        if (z) {
            return;
        }
        PluginProperty<GamePromoteMessageHistory> pluginProperty = LivePluginProperties.LIVE_GAME_PROMOTE_MESSAGE_HISTORY;
        GamePromoteMessageHistory gamePromoteMessageHistoryLIZ = pluginProperty.LIZ();
        C289910BHu.LJ(pluginProperty, GamePromoteMessageHistory.copy$default(gamePromoteMessageHistoryLIZ, 0, 0L, gamePromoteMessageHistoryLIZ.getDismissCount() + 1, System.currentTimeMillis(), 3, null));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recordHideHistory:");
        sb.append(pluginProperty.LIZ());
        FloatWindowDebugLog.LIZIZ("GameCpMessageObserver", StringBuilderCache.release(sb));
    }

    public final void LJFF(String str, String str2) {
        ILiveGameTraceMonitor gameTraceMonitor;
        InterfaceC1162204Zt<Room> room;
        Room value;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (gameTraceMonitor = liveService.getGameTraceMonitor()) != null) {
            Long lValueOf = null;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                lValueOf = Long.valueOf(value.getId());
            }
            gameTraceMonitor.reportTraceEvent("live_promote", "promote_in_live", str, null, String.valueOf(lValueOf), null, C934340aJR.LIZJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("promote_status", "0"))), null, C934340aJR.LIZJ(MapsKt__MapsKt.mapOf(TuplesKt.to("game_id", str2), TuplesKt.to("location", "game_card"))));
        }
    }

    public final void LJI(int i, AnchorFloatBallGamePromoteNoticeData anchorFloatBallGamePromoteNoticeData) {
        String str;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C934340aJR.LIZJ(MapsKt__MapsKt.mapOf(TuplesKt.to("current_page", "gamelive_recording"), TuplesKt.to("current_module", C934340aJR.LIZIZ("game_card")))));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        String str2 = "promote";
        if (i == 0) {
            str = "promote";
        } else {
            str = "introduce";
        }
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("game_id", anchorFloatBallGamePromoteNoticeData.getGameId()));
        if (i != 0) {
            str2 = "introduce";
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C934340aJR.LIZJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(PushMessageHelper.MESSAGE_TYPE, str2))));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
        C934340aJR.LIZLLL(false, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, mapMapOf, 32);
        if (i == 0) {
            LJFF("promote_click", anchorFloatBallGamePromoteNoticeData.getGameId());
        }
    }

    public final void LJII(int i, AnchorFloatBallGamePromoteNoticeData anchorFloatBallGamePromoteNoticeData) {
        String gameId;
        Object obj;
        String str;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C934340aJR.LIZJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("current_page", "gamelive_recording"))));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        if (anchorFloatBallGamePromoteNoticeData != null) {
            gameId = anchorFloatBallGamePromoteNoticeData.getGameId();
        } else {
            gameId = null;
        }
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("game_id", String.valueOf(gameId)));
        String str2 = "promote";
        if (i == 0) {
            obj = "promote";
        } else {
            obj = "introduce";
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C934340aJR.LIZJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(PushMessageHelper.MESSAGE_TYPE, obj))));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
        C934340aJR.LIZLLL(true, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "game_card", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, mapMapOf, 32);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C934340aJR.LIZJ(MapsKt__MapsKt.mapOf(TuplesKt.to("current_page", "gamelive_recording"), TuplesKt.to("current_module", C934340aJR.LIZIZ("game_card")))));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, "toString(...)");
        if (i == 0) {
            str = "promote";
        } else {
            str = "introduce";
        }
        Map mapMapOf2 = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("game_id", anchorFloatBallGamePromoteNoticeData.getGameId()));
        if (i != 0) {
            str2 = "introduce";
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C934340aJR.LIZJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(PushMessageHelper.MESSAGE_TYPE, str2))));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4, "toString(...)");
        C934340aJR.LIZLLL(true, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4, mapMapOf2, 32);
        if (i == 0) {
            LJFF("show_promote_tip", anchorFloatBallGamePromoteNoticeData.getGameId());
        }
    }
}
