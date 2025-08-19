package X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextLoadingLayout;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZCl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C900040ZCl {
    public final View LIZ;
    public final View LIZIZ;
    public final DmtTextLoadingLayout LIZJ;
    public final Drawable LIZLLL;

    public C900040ZCl(View loadingView) {
        Intrinsics.checkNotNullParameter(loadingView, "loadingView");
        this.LIZ = loadingView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(loadingView, R.id.pd6);
        this.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZJ = (DmtTextLoadingLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(loadingView, R.id.ga__res_0x7f0a2d33);
        this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getBackground();
    }
}
