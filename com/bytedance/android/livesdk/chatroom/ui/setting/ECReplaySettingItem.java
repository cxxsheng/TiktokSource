package com.bytedance.android.livesdk.chatroom.ui.setting;

import X.C04YG;
import X.C07RI;
import X.C07RZ;
import X.C1295704vQ;
import X.C1621630sBy;
import X.C2359291HGy;
import X.InterfaceC1162204Zt;
import X.InterfaceC1950507dk;
import Y.ACListenerS17S0200000_3;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.api.PermissionSwitchUpdateUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.ReplayDetailSettingDialog;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS1015S0100000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS967S0100000_30;
import kotlin.jvm.internal.ALambdaS99S0110000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ECReplaySettingItem extends C07RZ {
    public final InterfaceC1950507dk o;
    public final Function0<Boolean> p;
    public final String q;
    public final Room r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final ReplayDetailSettingDialog f6366t;

    public static void LJ(boolean z) {
        String str;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("action_type", str);
        map.put("event_page", "live_take_page");
        map.put("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        iLiveLoggerLIZLLL.sendLog("livesdk_live_replay_is_auto_publish", map, Room.class);
    }

    public final void LJFF(boolean z) {
        String str;
        String str2;
        String ownerUserIdString;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        if (z) {
            str = "open";
        } else {
            str = "close";
        }
        map.put("is_open", str);
        map.put("request_page", "live_room");
        Room room = this.r;
        if (room != null && room.hasCommerceGoods) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_ecom", str2);
        Room room2 = this.r;
        String idStr = null;
        if (room2 != null) {
            ownerUserIdString = room2.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        map.put("anchor_id", String.valueOf(ownerUserIdString));
        map.put("live_status_type", "live_on");
        Room room3 = this.r;
        if (room3 != null) {
            idStr = room3.getIdStr();
        }
        map.put("room_id", String.valueOf(idStr));
        map.put("_param_live_platform", "live");
        iLiveLoggerLIZLLL.sendLog("livesdk_click_explain_replay_toggle_button", map, Room.class);
    }

    public final void LJI(boolean z) {
        String str;
        String str2;
        String ownerUserIdString;
        String str3;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        if (z) {
            str = "open";
        } else {
            str = "close";
        }
        map.put("is_open", str);
        map.put("request_page", "live_room");
        Room room = this.r;
        if (room != null && room.hasCommerceGoods) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_ecom", str2);
        Room room2 = this.r;
        String idStr = null;
        if (room2 != null) {
            ownerUserIdString = room2.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        map.put("anchor_id", String.valueOf(ownerUserIdString));
        map.put("live_status_type", "live_on");
        Room room3 = this.r;
        if (room3 != null) {
            idStr = room3.getIdStr();
        }
        map.put("room_id", String.valueOf(idStr));
        map.put("_param_live_platform", "live");
        if (z) {
            str3 = "on";
        } else {
            str3 = "off";
        }
        map.put("to_status", str3);
        iLiveLoggerLIZLLL.sendLog("livesdk_live_record_status", map, Room.class);
    }

    public final void LIZJ(Context context, boolean z) {
        long id;
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
        if (fragmentActivityLIZIZ != null) {
            Room room = this.r;
            if (room != null) {
                id = room.getId();
            } else {
                id = 0;
            }
            PermissionSwitchUpdateUtil.LIZLLL(fragmentActivityLIZIZ, 0, z, id, new ALambdaS99S0110000_30(this, z, 12), AFLambdaS377S0000000_19.get$arr$(61));
        }
    }

    public final void LIZLLL(Context context, boolean z) {
        long id;
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
        if (fragmentActivityLIZIZ != null) {
            Room room = this.r;
            if (room != null) {
                id = room.getId();
            } else {
                id = 0;
            }
            PermissionSwitchUpdateUtil.LIZLLL(fragmentActivityLIZIZ, 0, z, id, new ALambdaS99S0110000_30(this, z, 13), AFLambdaS369S0000000_15.get$arr$(123));
        }
    }

    public /* synthetic */ ECReplaySettingItem(Context context, InterfaceC1950507dk interfaceC1950507dk, Function0 function0, LiveMode liveMode) {
        this(context, interfaceC1950507dk, function0, false, liveMode, "");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ECReplaySettingItem(Context context, InterfaceC1950507dk ability, Function0<Boolean> function0, boolean z, LiveMode liveMode, String anchorId) {
        InterfaceC1162204Zt<Room> room;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a4c3);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f118f5c);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        super(strLJJIII, strLJJIII2);
        this.o = ability;
        this.p = function0;
        this.q = anchorId;
        Room value = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        }
        this.r = value;
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(context, 670));
        ReplayDetailSettingDialog replayDetailSettingDialog = new ReplayDetailSettingDialog(context, z, C07RI.LIZ(liveMode), new ACListenerS40S0100000_2(this, 623));
        replayDetailSettingDialog.setPlayToggleAction(new ALambdaS967S0100000_30(this, 104));
        replayDetailSettingDialog.setReplayActionEC(new ALambdaS1015S0100000_30(this, 11));
        replayDetailSettingDialog.setSupportActionEC(new ALambdaS1015S0100000_30(this, 12));
        replayDetailSettingDialog.setPublishActionEC(new ALambdaS1015S0100000_30(this, 10));
        replayDetailSettingDialog.setRealTimePlaybackSwitch((ECReplaySettingItem$onRealTimePlaybackSwitch$1) new Function3<Boolean, Boolean, Context, Unit>() { // from class: com.bytedance.android.livesdk.chatroom.ui.setting.ECReplaySettingItem$onRealTimePlaybackSwitch$1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2, Context context2) {
                boolean zBooleanValue = bool.booleanValue();
                bool2.booleanValue();
                Context context3 = context2;
                Intrinsics.checkNotNullParameter(context3, "context");
                FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context3);
                if (fragmentActivityLIZIZ != null) {
                    PermissionSwitchUpdateUtil.LIZLLL(fragmentActivityLIZIZ, 5, zBooleanValue, 0L, AFLambdaS355S0000000_3.get$arr$(375), AFLambdaS355S0000000_3.get$arr$(376));
                }
                return Unit.INSTANCE;
            }
        });
        replayDetailSettingDialog.setReplayActionEvent(new ALambdaS914S0100000_30(this, 1076));
        this.f6366t = replayDetailSettingDialog;
        this.n = new ACListenerS17S0200000_3(this, context, 31);
    }
}
