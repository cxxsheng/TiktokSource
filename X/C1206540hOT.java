package X;

import android.graphics.Rect;
import android.util.SizeF;
import android.view.View;
import com.ss.ugc.android.editor.components.base.fullscreen.transition.DavinciViewPositionRect;

/* renamed from: X.0hOT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1206540hOT {
    public static final /* synthetic */ int LIZ = 0;

    public static DavinciViewPositionRect LIZ(float f, View view) {
        SizeF sizeF;
        if (view != null) {
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            if (measuredWidth > 0 && measuredHeight > 0) {
                Rect rect = new Rect();
                view.getGlobalVisibleRect(rect);
                int i = rect.left;
                int i2 = rect.right;
                int i3 = rect.top;
                int i4 = rect.bottom;
                DavinciViewPositionRect davinciViewPositionRect = new DavinciViewPositionRect(i, i2, i3, i4, f);
                if (f == -1.0f) {
                    return davinciViewPositionRect;
                }
                SizeF sizeF2 = new SizeF(f, 1.0f);
                float f2 = i2 - i;
                float f3 = i4 - i3;
                float f4 = f2 / f3;
                float width = sizeF2.getWidth() / sizeF2.getHeight();
                if (f4 > width) {
                    sizeF = new SizeF(width * f3, f3);
                } else {
                    sizeF = new SizeF(f2, f2 / width);
                }
                float width2 = i + ((f2 - sizeF.getWidth()) / 2.0f);
                float height = i3 + ((f3 - sizeF.getHeight()) / 2.0f);
                int i5 = (int) width2;
                return new DavinciViewPositionRect(i5, i5 + ((int) sizeF.getWidth()), (int) height, (int) (height + sizeF.getHeight()), f);
            }
            return null;
        }
        throw new NullPointerException("source view is null");
    }
}
