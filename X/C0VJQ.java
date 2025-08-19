package X;

import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VJQ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VJQ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Spannable spannable, TextView textView) {
        Intrinsics.checkNotNullParameter(spannable, "spannable");
        if (textView == null) {
            return;
        }
        textView.setText(spannable);
        textView.setHighlightColor(0);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
