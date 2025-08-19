package X;

import android.text.SpannableStringBuilder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kAR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1313160kAR {
    public static final SpannableStringBuilder LIZ(CharSequence charSequence) {
        if (charSequence instanceof SpannableStringBuilder) {
            return (SpannableStringBuilder) charSequence;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        return new SpannableStringBuilder(charSequence);
    }

    public static final CharSequence LIZIZ(CharSequence charSequence, int i, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        if (i >= 0 && i2 >= 0 && (i3 = i2 - i) >= 1 && i2 <= charSequence.length()) {
            if (Character.isHighSurrogate(charSequence.charAt((i3 + i) - 1))) {
                i3--;
            }
            if (i > 0 && Character.isLowSurrogate(charSequence.charAt(i))) {
                i++;
                i3--;
            }
            if (i3 <= 0) {
                i3 = 0;
            }
            return charSequence.subSequence(i, i3 + i);
        }
        return charSequence;
    }
}
