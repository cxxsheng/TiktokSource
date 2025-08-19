package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.bytedance.lottie.LottieDrawable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1Hdo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366611Hdo implements InterfaceC2366551Hdi, InterfaceC2366281HdH, InterfaceC2366311HdK {
    public final Path LIZ;
    public final Paint LIZIZ;
    public final AbstractC2366631Hdq LIZJ;
    public final String LIZLLL;
    public final List<InterfaceC2366351HdO> LJ;
    public final C2366851HeC LJFF;
    public final C2366821He9 LJI;
    public C2367171Hei LJII;
    public final LottieDrawable LJIIIIZZ;

    @Override // X.InterfaceC2366391HdS
    public final String getName() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC2366281HdH
    public final void onValueChanged() {
        this.LJIIIIZZ.invalidateSelf();
    }

    @Override // X.InterfaceC2366391HdS
    public final void setContents(List<InterfaceC2366391HdS> list, List<InterfaceC2366391HdS> list2) {
        for (int i = 0; i < list2.size(); i++) {
            InterfaceC2366391HdS interfaceC2366391HdS = list2.get(i);
            if (interfaceC2366391HdS instanceof InterfaceC2366351HdO) {
                ((ArrayList) this.LJ).add(interfaceC2366391HdS);
            }
        }
    }

    @Override // X.InterfaceC2366301HdJ
    public final <T> void LIZ(T t2, C2367701HfZ<T> c2367701HfZ) {
        if (t2 == InterfaceC2366421HdV.LIZ) {
            LJIIIIZZ(c2367701HfZ);
            return;
        }
        if (t2 == InterfaceC2366421HdV.LIZLLL) {
            LJIIIIZZ(c2367701HfZ);
            return;
        }
        if (t2 != InterfaceC2366421HdV.LJJ) {
            return;
        }
        if (c2367701HfZ == null) {
            this.LJII = null;
            return;
        }
        C2367171Hei c2367171Hei = new C2367171Hei(c2367701HfZ);
        this.LJII = c2367171Hei;
        c2367171Hei.LIZ(this);
        this.LIZJ.LIZJ(this.LJII);
    }

    @Override // X.InterfaceC2366551Hdi
    public final void getBounds(RectF rectF, Matrix matrix) {
        this.LIZ.reset();
        for (int i = 0; i < ((ArrayList) this.LJ).size(); i++) {
            this.LIZ.addPath(((InterfaceC2366351HdO) ((ArrayList) this.LJ).get(i)).getPath(), matrix);
        }
        this.LIZ.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    public C2366611Hdo(LottieDrawable lottieDrawable, AbstractC2366631Hdq abstractC2366631Hdq, C2366141Hd3 c2366141Hd3) {
        Path path = new Path();
        this.LIZ = path;
        this.LIZIZ = new Paint(1);
        this.LJ = new ArrayList();
        this.LIZJ = abstractC2366631Hdq;
        this.LIZLLL = c2366141Hd3.LIZJ;
        this.LJIIIIZZ = lottieDrawable;
        if (c2366141Hd3.LIZLLL != null && c2366141Hd3.LJ != null) {
            path.setFillType(c2366141Hd3.LIZIZ);
            AbstractC2367101Heb<Integer, Integer> abstractC2367101HebLIZ = c2366141Hd3.LIZLLL.LIZ();
            this.LJFF = (C2366851HeC) abstractC2367101HebLIZ;
            abstractC2367101HebLIZ.LIZ(this);
            abstractC2366631Hdq.LIZJ(abstractC2367101HebLIZ);
            AbstractC2367101Heb<Integer, Integer> abstractC2367101HebLIZ2 = c2366141Hd3.LJ.LIZ();
            this.LJI = (C2366821He9) abstractC2367101HebLIZ2;
            abstractC2367101HebLIZ2.LIZ(this);
            abstractC2366631Hdq.LIZJ(abstractC2367101HebLIZ2);
            return;
        }
        this.LJFF = null;
        this.LJI = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2366551Hdi
    public final void draw(Canvas canvas, Matrix matrix, int i) {
        this.LIZIZ.setColor(LJ().intValue());
        Paint paint = this.LIZIZ;
        int iMin = Math.min(255, (int) ((((i / 255.0f) * LJ().intValue()) / 100.0f) * 255.0f));
        paint.setAlpha(Math.max(0, iMin));
        C2367171Hei c2367171Hei = this.LJII;
        if (c2367171Hei != null) {
            this.LIZIZ.setColorFilter((ColorFilter) c2367171Hei.LJ());
        }
        this.LIZ.reset();
        for (int i2 = 0; i2 < ((ArrayList) this.LJ).size(); i2++) {
            this.LIZ.addPath(((InterfaceC2366351HdO) ((ArrayList) this.LJ).get(i2)).getPath(), matrix);
        }
        canvas.drawPath(this.LIZ, this.LIZIZ);
        C1900160zRD.LIZ();
    }

    @Override // X.InterfaceC2366301HdJ
    public final void LIZIZ(C2366641Hdr c2366641Hdr, int i, List<C2366641Hdr> list, C2366641Hdr c2366641Hdr2) {
        C2366531Hdg.LIZLLL(c2366641Hdr, i, list, c2366641Hdr2, this);
    }
}
