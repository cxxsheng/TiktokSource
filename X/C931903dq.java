package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03dq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C931903dq extends AbstractC1078480e3v {
    public View n;

    @Override // X.AbstractC1078480e3v
    public final void T(C1078470e3u c1078470e3u) {
        super.T(c1078470e3u);
        InterfaceC987503mo interfaceC987503mo = this.k;
        if (interfaceC987503mo != null) {
            interfaceC987503mo.yc1(this.n);
        }
    }

    @Override // X.AbstractC1078480e3v
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.y83);
    }
}
