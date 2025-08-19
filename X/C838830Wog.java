package X;

import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.regex.Pattern;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wog, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C838830Wog {
    public static final Pattern LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[a-zA-Z0-9]+");

    @JvmStatic
    public static final String LIZIZ(String spannableString, TextView textView, float f, float f2) {
        Intrinsics.checkNotNullParameter(spannableString, "spannableString");
        Intrinsics.checkNotNullParameter(textView, "textView");
        String strLIZ = LIZ(spannableString, textView, f, f2, false, false);
        if (strLIZ.equals(spannableString)) {
            return strLIZ;
        }
        String strSubstring = spannableString.substring(strLIZ.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strLIZ2 = LIZ(strSubstring, textView, f, f2, true, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZ);
        sb.append(strLIZ2);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0083 A[SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZ(java.lang.String r24, android.widget.TextView r25, float r26, float r27, boolean r28, boolean r29) {
        /*
            Method dump skipped, instructions count: 557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C838830Wog.LIZ(java.lang.String, android.widget.TextView, float, float, boolean, boolean):java.lang.String");
    }
}
