package X;

import Y.AComparatorS812S0100000_32;
import android.text.Spanned;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rUG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1594530rUG {
    public static final Object[] LIZ(int i, Spanned spanned, Class type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (spanned == null) {
            return null;
        }
        Object[] spans = spanned.getSpans(0, i, type);
        if (spans != null) {
            Arrays.sort(spans, new AComparatorS812S0100000_32(spanned, 6));
        }
        return spans;
    }
}
