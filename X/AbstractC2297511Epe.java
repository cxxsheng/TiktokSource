package X;

import android.text.Spanned;

/* renamed from: X.1Epe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2297511Epe {
    public static boolean LIZ(CharSequence charSequence, Object obj, int i) {
        if ((charSequence instanceof Spanned) && ((Spanned) charSequence).getSpanStart(obj) == i) {
            return true;
        }
        return false;
    }
}
