package X;

import android.text.InputFilter;
import android.text.Spanned;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0TL2, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TL2 implements InputFilter {
    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence source, int i, int i2, Spanned spanned, int i3, int i4) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (Intrinsics.areEqual(source, "\n")) {
            return "";
        }
        if (StringsKt__StringsKt.contains$default(source, (CharSequence) "\n", false, 2, (Object) null) || StringsKt__StringsKt.contains$default(source, (CharSequence) "\t", false, 2, (Object) null)) {
            return new Regex("(\t+)|( +\n)| +|\n+").replace(source, "");
        }
        return source;
    }
}
