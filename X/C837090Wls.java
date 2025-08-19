package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.zoom.XrPageZoomLargeExp;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C837090Wls {
    @JvmStatic
    public static C837080Wlr LIZ(Context context, C837100Wlt item) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        int i = item.LIZJ;
        int i2 = item.LIZIZ;
        boolean z = item.LJ;
        C837080Wlr c837080Wlr = new C837080Wlr(context);
        if (z) {
            c837080Wlr.setText(i);
        } else {
            AppCompatTextView appCompatTextView = c837080Wlr.a;
            if (appCompatTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvItem");
                appCompatTextView = null;
            }
            appCompatTextView.setVisibility(8);
        }
        if (item.LIZLLL > 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(XrPageZoomLargeExp.LIZIZ(context)), item.LIZLLL, c837080Wlr, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            c837080Wlr.setSubView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        c837080Wlr.setIcon(i2);
        return c837080Wlr;
    }
}
