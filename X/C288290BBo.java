package X;

import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0BBo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C288290BBo implements InputFilter {
    public static final C288290BBo a = new C288290BBo();

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence charSequenceTrim;
        if (charSequence != null) {
            charSequenceTrim = StringsKt__StringsKt.trim(charSequence);
        } else {
            charSequenceTrim = null;
        }
        if (!TextUtils.isEmpty(charSequenceTrim) && !String.valueOf(charSequenceTrim).contentEquals("\n")) {
            return null;
        }
        return "";
    }
}
