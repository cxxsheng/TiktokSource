package X;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ixigua.create.publish.video.coverpick.cut.CoverMaskView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wEs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1777190wEs {
    public final View LIZ;
    public final CoverMaskView LIZIZ;
    public final TextView LIZJ;
    public boolean LIZLLL;

    public C1777190wEs(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._5ba_res_0x7f0acb30);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZIZ = (CoverMaskView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._5bb_res_0x7f0acb31);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZJ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }
}
