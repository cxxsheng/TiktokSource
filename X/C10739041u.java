package X;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.041u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10739041u {
    public static final void LIZ(TextView textView, String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "{#", false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "}", false, 2, (Object) null)) {
            String strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "\n", " ", false, 4, (Object) null);
            ArrayList arrayList = new ArrayList();
            while (StringsKt__StringsKt.indexOf$default((CharSequence) strReplace$default, "{#", 0, false, 6, (Object) null) >= 0) {
                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strReplace$default, "{#", 0, false, 6, (Object) null);
                String strReplaceFirst$default = StringsKt__StringsJVMKt.replaceFirst$default(strReplace$default, "{#", "", false, 4, (Object) null);
                int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) strReplaceFirst$default, "}", 0, false, 6, (Object) null);
                strReplace$default = StringsKt__StringsJVMKt.replaceFirst$default(strReplaceFirst$default, "}", "", false, 4, (Object) null);
                arrayList.add(new Pair(Integer.valueOf(iIndexOf$default), Integer.valueOf(iIndexOf$default2)));
            }
            SpannableString spannableString = new SpannableString(strReplace$default);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFC777")), ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), 17);
            }
            textView.setText(spannableString);
            return;
        }
        textView.setText(str);
    }
}
