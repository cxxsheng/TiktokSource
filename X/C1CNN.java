package X;

import android.text.Spannable;

/* renamed from: X.1CNN, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CNN {
    public static final void LIZ(Spannable spannable, Object obj, Object obj2) {
        int spanStart = spannable.getSpanStart(obj);
        int spanEnd = spannable.getSpanEnd(obj);
        int spanFlags = spannable.getSpanFlags(obj);
        if (spanStart >= 0 && spanEnd >= 0) {
            spannable.removeSpan(obj);
            spannable.setSpan(obj2, spanStart, spanEnd, spanFlags);
        }
    }
}
