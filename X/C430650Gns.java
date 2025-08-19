package X;

import android.text.Spannable;
import android.text.SpannableString;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gns, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C430650Gns {
    public static final /* synthetic */ int LIZ = 0;

    public static Spannable LIZ(CharSequence source, Object... spans) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(spans, "spans");
        SpannableString spannableStringValueOf = SpannableString.valueOf(source);
        for (Object obj : spans) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableStringValueOf, obj, 0, spannableStringValueOf.length(), 33);
        }
        Intrinsics.checkNotNullExpressionValue(spannableStringValueOf, "apply(...)");
        return spannableStringValueOf;
    }
}
