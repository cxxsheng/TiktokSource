package X;

import android.text.Layout;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.TextView;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wj6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835370Wj6 {
    public final TextView LIZ;
    public int LIZIZ;

    public final void LIZ() {
        int size;
        float measuredHeight;
        View view;
        TextView textView = this.LIZ;
        int mode = View.MeasureSpec.getMode(this.LIZIZ);
        if (mode != Integer.MIN_VALUE && mode != 1073741824) {
            Object parent = textView.getParent();
            if ((parent instanceof ViewGroup) && (view = (View) parent) != null) {
                size = (view.getHeight() - view.getPaddingTop()) - view.getPaddingBottom();
            } else {
                size = textView.getResources().getDisplayMetrics().heightPixels;
            }
        } else {
            size = View.MeasureSpec.getSize(this.LIZIZ);
        }
        float f = size;
        if (textView.getMeasuredHeight() > 0 && textView.getMeasuredHeight() > f) {
            measuredHeight = f / textView.getMeasuredHeight();
        } else {
            measuredHeight = 1.0f;
        }
        textView.setScaleX(measuredHeight);
        textView.setScaleY(measuredHeight);
    }

    public C835370Wj6(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        this.LIZ = textView;
    }

    public final void LIZIZ(int i, Function2 setMeasuredDimension) {
        int height;
        Intrinsics.checkNotNullParameter(setMeasuredDimension, "setMeasuredDimension");
        TextView textView = this.LIZ;
        this.LIZIZ = i;
        CharSequence text = textView.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (text.length() > 0) {
            Integer numValueOf = Integer.valueOf(textView.getMeasuredWidth());
            Layout layout = textView.getLayout();
            if (layout != null) {
                height = layout.getHeight();
            } else {
                height = 0;
            }
            setMeasuredDimension.invoke(numValueOf, Integer.valueOf(height + textView.getPaddingTop() + textView.getPaddingBottom()));
            if (this.LIZ.getLayerType() == 1) {
                Intrinsics.checkNotNullExpressionValue(this.LIZ.getContext(), "getContext(...)");
                int measuredWidth = textView.getMeasuredWidth();
                int measuredHeight = textView.getMeasuredHeight();
                if (measuredWidth > 0 && measuredHeight > 0 && measuredWidth * 4 * measuredHeight > ViewConfiguration.get(r6).getScaledMaximumDrawingCacheSize()) {
                    this.LIZ.setLayerType(0, null);
                }
            }
        }
    }
}
