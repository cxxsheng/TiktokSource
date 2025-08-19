package X;

import android.widget.TextView;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BnQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C302970BnQ {
    @JvmStatic
    public static final void LIZ(TextView firstTextView, TextView secondTextView, String str, int i) {
        Intrinsics.checkNotNullParameter(firstTextView, "firstTextView");
        Intrinsics.checkNotNullParameter(secondTextView, "secondTextView");
        String strSubstring = "";
        if (str == null) {
            firstTextView.setText("");
            secondTextView.setText("");
            return;
        }
        int iCodePointCount = str.codePointCount(0, str.length());
        if (i >= 0 && i < iCodePointCount) {
            int iOffsetByCodePoints = str.offsetByCodePoints(0, i);
            String strSubstring2 = str.substring(0, iOffsetByCodePoints);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            strSubstring = str.substring(iOffsetByCodePoints, str.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            str = strSubstring2;
        }
        firstTextView.setText(str);
        secondTextView.setText(strSubstring);
    }
}
