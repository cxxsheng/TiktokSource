package X;

import android.view.View;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.LiveAnchorOneOffKeys;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Be, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1862707Be implements C078W {
    public DataCenter a;
    public Room b;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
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
    public final boolean showRedDot() {
        return !LivePluginProperties.LIVE_ANCHOR_RESOLUTION_ONE_OFF_KEYS.LIZ().getDot_in_room_used();
    }

    public final boolean LIZIZ() {
        boolean z;
        DataCenter dataCenter = this.a;
        if (dataCenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter = null;
        }
        Integer num = (Integer) dataCenter.get("data_link_state", (String) 0);
        Intrinsics.checkNotNull(num);
        boolean zLIZ = C270180Abd.LIZ(num.intValue(), 4);
        boolean zLIZ2 = C270180Abd.LIZ(num.intValue(), 64);
        num.intValue();
        boolean zLJJIJL = ((C307070Bu2) ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getInteractAudienceService()).LJJIJL();
        if (!C270180Abd.LIZ(num.intValue(), 32) && !C270180Abd.LIZ(num.intValue(), 8)) {
            z = false;
        } else {
            z = true;
        }
        if (!zLIZ && !zLIZ2 && !zLJJIJL && !z) {
            return false;
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1862707Be.class.getName());
            LIZ(this, view);
        }
    }

    public final void LIZJ(String str) {
        LiveMode streamType;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[4];
        Room room = this.b;
        String ownerUserIdString = null;
        if (room != null) {
            streamType = room.getStreamType();
        } else {
            streamType = null;
        }
        pairArr[0] = TuplesKt.to("live_type", C0C7G.LIZ(streamType));
        Room room2 = this.b;
        if (room2 != null) {
            ownerUserIdString = room2.getOwnerUserIdString();
        }
        pairArr[1] = TuplesKt.to("anchor_id", ownerUserIdString);
        pairArr[2] = TuplesKt.to("event_page", "live_take_detail");
        pairArr[3] = TuplesKt.to("show_type", "icon");
        iLiveLoggerLIZLLL.sendLog(str, MapsKt__MapsKt.mapOf(pairArr), Room.class);
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        C1673506aA.LIZJ().LJI(ToolbarButton.IN_ROOM_RESOLUTION.extended());
    }

    public static void LIZ(C1862707Be c1862707Be, View view) {
        String simpleName;
        if (view == null) {
            c1862707Be.getClass();
        } else if (c1862707Be.LIZIZ()) {
            ToastUtil.centerToast(R.string.__res_0x7f11a071);
        } else if (((IMiddlewareBroadcastService) ServiceManager.LJIIJ(IMiddlewareBroadcastService.class)).isPlayingGame()) {
            ToastUtil.centerToast(R.string.__res_0x7f11a161);
        } else {
            PluginProperty<LiveAnchorOneOffKeys> pluginProperty = LivePluginProperties.LIVE_ANCHOR_RESOLUTION_ONE_OFF_KEYS;
            LiveAnchorOneOffKeys liveAnchorOneOffKeysLIZ = pluginProperty.LIZ();
            C289910BHu.LJ(pluginProperty, liveAnchorOneOffKeysLIZ.copy(liveAnchorOneOffKeysLIZ.dot_preview_used, true, liveAnchorOneOffKeysLIZ.popup_in_room_used));
            c1862707Be.LIZJ("livesdk_anchor_definition_setting_button");
            AnchorVideoResolutionManager.LJJ(view.getContext(), c1862707Be.b, true);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c1862707Be.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarAnchorResolutionBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarAnchorResolutionBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00e1  */
    @Override // X.C078W
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLLIL(android.view.View r5, com.bytedance.ies.sdk.widgets.DataCenter r6) {
        /*
            r4 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "dataCenter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC.$default$onLoad(r4, r5, r6)
            r4.a = r6
            com.bytedance.android.live.core.utils.DataCenterCommonFields r0 = com.bytedance.android.live.core.utils.DataCenterExtensionsKt.common(r6)
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r2 = r0.getRoom()
            boolean r1 = r2 instanceof com.bytedance.android.livesdkapi.depend.model.live.Room
            r0 = 0
            if (r1 == 0) goto L3b
            com.bytedance.android.livesdkapi.depend.model.live.Room r2 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r2
        L1e:
            r4.b = r2
            com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager r0 = com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager.LIZ
            r0.getClass()
            java.lang.String r0 = com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager.LJII
            int r0 = r0.length()
            if (r0 != 0) goto L3d
            X.06RT r1 = X.C1673506aA.LIZJ()
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r0 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton.IN_ROOM_RESOLUTION
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton r0 = r0.extended()
            r1.LJ(r0)
            return
        L3b:
            r2 = r0
            goto L1e
        L3d:
            java.lang.String r0 = "livesdk_anchor_definition_setting_button_show"
            r4.LIZJ(r0)
            boolean r0 = r4.LIZIZ()
            if (r0 == 0) goto L5d
            X.06RT r2 = X.C1673506aA.LIZJ()
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r0 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton.IN_ROOM_RESOLUTION
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton r1 = r0.extended()
            r0 = 2131861617(0x7f11a071, float:1.9357112E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r2.LJIIIZ(r1, r0)
            return
        L5d:
            java.lang.Class<com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService> r0 = com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService r0 = (com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService) r0
            boolean r0 = r0.isPlayingGame()
            if (r0 == 0) goto L80
            X.06RT r2 = X.C1673506aA.LIZJ()
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r0 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton.IN_ROOM_RESOLUTION
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton r1 = r0.extended()
            r0 = 2131861857(0x7f11a161, float:1.9357599E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r2.LJIIIZ(r1, r0)
            return
        L80:
            r0 = 2131377090(0x7f0a3bc2, float:1.8374374E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            boolean r0 = r1 instanceof android.view.View
            if (r0 == 0) goto Lb7
            if (r1 == 0) goto Lb7
            java.lang.String r3 = com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager.LJII
            int r2 = r3.hashCode()
            r0 = 3324(0xcfc, float:4.658E-42)
            if (r2 == r0) goto Ld0
            r0 = 3448(0xd78, float:4.832E-42)
            if (r2 == r0) goto Lc4
            r0 = 3665(0xe51, float:5.136E-42)
            if (r2 == r0) goto Ldc
            r0 = 115761(0x1c431, float:1.62216E-40)
            if (r2 == r0) goto Lb8
            r0 = 3005871(0x2dddaf, float:4.212122E-39)
            if (r2 != r0) goto Le1
            java.lang.String r0 = "auto"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Le1
            r0 = 2131258632(0x7f086d08, float:1.8134113E38)
        Lb4:
            r1.setBackgroundResource(r0)
        Lb7:
            return
        Lb8:
            java.lang.String r0 = "uhd"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Le1
            r0 = 2131258638(0x7f086d0e, float:1.8134125E38)
            goto Lb4
        Lc4:
            java.lang.String r0 = "ld"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Le1
            r0 = 2131258635(0x7f086d0b, float:1.813412E38)
            goto Lb4
        Ld0:
            java.lang.String r0 = "hd"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Le1
            r0 = 2131258633(0x7f086d09, float:1.8134115E38)
            goto Lb4
        Ldc:
            java.lang.String r0 = "sd"
            r3.equals(r0)
        Le1:
            r0 = 2131258637(0x7f086d0d, float:1.8134123E38)
            goto Lb4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1862707Be.LLLLLLIL(android.view.View, com.bytedance.ies.sdk.widgets.DataCenter):void");
    }
}
