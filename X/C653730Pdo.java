package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pdo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C653730Pdo {
    public static final void LIZ(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.getLayoutParams().width = i;
        view.requestLayout();
    }
}
