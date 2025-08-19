package X;

import android.text.Editable;
import android.text.NoCopySpan;
import android.text.SpannableStringBuilder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gnt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C430660Gnt extends Editable.Factory {
    public final NoCopySpan[] LIZ;

    public C430660Gnt(NoCopySpan... spans) {
        Intrinsics.checkNotNullParameter(spans, "spans");
        this.LIZ = spans;
    }

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence source) {
        Intrinsics.checkNotNullParameter(source, "source");
        SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf(source);
        for (NoCopySpan noCopySpan : this.LIZ) {
            spannableStringBuilderValueOf.setSpan(noCopySpan, 0, source.length(), 18);
        }
        Intrinsics.checkNotNullExpressionValue(spannableStringBuilderValueOf, "apply(...)");
        return spannableStringBuilderValueOf;
    }
}
