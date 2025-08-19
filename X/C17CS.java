package X;

import android.graphics.RectF;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17CS, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17CS {
    public final View LIZ;
    public final Function1<RectF, Unit> LIZIZ;
    public boolean LIZJ;
    public View LIZLLL;
    public RectF LJ;
    public final C17CR LJFF;

    public final void LIZIZ(RectF rectF) {
        RectF rectF2 = this.LJ;
        if (rectF2 == null) {
            if (rectF == null) {
                return;
            }
        } else if (rectF2 != null && rectF2.equals(rectF)) {
            return;
        }
        this.LJ = rectF;
        this.LIZIZ.invoke(rectF);
    }

    public static RectF LIZ(View view) {
        View view2;
        if (!ViewCompat.isAttachedToWindow(view)) {
            return null;
        }
        Object parent = view.getParent();
        if (!(parent instanceof View) || (view2 = (View) parent) == null) {
            return null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, new int[2]);
        float left = r1[0] + view.getLeft();
        float top = r1[1] + view.getTop();
        return new RectF(left, top, view.getWidth() + left, view.getHeight() + top);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.17CR] */
    public C17CS(View baseline, Function1<? super RectF, Unit> callback) {
        Intrinsics.checkNotNullParameter(baseline, "baseline");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = baseline;
        this.LIZIZ = callback;
        this.LJFF = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.17CR
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                RectF rectFLIZ;
                C17CS c17cs = this.a;
                View view = c17cs.LIZLLL;
                RectF rectF = null;
                if (view == null) {
                    c17cs.LIZIZ(null);
                    return;
                }
                RectF rectFLIZ2 = C17CS.LIZ(c17cs.LIZ);
                if (rectFLIZ2 != null && (rectFLIZ = C17CS.LIZ(view)) != null) {
                    float f = rectFLIZ.left - rectFLIZ2.left;
                    float f2 = rectFLIZ.top - rectFLIZ2.top;
                    rectF = new RectF(f, f2, rectFLIZ.width() + f, rectFLIZ.height() + f2);
                }
                c17cs.LIZIZ(rectF);
            }
        };
    }
}
