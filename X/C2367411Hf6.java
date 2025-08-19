package X;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.collection.RenamedLongSparseArray;
import com.bytedance.lottie.LottieDrawable;
import com.bytedance.lottie.model.content.GradientType;
import com.bytedance.lottie.model.content.ShapeStroke;
import java.util.List;

/* renamed from: X.1Hf6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2367411Hf6 implements InterfaceC2366131Hd2 {
    public final String LIZ;
    public final GradientType LIZIZ;
    public final C2367281Het LIZJ;
    public final C2366811He8 LIZLLL;
    public final C2366871HeE LJ;
    public final C2366871HeE LJFF;
    public final C2366781He5 LJI;
    public final ShapeStroke.LineCapType LJII;
    public final ShapeStroke.LineJoinType LJIIIIZZ;
    public final float LJIIIZ;
    public final List<C2366781He5> LJIIJ;
    public final C2366781He5 LJIIJJI;

    @Override // X.InterfaceC2366131Hd2
    public final InterfaceC2366391HdS LIZ(final LottieDrawable lottieDrawable, final AbstractC2366631Hdq abstractC2366631Hdq) {
        return new AbstractC2367061HeX(lottieDrawable, abstractC2366631Hdq, this) { // from class: X.1Hey
            public final String LJIILJJIL;
            public final RenamedLongSparseArray<LinearGradient> LJIILL;
            public final RenamedLongSparseArray<RadialGradient> LJIILLIIL;
            public final RectF LJIIZILJ;
            public final GradientType LJIJ;
            public final int LJIJI;
            public final C2367291Heu LJIJJ;
            public final C2366841HeB LJIJJLI;
            public final C2366841HeB LJIL;

            @Override // X.InterfaceC2366391HdS
            public final String getName() {
                return this.LJIILJJIL;
            }

            public final int LIZJ() {
                int i;
                int iRound = Math.round(this.LJIJJLI.LIZLLL * this.LJIJI);
                int iRound2 = Math.round(this.LJIL.LIZLLL * this.LJIJI);
                int iRound3 = Math.round(this.LJIJJ.LIZLLL * this.LJIJI);
                if (iRound != 0) {
                    i = iRound * 527;
                } else {
                    i = 17;
                }
                if (iRound2 != 0) {
                    i = i * 31 * iRound2;
                }
                if (iRound3 != 0) {
                    return i * 31 * iRound3;
                }
                return i;
            }

            {
                super(lottieDrawable, abstractC2366631Hdq, this.LJII.toPaintCap(), this.LJIIIIZZ.toPaintJoin(), this.LJIIIZ, this.LIZLLL, this.LJI, this.LJIIJ, this.LJIIJJI);
                this.LJIILL = new RenamedLongSparseArray<>();
                this.LJIILLIIL = new RenamedLongSparseArray<>();
                this.LJIIZILJ = new RectF();
                this.LJIILJJIL = this.LIZ;
                this.LJIJ = this.LIZIZ;
                this.LJIJI = (int) (lottieDrawable.b.LIZIZ() / 32.0f);
                AbstractC2367101Heb<C2367601HfP, C2367601HfP> abstractC2367101HebLIZ = this.LIZJ.LIZ();
                this.LJIJJ = (C2367291Heu) abstractC2367101HebLIZ;
                abstractC2367101HebLIZ.LIZ(this);
                abstractC2366631Hdq.LIZJ(abstractC2367101HebLIZ);
                AbstractC2367101Heb<PointF, PointF> abstractC2367101HebLIZ2 = this.LJ.LIZ();
                this.LJIJJLI = (C2366841HeB) abstractC2367101HebLIZ2;
                abstractC2367101HebLIZ2.LIZ(this);
                abstractC2366631Hdq.LIZJ(abstractC2367101HebLIZ2);
                AbstractC2367101Heb<PointF, PointF> abstractC2367101HebLIZ3 = this.LJFF.LIZ();
                this.LJIL = (C2366841HeB) abstractC2367101HebLIZ3;
                abstractC2367101HebLIZ3.LIZ(this);
                abstractC2366631Hdq.LIZJ(abstractC2367101HebLIZ3);
            }

            @Override // X.AbstractC2367061HeX, X.InterfaceC2366551Hdi
            public final void draw(Canvas canvas, Matrix matrix, int i) {
                getBounds(this.LJIIZILJ, matrix);
                if (this.LJIJ == GradientType.Linear) {
                    Paint paint = this.LJIIIIZZ;
                    long jLIZJ = LIZJ();
                    LinearGradient linearGradient = this.LJIILL.get(jLIZJ);
                    if (linearGradient == null) {
                        PointF pointFLJ = this.LJIJJLI.LJ();
                        PointF pointFLJ2 = this.LJIL.LJ();
                        C2367601HfP c2367601HfPLJ = LJ();
                        int[] iArr = c2367601HfPLJ.LIZIZ;
                        float[] fArr = c2367601HfPLJ.LIZ;
                        RectF rectF = this.LJIIZILJ;
                        int iWidth = (int) (rectF.left + (rectF.width() / 2.0f) + pointFLJ.x);
                        RectF rectF2 = this.LJIIZILJ;
                        int iHeight = (int) (rectF2.top + (rectF2.height() / 2.0f) + pointFLJ.y);
                        RectF rectF3 = this.LJIIZILJ;
                        int iWidth2 = (int) (rectF3.left + (rectF3.width() / 2.0f) + pointFLJ2.x);
                        RectF rectF4 = this.LJIIZILJ;
                        linearGradient = new LinearGradient(iWidth, iHeight, iWidth2, (int) (rectF4.top + (rectF4.height() / 2.0f) + pointFLJ2.y), iArr, fArr, Shader.TileMode.CLAMP);
                        this.LJIILL.put(jLIZJ, linearGradient);
                    }
                    paint.setShader(linearGradient);
                } else {
                    Paint paint2 = this.LJIIIIZZ;
                    long jLIZJ2 = LIZJ();
                    RadialGradient radialGradient = this.LJIILLIIL.get(jLIZJ2);
                    if (radialGradient == null) {
                        PointF pointFLJ3 = this.LJIJJLI.LJ();
                        PointF pointFLJ4 = this.LJIL.LJ();
                        C2367601HfP c2367601HfPLJ2 = LJ();
                        int[] iArr2 = c2367601HfPLJ2.LIZIZ;
                        float[] fArr2 = c2367601HfPLJ2.LIZ;
                        RectF rectF5 = this.LJIIZILJ;
                        int iWidth3 = (int) (rectF5.left + (rectF5.width() / 2.0f) + pointFLJ3.x);
                        RectF rectF6 = this.LJIIZILJ;
                        int iHeight2 = (int) (rectF6.top + (rectF6.height() / 2.0f) + pointFLJ3.y);
                        RectF rectF7 = this.LJIIZILJ;
                        int iWidth4 = (int) (rectF7.left + (rectF7.width() / 2.0f) + pointFLJ4.x);
                        RectF rectF8 = this.LJIIZILJ;
                        radialGradient = new RadialGradient(iWidth3, iHeight2, (float) Math.hypot(iWidth4 - iWidth3, ((int) ((rectF8.top + (rectF8.height() / 2.0f)) + pointFLJ4.y)) - iHeight2), iArr2, fArr2, Shader.TileMode.CLAMP);
                        this.LJIILLIIL.put(jLIZJ2, radialGradient);
                    }
                    paint2.setShader(radialGradient);
                }
                super.draw(canvas, matrix, i);
            }
        };
    }

    public C2367411Hf6(String str, GradientType gradientType, C2367281Het c2367281Het, C2366811He8 c2366811He8, C2366871HeE c2366871HeE, C2366871HeE c2366871HeE2, C2366781He5 c2366781He5, ShapeStroke.LineCapType lineCapType, ShapeStroke.LineJoinType lineJoinType, float f, List<C2366781He5> list, C2366781He5 c2366781He52) {
        this.LIZ = str;
        this.LIZIZ = gradientType;
        this.LIZJ = c2367281Het;
        this.LIZLLL = c2366811He8;
        this.LJ = c2366871HeE;
        this.LJFF = c2366871HeE2;
        this.LJI = c2366781He5;
        this.LJII = lineCapType;
        this.LJIIIIZZ = lineJoinType;
        this.LJIIIZ = f;
        this.LJIIJ = list;
        this.LJIIJJI = c2366781He52;
    }
}
