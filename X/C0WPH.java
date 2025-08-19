package X;

import android.text.SpannableStringBuilder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WPH, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WPH {
    public static final void LIZ(SpannableStringBuilder spannableStringBuilder, CharSequence text, C05DN what) {
        Intrinsics.checkNotNullParameter(spannableStringBuilder, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(what, "what");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append(text);
        spannableStringBuilder.setSpan(what, length, spannableStringBuilder.length(), 33);
    }
}
