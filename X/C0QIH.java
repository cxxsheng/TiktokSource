package X;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;

/* renamed from: X.0QIH, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QIH {
    public static final ThreadLocal<Matrix> LIZ = new ThreadLocal<>();
    public static final ThreadLocal<RectF> LIZIZ = new ThreadLocal<>();

    public static void LIZIZ(ViewParent viewParent, View view, Matrix matrix) {
        Object parent = view.getParent();
        if ((parent instanceof View) && parent != viewParent) {
            LIZIZ(viewParent, (View) parent, matrix);
            matrix.preTranslate(-r2.getScrollX(), -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r2));
        }
        matrix.preTranslate(view.getLeft(), view.getTop());
        if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix(view).isIdentity()) {
            matrix.preConcat(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix(view));
        }
    }

    public static void LIZ(ViewGroup viewGroup, View view, Rect rect) {
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal<Matrix> threadLocal = LIZ;
        Matrix matrix = threadLocal.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal.set(matrix);
        } else {
            matrix.reset();
        }
        LIZIZ(viewGroup, view, matrix);
        ThreadLocal<RectF> threadLocal2 = LIZIZ;
        RectF rectF = threadLocal2.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal2.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }
}
