package X;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;

/* renamed from: X.0X5u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C847350X5u {
    public static final ThreadLocal<Matrix> LIZ = new ThreadLocal<>();
    public static final ThreadLocal<RectF> LIZIZ = new ThreadLocal<>();

    public static void LIZ(Rect rect, View view) {
        if (rect != null) {
            int paddingTop = rect.top;
            if (paddingTop < 0) {
                paddingTop = view.getPaddingTop();
            }
            int paddingBottom = rect.bottom;
            if (paddingBottom < 0) {
                paddingBottom = view.getPaddingBottom();
            }
            int paddingStart = rect.left;
            if (paddingStart < 0) {
                paddingStart = view.getPaddingStart();
            }
            int paddingEnd = rect.right;
            if (paddingEnd < 0) {
                paddingEnd = view.getPaddingEnd();
            }
            view.setPaddingRelative(paddingStart, paddingTop, paddingEnd, paddingBottom);
        }
    }

    public static void LIZJ(ViewParent viewParent, View view, Matrix matrix) {
        Object parent = view.getParent();
        if ((parent instanceof View) && parent != viewParent) {
            LIZJ(viewParent, (View) parent, matrix);
            matrix.preTranslate(-r2.getScrollX(), -r2.getScrollY());
        }
        matrix.preTranslate(view.getLeft(), view.getTop());
        if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix(view).isIdentity()) {
            matrix.preConcat(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix(view));
        }
    }

    public static void LIZIZ(ViewGroup viewGroup, View view, Rect rect) {
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal<Matrix> threadLocal = LIZ;
        Matrix matrix = threadLocal.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal.set(matrix);
        } else {
            matrix.reset();
        }
        LIZJ(viewGroup, view, matrix);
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
