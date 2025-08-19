package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.widget.PriceWithExtraInfoTextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YJn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C876400YJn {
    public final View LIZ;
    public final PriceWithExtraInfoTextView LIZIZ;
    public final int LIZJ;

    public C876400YJn(View mContainer) {
        Intrinsics.checkNotNullParameter(mContainer, "mContainer");
        this.LIZ = mContainer;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mContainer, R.id.y_3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        PriceWithExtraInfoTextView priceWithExtraInfoTextView = (PriceWithExtraInfoTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZIZ = priceWithExtraInfoTextView;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(priceWithExtraInfoTextView.getContext(), R.color.__res_0x7f060156);
        this.LIZJ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        priceWithExtraInfoTextView.LJIIIIZZ(11.0f, 11.0f);
        priceWithExtraInfoTextView.LJII(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        priceWithExtraInfoTextView.setPricePadding(0);
        priceWithExtraInfoTextView.LJIIIZ((int) C938603ev.LIZ(2), (int) C938603ev.LIZ(4));
    }

    public static int LIZ(int i, String str) {
        try {
            i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.mar10.rec2.sea141", "gtecol", "java/lang/Exception", ProfileManager.VERSION);
            return i;
        }
    }
}
