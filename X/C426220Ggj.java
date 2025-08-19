package X;

import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.widget.Button;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ggj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C426220Ggj {
    public static final void LIZ(InterfaceC428000Gjb interfaceC428000Gjb, Resources res) {
        TextPaint paint;
        TextPaint paint2;
        Intrinsics.checkNotNullParameter(interfaceC428000Gjb, "<this>");
        Intrinsics.checkNotNullParameter(res, "res");
        Button buttonLIZJ = interfaceC428000Gjb.LIZJ();
        if (buttonLIZJ != null) {
            buttonLIZJ.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(res, R.color.TextReverse2));
        }
        Button buttonLIZJ2 = interfaceC428000Gjb.LIZJ();
        if (buttonLIZJ2 != null && (paint2 = buttonLIZJ2.getPaint()) != null) {
            paint2.setTypeface(Typeface.DEFAULT_BOLD);
        }
        Button buttonLIZLLL = interfaceC428000Gjb.LIZLLL();
        if (buttonLIZLLL != null) {
            buttonLIZLLL.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(res, R.color.__res_0x7f060976));
        }
        Button buttonLIZLLL2 = interfaceC428000Gjb.LIZLLL();
        if (buttonLIZLLL2 != null && (paint = buttonLIZLLL2.getPaint()) != null) {
            paint.setTypeface(Typeface.DEFAULT_BOLD);
        }
    }
}
