package X;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QTH, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QTH {
    public static final SpannableString LIZ(int i, int i2, int i3, String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        SpannableString spannableString = new SpannableString(str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(i3), i, i2 + i, 33);
        return spannableString;
    }
}
