package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03dr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public class C932003dr extends AbstractC1078480e3v {
    public DuxTextView n;

    public String X() {
        return "";
    }

    @Override // X.AbstractC1078480e3v
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.n = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._14t_res_0x7f0ab698);
    }

    @Override // X.AbstractC1078480e3v
    public final void T(C1078470e3u c1078470e3u) {
        super.T(c1078470e3u);
        String strX = X();
        if (strX != null && strX.length() != 0) {
            DuxTextView duxTextView = this.n;
            if (duxTextView != null) {
                duxTextView.setVisibility(0);
            }
            DuxTextView duxTextView2 = this.n;
            if (duxTextView2 != null) {
                duxTextView2.setText(strX);
                return;
            }
            return;
        }
        DuxTextView duxTextView3 = this.n;
        if (duxTextView3 != null) {
            duxTextView3.setVisibility(8);
        }
    }
}
