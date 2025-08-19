package X;

import android.graphics.Paint;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0453, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0453 {
    public static final void LIZ(TextView textView, Integer num) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (num == null) {
            textView.getPaint().setStrokeWidth(0.0f);
            textView.getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
        } else {
            textView.getPaint().setStrokeWidth((RangesKt___RangesKt.coerceAtLeast(400, num.intValue()) - 400) / 150);
            textView.getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
        }
    }
}
