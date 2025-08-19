package X;

import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.widget.TextView;

/* renamed from: X.044V, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C044V {
    public static final void LIZ(int i, TextView textView) {
        TextPaint paint;
        if (textView != null && i >= 0 && i <= 1000 && Build.VERSION.SDK_INT >= 28 && (paint = textView.getPaint()) != null) {
            Typeface typeface = paint.getTypeface();
            Typeface typeface2 = paint.getTypeface();
            boolean z = false;
            if (typeface2 != null && typeface2.getStyle() == 2) {
                z = true;
            }
            paint.setTypeface(Typeface.create(typeface, i, z));
        }
    }
}
