package X;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jzW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1306390jzW extends AbstractC1306360jzT {
    public final View d;
    public final TextView e;

    @Override // X.AbstractC1306360jzT
    public final void LJJIL() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1306390jzW(View view, InterfaceC1306350jzS fragmentContext) {
        super(view, fragmentContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragmentContext, "fragmentContext");
        this.d = view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kqs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
