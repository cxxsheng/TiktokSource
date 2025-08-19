package com.bytedance.android.live.broadcast.setting;

import X.C07RT;
import X.C1295704vQ;
import X.C1441540nVV;
import X.C1621630sBy;
import X.C1904207Rd;
import X.InterfaceC1950507dk;
import Y.ACListenerS40S0100000_2;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.api.PermissionSwitchUpdateUtil;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS99S0110000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PublishFullRecordToProfileSettingItem extends C1904207Rd {
    public final InterfaceC1950507dk r;

    @Override // X.C1904207Rd
    public final Pair<String, View.OnClickListener> LJI() {
        int i;
        if (!C1441540nVV.LIZIZ()) {
            if (LivePluginProperties.LIVE_PLAY_AUTO_SYNC_TO_XT.LIZ().booleanValue()) {
                i = R.string.__res_0x7f118f55;
            } else {
                i = R.string.__res_0x7f118f56;
            }
            return TuplesKt.to(C1621630sBy.LJJIII(i), new ACListenerS40S0100000_2(this, ReportExperiment.MASK_REPORT));
        }
        return null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PublishFullRecordToProfileSettingItem(InterfaceC1950507dk ability) {
        String strLJJIII;
        Intrinsics.checkNotNullParameter(ability, "ability");
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f118f58);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        Boolean boolLIZ = LivePluginProperties.LIVE_PLAY_AUTO_PUBLISH.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        boolean zBooleanValue = boolLIZ.booleanValue();
        if (C1441540nVV.LIZIZ()) {
            strLJJIII = "";
        } else {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118f57);
        }
        Intrinsics.checkNotNull(strLJJIII);
        super(zBooleanValue, false, false, strLJJIII2, strLJJIII, null, 120);
        this.r = ability;
    }

    @Override // X.C1904207Rd
    public final void LIZLLL(C07RT holder, boolean z) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.n = z;
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(holder.itemView.getContext());
        if (fragmentActivityLIZIZ == null) {
            return;
        }
        PermissionSwitchUpdateUtil.LIZLLL(fragmentActivityLIZIZ, 1, z, 0L, new ALambdaS99S0110000_30(this, z, 1), AFLambdaS377S0000000_19.get$arr$(40));
    }
}
