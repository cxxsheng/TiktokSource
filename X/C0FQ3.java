package X;

import android.graphics.Rect;
import android.text.Layout;
import android.text.TextPaint;
import kotlin.Pair;
import kotlin.TuplesKt;

/* renamed from: X.0FQ3, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FQ3 {
    public static final /* synthetic */ int LIZ = 0;

    public static Pair LIZ(Layout layout, CharSequence charSequence, TextPaint textPaint, int i) {
        if (i >= 0 && i < charSequence.length()) {
            String strValueOf = String.valueOf(charSequence.charAt(i));
            int lineForOffset = layout.getLineForOffset(i);
            Rect rect = new Rect();
            layout.getLineBounds(lineForOffset, rect);
            int primaryHorizontal = (int) layout.getPrimaryHorizontal(i);
            return TuplesKt.to(Integer.valueOf(lineForOffset), new Rect(primaryHorizontal, rect.top, ((int) textPaint.measureText(strValueOf)) + primaryHorizontal, rect.bottom));
        }
        return null;
    }
}
