package X;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.widget.KYSearchAlbumLayoutWithOverlay;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xqn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C865620Xqn {
    public final KYSearchAlbumLayoutWithOverlay LIZ;
    public final TextView LIZIZ;
    public final TextView LIZJ;

    public C865620Xqn(KYSearchAlbumLayoutWithOverlay view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2pb_res_0x7f0aba77);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZIZ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ail);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZJ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }
}
