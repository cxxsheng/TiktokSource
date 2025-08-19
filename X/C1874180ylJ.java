package X;

import android.graphics.Paint;
import android.graphics.Typeface;

/* renamed from: X.0ylJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1874180ylJ {
    public static void LIZ(Paint paint, Typeface typeface) {
        int style;
        Typeface typeface2 = paint.getTypeface();
        if (typeface2 != null) {
            style = typeface2.getStyle();
        } else {
            style = 0;
        }
        int i = style & (~typeface.getStyle());
        if ((i & 1) != 0) {
            paint.setFakeBoldText(true);
        }
        if ((i & 2) != 0) {
            paint.setTextSkewX(-0.25f);
        }
        paint.setTypeface(typeface);
    }
}
