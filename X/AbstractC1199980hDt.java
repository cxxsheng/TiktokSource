package X;

import android.graphics.RectF;

/* renamed from: X.0hDt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1199980hDt {
    public final C1200040hDz LIZ;
    public final C1199930hDo LIZIZ;

    public AbstractC1199980hDt(C1199990hDu c1199990hDu, C1199990hDu c1199990hDu2, C1199930hDo c1199930hDo) {
        this.LIZ = new C1200040hDz(c1199990hDu, c1199990hDu2);
        this.LIZIZ = c1199930hDo;
    }

    public void LIZ(float f, float f2, float f3, RectF rectF) {
        C1200040hDz c1200040hDz = this.LIZ;
        C1199990hDu c1199990hDu = c1200040hDz.LIZ;
        C1199990hDu c1199990hDu2 = c1200040hDz.LIZIZ;
        if (c1199990hDu != null) {
            this.LIZIZ.LIZ(c1199990hDu, f, f2, rectF, f3);
        }
        if (c1199990hDu2 != null) {
            this.LIZIZ.LIZ(c1199990hDu2, f, f2, rectF, f3);
        }
    }
}
