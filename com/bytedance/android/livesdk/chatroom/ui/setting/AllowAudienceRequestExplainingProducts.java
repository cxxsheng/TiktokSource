package com.bytedance.android.livesdk.chatroom.ui.setting;

import X.C07RT;
import X.C1295704vQ;
import X.C1621630sBy;
import X.C1904207Rd;
import X.InterfaceC1950507dk;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.api.PermissionSwitchUpdateUtil;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AllowAudienceRequestExplainingProducts extends C1904207Rd {
    public final Context r;
    public final InterfaceC1950507dk s;

    /* JADX WARN: Illegal instructions before constructor call */
    public AllowAudienceRequestExplainingProducts(Context context, InterfaceC1950507dk ability) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ability, "ability");
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a085);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        super(false, false, false, strLJJIII, null, null, 126);
        this.r = context;
        this.s = ability;
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
        if (fragmentActivityLIZIZ != null) {
            PermissionSwitchUpdateUtil.LIZ(new ALambdaS914S0100000_30(this, 1074), AFLambdaS377S0000000_19.get$arr$(59), fragmentActivityLIZIZ);
        }
    }

    @Override // X.C1904207Rd
    public final void LIZLLL(C07RT holder, boolean z) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.n = z;
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(this.r);
        if (fragmentActivityLIZIZ != null) {
            PermissionSwitchUpdateUtil.LIZIZ(fragmentActivityLIZIZ, z, AFLambdaS388S0000000_30.get$arr$(278), AFLambdaS377S0000000_19.get$arr$(60));
        }
    }
}
