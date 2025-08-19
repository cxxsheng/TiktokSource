package X;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.view.View;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.049O, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C049O {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(View borderRoot, TextView textView) {
        LinearGradient linearGradient;
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(borderRoot, "borderRoot");
        Object parent = textView.getParent();
        int left = textView.getLeft();
        while ((parent instanceof View) && !Intrinsics.areEqual(parent, borderRoot)) {
            View view = (View) parent;
            left += view.getLeft();
            parent = view.getParent();
        }
        int scrollX = left - borderRoot.getScrollX();
        int width = textView.getWidth() + scrollX;
        float width2 = borderRoot.getWidth() * 0.08f;
        textView.getCurrentTextColor();
        if (borderRoot.getWidth() - width2 < width) {
            linearGradient = new LinearGradient((borderRoot.getWidth() - scrollX) - width2, 0.0f, borderRoot.getWidth() - scrollX, 0.0f, -1, 0, Shader.TileMode.CLAMP);
        } else {
            linearGradient = null;
        }
        textView.getPaint().setShader(linearGradient);
        textView.postInvalidate();
    }
}
