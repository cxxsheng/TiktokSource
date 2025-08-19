package X;

import android.graphics.Typeface;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0CsO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C331530CsO {
    public static void LIZ(TextView textView, boolean z, int i, int i2, int i3) {
        int i4;
        int iLIZIZ = C357840Dtj.LIZIZ(8);
        int iLIZIZ2 = C357840Dtj.LIZIZ(10);
        if (z) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060861));
            textView.setPadding(iLIZIZ, 0, iLIZIZ, 0);
            textView.setTypeface(Typeface.DEFAULT_BOLD);
            return;
        }
        textView.setTextColor(-1);
        if (i + 1 != i2 && i != i3 - 1) {
            i4 = 0;
        } else {
            i4 = iLIZIZ2;
        }
        textView.setPadding(iLIZIZ2, 0, i4, 0);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
    }
}
