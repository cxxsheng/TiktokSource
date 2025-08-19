package X;

import android.text.SpannableStringBuilder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Cm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1866107Cm {
    public static final void LIZ(SpannableStringBuilder spannableStringBuilder, CharSequence text, Object what) {
        Intrinsics.checkNotNullParameter(spannableStringBuilder, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(what, "what");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append(text);
        spannableStringBuilder.setSpan(what, length, spannableStringBuilder.length(), 33);
    }
}
