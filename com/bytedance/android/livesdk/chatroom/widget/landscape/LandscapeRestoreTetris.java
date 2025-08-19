package com.bytedance.android.livesdk.chatroom.widget.landscape;

import X.C04YG;
import X.C06FF;
import X.C06HH;
import X.C0XNL;
import X.C1127204Mh;
import X.C1621630sBy;
import X.C1641006Nx;
import X.C1699506eM;
import X.C1875507Gc;
import X.C2359291HGy;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1485280oe3;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS65S0200000_3;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.bytecast.ILiveByteCastService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LandscapeRestoreTetris extends LiveTetris implements View.OnClickListener {
    public final Lazy o = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS834S0100000_3(this, 323));
    public Disposable p;

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJJIL(this, view);
        } else {
            OperateMonitor.onClick(view, LandscapeRestoreTetris.class.getName());
            LJJJIL(this, view);
        }
    }

    public final void LJJJJ(View view) {
        boolean z;
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtMn1;
        int i = 0;
        if (Intrinsics.areEqual(((C06FF) this.o.getValue()).g.getValue(), Boolean.TRUE) || ((roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) != null && (interfaceC1162204ZtMn1 = roomContextLIZLLL.Mn1()) != null && interfaceC1162204ZtMn1.getValue().booleanValue())) {
            z = true;
        } else {
            z = false;
        }
        ILiveByteCastService iLiveByteCastService = (ILiveByteCastService) ServiceManager.getService(ILiveByteCastService.class);
        if ((iLiveByteCastService != null && iLiveByteCastService.isCasting()) || !z) {
            i = 8;
        }
        view.setVisibility(i);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        Observable<Boolean> observableOnValueChanged;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtMn1;
        Observable<Boolean> observableOnValueChanged2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        TextView textView = new TextView(LJJIJIIJI().LIZ);
        textView.setBackgroundResource(R.drawable.__res_0x7f0864db);
        textView.setText(R.string.__res_0x7f11b3fc);
        textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0623a8));
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        ((C06FF) this.o.getValue()).g.observe(this, new AObjectS65S0200000_3(textView, this, 10));
        Disposable disposableSubscribe = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtMn1 = roomContextLIZLLL.Mn1()) != null && (observableOnValueChanged2 = interfaceC1162204ZtMn1.onValueChanged()) != null) {
            disposableSubscribe = observableOnValueChanged2.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, textView, 100), 474));
        }
        this.p = disposableSubscribe;
        C1641006Nx.h.getClass();
        C1641006Nx c1641006NxLIZ = C06HH.LIZ();
        if (c1641006NxLIZ != null && (interfaceC1162204ZtZk1 = c1641006NxLIZ.Zk1()) != null && (observableOnValueChanged = interfaceC1162204ZtZk1.onValueChanged()) != null) {
            observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, textView, 101), 474));
        }
        return textView;
    }

    public static void LJJJIL(LandscapeRestoreTetris landscapeRestoreTetris, View view) {
        Room value;
        String currentUserIdStr;
        String idStr;
        int iIsGameRoom;
        long jLongValue;
        Object anchorId;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtMn1;
        Long gameTagId;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        InterfaceC1162204Zt<Room> room;
        landscapeRestoreTetris.getClass();
        boolean zLJFF = C1875507Gc.LJFF();
        C04YG c04yg = RoomContext.R9;
        String simpleName = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("user_id", currentUserIdStr);
        if (value != null) {
            idStr = value.getIdStr();
        } else {
            idStr = null;
        }
        pairArr[1] = TuplesKt.to("room_id", idStr);
        if (value != null) {
            iIsGameRoom = value.isGameRoom();
        } else {
            iIsGameRoom = 0;
        }
        pairArr[2] = TuplesKt.to("is_game_live", String.valueOf(iIsGameRoom));
        if (value != null && (gameTagId = value.getGameTagId()) != null) {
            jLongValue = gameTagId.longValue();
        } else {
            jLongValue = 0;
        }
        pairArr[3] = TuplesKt.to("game_tag_id", String.valueOf(jLongValue));
        if (value == null || (anchorId = value.getAnchorId()) == null) {
            anchorId = 0;
        }
        pairArr[4] = TuplesKt.to("anchor_id", anchorId.toString());
        pairArr[5] = TuplesKt.to("is_sandwich", String.valueOf(zLJFF ? 1 : 0));
        C2359291HGy.LIZLLL().sendLog("livesdk_enlarge_restore", MapsKt__MapsKt.mutableMapOf(pairArr), new Object[0]);
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (interfaceC1162204ZtMn1 = roomContextLIZLLL2.Mn1()) != null) {
            interfaceC1162204ZtMn1.setValue(Boolean.FALSE);
        }
        RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL3 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZLLL3.c8.LIZ(roomContextLIZLLL3, MiddlewareRoomContext.z8[283])) != null) {
            interfaceC1162304Zu.setValue(Boolean.TRUE);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sandwichState ");
        sb.append(zLJFF ? 1 : 0);
        sb.append(" , cur pic type ");
        sb.append(C1875507Gc.LIZ);
        ALogger.i("SandwichBorderInfo", StringBuilderCache.release(sb));
        RxBus.LIZJ().LIZ(new C1127204Mh(C1875507Gc.LIZ, zLJFF ? 1 : 0, 1, 0));
        ToastUtil.centerToast(R.string.__res_0x7f11b3fd);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(landscapeRestoreTetris.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.w.lan.LandscapeRestoreTetris", "com_bytedance_android_livesdk_chatroom_widget_landscape_LandscapeRestoreTetris_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
