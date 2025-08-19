package com.bytedance.android.livesdk.chatroom.paidlive;

import X.C04YG;
import X.C1756906nc;
import X.InterfaceC1162304Zu;
import X.InterfaceC1725406iX;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.vs.video.PaidPrivilegeFullPageActivity;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.vscore_api.paidlive.IPaidOuterService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class PaidOuterService implements IPaidOuterService {
    @Override // com.bytedance.android.livesdk.vscore_api.paidlive.IPaidOuterService
    public void openPanelInRoom(Integer num) {
        if (num != null) {
            num.intValue();
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null) {
                ((InterfaceC1162304Zu) roomContextLIZLLL.u6.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[196])).setValue(num);
                return;
            }
            InterfaceC1725406iX interfaceC1725406iXLIZLLL = C1756906nc.LIZLLL(null);
            if (interfaceC1725406iXLIZLLL == null) {
                return;
            }
            ((ReplayDataContext) interfaceC1725406iXLIZLLL).cl1().setValue(num);
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_api.paidlive.IPaidOuterService
    public void startPaidPrivilegeFullPage(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intent intent = new Intent(context, (Class<?>) PaidPrivilegeFullPageActivity.class);
        intent.putExtra("paid_privilege_arguments", bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
