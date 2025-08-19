package com.bytedance.android.live.broadcast.refactoring;

import X.AbstractC1799506uU;
import X.C0XNL;
import X.C1435400nLb;
import X.C1587190rIQ;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1443380nYT;
import Y.ADListenerS712S0100000_28;
import android.view.View;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.live.effect.cameramovement.LiveCameraMovementDialog;
import com.bytedance.android.live.effect.view.EffectLiveBroadcastActivityProxy;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ToolbarCameraMovementBehavior extends AbstractC1799506uU {
    public final RoomContext b;
    public final EffectLiveBroadcastActivityProxy c;

    @Override // X.AbstractC1799506uU
    public final int LJ() {
        return R.id.red_dot;
    }

    @Override // X.AbstractC1799506uU, X.C078W
    public final boolean showRedDot() {
        InterfaceC1443380nYT broadcastDotManager;
        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBroadcastService != null) {
            broadcastDotManager = iBroadcastService.getBroadcastDotManager();
        } else {
            broadcastDotManager = null;
        }
        if (broadcastDotManager == null || !Intrinsics.areEqual(broadcastDotManager.LIZIZ("room_toolbar_decoration", "director_multi", new WeakReference<>(this)), Boolean.TRUE)) {
            return false;
        }
        IService service = ServiceManager.getService(IBroadcastService.class);
        Intrinsics.checkNotNull(service);
        ((IBroadcastService) service).getBroadcastDotManager().LIZLLL("room_toolbar_decoration", "camera_movement");
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJFF(this, view);
        } else {
            OperateMonitor.onClick(view, ToolbarCameraMovementBehavior.class.getName());
            LJFF(this, view);
        }
    }

    public static void LJFF(ToolbarCameraMovementBehavior toolbarCameraMovementBehavior, View view) {
        String userId;
        EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxy = toolbarCameraMovementBehavior.c;
        AFLambdaS328S0000000_30 dismiss = AFLambdaS328S0000000_30.get$arr$(169);
        effectLiveBroadcastActivityProxy.getClass();
        Intrinsics.checkNotNullParameter(dismiss, "dismiss");
        List<String> list = LiveEffectContext.LJII;
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        LiveCameraMovementDialog liveCameraMovementDialogLIZLLL = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZIZ().LIZLLL(effectLiveBroadcastActivityProxy.a, liveEffectContextFactoryDelegate$Type, LiveEffectScene.Live);
        if (liveCameraMovementDialogLIZLLL != null) {
            liveCameraMovementDialogLIZLLL.setOnDismissListener(new ADListenerS712S0100000_28(dismiss, 1));
        }
        RxBus.LIZJ().LIZ(C1587190rIQ.LIZ(true));
        IService service = ServiceManager.getService(IBroadcastService.class);
        Intrinsics.checkNotNull(service);
        ((IBroadcastService) service).getBroadcastDotManager().LIZJ("room_toolbar_decoration", "camera_movement");
        Pair[] pairArr = new Pair[2];
        User owner = toolbarCameraMovementBehavior.b.getRoom().getValue().getOwner();
        String simpleName = null;
        if (owner != null) {
            userId = owner.getUserId();
        } else {
            userId = null;
        }
        pairArr[0] = TuplesKt.to("anchor_id", String.valueOf(userId));
        pairArr[1] = TuplesKt.to("room_id", String.valueOf(toolbarCameraMovementBehavior.b.getRoom().getValue().getRoomId()));
        C2359291HGy.LIZLLL().sendLog("livesdk_live_take_camera_movement_effect_click", MapsKt__MapsKt.mapOf(pairArr), new C274780Aj3());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(toolbarCameraMovementBehavior.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ref1.ToolbarCameraMovementBehavior", "com_bytedance_android_live_broadcast_refactoring_ToolbarCameraMovementBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ToolbarCameraMovementBehavior(DataCenter dataCenter, RoomContext dataContext, EffectLiveBroadcastActivityProxy effectProxy) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        Intrinsics.checkNotNullParameter(effectProxy, "effectProxy");
        this.b = dataContext;
        this.c = effectProxy;
    }
}
