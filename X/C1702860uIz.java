package X;

import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.exview.ExViewStub;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uIz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1702860uIz extends ExViewStub {
    public LinearLayout a;
    public DuxTextView b;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d16c3;
    }

    public C1702860uIz(ViewStub viewStub) {
        super(viewStub);
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.a = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.fdp);
        this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.zpi);
    }
}
