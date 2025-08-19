package com.bytedance.android.livesdk.chatroom.ui.setting;

import X.C07OV;
import X.C07RT;
import X.C1295704vQ;
import X.C1621630sBy;
import X.C1904207Rd;
import X.C2359291HGy;
import X.InterfaceC1950507dk;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.api.PermissionSwitchUpdateUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveRealTimePlaybackSettingItem extends C1904207Rd {
    public final Context r;
    public final InterfaceC1950507dk s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f6367t;
    public final Lazy u;
    public final Lazy v;
    public final ACListenerS40S0100000_2 w;

    @Override // X.C1904207Rd
    public final View.OnClickListener LJII() {
        return this.w;
    }

    @Override // X.C1904207Rd
    public final void LJFF() {
        String str;
        super.LJFF();
        if (C07OV.LIZ.getValue().booleanValue()) {
            HashMap map = new HashMap();
            map.put("anchor_id", this.u.getValue());
            if (LivePluginProperties.LIVE_GEN_PLAY_BACKUP_REAL_TIME_PLAYBACK_IS_OPEN.LIZ().booleanValue()) {
                str = "on";
            } else {
                str = "off";
            }
            map.put("status", str);
            C2359291HGy.LIZLLL().sendLog("livesdk_real_time_playback_button_show", map, Room.class);
        }
    }

    @Override // X.C1904207Rd
    public final boolean LIZJ(boolean z) {
        if (this.f6367t) {
            if (!z) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f118f82));
                return true;
            }
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f118f4f));
            return true;
        }
        return false;
    }

    @Override // X.C1904207Rd
    public final void LIZLLL(C07RT holder, boolean z) {
        FragmentActivity fragmentActivityLIZIZ;
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.n = this.n;
        if (!this.f6367t && (fragmentActivityLIZIZ = C1295704vQ.LIZIZ(this.r)) != null) {
            PermissionSwitchUpdateUtil.LIZLLL(fragmentActivityLIZIZ, 5, z, 0L, new ALambdaS887S0100000_3(this, 539), AFLambdaS355S0000000_3.get$arr$(377));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LiveRealTimePlaybackSettingItem(Context context, InterfaceC1950507dk ability, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ability, "ability");
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a42b);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        super(z, false, false, strLJJIII, null, null, 122);
        this.r = context;
        this.s = ability;
        this.f6367t = z2;
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(66));
        this.v = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS834S0100000_3(this, 252));
        this.w = new ACListenerS40S0100000_2(this, 624);
    }
}
