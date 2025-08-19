package X;

import android.content.Context;
import android.os.Build;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0VA9, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VA9 {
    public static final void LIZIZ(TextView textView) {
        String string;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullExpressionValue(textView.getText(), "getText(...)");
        if (!StringsKt__StringsKt.isBlank(r1)) {
            Context context = textView.getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f115475, textView.getText());
            } else {
                string = null;
            }
            textView.setContentDescription(string);
        }
    }

    public static final void LIZ(TextView textView, CharSequence msg) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (Build.VERSION.SDK_INT >= 28) {
            textView.setAccessibilityPaneTitle(msg);
        } else {
            textView.announceForAccessibility(msg);
        }
    }
}
