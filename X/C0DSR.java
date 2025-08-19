package X;

import android.content.Context;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0DSR, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DSR {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, TextView textView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(textView, "textView");
        C2399551Ipq c2399551Ipq = C2399551Ipq.LIZIZ;
        c2399551Ipq.setViewNoZoom(textView);
        float fontScale = c2399551Ipq.getFontScale();
        textView.setTextSize(1, MathKt__MathJVMKt.roundToInt(14.0f * fontScale));
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(21.0f * fontScale);
        int i = iRoundToInt / 4;
        int i2 = i * 4;
        int i3 = (i + 1) * 4;
        if (iRoundToInt * 2 >= i2 + i3) {
            i2 = i3;
        }
        textView.setLineSpacing((int) ((i2 * context.getResources().getDisplayMetrics().density) + 0.5f), 0.0f);
    }
}
