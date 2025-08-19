package X;

import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.0X6z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C847660X6z {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ(RectF rect, MotionEvent event) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(event, "event");
        if (rect.left < event.getRawX() && rect.right > event.getRawX() && rect.top < event.getRawY() && rect.bottom > event.getRawY()) {
            return true;
        }
        return false;
    }

    public static RectF LIZIZ(TextStickerEditText textView, int i, int i2) {
        Layout layout;
        int top;
        int top2;
        View view;
        View view2;
        Intrinsics.checkNotNullParameter(textView, "textView");
        float[] fArr = new float[4];
        if (i2 < textView.getText().length() && i2 >= 0 && (layout = textView.getLayout()) != null) {
            int lineForOffset = layout.getLineForOffset(i2);
            Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
            float fMax = Math.max(fontMetrics.ascent - fontMetrics.top, 0.0f);
            float fMax2 = Math.max(fontMetrics.bottom - fontMetrics.descent, 0.0f);
            float paddingTop = textView.getPaddingTop() + textView.getTop();
            Object parent = textView.getParent();
            if ((parent instanceof RelativeLayout) && (view2 = (View) parent) != null) {
                top = view2.getTop();
            } else {
                top = 0;
            }
            float f = paddingTop + top + i;
            Object parent2 = textView.getParent().getParent();
            if ((parent2 instanceof ConstraintLayout) && (view = (View) parent2) != null) {
                top2 = view.getTop();
            } else {
                top2 = 0;
            }
            float f2 = f + top2;
            fArr[0] = layout.getPrimaryHorizontal(i2) + textView.getPaddingLeft();
            if (lineForOffset == 0) {
                fArr[1] = fMax;
            } else {
                fArr[1] = layout.getLineBottom(lineForOffset - 1);
            }
            fArr[1] = (fArr[1] + f2) - (textView.getLineSpacingExtra() * 0.5f);
            fArr[2] = layout.getSecondaryHorizontal(i2) + textView.getPaddingLeft();
            if (lineForOffset == textView.getLineCount() - 1) {
                fArr[3] = (layout.getLineBottom(lineForOffset) - fMax2) + 8.0f;
                if (textView.getTextSize() > 100.0f) {
                    fArr[3] = fArr[3] + (textView.getLineSpacingExtra() * 0.5f);
                }
            } else {
                fArr[3] = layout.getLineBottom(lineForOffset) - (textView.getLineSpacingExtra() * 0.5f);
            }
            fArr[3] = (fArr[3] + f2) - (textView.getLineSpacingExtra() * 0.5f);
            if (fArr[0] == fArr[2]) {
                fArr[2] = fArr[2] + textView.getPaint().measureText(String.valueOf(StringsKt___StringsKt.getOrNull(textView.getText().toString(), i2)));
            }
        }
        return new RectF(fArr[0], fArr[1] - 8.0f, fArr[2], fArr[3] - 4.0f);
    }

    public static RectF LIZ(TextStickerEditText textView, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        RectF rectFLIZIZ = LIZIZ(textView, i, i2);
        RectF rectFLIZIZ2 = LIZIZ(textView, i, (i3 + i2) - 1);
        if (rectFLIZIZ.top == rectFLIZIZ2.top && i2 >= 0) {
            return new RectF(rectFLIZIZ.left, rectFLIZIZ.top, rectFLIZIZ2.right, rectFLIZIZ2.bottom);
        }
        return new RectF();
    }
}
