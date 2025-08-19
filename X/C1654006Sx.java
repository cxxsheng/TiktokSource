package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.miniapp.MiniAppOuterHelper;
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
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Sx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1654006Sx implements C078W {
    public final MiniAppOuterHelper a;
    public boolean b;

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
    public final boolean showRedDot() {
        Integer numLIZ;
        if (!C1654106Sy.LIZ.getValue().booleanValue() || (numLIZ = LivePluginProperties.LIVE_OPEN_PLATFORM_ANCHOR_MORE_MINI_APP_DOT_SHOW_COUNT.LIZ()) == null || numLIZ.intValue() != 0 || LivePluginProperties.LIVE_OPEN_FEATURE_ALL_GAME_TIPS_ENABLE.LIZ().booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1654006Sx.class.getName());
            LIZ(this, view);
        }
    }

    public C1654006Sx(Context context, DataCenter dataCenter) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        long roomId = 0;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        }
        this.a = new MiniAppOuterHelper(context, dataCenter, roomId);
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        String string;
        String str;
        InterfaceC1162204Zt<Room> room;
        Room value;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        boolean zShowRedDot = showRedDot();
        this.b = zShowRedDot;
        HashMap map = new HashMap();
        map.put("_param_for_special", "micro_app");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (room = roomContextLIZLLL.getRoom()) == null || (value = room.getValue()) == null || (string = Long.valueOf(value.getRoomId()).toString()) == null) {
            string = "";
        }
        map.put("room_id", string);
        if (zShowRedDot) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("if_yellow_spot", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_more_function_mp_icon_show", map, new Object[0]);
        ((IOpenPlatformAnchorService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class)).recordMorePanelSnowFlakeShown();
    }

    public static void LIZ(C1654006Sx c1654006Sx, View view) {
        Context context;
        Room value;
        InterfaceC1162204Zt<Room> room;
        String string;
        String str;
        LiveMode streamType;
        InterfaceC1162204Zt<Room> room2;
        Room value2;
        InterfaceC1162204Zt<Room> room3;
        Room value3;
        c1654006Sx.getClass();
        String simpleName = null;
        if (C1654106Sy.LIZ.getValue().booleanValue()) {
            boolean z = c1654006Sx.b;
            HashMap map = new HashMap();
            map.put("_param_for_special", "micro_app");
            C04YG c04yg = RoomContext.R9;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL == null || (room3 = roomContextLIZLLL.getRoom()) == null || (value3 = room3.getValue()) == null || (string = Long.valueOf(value3.getRoomId()).toString()) == null) {
                string = "";
            }
            map.put("room_id", string);
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            map.put("if_yellow_spot", str);
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_more_function_mp_icon_click", map, new Object[0]);
            PluginProperty<Integer> pluginProperty = LivePluginProperties.LIVE_OPEN_PLATFORM_ANCHOR_MORE_MINI_APP_DOT_SHOW_COUNT;
            Integer numValueOf = Integer.valueOf(UserPublishActiveness.INVALID_VALUE);
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, numValueOf);
            IOpenPlatformAnchorService iOpenPlatformAnchorService = (IOpenPlatformAnchorService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class);
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL2 != null && (room2 = roomContextLIZLLL2.getRoom()) != null && (value2 = room2.getValue()) != null) {
                streamType = value2.getStreamType();
            } else {
                streamType = null;
            }
            iOpenPlatformAnchorService.openChoosePage("more_btn_panel", C0C7G.LIZ(streamType), c1654006Sx.a);
        } else {
            if (view != null) {
                context = view.getContext();
            } else {
                context = null;
            }
            FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
            if (fragmentActivityLIZIZ != null) {
                ((IOpenPlatformAnchorService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class)).openCouponPage(fragmentActivityLIZIZ, 3, null);
            }
            RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL3 != null && (room = roomContextLIZLLL3.getRoom()) != null) {
                value = room.getValue();
            } else {
                value = null;
            }
            String strLIZJ = C18452074l.LIZJ();
            String strLIZLLL = C18452074l.LIZLLL();
            HashMap map2 = new HashMap();
            if (value != null) {
                String ownerUserIdString = value.getOwnerUserIdString();
                if (ownerUserIdString != null) {
                    map2.put("anchor_id", ownerUserIdString);
                }
                String idStr = value.getIdStr();
                if (idStr != null) {
                    map2.put("room_id", idStr);
                }
            }
            if (strLIZJ != null) {
                map2.put("enter_from_merge", strLIZJ);
            }
            if (strLIZLLL != null) {
                map2.put("enter_method", strLIZLLL);
            }
            map2.put("_param_for_special", "micro_app");
            C2359291HGy.LIZLLL().sendLogWithPrefixCheck("mp_live_entrance_click", false, map2, Room.class);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c1654006Sx.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarAnchorMiniAppMoreBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarAnchorMiniAppMoreBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
