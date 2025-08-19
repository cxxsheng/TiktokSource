package X;

import android.content.Context;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BOA, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BOA {
    public static TextView LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        TextView textView = new TextView(context);
        textView.setIncludeFontPadding(true);
        textView.setGravity(16);
        textView.setMaxLines(1);
        textView.getLayoutParams();
        return textView;
    }
}
