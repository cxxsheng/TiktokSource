package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.Guideline;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.revlink.impl.pk.ui.IMProgressBarLayout;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Ct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21034017Ct {
    public final FrameLayout LIZ;
    public final Guideline LIZIZ;
    public final View LIZJ;
    public final HSImageView LIZLLL;
    public final HSImageView LJ;
    public final FrameLayout LJFF;
    public final IMProgressBarLayout LJI;
    public final FrameLayout LJII;
    public final FrameLayout LJIIIIZZ;

    public C21034017Ct(FrameLayout container) throws Throwable {
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = container;
        Context context = container.getContext();
        if (context == null) {
            context = C1621630sBy.LJI();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3b65, container, true);
        this.LIZIZ = (Guideline) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.j2t);
        this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.content_layout);
        this.LIZLLL = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.na8);
        this.LJ = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.na3);
        this.LJFF = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.tfj);
        this.LJIIIIZZ = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.tfi);
        this.LJI = (IMProgressBarLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.k4z);
        this.LJII = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.b_7_res_0x7f0a1342);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.js0);
    }
}
