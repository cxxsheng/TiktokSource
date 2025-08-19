package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17b1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21100817b1 {
    public static final void LIZ(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.getLayoutParams().height = i;
        view.requestLayout();
    }
}
