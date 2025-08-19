package X;

import android.text.TextPaint;
import android.widget.EditText;
import com.ss.android.ugc.aweme.search.abtest.settings.AISearchBarGradientEnableSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gO0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1167810gO0 {
    public static final void LIZ(EditText editText) {
        TextPaint paint;
        Intrinsics.checkNotNullParameter(editText, "<this>");
        if (((Boolean) AISearchBarGradientEnableSettings.LIZ.getValue()).booleanValue() && (paint = editText.getPaint()) != null && paint.getShader() != null) {
            TextPaint paint2 = editText.getPaint();
            if (paint2 != null) {
                paint2.setShader(null);
            }
            editText.requestLayout();
            editText.invalidate();
        }
    }
}
