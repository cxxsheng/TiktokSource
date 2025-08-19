package com.bytedance.android.live.broadcast.toolbar;

import X.AbstractC1128204Mr;
import X.C078W;
import X.C0XNL;
import X.C1888507Lc;
import X.C2359291HGy;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.core.utils.ViewUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ToolbarRoomIntroBehavior implements C078W {
    public final Lazy a = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS298S0000000_2.get$arr$(12));

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void j0(View view, DataCenter dataCenter) {
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ToolbarRoomIntroBehavior.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        String ownerUserIdString;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("action_type", "show");
        Room room = (Room) this.a.getValue();
        if (room != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        linkedHashMap.put("anchor_id", String.valueOf(ownerUserIdString));
        linkedHashMap.put("request_page", "live_room");
        C2359291HGy.LIZLLL().sendLog("livesdk_room_detail_setting", linkedHashMap, new Object[0]);
    }

    public static void LIZ(ToolbarRoomIntroBehavior toolbarRoomIntroBehavior, View view) {
        Context context;
        String ownerUserIdString;
        toolbarRoomIntroBehavior.getClass();
        String simpleName = null;
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        Activity requestActivity = ViewUtils.getRequestActivity(context);
        if (requestActivity != null && (requestActivity instanceof FragmentActivity)) {
            ((IMiddlewareBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).openRoomIntroDialog((FragmentActivity) requestActivity, (Room) toolbarRoomIntroBehavior.a.getValue(), null, null, null, null, null);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("action_type", "click");
        Room room = (Room) toolbarRoomIntroBehavior.a.getValue();
        if (room != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        linkedHashMap.put("anchor_id", String.valueOf(ownerUserIdString));
        linkedHashMap.put("request_page", "live_room");
        C2359291HGy.LIZLLL().sendLog("livesdk_room_detail_setting", linkedHashMap, new Object[0]);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(toolbarRoomIntroBehavior.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.to.ToolbarRoomIntroBehavior", "com_bytedance_android_live_broadcast_toolbar_ToolbarRoomIntroBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
