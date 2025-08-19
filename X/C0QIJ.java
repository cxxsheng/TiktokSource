package X;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewParent;
import com.GlobalProxyLancet;

/* renamed from: X.0QIJ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QIJ {
    public static final ThreadLocal<Matrix> LIZ = new ThreadLocal<>();
    public static final ThreadLocal<RectF> LIZIZ = new ThreadLocal<>();

    public static void LIZ(ViewParent viewParent, View view, Matrix matrix) {
        Object parent = view.getParent();
        if ((parent instanceof View) && parent != viewParent) {
            LIZ(viewParent, (View) parent, matrix);
            matrix.preTranslate(-r2.getScrollX(), -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r2));
        }
        matrix.preTranslate(view.getLeft(), view.getTop());
        if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix(view).isIdentity()) {
            matrix.preConcat(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix(view));
        }
    }
}
