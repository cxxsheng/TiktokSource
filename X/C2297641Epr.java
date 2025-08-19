package X;

import android.text.Spanned;
import io.noties.markwon.image.AsyncDrawableSpan;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Epr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2297641Epr {
    public static AsyncDrawableSpan[] LIZ(CharSequence cs) {
        boolean z;
        Spanned spanned;
        Intrinsics.checkNotNullParameter(cs, "cs");
        if (cs.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z || !(cs instanceof Spanned) || (spanned = (Spanned) cs) == null) {
            return null;
        }
        return (AsyncDrawableSpan[]) spanned.getSpans(0, cs.length(), AsyncDrawableSpan.class);
    }
}
