package X;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import com.bytedance.lottie.LottieDrawable;
import com.bytedance.lottie.model.content.ShapeTrimPath;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1HeX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2367061HeX implements InterfaceC2366281HdH, InterfaceC2366311HdK, InterfaceC2366551Hdi {
    public final LottieDrawable LJ;
    public final AbstractC2366631Hdq LJFF;
    public final float[] LJII;
    public final Paint LJIIIIZZ;
    public final C2366831HeA LJIIIZ;
    public final C2366821He9 LJIIJ;
    public final List<AbstractC2367101Heb<?, Float>> LJIIJJI;
    public final C2366831HeA LJIIL;
    public C2367171Hei LJIILIIL;
    public final PathMeasure LIZ = new PathMeasure();
    public final Path LIZIZ = new Path();
    public final Path LIZJ = new Path();
    public final RectF LIZLLL = new RectF();
    public final List<C2367071HeY> LJI = new ArrayList();

    @Override // X.InterfaceC2366281HdH
    public final void onValueChanged() {
        this.LJ.invalidateSelf();
    }

    @Override // X.InterfaceC2366301HdJ
    public <T> void LIZ(T t2, C2367701HfZ<T> c2367701HfZ) {
        if (t2 == InterfaceC2366421HdV.LIZLLL) {
            LJIIIIZZ(c2367701HfZ);
            return;
        }
        if (t2 == InterfaceC2366421HdV.LJIIJ) {
            this.LJIIIZ.LJIIIIZZ(c2367701HfZ);
            return;
        }
        if (t2 != InterfaceC2366421HdV.LJJ) {
            return;
        }
        if (c2367701HfZ == null) {
            this.LJIILIIL = null;
            return;
        }
        C2367171Hei c2367171Hei = new C2367171Hei(c2367701HfZ);
        this.LJIILIIL = c2367171Hei;
        c2367171Hei.LIZ(this);
        this.LJFF.LIZJ(this.LJIILIIL);
    }

    @Override // X.InterfaceC2366551Hdi
    public final void getBounds(RectF rectF, Matrix matrix) {
        this.LIZIZ.reset();
        for (int i = 0; i < ((ArrayList) this.LJI).size(); i++) {
            C2367071HeY c2367071HeY = (C2367071HeY) ((ArrayList) this.LJI).get(i);
            for (int i2 = 0; i2 < ((ArrayList) c2367071HeY.LIZ).size(); i2++) {
                this.LIZIZ.addPath(((InterfaceC2366351HdO) ((ArrayList) c2367071HeY.LIZ).get(i2)).getPath(), matrix);
            }
        }
        this.LIZIZ.computeBounds(this.LIZLLL, false);
        float fFloatValue = this.LJIIIZ.LJ().floatValue();
        RectF rectF2 = this.LIZLLL;
        float f = fFloatValue / 2.0f;
        rectF2.set(rectF2.left - f, rectF2.top - f, rectF2.right + f, rectF2.bottom + f);
        rectF.set(this.LIZLLL);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        C1900160zRD.LIZ();
    }

    @Override // X.InterfaceC2366391HdS
    public final void setContents(List<InterfaceC2366391HdS> list, List<InterfaceC2366391HdS> list2) {
        ArrayList arrayList = (ArrayList) list;
        C2367071HeY c2367071HeY = null;
        C2366271HdG c2366271HdG = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            InterfaceC2366391HdS interfaceC2366391HdS = (InterfaceC2366391HdS) arrayList.get(size);
            if (interfaceC2366391HdS instanceof C2366271HdG) {
                C2366271HdG c2366271HdG2 = (C2366271HdG) interfaceC2366391HdS;
                if (c2366271HdG2.LIZIZ == ShapeTrimPath.Type.Individually) {
                    c2366271HdG = c2366271HdG2;
                }
            }
        }
        if (c2366271HdG != null) {
            c2366271HdG.LIZ(this);
        }
        int size2 = list2.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            InterfaceC2366391HdS interfaceC2366391HdS2 = list2.get(size2);
            if (interfaceC2366391HdS2 instanceof C2366271HdG) {
                C2366271HdG c2366271HdG3 = (C2366271HdG) interfaceC2366391HdS2;
                if (c2366271HdG3.LIZIZ == ShapeTrimPath.Type.Individually) {
                    if (c2367071HeY != null) {
                        ((ArrayList) this.LJI).add(c2367071HeY);
                    }
                    c2367071HeY = new C2367071HeY(c2366271HdG3);
                    c2366271HdG3.LIZ(this);
                }
            }
            if (interfaceC2366391HdS2 instanceof InterfaceC2366351HdO) {
                if (c2367071HeY == null) {
                    c2367071HeY = new C2367071HeY(c2366271HdG);
                }
                ((ArrayList) c2367071HeY.LIZ).add(interfaceC2366391HdS2);
            }
        }
        if (c2367071HeY != null) {
            ((ArrayList) this.LJI).add(c2367071HeY);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x015c  */
    @Override // X.InterfaceC2366551Hdi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void draw(android.graphics.Canvas r14, android.graphics.Matrix r15, int r16) {
        /*
            Method dump skipped, instructions count: 581
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC2367061HeX.draw(android.graphics.Canvas, android.graphics.Matrix, int):void");
    }

    @Override // X.InterfaceC2366301HdJ
    public final void LIZIZ(C2366641Hdr c2366641Hdr, int i, List<C2366641Hdr> list, C2366641Hdr c2366641Hdr2) {
        C2366531Hdg.LIZLLL(c2366641Hdr, i, list, c2366641Hdr2, this);
    }

    public AbstractC2367061HeX(LottieDrawable lottieDrawable, AbstractC2366631Hdq abstractC2366631Hdq, Paint.Cap cap, Paint.Join join, float f, C2366811He8 c2366811He8, C2366781He5 c2366781He5, List<C2366781He5> list, C2366781He5 c2366781He52) {
        Paint paint = new Paint(1);
        this.LJIIIIZZ = paint;
        this.LJ = lottieDrawable;
        this.LJFF = abstractC2366631Hdq;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(cap);
        paint.setStrokeJoin(join);
        paint.setStrokeMiter(f);
        this.LJIIJ = (C2366821He9) c2366811He8.LIZ();
        this.LJIIIZ = (C2366831HeA) c2366781He5.LIZ();
        if (c2366781He52 == null) {
            this.LJIIL = null;
        } else {
            this.LJIIL = (C2366831HeA) c2366781He52.LIZ();
        }
        this.LJIIJJI = new ArrayList(list.size());
        this.LJII = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            ((ArrayList) this.LJIIJJI).add(list.get(i).LIZ());
        }
        abstractC2366631Hdq.LIZJ(this.LJIIJ);
        abstractC2366631Hdq.LIZJ(this.LJIIIZ);
        for (int i2 = 0; i2 < ((ArrayList) this.LJIIJJI).size(); i2++) {
            abstractC2366631Hdq.LIZJ((AbstractC2367101Heb) ((ArrayList) this.LJIIJJI).get(i2));
        }
        C2366831HeA c2366831HeA = this.LJIIL;
        if (c2366831HeA != null) {
            abstractC2366631Hdq.LIZJ(c2366831HeA);
        }
        LIZ(this);
        this.LJIIIZ.LIZ(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            ((AbstractC2367101Heb) ((ArrayList) this.LJIIJJI).get(i3)).LIZ(this);
        }
        C2366831HeA c2366831HeA2 = this.LJIIL;
        if (c2366831HeA2 != null) {
            c2366831HeA2.LIZ(this);
        }
    }
}
