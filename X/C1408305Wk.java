package X;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Wk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1408305Wk extends C1408405Wl {
    public final boolean b;
    public final TextView c;
    public final View d;
    public final View e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1408305Wk(View view, boolean z) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.b = z;
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.um__res_0x7f0a8771);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.os1);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xld);
    }
}
