package com.bytedance.android.livesdk.chatroom.ui.setting;

import X.C04YG;
import X.C07OV;
import X.C07RT;
import X.C1295704vQ;
import X.C1443440nYZ;
import X.C1456850nuC;
import X.C1456860nuD;
import X.C1621630sBy;
import X.C1904207Rd;
import X.C2359291HGy;
import X.InterfaceC1162204Zt;
import X.InterfaceC1485280oe3;
import X.InterfaceC1950507dk;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS64S0400000_30;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.PermissionSwitchUpdateUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS31S0310000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class RecordReplayHighlightsSetting extends C1904207Rd {
    public final Context r;
    public final InterfaceC1950507dk s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f6368t;
    public final Function0<Boolean> u;
    public final Function0<Boolean> v;
    public final boolean w;
    public final boolean x;
    public final Lazy y;

    @Override // X.C1904207Rd
    public final View.OnClickListener LJII() {
        if (this.x && LivePluginProperties.LIVE_GEN_PLAY_BACKUP_OR_HIGH_LIGHT.LIZ().booleanValue()) {
            return new ACListenerS40S0100000_2(this, 625);
        }
        return null;
    }

    @Override // X.C1904207Rd
    public final boolean LIZJ(boolean z) {
        Function0<Boolean> function0 = this.u;
        if (function0 != null && function0.invoke().booleanValue()) {
            return true;
        }
        if (LivePluginProperties.LIVE_GEN_PLAY_BACKUP_REAL_TIME_PLAYBACK_IS_OPEN.LIZ().booleanValue() && this.w) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show((Dialog) this.y.getValue());
            return true;
        }
        if (C1443440nYZ.LIZ.getValue().booleanValue()) {
            return true;
        }
        return !z;
    }

    @Override // X.C1904207Rd
    public final void LIZLLL(C07RT holder, boolean z) {
        InterfaceC1162204Zt<Room> room;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Function0<Boolean> function0 = this.u;
        if (function0 != null && function0.invoke().booleanValue()) {
            UIToastUtil.showTextToast$default(UIToastUtil.LIZ, this.r, R.string.__res_0x7f118f50, 0, true, false, 20, (Object) null);
            return;
        }
        this.n = z;
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(holder.itemView.getContext());
        if (fragmentActivityLIZIZ == null) {
            return;
        }
        Room value = null;
        long id = 0;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        }
        if (C1443440nYZ.LIZ.getValue().booleanValue()) {
            if (z) {
                boolean z2 = this.n;
                if (value != null) {
                    id = value.getId();
                }
                PermissionSwitchUpdateUtil.LIZLLL(fragmentActivityLIZIZ, 0, z2, id, new ALambdaS31S0310000_30(this, holder, true, value, 1), AFLambdaS388S0000000_30.get$arr$(279));
                return;
            }
        } else if (z) {
            LJIIIIZZ(fragmentActivityLIZIZ, value, true);
            return;
        }
        if (LivePluginProperties.LIVE_GEN_PLAY_BACKUP_REAL_TIME_PLAYBACK_IS_OPEN.LIZ().booleanValue() && this.w) {
            return;
        }
        C1456850nuC c1456850nuC = new C1456850nuC(fragmentActivityLIZIZ, 2);
        c1456850nuC.LIZ.LIZJ = R.layout.__res_0x7f0d3aa6;
        c1456850nuC.LIZIZ(R.string.__res_0x7f11b34d);
        C1456860nuD c1456860nuD = c1456850nuC.LIZ;
        c1456860nuD.LJII = 17;
        c1456860nuD.LJIJI = true;
        c1456860nuD.LJIJJ = true;
        c1456860nuD.LJIJJLI = R.style.__res_0x7f120c12;
        c1456850nuC.LIZJ(R.string.__res_0x7f119414, new ACListenerS64S0400000_30(this, fragmentActivityLIZIZ, value, holder, 1));
        c1456850nuC.LJ(R.string.__res_0x7f11a387, new DialogInterface.OnClickListener() { // from class: X.0mn3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialog, int i) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                dialog.dismiss();
            }
        });
        c1456850nuC.LJIIIZ();
    }

    public final void LJIIIIZZ(FragmentActivity fragmentActivity, Room room, boolean z) {
        long id;
        char c;
        String currentUserIdStr;
        Object obj;
        Object obj2;
        String idStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        boolean z2 = this.n;
        if (room != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        PermissionSwitchUpdateUtil.LIZLLL(fragmentActivity, 0, z2, id, new ALambdaS914S0100000_30(this, 1077), AFLambdaS377S0000000_19.get$arr$(64));
        if (z && room != null && room.getId() != 0) {
            ToastUtil.centerToast(R.string.__res_0x7f11a388);
        }
        String str = "on";
        String str2 = "open";
        if (C07OV.LIZ.getValue().booleanValue()) {
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
                currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
            } else {
                currentUserIdStr = null;
            }
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            HashMap map = new HashMap();
            if (z) {
                obj = "open";
            } else {
                obj = "close";
            }
            map.put("is_open", obj);
            map.put("request_page", "live_room");
            map.put("live_status_type", "live_on");
            if (z) {
                obj2 = "on";
            } else {
                obj2 = "off";
            }
            map.put("to_status", obj2);
            map.put("anchor_id", String.valueOf(currentUserIdStr));
            if (room != null) {
                idStr = room.getIdStr();
            } else {
                idStr = null;
            }
            map.put("room_id", String.valueOf(idStr));
            c = 0;
            iLiveLoggerLIZLLL.sendLog("livesdk_live_record_status", map, Room.class);
        } else {
            c = 0;
        }
        Pair[] pairArr = new Pair[4];
        if (!z) {
            str2 = "close";
        }
        pairArr[c] = TuplesKt.to("is_open", str2);
        pairArr[1] = TuplesKt.to("request_page", "live_room");
        pairArr[2] = TuplesKt.to("live_status_type", "live_on");
        if (!z) {
            str = "off";
        }
        pairArr[3] = TuplesKt.to("to_status", str);
        LIZIZ(MapsKt__MapsKt.mapOf(pairArr));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RecordReplayHighlightsSetting(Context context, InterfaceC1950507dk dialogAbility, boolean z, Function0<Boolean> function0, Function0<Boolean> function02, boolean z2, boolean z3) {
        int i;
        Boolean boolLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dialogAbility, "dialogAbility");
        if (LivePluginProperties.LIVE_GEN_PLAY_BACKUP_OR_HIGH_LIGHT.LIZ().booleanValue()) {
            i = R.string.__res_0x7f11a39a;
        } else {
            i = R.string.__res_0x7f11a38f;
        }
        String strLJJIII = C1621630sBy.LJJIII(i);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        if (function0.invoke().booleanValue()) {
            boolLIZ = Boolean.valueOf(function02.invoke().booleanValue());
        } else {
            boolLIZ = LivePluginProperties.LIVE_GEN_PLAY_OPEN.LIZ();
        }
        Intrinsics.checkNotNull(boolLIZ);
        super(boolLIZ.booleanValue(), false, false, strLJJIII, null, null, 122);
        this.r = context;
        this.s = dialogAbility;
        this.f6368t = z;
        this.u = function0;
        this.v = function02;
        this.w = z2;
        this.x = z3;
        this.y = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 671));
    }
}
