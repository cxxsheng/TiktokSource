package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.05Pf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1389605Pf {
    public static final SpannableStringBuilder LIZ(Context context, int i, String str, String str2) {
        String str3 = str2;
        String str4 = str;
        Intrinsics.checkNotNullParameter(context, "context");
        if (str4 == null) {
            str4 = "";
        }
        if (str3 == null) {
            str3 = "";
        }
        if (TextUtils.isEmpty(str4)) {
            return new SpannableStringBuilder("");
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) str4, (CharSequence) str3, false, 2, (Object) null)) {
            return new SpannableStringBuilder(str4);
        }
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str4, str3, 0, false, 6, (Object) null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String strSubstring = str4.substring(0, iLastIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        spannableStringBuilder.append((CharSequence) strSubstring).setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i)), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) str3).setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060156)), iLastIndexOf$default, spannableStringBuilder.length(), 33);
        String strSubstring2 = str4.substring(str3.length() + iLastIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        spannableStringBuilder.append((CharSequence) strSubstring2).setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i)), iLastIndexOf$default + str3.length(), spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }
}
