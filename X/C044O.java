package X;

import com.bytedance.dux.text.DuxTextView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.044O, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C044O {
    public static final int LIZ(DuxTextView duxTextView, String text, int i) {
        Intrinsics.checkNotNullParameter(duxTextView, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        StringBuilder sb = new StringBuilder();
        char[] charArray = text.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        for (int length = charArray.length - 1; -1 < length; length--) {
            sb.append(charArray[length]);
            if (MathKt__MathJVMKt.roundToInt(duxTextView.getPaint().measureText(sb.toString())) >= i) {
                return length;
            }
        }
        return -1;
    }
}
