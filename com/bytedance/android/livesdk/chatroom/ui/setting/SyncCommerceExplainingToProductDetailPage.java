package com.bytedance.android.livesdk.chatroom.ui.setting;

import X.C04YG;
import X.C07OV;
import X.C07RT;
import X.C1295704vQ;
import X.C1456850nuC;
import X.C1456860nuD;
import X.C1621630sBy;
import X.C1904207Rd;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C279740Ar3;
import X.InterfaceC1162204Zt;
import X.InterfaceC1485280oe3;
import X.InterfaceC1950507dk;
import Y.ACListenerS257S0200000_30;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.PermissionSwitchUpdateUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.ViewUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes25.dex */
public final class SyncCommerceExplainingToProductDetailPage extends C1904207Rd {
    public final Context r;
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final InterfaceC1950507dk f6369t;

    @Override // X.C1904207Rd
    public final boolean LIZJ(boolean z) {
        return !z;
    }

    @Override // X.C1904207Rd
    public final void LJ() {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        if (C07OV.LIZ.getValue().booleanValue()) {
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
                currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
            } else {
                currentUserIdStr = null;
            }
            C2359291HGy.LIZLLL().sendLogAsync("livesdk_live_replay_product_detail_show", MapsKt__MapsKt.mapOf(TuplesKt.to("anchor_id", String.valueOf(currentUserIdStr)), TuplesKt.to("action_type", C279740Ar3.LIZIZ(this.n))), Reflection.getOrCreateKotlinClass(C274780Aj3.class));
        }
    }

    public final void LJIIIIZZ(boolean z) {
        FragmentActivity fragmentActivity;
        InterfaceC1162204Zt<Room> room;
        Room value = null;
        long id = 0;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        }
        if (C07OV.LIZ.getValue().booleanValue()) {
            C2359291HGy.LIZLLL().sendLogAsync("livesdk_live_replay_product_detail_click", MapsKt__MapsKt.mapOf(TuplesKt.to("anchor_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr()), TuplesKt.to("action_type", C279740Ar3.LIZIZ(z))), Reflection.getOrCreateKotlinClass(C274780Aj3.class));
        }
        Activity requestActivity = ViewUtils.getRequestActivity(this.r);
        if ((requestActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) requestActivity) != null) {
            if (value != null) {
                id = value.getId();
            }
            PermissionSwitchUpdateUtil.LIZLLL(fragmentActivity, 3, z, id, new ALambdaS914S0100000_30(this, 1079), AFLambdaS377S0000000_19.get$arr$(66));
        }
    }

    @Override // X.C1904207Rd
    public final void LIZLLL(C07RT holder, boolean z) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.n = z;
        if (!z) {
            C1456850nuC c1456850nuC = new C1456850nuC(this.r, 2);
            c1456850nuC.LIZ.LIZJ = R.layout.__res_0x7f0d3aa6;
            c1456850nuC.LIZIZ(R.string.__res_0x7f11b110);
            C1456860nuD c1456860nuD = c1456850nuC.LIZ;
            c1456860nuD.LJII = 17;
            c1456860nuD.LJIJI = true;
            c1456860nuD.LJIJJ = true;
            c1456860nuD.LJIJJLI = R.style.__res_0x7f120c12;
            c1456850nuC.LIZJ(R.string.__res_0x7f119414, new ACListenerS257S0200000_30(this, holder, 20));
            c1456850nuC.LJ(R.string.__res_0x7f11a387, new DialogInterface.OnClickListener() { // from class: X.0mn4
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialog, int i) {
                    Intrinsics.checkNotNullParameter(dialog, "dialog");
                    dialog.dismiss();
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(c1456850nuC.LIZ());
            return;
        }
        LJIIIIZZ(z);
        if (!this.s) {
            return;
        }
        ToastUtil.centerToast(R.string.__res_0x7f11a388);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SyncCommerceExplainingToProductDetailPage(Context context, boolean z, InterfaceC1950507dk ability) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ability, "ability");
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a086);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        Boolean boolLIZ = LivePluginProperties.LIVE_COMMERCE_REPLAY_SWITCH_ENABLE.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        super(boolLIZ.booleanValue(), false, false, strLJJIII, null, null, 122);
        this.r = context;
        this.s = z;
        this.f6369t = ability;
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
        if (fragmentActivityLIZIZ != null) {
            PermissionSwitchUpdateUtil.LIZ(new ALambdaS914S0100000_30(this, 1078), AFLambdaS377S0000000_19.get$arr$(65), fragmentActivityLIZIZ);
        }
    }
}
