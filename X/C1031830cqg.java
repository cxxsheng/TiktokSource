package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cqg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1031830cqg {
    public static final void LIZJ(TextView textView, float f) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setTextSize(0, textView.getTextSize() * f);
    }

    public static final void LIZ(float f, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = (int) (layoutParams.height * f);
        layoutParams.width = (int) (layoutParams.width * f);
    }
}
