package X;

import android.text.InputFilter;
import android.text.Spanned;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TK4, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TK4 implements InputFilter {
    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence source, int i, int i2, Spanned spanned, int i3, int i4) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (Intrinsics.areEqual(source, "\n") && i3 == 0) {
            return "";
        }
        return source;
    }
}
