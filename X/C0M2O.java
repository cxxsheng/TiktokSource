package X;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0M2O, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M2O implements InterfaceC566110M2c {
    public final /* synthetic */ Context LIZ;

    @Override // X.InterfaceC566110M2c
    public final View LIZ() {
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(this.LIZ);
        builder.desc(R.string.__res_0x7f11b48d);
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtDefaultView dmtDefaultView = new DmtDefaultView(this.LIZ, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtDefaultView, new FrameLayout.LayoutParams(-1, -1));
        dmtDefaultView.setStatus(dmtDefaultStatusBuild);
        return dmtDefaultView;
    }

    public C0M2O(Context context) {
        this.LIZ = context;
    }
}
