package X;

import android.os.Build;
import android.text.BoringLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;

/* renamed from: X.0FJL, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FJL {
    public final CharSequence LIZ;
    public final TextPaint LIZIZ;
    public final int LIZJ;
    public float LIZLLL = Float.NaN;
    public float LJ = Float.NaN;
    public BoringLayout.Metrics LJFF;
    public boolean LJI;

    public final BoringLayout.Metrics LIZ() {
        BoringLayout.Metrics metricsLIZIZ;
        if (!this.LJI) {
            TextDirectionHeuristic textDirectionHeuristicLIZ = C1CND.LIZ(this.LIZJ);
            CharSequence charSequence = this.LIZ;
            TextPaint textPaint = this.LIZIZ;
            if (Build.VERSION.SDK_INT >= 33) {
                metricsLIZIZ = C393880FPr.LIZIZ(charSequence, textPaint, textDirectionHeuristicLIZ);
            } else {
                metricsLIZIZ = C393870FPq.LIZIZ(charSequence, textPaint, textDirectionHeuristicLIZ);
            }
            this.LJFF = metricsLIZIZ;
            this.LJI = true;
        }
        return this.LJFF;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float LIZIZ() {
        /*
            r7 = this;
            float r0 = r7.LIZLLL
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto Lb
            float r0 = r7.LIZLLL
            return r0
        Lb:
            android.text.BoringLayout$Metrics r0 = r7.LIZ()
            if (r0 == 0) goto L80
            int r0 = r0.width
            float r0 = (float) r0
            java.lang.Float r6 = java.lang.Float.valueOf(r0)
        L18:
            r3 = 0
            if (r6 != 0) goto L31
            java.lang.CharSequence r2 = r7.LIZ
            int r1 = r2.length()
            android.text.TextPaint r0 = r7.LIZIZ
            float r0 = android.text.Layout.getDesiredWidth(r2, r3, r1, r0)
            double r0 = (double) r0
            double r1 = java.lang.Math.ceil(r0)
            float r0 = (float) r1
            java.lang.Float r6 = java.lang.Float.valueOf(r0)
        L31:
            float r0 = r6.floatValue()
            java.lang.CharSequence r5 = r7.LIZ
            android.text.TextPaint r4 = r7.LIZIZ
            r3 = 0
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 == 0) goto L70
            boolean r0 = r5 instanceof android.text.Spanned
            if (r0 == 0) goto L77
            android.text.Spanned r5 = (android.text.Spanned) r5
            java.lang.Class<X.0FIq> r1 = X.C392050FIq.class
            int r0 = r5.length()
            r2 = -1
            int r1 = r5.nextSpanTransition(r2, r0, r1)
            int r0 = r5.length()
            if (r1 != r0) goto L65
            java.lang.Class<X.0FIr> r1 = X.C392060FIr.class
            int r0 = r5.length()
            int r1 = r5.nextSpanTransition(r2, r0, r1)
            int r0 = r5.length()
            if (r1 == r0) goto L77
        L65:
            float r1 = r6.floatValue()
            r0 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 + r0
            java.lang.Float r6 = java.lang.Float.valueOf(r1)
        L70:
            float r0 = r6.floatValue()
            r7.LIZLLL = r0
            return r0
        L77:
            float r0 = r4.getLetterSpacing()
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L65
            goto L70
        L80:
            r6 = 0
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0FJL.LIZIZ():float");
    }

    public C0FJL(int i, CharSequence charSequence, C0FEE c0fee) {
        this.LIZ = charSequence;
        this.LIZIZ = c0fee;
        this.LIZJ = i;
    }
}
