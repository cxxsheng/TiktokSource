package X;

import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.exview.ExViewStub;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uMK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1704930uMK extends ExViewStub {
    public DmtTextView a;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1cde;
    }

    public C1704930uMK(ViewStub viewStub) {
        super(viewStub);
    }

    public final void LIZJ(String str) {
        if (str != null && C1748690vUu.LIZ(str)) {
            setVisibility(0);
            DmtTextView dmtTextView = this.a;
            if (dmtTextView != null) {
                dmtTextView.setText(str);
                return;
            }
            return;
        }
        setVisibility(8);
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.a = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id._2jt_res_0x7f0ab995);
    }
}
