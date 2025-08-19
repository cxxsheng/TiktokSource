package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.collection.RenamedLongSparseArray;
import com.bytedance.lottie.LottieDrawable;
import com.bytedance.lottie.model.content.GradientType;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1Hex, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2367321Hex implements InterfaceC2366551Hdi, InterfaceC2366281HdH, InterfaceC2366311HdK {
    public final String LIZ;
    public final AbstractC2366631Hdq LIZIZ;
    public final RenamedLongSparseArray<LinearGradient> LIZJ = new RenamedLongSparseArray<>();
    public final RenamedLongSparseArray<RadialGradient> LIZLLL = new RenamedLongSparseArray<>();
    public final Matrix LJ = new Matrix();
    public final Path LJFF;
    public final Paint LJI;
    public final RectF LJII;
    public final List<InterfaceC2366351HdO> LJIIIIZZ;
    public final GradientType LJIIIZ;
    public final C2367291Heu LJIIJ;
    public final C2366821He9 LJIIJJI;
    public final C2366841HeB LJIIL;
    public final C2366841HeB LJIILIIL;
    public C2367171Hei LJIILJJIL;
    public final LottieDrawable LJIILL;
    public final int LJIILLIIL;

    @Override // X.InterfaceC2366391HdS
    public final String getName() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2366281HdH
    public final void onValueChanged() {
        this.LJIILL.invalidateSelf();
    }

    public final int LIZJ() {
        int i;
        int iRound = Math.round(this.LJIIL.LIZLLL * this.LJIILLIIL);
        int iRound2 = Math.round(this.LJIILIIL.LIZLLL * this.LJIILLIIL);
        int iRound3 = Math.round(this.LJIIJ.LIZLLL * this.LJIILLIIL);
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

    @Override // X.InterfaceC2366301HdJ
    public final <T> void LIZ(T t2, C2367701HfZ<T> c2367701HfZ) {
        if (t2 == InterfaceC2366421HdV.LJJ) {
            if (c2367701HfZ == null) {
                this.LJIILJJIL = null;
                return;
            }
            C2367171Hei c2367171Hei = new C2367171Hei(c2367701HfZ);
            this.LJIILJJIL = c2367171Hei;
            c2367171Hei.LIZ(this);
            this.LIZIZ.LIZJ(this.LJIILJJIL);
        }
    }

    @Override // X.InterfaceC2366391HdS
    public final void setContents(List<InterfaceC2366391HdS> list, List<InterfaceC2366391HdS> list2) {
        for (int i = 0; i < list2.size(); i++) {
            InterfaceC2366391HdS interfaceC2366391HdS = list2.get(i);
            if (interfaceC2366391HdS instanceof InterfaceC2366351HdO) {
                ((ArrayList) this.LJIIIIZZ).add(interfaceC2366391HdS);
            }
        }
    }

    @Override // X.InterfaceC2366551Hdi
    public final void getBounds(RectF rectF, Matrix matrix) {
        this.LJFF.reset();
        for (int i = 0; i < ((ArrayList) this.LJIIIIZZ).size(); i++) {
            this.LJFF.addPath(((InterfaceC2366351HdO) ((ArrayList) this.LJIIIIZZ).get(i)).getPath(), matrix);
        }
        this.LJFF.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    public C2367321Hex(LottieDrawable lottieDrawable, AbstractC2366631Hdq abstractC2366631Hdq, C2367431Hf8 c2367431Hf8) {
        Path path = new Path();
        this.LJFF = path;
        this.LJI = new Paint(1);
        this.LJII = new RectF();
        this.LJIIIIZZ = new ArrayList();
        this.LIZIZ = abstractC2366631Hdq;
        this.LIZ = c2367431Hf8.LJI;
        this.LJIILL = lottieDrawable;
        this.LJIIIZ = c2367431Hf8.LIZ;
        path.setFillType(c2367431Hf8.LIZIZ);
        this.LJIILLIIL = (int) (lottieDrawable.b.LIZIZ() / 32.0f);
        AbstractC2367101Heb<C2367601HfP, C2367601HfP> abstractC2367101HebLIZ = c2367431Hf8.LIZJ.LIZ();
        this.LJIIJ = (C2367291Heu) abstractC2367101HebLIZ;
        abstractC2367101HebLIZ.LIZ(this);
        abstractC2366631Hdq.LIZJ(abstractC2367101HebLIZ);
        AbstractC2367101Heb<Integer, Integer> abstractC2367101HebLIZ2 = c2367431Hf8.LIZLLL.LIZ();
        this.LJIIJJI = (C2366821He9) abstractC2367101HebLIZ2;
        abstractC2367101HebLIZ2.LIZ(this);
        abstractC2366631Hdq.LIZJ(abstractC2367101HebLIZ2);
        AbstractC2367101Heb<PointF, PointF> abstractC2367101HebLIZ3 = c2367431Hf8.LJ.LIZ();
        this.LJIIL = (C2366841HeB) abstractC2367101HebLIZ3;
        abstractC2367101HebLIZ3.LIZ(this);
        abstractC2366631Hdq.LIZJ(abstractC2367101HebLIZ3);
        AbstractC2367101Heb<PointF, PointF> abstractC2367101HebLIZ4 = c2367431Hf8.LJFF.LIZ();
        this.LJIILIIL = (C2366841HeB) abstractC2367101HebLIZ4;
        abstractC2367101HebLIZ4.LIZ(this);
        abstractC2366631Hdq.LIZJ(abstractC2367101HebLIZ4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2366551Hdi
    public final void draw(Canvas canvas, Matrix matrix, int i) {
        RadialGradient radialGradient;
        this.LJFF.reset();
        for (int i2 = 0; i2 < ((ArrayList) this.LJIIIIZZ).size(); i2++) {
            this.LJFF.addPath(((InterfaceC2366351HdO) ((ArrayList) this.LJIIIIZZ).get(i2)).getPath(), matrix);
        }
        this.LJFF.computeBounds(this.LJII, false);
        if (this.LJIIIZ == GradientType.Linear) {
            long jLIZJ = LIZJ();
            radialGradient = this.LIZJ.get(jLIZJ);
            if (radialGradient == null) {
                PointF pointFLJ = this.LJIIL.LJ();
                PointF pointFLJ2 = this.LJIILIIL.LJ();
                C2367601HfP c2367601HfPLJ = LJ();
                radialGradient = new LinearGradient(pointFLJ.x, pointFLJ.y, pointFLJ2.x, pointFLJ2.y, c2367601HfPLJ.LIZIZ, c2367601HfPLJ.LIZ, Shader.TileMode.CLAMP);
                this.LIZJ.put(jLIZJ, radialGradient);
            }
        } else {
            long jLIZJ2 = LIZJ();
            radialGradient = this.LIZLLL.get(jLIZJ2);
            if (radialGradient == null) {
                PointF pointFLJ3 = this.LJIIL.LJ();
                PointF pointFLJ4 = this.LJIILIIL.LJ();
                C2367601HfP c2367601HfPLJ2 = LJ();
                int[] iArr = c2367601HfPLJ2.LIZIZ;
                float[] fArr = c2367601HfPLJ2.LIZ;
                radialGradient = new RadialGradient(pointFLJ3.x, pointFLJ3.y, (float) Math.hypot(pointFLJ4.x - r10, pointFLJ4.y - r11), iArr, fArr, Shader.TileMode.CLAMP);
                this.LIZLLL.put(jLIZJ2, radialGradient);
            }
        }
        this.LJ.set(matrix);
        radialGradient.setLocalMatrix(this.LJ);
        this.LJI.setShader(radialGradient);
        C2367171Hei c2367171Hei = this.LJIILJJIL;
        if (c2367171Hei != null) {
            this.LJI.setColorFilter((ColorFilter) c2367171Hei.LJ());
        }
        this.LJI.setAlpha(Math.max(0, Math.min(255, (int) ((((i / 255.0f) * LJ().intValue()) / 100.0f) * 255.0f))));
        canvas.drawPath(this.LJFF, this.LJI);
        C1900160zRD.LIZ();
    }

    @Override // X.InterfaceC2366301HdJ
    public final void LIZIZ(C2366641Hdr c2366641Hdr, int i, List<C2366641Hdr> list, C2366641Hdr c2366641Hdr2) {
        C2366531Hdg.LIZLLL(c2366641Hdr, i, list, c2366641Hdr2, this);
    }
}
