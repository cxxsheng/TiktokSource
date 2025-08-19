package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;

/* renamed from: X.08uI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2307908uI {
    public static final C2307908uI LIZ = new C2307908uI();

    public static DmtStatusView LIZ(Context context, DmtDefaultStatus dmtDefaultStatus) {
        DmtStatusView dmtStatusView = new DmtStatusView(context);
        DmtDefaultView dmtDefaultView = new DmtDefaultView(context, null);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
        builderCreateDefaultBuilder.setErrorView(dmtDefaultView);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        if (TiktokSkinHelper.isNightMode()) {
            dmtStatusView.setForceDarkTheme(Boolean.TRUE);
            dmtStatusView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse));
        } else {
            dmtStatusView.setForceLightTheme(Boolean.TRUE);
            dmtStatusView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060005));
        }
        dmtDefaultView.setStatus(dmtDefaultStatus);
        dmtDefaultView.setVisibility(0);
        return dmtStatusView;
    }
}
