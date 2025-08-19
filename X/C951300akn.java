package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0akn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C951300akn {
    public final ViewGroup LIZ;
    public final View LIZIZ;
    public final TextView LIZJ;
    public final TextView LIZLLL;

    public C951300akn(ViewGroup container) throws Throwable {
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = container;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), R.layout.__res_0x7f0d42ae, container, true);
        this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.u04);
        this.LIZJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.u03);
        this.LIZLLL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.u05);
    }
}
