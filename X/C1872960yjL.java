package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.bytedance.locallife.tempo2.yoga.ext.TempoUnit;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yjL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1872960yjL implements InterfaceC1872950yjK {
    public static final /* synthetic */ int LJII = 0;
    public final List<TempoUnit> LIZ;
    public final TempoUnit LIZIZ;
    public final TempoUnit LIZJ;
    public final int[] LIZLLL;
    public final float[] LJ;
    public final Paint LJFF;
    public C1872970yjM LJI;

    public C1872960yjL() {
        throw null;
    }

    @Override // X.InterfaceC1872940yjJ
    public final void LIZIZ(int i, int i2, Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
    }

    public static float LIZLLL(TempoUnit tempoUnit, float f) {
        int i = C1870750yfm.LIZ[tempoUnit.LIZIZ.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                return tempoUnit.LIZ * f;
            }
            throw new NoWhenBranchMatchedException();
        }
        return C1870960yg7.LIZLLL(Float.valueOf(tempoUnit.LIZ));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0084 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a9  */
    @Override // X.InterfaceC1872950yjK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Shader LIZJ(float r14, float r15) {
        /*
            r13 = this;
            X.0yjM r1 = r13.LJI
            r6 = 0
            if (r1 == 0) goto L1c
            float r0 = r1.LIZIZ
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
        Lb:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r14)
            r4 = 1
            r5 = 0
            if (r0 == 0) goto L1e
            float r0 = r1.LIZJ
            int r0 = (r0 > r15 ? 1 : (r0 == r15 ? 0 : -1))
            if (r0 != 0) goto L1e
            android.graphics.RadialGradient r0 = r1.LIZ
            return r0
        L1c:
            r0 = r6
            goto Lb
        L1e:
            com.bytedance.locallife.tempo2.yoga.ext.TempoUnit r1 = r13.LIZIZ
            if (r1 == 0) goto Lcd
            com.bytedance.locallife.tempo2.yoga.ext.TempoUnit r0 = r13.LIZJ
            if (r0 == 0) goto Lcd
            float r7 = LIZLLL(r1, r14)
            com.bytedance.locallife.tempo2.yoga.ext.TempoUnit r0 = r13.LIZJ
            float r8 = LIZLLL(r0, r15)
            java.util.List<com.bytedance.locallife.tempo2.yoga.ext.TempoUnit> r2 = r13.LIZ
            if (r2 == 0) goto La4
            int r0 = r2.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r3 = 2
            if (r1 == 0) goto La4
            int r0 = r1.intValue()
            if (r0 != r4) goto L89
            java.lang.Object r2 = r2.get(r5)
            com.bytedance.locallife.tempo2.yoga.ext.TempoUnit r2 = (com.bytedance.locallife.tempo2.yoga.ext.TempoUnit) r2
            com.bytedance.locallife.tempo2.yoga.ext.TempoUnit$Unit r1 = r2.LIZIZ
            com.bytedance.locallife.tempo2.yoga.ext.TempoUnit$Unit r0 = com.bytedance.locallife.tempo2.yoga.ext.TempoUnit.Unit.PX
            if (r1 != r0) goto L85
            float r0 = r2.LIZ
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            float r1 = X.C1870960yg7.LIZLLL(r0)
        L5b:
            float r0 = (float) r3
            float r1 = r1 / r0
        L5d:
            r2 = r1
        L5e:
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            java.lang.Float r0 = java.lang.Float.valueOf(r1)
            r3.<init>(r2, r0)
            java.lang.Object r0 = r3.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            float r9 = r0.floatValue()
            java.lang.Object r0 = r3.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            float r2 = r0.floatValue()
            r0 = 0
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 != 0) goto La9
            return r6
        L85:
            float r1 = r2.LIZ
            float r1 = r1 * r14
            goto L5b
        L89:
            int r0 = r1.intValue()
            if (r0 != r3) goto La4
            java.lang.Object r1 = r2.get(r5)
            com.bytedance.locallife.tempo2.yoga.ext.TempoUnit r1 = (com.bytedance.locallife.tempo2.yoga.ext.TempoUnit) r1
            java.lang.Object r0 = r2.get(r4)
            com.bytedance.locallife.tempo2.yoga.ext.TempoUnit r0 = (com.bytedance.locallife.tempo2.yoga.ext.TempoUnit) r0
            float r2 = LIZLLL(r1, r14)
            float r1 = LIZLLL(r0, r15)
            goto L5e
        La4:
            r0 = 1073741824(0x40000000, float:2.0)
            float r1 = r14 / r0
            goto L5d
        La9:
            android.graphics.RadialGradient r6 = new android.graphics.RadialGradient
            int[] r10 = r13.LIZLLL
            float[] r11 = r13.LJ
            android.graphics.Shader$TileMode r12 = android.graphics.Shader.TileMode.CLAMP
            r6.<init>(r7, r8, r9, r10, r11, r12)
            int r0 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r0 == 0) goto Lc6
            android.graphics.Matrix r1 = new android.graphics.Matrix
            r1.<init>()
            r0 = 1065353216(0x3f800000, float:1.0)
            float r2 = r2 / r9
            r1.setScale(r0, r2, r7, r8)
            r6.setLocalMatrix(r1)
        Lc6:
            X.0yjM r0 = new X.0yjM
            r0.<init>(r6, r14, r15)
            r13.LJI = r0
        Lcd:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1872960yjL.LIZJ(float, float):android.graphics.Shader");
    }

    @Override // X.InterfaceC1872940yjJ
    public final void LIZ(int i, int i2, Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f = i;
        float f2 = i2;
        this.LJFF.setShader(LIZJ(f, f2));
        canvas.drawRect(0.0f, 0.0f, f, f2, this.LJFF);
    }

    public C1872960yjL(List list, TempoUnit tempoUnit, TempoUnit tempoUnit2, int[] colorArray, float[] stopArray) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Intrinsics.checkNotNullParameter(colorArray, "colorArray");
        Intrinsics.checkNotNullParameter(stopArray, "stopArray");
        this.LIZ = list;
        this.LIZIZ = tempoUnit;
        this.LIZJ = tempoUnit2;
        this.LIZLLL = colorArray;
        this.LJ = stopArray;
        this.LJFF = paint;
        this.LJI = null;
    }
}
