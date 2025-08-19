package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hlG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1220670hlG implements InterfaceC1223540hpt {
    @Override // X.InterfaceC1223540hpt
    public final DmtDefaultView LIZ(Context context, SSWebView sSWebView) {
        Intrinsics.checkNotNullParameter(context, "context");
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.title(R.string.__res_0x7f110274);
        builder.desc(R.string.__res_0x7f110273);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f110272, new ACListenerS40S0100000_2(sSWebView, 4577));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtDefaultView dmtDefaultView = new DmtDefaultView(context, null);
        dmtDefaultView.setStatus(dmtDefaultStatusBuild);
        if (TiktokSkinHelper.isNightMode()) {
            dmtDefaultView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse));
            return dmtDefaultView;
        }
        dmtDefaultView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060005));
        return dmtDefaultView;
    }
}
