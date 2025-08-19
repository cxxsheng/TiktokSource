package X;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import com.bytedance.common.jato.views.CharacterUtils;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.10IS, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10IS {
    public static final C10IS LIZ = new C10IS();

    public static CharSequence LIZ(long j) {
        String strLIZ = C1HGI.LIZ(j);
        if (strLIZ == null) {
            return null;
        }
        if ((LargeFontModeService.LIZ().inFeatureListExperimentGroups() || C10HS.LIZ()) && C098S.LIZIZ(Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) "w", false, 2, (Object) null)))) {
            strLIZ = StringsKt__StringsJVMKt.replace$default(strLIZ, "w", "万", false, 4, (Object) null);
        }
        return LIZIZ(strLIZ);
    }

    public static Spannable LIZIZ(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
        int i = 0;
        int i2 = 0;
        while (i < text.length()) {
            int i3 = i2 + 1;
            if (CharacterUtils.isChinese(text.charAt(i))) {
                TypefaceSpan typefaceSpan = new TypefaceSpan("default");
                StyleSpan styleSpan = new StyleSpan(1);
                spannableStringBuilder.setSpan(typefaceSpan, i2, i3, 18);
                spannableStringBuilder.setSpan(styleSpan, i2, i3, 18);
            }
            i++;
            i2 = i3;
        }
        return spannableStringBuilder;
    }
}
