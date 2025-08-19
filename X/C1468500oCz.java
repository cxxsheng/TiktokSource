package X;

import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oCz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1468500oCz {
    public final View LIZ;
    public final RectF LIZIZ;
    public final RectF LIZJ;
    public final int[] LIZLLL;
    public int[] LJ;

    public final C1478970oTs LIZ() {
        RectF rectFLIZLLL = LIZLLL();
        C1478970oTs c1478970oTsLIZIZ = LIZIZ(rectFLIZLLL, LIZJ());
        Intrinsics.checkNotNullParameter(rectFLIZLLL, "<this>");
        C21210517si.LJ(this.LIZ, new C1478970oTs(rectFLIZLLL.left, rectFLIZLLL.top));
        return c1478970oTsLIZIZ;
    }

    public final RectF LIZJ() {
        View view;
        Object parent = this.LIZ.getParent();
        if ((parent instanceof ViewGroup) && (view = (View) parent) != null) {
            this.LIZJ.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
            return this.LIZJ;
        }
        return this.LIZJ;
    }

    public final RectF LIZLLL() {
        this.LIZIZ.set(0.0f, 0.0f, this.LIZ.getWidth(), this.LIZ.getHeight());
        this.LIZIZ.offsetTo(C21210517si.LIZ(this.LIZ).LIZIZ().floatValue(), C21210517si.LIZ(this.LIZ).LIZJ().floatValue());
        return this.LIZIZ;
    }

    public C1468500oCz(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = new RectF();
        this.LIZJ = new RectF();
        this.LIZLLL = new int[2];
    }

    public final void LJ(int[] iArr) {
        View view;
        Object parent = this.LIZ.getParent();
        if ((parent instanceof ViewGroup) && (view = (View) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
            C1478970oTs c1478970oTsLIZIZ = C21210417sh.LIZIZ(new C1478970oTs(iArr[0], iArr[1]), new C1478970oTs(r2[0], r2[1]));
            Intrinsics.checkNotNullParameter(c1478970oTsLIZIZ, "<set-?>");
            C21210517si.LJ(this.LIZ, c1478970oTsLIZIZ);
        }
    }

    public static C1478970oTs LIZIZ(RectF rectF, RectF border) {
        Intrinsics.checkNotNullParameter(rectF, "<this>");
        Intrinsics.checkNotNullParameter(border, "border");
        float fMax = Math.max(0.0f, border.left - rectF.left) + Math.min(0.0f, border.right - rectF.right);
        float fMax2 = Math.max(0.0f, border.top - rectF.top) + Math.min(0.0f, border.bottom - rectF.bottom);
        rectF.offset(fMax, fMax2);
        return new C1478970oTs(fMax, fMax2);
    }
}
