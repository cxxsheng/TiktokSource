package X;

import android.text.InputFilter;
import android.text.Spanned;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.189Z, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C189Z implements InputFilter {
    public final int a;
    public final C18AC b;

    public C189Z(int i, C18AC c18ac) {
        this.a = i;
        this.b = c18ac;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        C18AC c18ac;
        if (charSequence != null && spanned != null) {
            int length = this.a - (spanned.length() - (i4 - i3));
            if (length <= 0) {
                if (charSequence.length() > 0 && (c18ac = this.b) != null) {
                    c18ac.LIZ();
                }
            } else if (!StringsKt__StringsKt.contains$default((CharSequence) charSequence.toString(), '\n', false, 2, (Object) null)) {
                if (length < i2 - i) {
                    int i5 = length + i;
                    if (Character.isHighSurrogate(charSequence.charAt(i5 - 1)) && i5 - 1 == i) {
                        return "";
                    }
                    C18AC c18ac2 = this.b;
                    if (c18ac2 != null) {
                        c18ac2.LIZ();
                    }
                    return charSequence.subSequence(i, i5);
                }
            }
            return "";
        }
        return null;
    }
}
