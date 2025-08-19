package X;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.dux.font.DuxFontHelper;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fcf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1138460fcf {
    public static final C1138460fcf LIZ = new C1138460fcf();

    public static SpannableStringBuilder LIZ(Activity activity, String input, C1138470fcg config) throws Resources.NotFoundException {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(config, "config");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(input);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.__res_0x7f061b62);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.__res_0x7f061b63);
        int length = input.length();
        int i3 = 0;
        while (i3 < length) {
            boolean zIsDigit = Character.isDigit(input.charAt(i3));
            if (zIsDigit) {
                i = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
            } else {
                i = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            }
            int i4 = i3 + 1;
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i), i3, i4, 33);
            if (zIsDigit) {
                i2 = config.LIZIZ;
            } else {
                i2 = config.LIZ;
            }
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(i2, true), i3, i4, 33);
            i3 = i4;
        }
        return spannableStringBuilder;
    }

    public final void LIZIZ(Activity activity, String str, String str2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(activity), R.layout.__res_0x7f0d3706, null, false);
        Typeface fontSync = DuxFontHelper.INSTANCE.getFontSync(activity, "DouyinSansBold.otf", "dux_typeface");
        if (fontSync == null) {
            fontSync = Typeface.DEFAULT;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.gjn);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.gjo);
        if (str != null && str.length() != 0 && textView != null) {
            textView.setTypeface(fontSync);
            textView.setText(LIZ(activity, str, new C1138470fcg(0)));
        }
        if (str2 != null && str2.length() != 0 && textView2 != null) {
            textView2.setTypeface(fontSync);
            textView2.setText(LIZ(activity, str2, new C1138470fcg(0)));
        }
        Toast toast = new Toast(activity.getApplicationContext());
        toast.setDuration(1);
        toast.setView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        toast.setGravity(17, 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast);
    }
}
