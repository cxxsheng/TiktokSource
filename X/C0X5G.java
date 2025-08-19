package X;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.location.permission.PowerfulCardView;

/* renamed from: X.0X5G, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X5G implements C15JD {
    public final /* synthetic */ Activity LIZ;
    public final /* synthetic */ DmtDialog.Builder LIZIZ;

    @Override // X.C15JD
    public final void LIZ() {
        this.LIZIZ.setIcon(R.drawable.__res_0x7f0815f7);
    }

    @Override // X.C15JD
    public final SmartImageView LIZIZ() {
        SmartImageView smartImageView = new SmartImageView(this.LIZ);
        smartImageView.setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffffff")));
        DmtDialog.Builder builder = this.LIZIZ;
        PowerfulCardView powerfulCardView = new PowerfulCardView(this.LIZ, null, 6, 0);
        float fDp2px = DuxUnitExtensionKt.dp2px(2.0f);
        powerfulCardView.setTlRadius(fDp2px);
        powerfulCardView.setTrRadius(fDp2px);
        powerfulCardView.addView(smartImageView);
        builder.setCustomImageView(powerfulCardView);
        return smartImageView;
    }

    public C0X5G(Activity activity, DmtDialog.Builder builder) {
        this.LIZ = activity;
        this.LIZIZ = builder;
    }
}
