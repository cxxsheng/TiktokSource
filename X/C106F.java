package X;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.106F, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C106F extends C106T<C106G, C106F>.a {
    public final TextView a;
    public final TextView b;
    public final /* synthetic */ C106E c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C106F(C106E c106e, View itemView) {
        super(c106e, itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = c106e;
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3pi_res_0x7f0ac0cd);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3po_res_0x7f0ac0d4);
    }
}
