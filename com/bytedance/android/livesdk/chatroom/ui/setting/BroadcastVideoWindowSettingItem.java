package com.bytedance.android.livesdk.chatroom.ui.setting;

import X.C04YG;
import X.C07RT;
import X.C0BVD;
import X.C1566205xx;
import X.C1621630sBy;
import X.C1904207Rd;
import X.C1905207Rn;
import X.C2359291HGy;
import X.C289910BHu;
import X.C297850BfA;
import X.InterfaceC1162204Zt;
import X.InterfaceC1450060njF;
import Y.ADListenerS434S0200000_30;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.roommanage.LiveRoomManageAppLogger;
import com.bytedance.android.livesdk.floatwindow.PermissionUtil;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class BroadcastVideoWindowSettingItem extends C1904207Rd {
    public boolean r;

    @Override // X.C1904207Rd
    public final void LJ() {
        Room value;
        String idStr;
        String str;
        InterfaceC1162204Zt<Room> room;
        Boolean boolLIZ = LivePluginProperties.LIVE_BROADCAST_VIDEO_WINDOW_CLICK.LIZ();
        String ownerUserIdString = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        Intrinsics.checkNotNull(boolLIZ);
        boolean zBooleanValue = boolLIZ.booleanValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LiveRoomManageAppLogger.LIZ > 2000) {
            LiveRoomManageAppLogger.LIZ = jCurrentTimeMillis;
            Pair[] pairArr = new Pair[3];
            if (value != null) {
                idStr = value.getIdStr();
            } else {
                idStr = null;
            }
            pairArr[0] = TuplesKt.to("room_id", idStr);
            if (value != null) {
                ownerUserIdString = value.getOwnerUserIdString();
            }
            pairArr[1] = TuplesKt.to("anchor_id", ownerUserIdString);
            if (zBooleanValue) {
                str = "on";
            } else {
                str = "off";
            }
            pairArr[2] = TuplesKt.to("mini_window_status", str);
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_mini_window_setting_show", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BroadcastVideoWindowSettingItem() {
        boolean zLIZ;
        boolean z;
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a064);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a061);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        InterfaceC1450060njF interfaceC1450060njFBroadcastFloatWindowManager = ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).broadcastFloatWindowManager();
        if (interfaceC1450060njFBroadcastFloatWindowManager != null) {
            zLIZ = interfaceC1450060njFBroadcastFloatWindowManager.LIZ();
        } else {
            zLIZ = false;
        }
        if (zLIZ && LivePluginProperties.LIVE_BROADCAST_VIDEO_WINDOW_CLICK.LIZ().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.BROADCAST_VIDEO_WINDOW_TIPS_SHOW;
        Boolean boolLIZ = pluginProperty.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        super(z, boolLIZ.booleanValue(), false, strLJJIII, strLJJIII2, null, 112);
        this.r = true;
        if (pluginProperty.LIZ().booleanValue()) {
            PluginProperty<Integer> pluginProperty2 = LivePluginProperties.BROADCAST_VIDEO_WINDOW_TIPS_SHOW_TIME;
            Integer numLIZ = pluginProperty2.LIZ();
            if (numLIZ.intValue() >= 6) {
                C289910BHu.LJ(pluginProperty, Boolean.FALSE);
            }
            C289910BHu.LJ(pluginProperty2, Integer.valueOf(numLIZ.intValue() + 1));
        }
        boolean zHasOverlayPermission = PermissionUtil.hasOverlayPermission(C1621630sBy.LJI());
        Boolean boolLIZ2 = LivePluginProperties.LIVE_BROADCAST_VIDEO_WINDOW_CLICK.LIZ();
        if (zHasOverlayPermission) {
            boolLIZ2.booleanValue();
        }
    }

    @Override // X.C1904207Rd
    public final void LIZLLL(C07RT holder, boolean z) {
        Room value;
        String idStr;
        String str;
        String str2;
        Disposable disposable;
        Disposable disposable2;
        InterfaceC1162204Zt<Room> room;
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.n = z;
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.BROADCAST_VIDEO_WINDOW_TIPS_SHOW;
        Boolean bool = Boolean.FALSE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        holder.getClass();
        C1905207Rn.i2(holder, this);
        boolean zHasOverlayPermission = PermissionUtil.hasOverlayPermission(C1621630sBy.LJI());
        String ownerUserIdString = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        Pair[] pairArr = new Pair[4];
        if (value != null) {
            idStr = value.getIdStr();
        } else {
            idStr = null;
        }
        pairArr[0] = TuplesKt.to("room_id", idStr);
        if (value != null) {
            ownerUserIdString = value.getOwnerUserIdString();
        }
        pairArr[1] = TuplesKt.to("anchor_id", ownerUserIdString);
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        pairArr[2] = TuplesKt.to("click_type", str);
        if (zHasOverlayPermission) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        pairArr[3] = TuplesKt.to("mini_window_status", str2);
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_mini_window_setting_click", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
        if (!z) {
            PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_BROADCAST_VIDEO_WINDOW_CLICK;
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, bool);
            return;
        }
        PluginProperty<Boolean> pluginProperty3 = LivePluginProperties.LIVE_BROADCAST_VIDEO_WINDOW_CLICK;
        Boolean bool2 = Boolean.TRUE;
        pluginProperty3.getClass();
        C289910BHu.LJ(pluginProperty3, bool2);
        if (zHasOverlayPermission) {
            return;
        }
        Disposable disposable3 = this.o;
        if (disposable3 != null && !disposable3.isDisposed() && (disposable2 = this.o) != null) {
            disposable2.dispose();
        }
        this.r = true;
        final Context context = holder.e.getContext();
        C0BVD.LIZ().getClass();
        LiveDialog.Builder builder = new LiveDialog.Builder(context, 4);
        C297850BfA c297850BfA = builder.LIZ;
        c297850BfA.LIZJ = "开启悬浮窗权限";
        c297850BfA.LIZLLL = "该功能需打开权限，点击「去开启」可能会短暂离开直播画面，前往设置页";
        builder.LIZJ(0, "去开启", new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.setting.BroadcastVideoWindowSettingItem$onCheckStateChanged$1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                BroadcastVideoWindowSettingItem broadcastVideoWindowSettingItem = this.a;
                Observable<Long> observableSubscribeOn = Observable.timer(1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io());
                Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
                broadcastVideoWindowSettingItem.o = RxUtilKt.LJII(observableSubscribeOn, new ALambdaS914S0100000_30(context, 1075));
                this.a.r = false;
                dialogInterface.dismiss();
            }
        });
        builder.LIZ.LJIIIIZZ = new ADListenerS434S0200000_30(this, holder, 8);
        builder.LIZJ(1, "以后再说", new DialogInterface.OnClickListener() { // from class: X.0nZK
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.LJII();
        Disposable disposable4 = this.o;
        if (disposable4 == null || disposable4.isDisposed() || (disposable = this.o) == null) {
            return;
        }
        disposable.dispose();
    }
}
