package X;

import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hDp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1199940hDp {
    public final C1200050hE0 LIZ;
    public final C1200050hE0 LIZIZ;
    public final C1200050hE0 LIZJ;
    public final C1200050hE0 LIZLLL;
    public final C1200050hE0 LJ;
    public final C1200050hE0 LJFF;
    public final C1200050hE0 LJI;
    public final C1200050hE0 LJII;
    public final C1200050hE0 LJIIIIZZ;

    public C1199940hDp(final C1199930hDo edgeSet) {
        Intrinsics.checkNotNullParameter(edgeSet, "edgeSet");
        final C1199990hDu c1199990hDu = edgeSet.LIZIZ;
        final C1199990hDu c1199990hDu2 = edgeSet.LIZ;
        this.LIZ = new C1200050hE0(new AbstractC1199980hDt(c1199990hDu, c1199990hDu2, edgeSet) { // from class: X.0hDw
        });
        final C1199990hDu c1199990hDu3 = edgeSet.LIZIZ;
        final C1199990hDu c1199990hDu4 = edgeSet.LIZJ;
        this.LIZIZ = new C1200050hE0(new AbstractC1199980hDt(c1199990hDu3, c1199990hDu4, edgeSet) { // from class: X.0hDw
        });
        final C1199990hDu c1199990hDu5 = edgeSet.LIZLLL;
        final C1199990hDu c1199990hDu6 = edgeSet.LIZ;
        this.LIZJ = new C1200050hE0(new AbstractC1199980hDt(c1199990hDu5, c1199990hDu6, edgeSet) { // from class: X.0hDw
        });
        final C1199990hDu c1199990hDu7 = edgeSet.LIZLLL;
        final C1199990hDu c1199990hDu8 = edgeSet.LIZJ;
        this.LIZLLL = new C1200050hE0(new AbstractC1199980hDt(c1199990hDu7, c1199990hDu8, edgeSet) { // from class: X.0hDw
        });
        final C1199990hDu c1199990hDu9 = edgeSet.LIZ;
        this.LJ = new C1200050hE0(new AbstractC1199980hDt(c1199990hDu9, edgeSet) { // from class: X.0hDy
        });
        final C1199990hDu c1199990hDu10 = edgeSet.LIZIZ;
        this.LJFF = new C1200050hE0(new AbstractC1199980hDt(c1199990hDu10, edgeSet) { // from class: X.0hDx
        });
        final C1199990hDu c1199990hDu11 = edgeSet.LIZJ;
        this.LJI = new C1200050hE0(new AbstractC1199980hDt(c1199990hDu11, edgeSet) { // from class: X.0hDy
        });
        final C1199990hDu c1199990hDu12 = edgeSet.LIZLLL;
        this.LJII = new C1200050hE0(new AbstractC1199980hDt(c1199990hDu12, edgeSet) { // from class: X.0hDx
        });
        this.LJIIIIZZ = new C1200050hE0(new AbstractC1199980hDt(edgeSet) { // from class: X.0hDr
            @Override // X.AbstractC1199980hDt
            public final void LIZ(float f, float f2, float f3, RectF rectF) {
                C1199930hDo c1199930hDo = this.LIZIZ;
                C1199990hDu c1199990hDu13 = c1199930hDo.LIZ;
                float f4 = c1199990hDu13.LIZ;
                float f5 = c1199930hDo.LIZIZ.LIZ;
                float f6 = f - ((f4 + c1199930hDo.LIZJ.LIZ) / 2.0f);
                float f7 = f2 - ((f5 + c1199930hDo.LIZLLL.LIZ) / 2.0f);
                c1199990hDu13.LIZ(f6);
                this.LIZIZ.LIZIZ.LIZ(f7);
                this.LIZIZ.LIZJ.LIZ(f6);
                this.LIZIZ.LIZLLL.LIZ(f7);
                C1199930hDo c1199930hDo2 = this.LIZIZ;
                if (c1199930hDo2.LIZIZ(c1199930hDo2.LIZ, rectF, f3)) {
                    C1199930hDo c1199930hDo3 = this.LIZIZ;
                    this.LIZIZ.LIZJ.LIZ(c1199930hDo3.LIZJ(c1199930hDo3.LIZ, rectF));
                } else {
                    C1199930hDo c1199930hDo4 = this.LIZIZ;
                    if (c1199930hDo4.LIZIZ(c1199930hDo4.LIZJ, rectF, f3)) {
                        C1199930hDo c1199930hDo5 = this.LIZIZ;
                        this.LIZIZ.LIZ.LIZ(c1199930hDo5.LIZJ(c1199930hDo5.LIZJ, rectF));
                    }
                }
                C1199930hDo c1199930hDo6 = this.LIZIZ;
                if (c1199930hDo6.LIZIZ(c1199930hDo6.LIZIZ, rectF, f3)) {
                    C1199930hDo c1199930hDo7 = this.LIZIZ;
                    this.LIZIZ.LIZLLL.LIZ(c1199930hDo7.LIZJ(c1199930hDo7.LIZIZ, rectF));
                } else {
                    C1199930hDo c1199930hDo8 = this.LIZIZ;
                    if (!c1199930hDo8.LIZIZ(c1199930hDo8.LIZLLL, rectF, f3)) {
                        return;
                    }
                    C1199930hDo c1199930hDo9 = this.LIZIZ;
                    this.LIZIZ.LIZIZ.LIZ(c1199930hDo9.LIZJ(c1199930hDo9.LIZLLL, rectF));
                }
            }
        });
    }
}
