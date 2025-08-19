package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.roommanage.LiveRoomManageAppLogger;
import com.bytedance.android.livesdk.chatroom.ui.LiveProfileManageDialogV2;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.HashMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06vD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1804006vD implements C078W {
    public DataCenter a;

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
        boolean z;
        InterfaceC1162204Zt<Room> room;
        Room value;
        String anchorAbValue;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null && (anchorAbValue = value.getAnchorAbValue("admin_pin_ab_group")) != null && anchorAbValue.equals(ProfileManager.VERSION)) {
            z = true;
        } else {
            z = false;
        }
        if (LivePluginProperties.CONFIG_BUTTON_SHOW_ADMIN_PIN_TIPS.LIZ().booleanValue() && z) {
            return true;
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1804006vD.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = dataCenter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v6 */
    public static void LIZ(C1804006vD c1804006vD, View v) {
        Room room;
        boolean zIsAnchor;
        int i;
        int i2;
        String str;
        c1804006vD.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        if (!NetworkUtils.isNetworkAvailable(v.getContext())) {
            ToastUtil.centerToast(R.string.__res_0x7f11947c);
        } else {
            DataCenter dataCenter = c1804006vD.a;
            if (dataCenter != null && (room = (Room) dataCenter.get("data_room")) != null) {
                LiveRoomManageAppLogger.LJIILLIIL(true);
                DataCenter dataCenter2 = c1804006vD.a;
                if (dataCenter2 != null) {
                    zIsAnchor = DataCenterExtensionsKt.isAnchor(dataCenter2, false);
                } else {
                    zIsAnchor = false;
                }
                LiveRoomManageAppLogger.LJIILL(zIsAnchor);
                if (C1804106vE.LIZ.getValue().booleanValue()) {
                    ILiveService liveService = TTLiveService.getLiveService();
                    if (liveService != null) {
                        liveService.handleSchema(v.getContext(), Uri.parse(C1804206vF.LIZ.getValue()));
                    }
                    i = 1;
                } else {
                    Context context = v.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    User owner = room.getOwner();
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("new_anchor_admin_page", true);
                    bundle.putBoolean("new_anchor_setting_page", false);
                    bundle.putBoolean("is_from_live_room", true);
                    i = 1;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new LiveProfileManageDialogV2(context, room, owner, true, true, true, null, bundle, false, null));
                }
                PluginProperty<Boolean> pluginProperty = LivePluginProperties.CONFIG_BUTTON_SHOW_ADMIN_PIN_TIPS;
                Boolean bool = Boolean.FALSE;
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, bool);
                LiveRoomManageAppLogger.LJIIZILJ(i);
                if (LivePluginProperties.LIVE_GEN_PLAY_SHOW.LIZ().booleanValue()) {
                    HashMap map = new HashMap();
                    map.put("live_status_type", "live_on");
                    if (LivePluginProperties.LIVE_GEN_PLAY_OPEN.LIZ().booleanValue()) {
                        str = "on";
                    } else {
                        str = "off";
                    }
                    map.put("to_status", str);
                    map.put("live_type", C1773706qK.LIZ(null));
                    map.put("anchor_id", room.getOwnerUserIdString());
                    String idStr = room.getIdStr();
                    idStr.toString();
                    map.put("room_id", idStr);
                    ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                    Object[] objArr = new Object[i];
                    C274780Aj3 c274780Aj3 = new C274780Aj3();
                    c274780Aj3.LIZ = "live_take";
                    c274780Aj3.LJFF = "click";
                    c274780Aj3.LIZIZ = "live_take_page";
                    i2 = 0;
                    objArr[0] = c274780Aj3;
                    iLiveLoggerLIZLLL.sendLog("livesdk_live_record_status_show", map, objArr);
                } else {
                    i2 = 0;
                }
                C2359291HGy.LIZLLL().sendLogAsync("livesdk_anchor_live_mgnt_click", MapsKt__MapsKt.emptyMap(), new Object[i2]);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c1804006vD.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarAnchorAdministrateBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarAnchorAdministrateBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
