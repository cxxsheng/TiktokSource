package X;

import android.text.Spanned;
import io.noties.markwon.image.AsyncDrawableSpan;

/* renamed from: X.1Er7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2298421Er7 {
    public static AsyncDrawableSpan[] LIZ(CharSequence charSequence) {
        boolean z;
        CharSequence charSequence2;
        if (charSequence.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return null;
        }
        if (!(charSequence instanceof Spanned)) {
            charSequence2 = null;
        } else {
            charSequence2 = charSequence;
        }
        Spanned spanned = (Spanned) charSequence2;
        if (spanned == null) {
            return null;
        }
        return (AsyncDrawableSpan[]) spanned.getSpans(0, charSequence.length(), AsyncDrawableSpan.class);
    }
}
