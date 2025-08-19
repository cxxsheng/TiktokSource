package X;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.ies.abmock.ABManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WUl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C828280WUl {
    public static final C828280WUl LIZ = new C828280WUl();

    public static boolean LIZIZ(int i, EditText editText) {
        String string;
        int width = (editText.getWidth() - editText.getPaddingStart()) - editText.getPaddingEnd();
        TextPaint paint = editText.getPaint();
        CharSequence hint = editText.getHint();
        if (hint != null) {
            string = hint.toString();
        } else {
            string = null;
        }
        if (paint.measureText(string) + i > width) {
            return true;
        }
        return false;
    }

    public static void LIZ(int i, String str, EditText editText, int i2, ViewGroup viewGroup, Boolean bool, View view, Integer num) {
        String string;
        int width;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str != null && str.length() > 0) {
            spannableStringBuilder.append((CharSequence) str);
        }
        editText.setHint(spannableStringBuilder);
        TextPaint paint = editText.getPaint();
        CharSequence hint = editText.getHint();
        if (hint != null) {
            string = hint.toString();
        } else {
            string = null;
        }
        int iMeasureText = (int) paint.measureText(string);
        if (ABManager.getInstance().getIntValue(true, "search_hint_icon_alpha_settings", 31744, 1) == 1 && i >= 0 && i < 101) {
            view.setAlpha(i / 100);
        }
        int paddingStart = editText.getPaddingStart() + ((int) C938603ev.LIZ(i2)) + iMeasureText;
        int iLIZ = (int) C938603ev.LIZ(i2);
        if (num != null) {
            width = num.intValue();
        } else {
            width = view.getWidth();
        }
        if (!LIZIZ(iLIZ + width, editText)) {
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
                layoutParams.topToTop = 0;
                layoutParams.bottomToBottom = 0;
                layoutParams.startToStart = editText.getId();
                ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = paddingStart;
                if (viewGroup != null) {
                    viewGroup.addView(view, layoutParams);
                    return;
                }
                return;
            }
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = 16;
            layoutParams2.leftMargin = paddingStart;
            if (viewGroup == null) {
                return;
            }
            viewGroup.addView(view, layoutParams2);
        }
    }
}
