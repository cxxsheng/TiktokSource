package X;

import android.text.SpannableString;
import android.text.Spanned;
import com.GlobalProxyLancet;

/* renamed from: X.0BBx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C288380BBx {
    public static final /* synthetic */ int LIZ = 0;

    public static Spanned LIZ(String str, Object... objArr) {
        SpannableString spannableString = new SpannableString(str);
        for (Object obj : objArr) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, obj, 0, spannableString.length(), 33);
        }
        return spannableString;
    }
}
