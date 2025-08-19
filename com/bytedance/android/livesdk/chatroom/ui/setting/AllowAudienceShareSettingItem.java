package com.bytedance.android.livesdk.chatroom.ui.setting;

import X.C04YG;
import X.C07RT;
import X.C1621630sBy;
import X.C1904207Rd;
import X.C289910BHu;
import X.InterfaceC1162204Zt;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.api.PermissionSwitchUpdateUtil;
import com.bytedance.android.live.core.utils.ViewUtils;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS14S0010000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AllowAudienceShareSettingItem extends C1904207Rd {
    /* JADX WARN: Illegal instructions before constructor call */
    public AllowAudienceShareSettingItem() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a37e);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        Boolean boolLIZ = LivePluginProperties.LIVE_SETTING_AUDIENCE_SHARE_OPEN.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        super(boolLIZ.booleanValue(), false, false, strLJJIII, null, null, 122);
    }

    @Override // X.C1904207Rd
    public final void LIZLLL(C07RT holder, boolean z) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        FragmentActivity fragmentActivity;
        int i;
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.n = z;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            Activity requestActivity = ViewUtils.getRequestActivity(holder.itemView.getContext());
            if ((requestActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) requestActivity) != null) {
                if (z) {
                    i = 1;
                } else {
                    i = 2;
                }
                PermissionSwitchUpdateUtil.LIZJ(fragmentActivity, 0, i, value.getId(), new ALambdaS14S0010000_3(z, 3), AFLambdaS355S0000000_3.get$arr$(373));
                return;
            }
            return;
        }
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_SETTING_AUDIENCE_SHARE_OPEN;
        Boolean boolValueOf = Boolean.valueOf(z);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
    }
}
