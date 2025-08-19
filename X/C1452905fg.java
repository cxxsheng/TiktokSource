package X;

import android.widget.TextView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.05fg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1452905fg {
    public static final void LIZ(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullExpressionValue(textView.getText(), "getText(...)");
        if (!StringsKt__StringsKt.isBlank(r1)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) textView.getText());
            sb.append(", 按钮");
            textView.setContentDescription(StringBuilderCache.release(sb));
        }
    }
}
