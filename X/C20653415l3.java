package X;

import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.15l3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20653415l3 {
    public static CharSequence LIZIZ(long j) {
        String strLIZJ = C1030330coG.LIZJ(j);
        SpannableString spannableString = new SpannableString(strLIZJ);
        int length = spannableString.length();
        if (strLIZJ.contains(".")) {
            length = strLIZJ.indexOf(".");
        }
        if (2 < length) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan(18, true), 2, length, 17);
        }
        return spannableString;
    }

    public static String LIZ(String str, String str2, String str3, String str4) {
        StringBuilder sb = StringBuilderCache.get();
        if (TextUtils.isEmpty(str)) {
            str = "0";
        }
        sb.append(str);
        sb.append("_");
        if (TextUtils.isEmpty(str2)) {
            str2 = "0";
        }
        sb.append(str2);
        sb.append("_");
        if (TextUtils.isEmpty(str3)) {
            str3 = "0";
        }
        sb.append(str3);
        sb.append("_");
        if (TextUtils.isEmpty(str4)) {
            str4 = "0";
        }
        sb.append(str4);
        return StringBuilderCache.release(sb);
    }
}
