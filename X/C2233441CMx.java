package X;

import android.text.Selection;
import android.text.Spannable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CMx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2233441CMx {
    public static void LIZ(Spannable spannable, int i, int i2) {
        Intrinsics.checkNotNullParameter(spannable, "spannable");
        if (i >= 0) {
            if (i2 >= 0) {
                Selection.setSelection(spannable, i, i2);
                return;
            } else {
                Selection.setSelection(spannable, i);
                return;
            }
        }
        if (i2 < 0) {
            return;
        }
        Selection.setSelection(spannable, i2);
    }
}
