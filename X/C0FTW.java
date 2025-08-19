package X;

import android.graphics.Insets;
import android.graphics.Rect;
import android.view.DisplayCutout;

/* renamed from: X.0FTW, reason: invalid class name */
/* loaded from: classes54.dex */
public class C0FTW {
    public static Insets LIZIZ(DisplayCutout displayCutout) {
        return displayCutout.getWaterfallInsets();
    }

    public static DisplayCutout LIZ(Insets insets, Rect rect, Rect rect2, Rect rect3, Rect rect4, Insets insets2) {
        return new DisplayCutout(insets, rect, rect2, rect3, rect4, insets2);
    }
}
