package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.core.view.ViewCompat;
import com.lynx.component.svg.parser.PreserveAspectRatio;
import com.lynx.component.svg.parser.SVG;
import com.lynx.tasm.base.LLog;
import com.xiaomi.clientreport.data.Config;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;

/* renamed from: X.1HhJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2368781HhJ {
    public final Canvas LIZ;
    public final float LIZIZ;
    public final C1904790zYg LIZJ;
    public SVG LIZLLL;
    public C2368811HhM LJ;
    public Stack<C2368811HhM> LJFF;
    public Stack<InterfaceC2369061Hhl> LJI;
    public Stack<Matrix> LJII;

    public final boolean LJIIIIZZ() {
        Boolean bool = this.LJ.LIZ.q;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final void LJJIJ() {
        this.LIZ.restore();
        this.LJ = this.LJFF.pop();
    }

    public final boolean LJJIL() {
        Boolean bool = this.LJ.LIZ.r;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final Path.FillType LJIILLIIL() {
        SVG.Style.FillRule fillRule = this.LJ.LIZ.v;
        if (fillRule != null && fillRule == SVG.Style.FillRule.EvenOdd) {
            return Path.FillType.EVEN_ODD;
        }
        return Path.FillType.WINDING;
    }

    public final void LJJIJIIJI() {
        this.LIZ.save();
        this.LJFF.push(this.LJ);
        this.LJ = new C2368811HhM(this.LJ);
    }

    public final void LJJIJLIJ() {
        int iLJFF;
        SVG.Style style = this.LJ.LIZ;
        AbstractC2347881Goh abstractC2347881Goh = style.y;
        if (abstractC2347881Goh instanceof C2347911Gok) {
            iLJFF = ((C2347911Gok) abstractC2347881Goh).a;
        } else if (!(abstractC2347881Goh instanceof C2347901Goj)) {
            return;
        } else {
            iLJFF = style.n.a;
        }
        Float f = style.z;
        if (f != null) {
            iLJFF = LJFF(f.floatValue(), iLJFF);
        }
        this.LIZ.drawColor(iLJFF);
    }

    public final boolean LJJI() {
        int i = 0;
        if (this.LJ.LIZ.f8284m.floatValue() >= 1.0f) {
            return false;
        }
        Canvas canvas = this.LIZ;
        int iFloatValue = (int) (this.LJ.LIZ.f8284m.floatValue() * 256.0f);
        if (iFloatValue >= 0) {
            i = 255;
            if (iFloatValue <= 255) {
                i = iFloatValue;
            }
        }
        canvas.saveLayerAlpha(null, i, 31);
        this.LJFF.push(this.LJ);
        this.LJ = new C2368811HhM(this.LJ);
        return true;
    }

    public static C2338591GZi LIZIZ(Path path) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        return new C2338591GZi(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    public static Path LJIJJ(C2369001Hhf c2369001Hhf) {
        Path path = new Path();
        float[] fArr = c2369001Hhf.LJIIIIZZ;
        path.moveTo(fArr[0], fArr[1]);
        int i = 2;
        while (true) {
            float[] fArr2 = c2369001Hhf.LJIIIIZZ;
            if (i >= fArr2.length) {
                break;
            }
            path.lineTo(fArr2[i], fArr2[i + 1]);
            i += 2;
        }
        if (c2369001Hhf instanceof C2369111Hhq) {
            path.close();
        }
        if (c2369001Hhf.LJI == null) {
            c2369001Hhf.LJI = LIZIZ(path);
        }
        return path;
    }

    public final void LJ(AbstractC2369081Hhn abstractC2369081Hhn) {
        AbstractC2347881Goh abstractC2347881Goh = this.LJ.LIZ.b;
        if (abstractC2347881Goh instanceof C2347891Goi) {
            LJII(true, abstractC2369081Hhn.LJI, (C2347891Goi) abstractC2347881Goh);
        }
        AbstractC2347881Goh abstractC2347881Goh2 = this.LJ.LIZ.e;
        if (abstractC2347881Goh2 instanceof C2347891Goi) {
            LJII(false, abstractC2369081Hhn.LJI, (C2347891Goi) abstractC2347881Goh2);
        }
    }

    public final void LJJIII(InterfaceC2369061Hhl interfaceC2369061Hhl) {
        this.LJI.push(interfaceC2369061Hhl);
        this.LJII.push(this.LIZ.getMatrix());
        Iterator<C2369071Hhm> it = interfaceC2369061Hhl.getChildren().iterator();
        while (it.hasNext()) {
            LJJII(it.next());
        }
        this.LJI.pop();
        this.LJII.pop();
    }

    public final void LJIIJ(Path path) {
        C2368811HhM c2368811HhM = this.LJ;
        if (c2368811HhM.LIZ.A == SVG.Style.VectorEffect.NonScalingStroke) {
            Matrix matrix = this.LIZ.getMatrix();
            Path path2 = new Path();
            path.transform(matrix, path2);
            this.LIZ.setMatrix(new Matrix());
            Shader shader = this.LJ.LJ.getShader();
            Matrix matrix2 = new Matrix();
            if (shader != null) {
                shader.getLocalMatrix(matrix2);
                Matrix matrix3 = new Matrix(matrix2);
                matrix3.postConcat(matrix);
                shader.setLocalMatrix(matrix3);
            }
            this.LIZ.drawPath(path2, this.LJ.LJ);
            this.LIZ.setMatrix(matrix);
            if (shader != null) {
                shader.setLocalMatrix(matrix2);
                return;
            }
            return;
        }
        this.LIZ.drawPath(path, c2368811HhM.LJ);
    }

    public final Path LJIJ(C2368971Hhc c2368971Hhc) {
        float fLJFF;
        C2368801HhL c2368801HhL = c2368971Hhc.LJIIIIZZ;
        float fLJII = 0.0f;
        if (c2368801HhL != null) {
            fLJFF = c2368801HhL.LJFF(this);
        } else {
            fLJFF = 0.0f;
        }
        C2368801HhL c2368801HhL2 = c2368971Hhc.LJIIIZ;
        if (c2368801HhL2 != null) {
            fLJII = c2368801HhL2.LJII(this);
        }
        float fLIZIZ = c2368971Hhc.LJIIJ.LIZIZ(this);
        float f = fLJFF - fLIZIZ;
        float f2 = fLJII - fLIZIZ;
        float f3 = fLJFF + fLIZIZ;
        float f4 = fLJII + fLIZIZ;
        if (c2368971Hhc.LJI == null) {
            float f5 = 2.0f * fLIZIZ;
            c2368971Hhc.LJI = new C2338591GZi(f, f2, f5, f5);
        }
        float f6 = 0.5522848f * fLIZIZ;
        Path path = new Path();
        path.moveTo(f3, fLJII);
        float f7 = fLJII + f6;
        float f8 = fLJFF + f6;
        path.cubicTo(f3, f7, f8, f4, fLJFF, f4);
        float f9 = fLJFF - f6;
        path.cubicTo(f9, f4, f, f7, f, fLJII);
        float f10 = fLJII - f6;
        path.cubicTo(f, f10, f9, f2, fLJFF, f2);
        path.cubicTo(f8, f2, f3, f10, f3, fLJII);
        path.close();
        return path;
    }

    public final Path LJIJI(C2368931HhY c2368931HhY) {
        float fLJFF;
        C2368801HhL c2368801HhL = c2368931HhY.LJIIIIZZ;
        float fLJII = 0.0f;
        if (c2368801HhL != null) {
            fLJFF = c2368801HhL.LJFF(this);
        } else {
            fLJFF = 0.0f;
        }
        C2368801HhL c2368801HhL2 = c2368931HhY.LJIIIZ;
        if (c2368801HhL2 != null) {
            fLJII = c2368801HhL2.LJII(this);
        }
        float fLJFF2 = c2368931HhY.LJIIJ.LJFF(this);
        float fLJII2 = c2368931HhY.LJIIJJI.LJII(this);
        float f = fLJFF - fLJFF2;
        float f2 = fLJII - fLJII2;
        float f3 = fLJFF + fLJFF2;
        float f4 = fLJII + fLJII2;
        if (c2368931HhY.LJI == null) {
            c2368931HhY.LJI = new C2338591GZi(f, f2, fLJFF2 * 2.0f, 2.0f * fLJII2);
        }
        float f5 = fLJFF2 * 0.5522848f;
        float f6 = 0.5522848f * fLJII2;
        Path path = new Path();
        path.moveTo(fLJFF, f2);
        float f7 = fLJFF + f5;
        float f8 = fLJII - f6;
        path.cubicTo(f7, f2, f3, f8, f3, fLJII);
        float f9 = f6 + fLJII;
        path.cubicTo(f3, f9, f7, f4, fLJFF, f4);
        float f10 = fLJFF - f5;
        path.cubicTo(f10, f4, f, f9, f, fLJII);
        path.cubicTo(f, f8, f10, f2, fLJFF, f2);
        path.close();
        return path;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Path LJIJJLI(X.C2368911HhW r23) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2368781HhJ.LJIJJLI(X.1HhW):android.graphics.Path");
    }

    public final void LJJIJIIJIL(AbstractC2369081Hhn abstractC2369081Hhn) {
        if (abstractC2369081Hhn.LIZIZ == null || abstractC2369081Hhn.LJI == null) {
            return;
        }
        Matrix matrix = new Matrix();
        if (this.LJII.peek().invert(matrix)) {
            C2338591GZi c2338591GZi = abstractC2369081Hhn.LJI;
            float f = c2338591GZi.LIZ;
            float f2 = c2338591GZi.LIZIZ;
            float f3 = c2338591GZi.LIZJ + f;
            int i = 2;
            float f4 = f2 + c2338591GZi.LIZLLL;
            float[] fArr = {f, f2, f3, f2, f3, f4, f, f4};
            matrix.preConcat(this.LIZ.getMatrix());
            matrix.mapPoints(fArr);
            float f5 = fArr[0];
            float f6 = fArr[1];
            RectF rectF = new RectF(f5, f6, f5, f6);
            do {
                float f7 = fArr[i];
                if (f7 < rectF.left) {
                    rectF.left = f7;
                }
                if (f7 > rectF.right) {
                    rectF.right = f7;
                }
                float f8 = fArr[i + 1];
                if (f8 < rectF.top) {
                    rectF.top = f8;
                }
                if (f8 > rectF.bottom) {
                    rectF.bottom = f8;
                }
                i += 2;
            } while (i <= 6);
            AbstractC2369081Hhn abstractC2369081Hhn2 = (AbstractC2369081Hhn) this.LJI.peek();
            C2338591GZi c2338591GZi2 = abstractC2369081Hhn2.LJI;
            if (c2338591GZi2 == null) {
                float f9 = rectF.left;
                float f10 = rectF.top;
                abstractC2369081Hhn2.LJI = new C2338591GZi(f9, f10, rectF.right - f9, rectF.bottom - f10);
                return;
            }
            float f11 = rectF.left;
            float f12 = rectF.top;
            C2338591GZi c2338591GZi3 = new C2338591GZi(f11, f12, rectF.right - f11, rectF.bottom - f12);
            float f13 = c2338591GZi3.LIZ;
            if (f13 < c2338591GZi2.LIZ) {
                c2338591GZi2.LIZ = f13;
            }
            float f14 = c2338591GZi3.LIZIZ;
            if (f14 < c2338591GZi2.LIZIZ) {
                c2338591GZi2.LIZIZ = f14;
            }
            float f15 = c2338591GZi3.LIZ + c2338591GZi3.LIZJ;
            float f16 = c2338591GZi2.LIZ;
            if (f15 > c2338591GZi2.LIZJ + f16) {
                c2338591GZi2.LIZJ = f15 - f16;
            }
            float f17 = c2338591GZi3.LIZIZ + c2338591GZi3.LIZLLL;
            float f18 = c2338591GZi2.LIZIZ;
            if (f17 <= c2338591GZi2.LIZLLL + f18) {
                return;
            }
            c2338591GZi2.LIZLLL = f17 - f18;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x019d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(X.C2369071Hhm r10) {
        /*
            Method dump skipped, instructions count: 1233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2368781HhJ.LJJII(X.1Hhm):void");
    }

    public static void LJI(String str, Object... objArr) {
        LLog.d("SVGAndroidRenderer", String.format(str, objArr));
    }

    public static void LJIIJJI(String str, Object... objArr) {
        LLog.e("SVGAndroidRenderer", String.format(str, objArr));
    }

    public static boolean LJIIZILJ(SVG.Style style, long j) {
        if ((style.a & j) != 0) {
            return true;
        }
        return false;
    }

    public static int LJFF(float f, int i) {
        int i2 = 255;
        int iRound = Math.round(((i >> 24) & 255) * f);
        if (iRound < 0) {
            i2 = 0;
        } else if (iRound <= 255) {
            i2 = iRound;
        }
        return (i2 << 24) | (i & ViewCompat.MEASURED_SIZE_MASK);
    }

    public final void LIZLLL(AbstractC2369081Hhn abstractC2369081Hhn, C2338591GZi c2338591GZi) {
        Path pathLIZ;
        if (this.LJ.LIZ.u != null && (pathLIZ = LIZ(abstractC2369081Hhn, c2338591GZi)) != null) {
            this.LIZ.clipPath(pathLIZ);
        }
    }

    public static void LJIILIIL(C2368901HhV c2368901HhV, C2368901HhV c2368901HhV2) {
        if (c2368901HhV.LJIIJJI == null) {
            c2368901HhV.LJIIJJI = c2368901HhV2.LJIIJJI;
        }
        if (c2368901HhV.LJIIL == null) {
            c2368901HhV.LJIIL = c2368901HhV2.LJIIL;
        }
        if (c2368901HhV.LJIILIIL == null) {
            c2368901HhV.LJIILIIL = c2368901HhV2.LJIILIIL;
        }
        if (c2368901HhV.LJIILJJIL == null) {
            c2368901HhV.LJIILJJIL = c2368901HhV2.LJIILJJIL;
        }
        if (c2368901HhV.LJIILL == null) {
            c2368901HhV.LJIILL = c2368901HhV2.LJIILL;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [X.1Hhm] */
    public final void LJIILL(AbstractC2368961Hhb abstractC2368961Hhb, C2368811HhM c2368811HhM) {
        ArrayList arrayList = new ArrayList();
        AbstractC2368961Hhb abstractC2368961Hhb2 = abstractC2368961Hhb;
        while (true) {
            if (abstractC2368961Hhb2 instanceof AbstractC2368961Hhb) {
                arrayList.add(0, abstractC2368961Hhb2);
            }
            Object obj = abstractC2368961Hhb2.LIZIZ;
            if (obj == null) {
                break;
            } else {
                abstractC2368961Hhb2 = (C2369071Hhm) obj;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            LJJIJL(c2368811HhM, (AbstractC2368961Hhb) it.next());
        }
        C2368811HhM c2368811HhM2 = this.LJ;
        c2368811HhM.LJI = c2368811HhM2.LJI;
        c2368811HhM.LJFF = c2368811HhM2.LJFF;
    }

    public final void LJJIIJ(SVG svg, C2338581GZh c2338581GZh) {
        this.LIZLLL = svg;
        C2368981Hhd c2368981Hhd = svg.LIZ;
        if (c2368981Hhd == null) {
            LLog.w("SVGAndroidRenderer", String.format("Nothing to render. Document is empty.", new Object[0]));
            return;
        }
        C2338591GZi c2338591GZi = c2368981Hhd.LJIIIZ;
        PreserveAspectRatio preserveAspectRatio = c2368981Hhd.LJIIIIZZ;
        this.LJ = new C2368811HhM();
        this.LJFF = new Stack<>();
        LJJIJIL(this.LJ, SVG.Style.LIZ());
        C2368811HhM c2368811HhM = this.LJ;
        c2368811HhM.LJFF = null;
        this.LJFF.push(new C2368811HhM(c2368811HhM));
        this.LJII = new Stack<>();
        this.LJI = new Stack<>();
        Boolean bool = c2368981Hhd.LIZLLL;
        if (bool != null) {
            C2368811HhM c2368811HhM2 = this.LJ;
            bool.booleanValue();
            c2368811HhM2.getClass();
        }
        LJJIJIIJI();
        LJJIFFI(c2368981Hhd, new C2338591GZi(c2338581GZh.LIZ), c2338591GZi, preserveAspectRatio);
        LJJIJ();
    }

    public final void LJJIJL(C2368811HhM c2368811HhM, AbstractC2368961Hhb abstractC2368961Hhb) {
        boolean z;
        if (abstractC2368961Hhb.LIZIZ == null) {
            z = true;
        } else {
            z = false;
        }
        SVG.Style style = c2368811HhM.LIZ;
        Boolean bool = Boolean.TRUE;
        style.q = bool;
        if (!z) {
            bool = Boolean.FALSE;
        }
        style.o = bool;
        style.p = null;
        style.u = null;
        style.f8284m = Float.valueOf(1.0f);
        style.s = C2347911Gok.b;
        style.f8285t = Float.valueOf(1.0f);
        style.w = null;
        style.x = Float.valueOf(1.0f);
        style.y = null;
        style.z = Float.valueOf(1.0f);
        style.A = SVG.Style.VectorEffect.None;
        SVG.Style style2 = abstractC2368961Hhb.LJ;
        if (style2 != null) {
            LJJIJIL(c2368811HhM, style2);
        }
        SVG.Style style3 = abstractC2368961Hhb.LJFF;
        if (style3 != null) {
            LJJIJIL(c2368811HhM, style3);
        }
    }

    public static void LJIIL(AbstractC2368821HhN abstractC2368821HhN, String str) {
        AbstractC2368961Hhb abstractC2368961HhbLJFF = abstractC2368821HhN.LIZ.LJFF(str);
        if (abstractC2368961HhbLJFF == null) {
            LLog.w("SVGAndroidRenderer", String.format("Gradient reference '%s' not found", str));
            return;
        }
        if (!(abstractC2368961HhbLJFF instanceof AbstractC2368821HhN)) {
            LJIIJJI("Gradient href attributes must point to other gradient elements", new Object[0]);
            return;
        }
        if (abstractC2368961HhbLJFF == abstractC2368821HhN) {
            LJIIJJI("Circular reference in gradient href attribute '%s'", str);
            return;
        }
        AbstractC2368821HhN abstractC2368821HhN2 = (AbstractC2368821HhN) abstractC2368961HhbLJFF;
        if (abstractC2368821HhN.LJII == null) {
            abstractC2368821HhN.LJII = abstractC2368821HhN2.LJII;
        }
        if (abstractC2368821HhN.LJIIIIZZ == null) {
            abstractC2368821HhN.LJIIIIZZ = abstractC2368821HhN2.LJIIIIZZ;
        }
        if (abstractC2368821HhN.LJIIIZ == null) {
            abstractC2368821HhN.LJIIIZ = abstractC2368821HhN2.LJIIIZ;
        }
        if (abstractC2368821HhN.LJI.isEmpty()) {
            abstractC2368821HhN.LJI = abstractC2368821HhN2.LJI;
        }
        try {
            if (abstractC2368821HhN instanceof C2368921HhX) {
                C2368921HhX c2368921HhX = (C2368921HhX) abstractC2368821HhN;
                C2368921HhX c2368921HhX2 = (C2368921HhX) abstractC2368961HhbLJFF;
                if (c2368921HhX.LJIIJJI == null) {
                    c2368921HhX.LJIIJJI = c2368921HhX2.LJIIJJI;
                }
                if (c2368921HhX.LJIIL == null) {
                    c2368921HhX.LJIIL = c2368921HhX2.LJIIL;
                }
                if (c2368921HhX.LJIILIIL == null) {
                    c2368921HhX.LJIILIIL = c2368921HhX2.LJIILIIL;
                }
                if (c2368921HhX.LJIILJJIL == null) {
                    c2368921HhX.LJIILJJIL = c2368921HhX2.LJIILJJIL;
                }
            } else {
                LJIILIIL((C2368901HhV) abstractC2368821HhN, (C2368901HhV) abstractC2368961HhbLJFF);
            }
        } catch (ClassCastException unused) {
        }
        String str2 = abstractC2368821HhN2.LJIIJ;
        if (str2 != null) {
            LJIIL(abstractC2368821HhN, str2);
        }
    }

    public static void LJIILJJIL(C2368841HhP c2368841HhP, String str) {
        AbstractC2368961Hhb abstractC2368961HhbLJFF = c2368841HhP.LIZ.LJFF(str);
        if (abstractC2368961HhbLJFF == null) {
            LLog.w("SVGAndroidRenderer", String.format("Pattern reference '%s' not found", str));
            return;
        }
        if (!(abstractC2368961HhbLJFF instanceof C2368841HhP)) {
            LJIIJJI("Pattern href attributes must point to other pattern elements", new Object[0]);
            return;
        }
        if (abstractC2368961HhbLJFF == c2368841HhP) {
            LJIIJJI("Circular reference in pattern href attribute '%s'", str);
            return;
        }
        C2368841HhP c2368841HhP2 = (C2368841HhP) abstractC2368961HhbLJFF;
        if (c2368841HhP.LJIIJ == null) {
            c2368841HhP.LJIIJ = c2368841HhP2.LJIIJ;
        }
        if (c2368841HhP.LJIIJJI == null) {
            c2368841HhP.LJIIJJI = c2368841HhP2.LJIIJJI;
        }
        if (c2368841HhP.LJIIL == null) {
            c2368841HhP.LJIIL = c2368841HhP2.LJIIL;
        }
        if (c2368841HhP.LJIILIIL == null) {
            c2368841HhP.LJIILIIL = c2368841HhP2.LJIILIIL;
        }
        if (c2368841HhP.LJIILJJIL == null) {
            c2368841HhP.LJIILJJIL = c2368841HhP2.LJIILJJIL;
        }
        if (c2368841HhP.LJIILL == null) {
            c2368841HhP.LJIILL = c2368841HhP2.LJIILL;
        }
        if (c2368841HhP.LJIILLIIL == null) {
            c2368841HhP.LJIILLIIL = c2368841HhP2.LJIILLIIL;
        }
        if (c2368841HhP.LJII.isEmpty()) {
            c2368841HhP.LJII = c2368841HhP2.LJII;
        }
        if (c2368841HhP.LJIIIZ == null) {
            c2368841HhP.LJIIIZ = c2368841HhP2.LJIIIZ;
        }
        if (c2368841HhP.LJIIIIZZ == null) {
            c2368841HhP.LJIIIIZZ = c2368841HhP2.LJIIIIZZ;
        }
        String str2 = c2368841HhP2.LJIIZILJ;
        if (str2 != null) {
            LJIILJJIL(c2368841HhP, str2);
        }
    }

    public final Path LIZ(AbstractC2369081Hhn abstractC2369081Hhn, C2338591GZi c2338591GZi) {
        Path pathLJJ;
        AbstractC2368961Hhb abstractC2368961HhbLJFF = abstractC2369081Hhn.LIZ.LJFF(this.LJ.LIZ.u);
        boolean z = false;
        if (abstractC2368961HhbLJFF == null) {
            LJIIJJI("ClipPath reference '%s' not found", this.LJ.LIZ.u);
            return null;
        }
        C2369051Hhk c2369051Hhk = (C2369051Hhk) abstractC2368961HhbLJFF;
        this.LJFF.push(this.LJ);
        C2368811HhM c2368811HhM = new C2368811HhM();
        LJJIJIL(c2368811HhM, SVG.Style.LIZ());
        LJIILL(c2369051Hhk, c2368811HhM);
        this.LJ = c2368811HhM;
        Boolean bool = c2369051Hhk.LJIIIZ;
        if (bool == null || bool.booleanValue()) {
            z = true;
        }
        Matrix matrix = new Matrix();
        if (!z) {
            matrix.preTranslate(c2338591GZi.LIZ, c2338591GZi.LIZIZ);
            matrix.preScale(c2338591GZi.LIZJ, c2338591GZi.LIZLLL);
        }
        Matrix matrix2 = c2369051Hhk.LJIIIIZZ;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        Path path = new Path();
        for (C2369071Hhm c2369071Hhm : c2369051Hhk.LJII) {
            if ((c2369071Hhm instanceof AbstractC2369081Hhn) && (pathLJJ = LJJ((AbstractC2369081Hhn) c2369071Hhm, true)) != null) {
                path.op(pathLJJ, Path.Op.UNION);
            }
        }
        if (this.LJ.LIZ.u != null) {
            if (c2369051Hhk.LJI == null) {
                c2369051Hhk.LJI = LIZIZ(path);
            }
            Path pathLIZ = LIZ(c2369051Hhk, c2369051Hhk.LJI);
            if (pathLIZ != null) {
                path.op(pathLIZ, Path.Op.INTERSECT);
            }
        }
        path.transform(matrix);
        this.LJ = this.LJFF.pop();
        return path;
    }

    public final Path LJJ(AbstractC2369081Hhn abstractC2369081Hhn, boolean z) {
        Path pathLJIJJ;
        Path pathLIZ;
        this.LJFF.push(this.LJ);
        C2368811HhM c2368811HhM = new C2368811HhM(this.LJ);
        this.LJ = c2368811HhM;
        LJJIJL(c2368811HhM, abstractC2369081Hhn);
        if (LJIIIIZZ() && LJJIL()) {
            if (abstractC2369081Hhn instanceof C2368951Hha) {
                if (!z) {
                    LJIIJJI("<use> elements inside a <clipPath> cannot reference another <use>", new Object[0]);
                }
                C2368951Hha c2368951Hha = (C2368951Hha) abstractC2369081Hhn;
                AbstractC2368961Hhb abstractC2368961HhbLJFF = abstractC2369081Hhn.LIZ.LJFF(c2368951Hha.LJIIIZ);
                if (abstractC2368961HhbLJFF == null) {
                    LJIIJJI("Use reference '%s' not found", c2368951Hha.LJIIIZ);
                    this.LJ = this.LJFF.pop();
                    return null;
                }
                if (!(abstractC2368961HhbLJFF instanceof AbstractC2369081Hhn)) {
                    this.LJ = this.LJFF.pop();
                    return null;
                }
                pathLJIJJ = LJJ((AbstractC2369081Hhn) abstractC2368961HhbLJFF, false);
                if (pathLJIJJ == null) {
                    return null;
                }
                if (c2368951Hha.LJI == null) {
                    c2368951Hha.LJI = LIZIZ(pathLJIJJ);
                }
                Matrix matrix = c2368951Hha.LJIIIIZZ;
                if (matrix != null) {
                    pathLJIJJ.transform(matrix);
                }
            } else {
                if (abstractC2369081Hhn instanceof AbstractC2368991Hhe) {
                    AbstractC2368991Hhe abstractC2368991Hhe = (AbstractC2368991Hhe) abstractC2369081Hhn;
                    if (abstractC2369081Hhn instanceof C2369041Hhj) {
                        pathLJIJJ = new C2297061Eov(((C2369041Hhj) abstractC2369081Hhn).LJIIIIZZ).LIZ;
                        if (abstractC2369081Hhn.LJI == null) {
                            abstractC2369081Hhn.LJI = LIZIZ(pathLJIJJ);
                        }
                    } else if (abstractC2369081Hhn instanceof C2368911HhW) {
                        pathLJIJJ = LJIJJLI((C2368911HhW) abstractC2369081Hhn);
                    } else if (abstractC2369081Hhn instanceof C2368971Hhc) {
                        pathLJIJJ = LJIJ((C2368971Hhc) abstractC2369081Hhn);
                    } else if (abstractC2369081Hhn instanceof C2368931HhY) {
                        pathLJIJJ = LJIJI((C2368931HhY) abstractC2369081Hhn);
                    } else {
                        if (abstractC2369081Hhn instanceof C2369001Hhf) {
                            pathLJIJJ = LJIJJ((C2369001Hhf) abstractC2369081Hhn);
                        }
                        return null;
                    }
                    if (pathLJIJJ != null) {
                        if (abstractC2368991Hhe.LJI == null) {
                            abstractC2368991Hhe.LJI = LIZIZ(pathLJIJJ);
                        }
                        Matrix matrix2 = abstractC2368991Hhe.LJII;
                        if (matrix2 != null) {
                            pathLJIJJ.transform(matrix2);
                        }
                        pathLJIJJ.setFillType(LJIILLIIL());
                    }
                    return null;
                }
                LJIIJJI("Invalid %s element found in clipPath definition", abstractC2369081Hhn.LIZJ());
                return null;
            }
            if (this.LJ.LIZ.u != null && (pathLIZ = LIZ(abstractC2369081Hhn, abstractC2369081Hhn.LJI)) != null) {
                pathLJIJJ.op(pathLIZ, Path.Op.INTERSECT);
            }
            this.LJ = this.LJFF.pop();
            return pathLJIJJ;
        }
        this.LJ = this.LJFF.pop();
        return null;
    }

    public final void LJIIIZ(AbstractC2369081Hhn abstractC2369081Hhn, Path path) {
        boolean z;
        float fLIZJ;
        float fLIZJ2;
        float fLIZJ3;
        float fLIZJ4;
        float fLJFF;
        float fLJII;
        float fLJFF2;
        float fLJII2;
        boolean z2;
        AbstractC2347881Goh abstractC2347881Goh = this.LJ.LIZ.b;
        if (abstractC2347881Goh instanceof C2347891Goi) {
            AbstractC2368961Hhb abstractC2368961HhbLJFF = this.LIZLLL.LJFF(((C2347891Goi) abstractC2347881Goh).a);
            if (abstractC2368961HhbLJFF instanceof C2368841HhP) {
                C2368841HhP c2368841HhP = (C2368841HhP) abstractC2368961HhbLJFF;
                Boolean bool = c2368841HhP.LJIIJ;
                if (bool != null && bool.booleanValue()) {
                    z = true;
                } else {
                    z = false;
                }
                String str = c2368841HhP.LJIIZILJ;
                if (str != null) {
                    LJIILJJIL(c2368841HhP, str);
                }
                if (z) {
                    C2368801HhL c2368801HhL = c2368841HhP.LJIILIIL;
                    if (c2368801HhL != null) {
                        fLJFF = c2368801HhL.LJFF(this);
                    } else {
                        fLJFF = 0.0f;
                    }
                    C2368801HhL c2368801HhL2 = c2368841HhP.LJIILJJIL;
                    if (c2368801HhL2 != null) {
                        fLJII = c2368801HhL2.LJII(this);
                    } else {
                        fLJII = 0.0f;
                    }
                    C2368801HhL c2368801HhL3 = c2368841HhP.LJIILL;
                    if (c2368801HhL3 != null) {
                        fLJFF2 = c2368801HhL3.LJFF(this);
                    } else {
                        fLJFF2 = 0.0f;
                    }
                    C2368801HhL c2368801HhL4 = c2368841HhP.LJIILLIIL;
                    if (c2368801HhL4 != null) {
                        fLJII2 = c2368801HhL4.LJII(this);
                    } else {
                        fLJII2 = 0.0f;
                    }
                } else {
                    C2368801HhL c2368801HhL5 = c2368841HhP.LJIILIIL;
                    if (c2368801HhL5 != null) {
                        fLIZJ = c2368801HhL5.LIZJ(this);
                    } else {
                        fLIZJ = 0.0f;
                    }
                    C2368801HhL c2368801HhL6 = c2368841HhP.LJIILJJIL;
                    if (c2368801HhL6 != null) {
                        fLIZJ2 = c2368801HhL6.LIZJ(this);
                    } else {
                        fLIZJ2 = 0.0f;
                    }
                    C2368801HhL c2368801HhL7 = c2368841HhP.LJIILL;
                    if (c2368801HhL7 != null) {
                        fLIZJ3 = c2368801HhL7.LIZJ(this);
                    } else {
                        fLIZJ3 = 0.0f;
                    }
                    C2368801HhL c2368801HhL8 = c2368841HhP.LJIILLIIL;
                    if (c2368801HhL8 != null) {
                        fLIZJ4 = c2368801HhL8.LIZJ(this);
                    } else {
                        fLIZJ4 = 0.0f;
                    }
                    C2338591GZi c2338591GZi = abstractC2369081Hhn.LJI;
                    float f = c2338591GZi.LIZ;
                    float f2 = c2338591GZi.LIZJ;
                    fLJFF = (fLIZJ * f2) + f;
                    float f3 = c2338591GZi.LIZIZ;
                    float f4 = c2338591GZi.LIZLLL;
                    fLJII = (fLIZJ2 * f4) + f3;
                    fLJFF2 = fLIZJ3 * f2;
                    fLJII2 = fLIZJ4 * f4;
                }
                if (fLJFF2 != 0.0f && fLJII2 != 0.0f) {
                    PreserveAspectRatio preserveAspectRatio = c2368841HhP.LJIIIIZZ;
                    if (preserveAspectRatio == null) {
                        preserveAspectRatio = PreserveAspectRatio.LIZLLL;
                    }
                    LJJIJIIJI();
                    this.LIZ.clipPath(path);
                    C2368811HhM c2368811HhM = new C2368811HhM();
                    LJJIJIL(c2368811HhM, SVG.Style.LIZ());
                    c2368811HhM.LIZ.o = Boolean.FALSE;
                    LJIILL(c2368841HhP, c2368811HhM);
                    this.LJ = c2368811HhM;
                    C2338591GZi c2338591GZi2 = abstractC2369081Hhn.LJI;
                    Matrix matrix = c2368841HhP.LJIIL;
                    if (matrix != null) {
                        this.LIZ.concat(matrix);
                        Matrix matrix2 = new Matrix();
                        if (c2368841HhP.LJIIL.invert(matrix2)) {
                            C2338591GZi c2338591GZi3 = abstractC2369081Hhn.LJI;
                            float f5 = c2338591GZi3.LIZ;
                            float f6 = c2338591GZi3.LIZIZ;
                            float f7 = c2338591GZi3.LIZJ + f5;
                            float f8 = f6 + c2338591GZi3.LIZLLL;
                            float[] fArr = {f5, f6, f7, f6, f7, f8, f5, f8};
                            matrix2.mapPoints(fArr);
                            float f9 = fArr[0];
                            float f10 = fArr[1];
                            RectF rectF = new RectF(f9, f10, f9, f10);
                            int i = 2;
                            do {
                                float f11 = fArr[i];
                                if (f11 < rectF.left) {
                                    rectF.left = f11;
                                }
                                if (f11 > rectF.right) {
                                    rectF.right = f11;
                                }
                                float f12 = fArr[i + 1];
                                if (f12 < rectF.top) {
                                    rectF.top = f12;
                                }
                                if (f12 > rectF.bottom) {
                                    rectF.bottom = f12;
                                }
                                i += 2;
                            } while (i <= 6);
                            float f13 = rectF.left;
                            float f14 = rectF.top;
                            c2338591GZi2 = new C2338591GZi(f13, f14, rectF.right - f13, rectF.bottom - f14);
                        }
                    }
                    float fFloor = fLJFF + (((float) Math.floor((c2338591GZi2.LIZ - fLJFF) / fLJFF2)) * fLJFF2);
                    float f15 = c2338591GZi2.LIZ + c2338591GZi2.LIZJ;
                    float f16 = c2338591GZi2.LIZIZ + c2338591GZi2.LIZLLL;
                    C2338591GZi c2338591GZi4 = new C2338591GZi(0.0f, 0.0f, fLJFF2, fLJII2);
                    boolean zLJJI = LJJI();
                    for (float fFloor2 = fLJII + (((float) Math.floor((c2338591GZi2.LIZIZ - fLJII) / fLJII2)) * fLJII2); fFloor2 < f16; fFloor2 += fLJII2) {
                        for (float f17 = fFloor; f17 < f15; f17 += fLJFF2) {
                            c2338591GZi4.LIZ = f17;
                            c2338591GZi4.LIZIZ = fFloor2;
                            LJJIJIIJI();
                            if (!this.LJ.LIZ.o.booleanValue()) {
                                LJJIIZ(c2338591GZi4.LIZ, c2338591GZi4.LIZIZ, c2338591GZi4.LIZJ, c2338591GZi4.LIZLLL);
                            }
                            C2338591GZi c2338591GZi5 = c2368841HhP.LJIIIZ;
                            if (c2338591GZi5 != null) {
                                this.LIZ.concat(LIZJ(c2338591GZi4, c2338591GZi5, preserveAspectRatio));
                            } else {
                                Boolean bool2 = c2368841HhP.LJIIJJI;
                                if (bool2 != null && !bool2.booleanValue()) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                this.LIZ.translate(f17, fFloor2);
                                if (!z2) {
                                    Canvas canvas = this.LIZ;
                                    C2338591GZi c2338591GZi6 = abstractC2369081Hhn.LJI;
                                    canvas.scale(c2338591GZi6.LIZJ, c2338591GZi6.LIZLLL);
                                }
                            }
                            Iterator<C2369071Hhm> it = c2368841HhP.LJII.iterator();
                            while (it.hasNext()) {
                                LJJII(it.next());
                            }
                            LJJIJ();
                        }
                    }
                    if (zLJJI) {
                        LJJIJ();
                    }
                    LJJIJ();
                    return;
                }
                return;
            }
        }
        this.LIZ.drawPath(path, this.LJ.LIZLLL);
    }

    public final void LJJIJIL(C2368811HhM c2368811HhM, SVG.Style style) {
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        if (LJIIZILJ(style, 4096L)) {
            c2368811HhM.LIZ.n = style.n;
        }
        if (LJIIZILJ(style, 2048L)) {
            c2368811HhM.LIZ.f8284m = style.f8284m;
        }
        if (LJIIZILJ(style, 1L)) {
            c2368811HhM.LIZ.b = style.b;
            AbstractC2347881Goh abstractC2347881Goh = style.b;
            if (abstractC2347881Goh != null && abstractC2347881Goh != C2347911Gok.c) {
                z3 = true;
            } else {
                z3 = false;
            }
            c2368811HhM.LIZIZ = z3;
        }
        if (LJIIZILJ(style, 4L)) {
            c2368811HhM.LIZ.d = style.d;
        }
        if (LJIIZILJ(style, 6149L)) {
            LJJIIZI(c2368811HhM, true, c2368811HhM.LIZ.b);
        }
        if (LJIIZILJ(style, 2L)) {
            c2368811HhM.LIZ.c = style.c;
        }
        if (LJIIZILJ(style, 8L)) {
            c2368811HhM.LIZ.e = style.e;
            AbstractC2347881Goh abstractC2347881Goh2 = style.e;
            if (abstractC2347881Goh2 != null && abstractC2347881Goh2 != C2347911Gok.c) {
                z2 = true;
            } else {
                z2 = false;
            }
            c2368811HhM.LIZJ = z2;
        }
        if (LJIIZILJ(style, 16L)) {
            c2368811HhM.LIZ.f = style.f;
        }
        if (LJIIZILJ(style, 6168L)) {
            LJJIIZI(c2368811HhM, false, c2368811HhM.LIZ.e);
        }
        if (LJIIZILJ(style, 34359738368L)) {
            c2368811HhM.LIZ.A = style.A;
        }
        if (LJIIZILJ(style, 32L)) {
            SVG.Style style2 = c2368811HhM.LIZ;
            C2368801HhL c2368801HhL = style.g;
            style2.g = c2368801HhL;
            c2368811HhM.LJ.setStrokeWidth(c2368801HhL.LIZIZ(this));
            if (c2368811HhM.LIZJ && !style.g.LJIIIZ()) {
                z = true;
            } else {
                z = false;
            }
            c2368811HhM.LIZJ = z;
        }
        if (LJIIZILJ(style, 64L)) {
            c2368811HhM.LIZ.h = style.h;
            int i2 = C2368671Hh8.LIZIZ[style.h.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        c2368811HhM.LJ.setStrokeCap(Paint.Cap.SQUARE);
                    }
                } else {
                    c2368811HhM.LJ.setStrokeCap(Paint.Cap.ROUND);
                }
            } else {
                c2368811HhM.LJ.setStrokeCap(Paint.Cap.BUTT);
            }
        }
        if (LJIIZILJ(style, 128L)) {
            c2368811HhM.LIZ.i = style.i;
            int i3 = C2368671Hh8.LIZJ[style.i.ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 == 3) {
                        c2368811HhM.LJ.setStrokeJoin(Paint.Join.BEVEL);
                    }
                } else {
                    c2368811HhM.LJ.setStrokeJoin(Paint.Join.ROUND);
                }
            } else {
                c2368811HhM.LJ.setStrokeJoin(Paint.Join.MITER);
            }
        }
        if (LJIIZILJ(style, 256L)) {
            c2368811HhM.LIZ.j = style.j;
            c2368811HhM.LJ.setStrokeMiter(style.j.floatValue());
        }
        if (LJIIZILJ(style, 512L)) {
            c2368811HhM.LIZ.k = style.k;
        }
        if (LJIIZILJ(style, 1024L)) {
            c2368811HhM.LIZ.l = style.l;
        }
        if (LJIIZILJ(style, 1536L)) {
            C2368801HhL[] c2368801HhLArr = c2368811HhM.LIZ.k;
            if (c2368801HhLArr == null) {
                c2368811HhM.LJ.setPathEffect(null);
            } else {
                int length = c2368801HhLArr.length;
                if (length % 2 == 0) {
                    i = length;
                } else {
                    i = length * 2;
                }
                float[] fArr = new float[i];
                float f = 0.0f;
                for (int i4 = 0; i4 < i; i4++) {
                    float fLIZIZ = c2368811HhM.LIZ.k[i4 % length].LIZIZ(this);
                    fArr[i4] = fLIZIZ;
                    f += fLIZIZ;
                }
                if (f == 0.0f) {
                    c2368811HhM.LJ.setPathEffect(null);
                } else {
                    float fLIZIZ2 = c2368811HhM.LIZ.l.LIZIZ(this);
                    if (fLIZIZ2 < 0.0f) {
                        fLIZIZ2 = (fLIZIZ2 % f) + f;
                    }
                    c2368811HhM.LJ.setPathEffect(new DashPathEffect(fArr, fLIZIZ2));
                }
            }
        }
        if (LJIIZILJ(style, 524288L)) {
            c2368811HhM.LIZ.o = style.o;
        }
        if (LJIIZILJ(style, 16777216L)) {
            c2368811HhM.LIZ.q = style.q;
        }
        if (LJIIZILJ(style, 33554432L)) {
            c2368811HhM.LIZ.r = style.r;
        }
        if (LJIIZILJ(style, Config.DEFAULT_MAX_FILE_LENGTH)) {
            c2368811HhM.LIZ.p = style.p;
        }
        if (LJIIZILJ(style, 268435456L)) {
            c2368811HhM.LIZ.u = style.u;
        }
        if (LJIIZILJ(style, 536870912L)) {
            c2368811HhM.LIZ.v = style.v;
        }
        if (LJIIZILJ(style, 67108864L)) {
            c2368811HhM.LIZ.s = style.s;
        }
        if (LJIIZILJ(style, 134217728L)) {
            c2368811HhM.LIZ.f8285t = style.f8285t;
        }
        if (LJIIZILJ(style, 8589934592L)) {
            c2368811HhM.LIZ.y = style.y;
        }
        if (LJIIZILJ(style, 17179869184L)) {
            c2368811HhM.LIZ.z = style.z;
        }
        if (LJIIZILJ(style, 137438953472L)) {
            c2368811HhM.LIZ.B = style.B;
        }
    }

    public C2368781HhJ(Canvas canvas, float f, C1904790zYg c1904790zYg) {
        this.LIZ = canvas;
        this.LIZIZ = f;
        this.LIZJ = c1904790zYg;
    }

    public static void LJJIIZI(C2368811HhM c2368811HhM, boolean z, AbstractC2347881Goh abstractC2347881Goh) {
        Float f;
        int i;
        SVG.Style style = c2368811HhM.LIZ;
        if (z) {
            f = style.d;
        } else {
            f = style.f;
        }
        float fFloatValue = f.floatValue();
        if (abstractC2347881Goh instanceof C2347911Gok) {
            i = ((C2347911Gok) abstractC2347881Goh).a;
        } else if (!(abstractC2347881Goh instanceof C2347901Goj)) {
            return;
        } else {
            i = c2368811HhM.LIZ.n.a;
        }
        int iLJFF = LJFF(fFloatValue, i);
        if (z) {
            c2368811HhM.LIZLLL.setColor(iLJFF);
        } else {
            c2368811HhM.LJ.setColor(iLJFF);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0069, code lost:
    
        if (r6 != 8) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Matrix LIZJ(X.C2338591GZi r9, X.C2338591GZi r10, com.lynx.component.svg.parser.PreserveAspectRatio r11) {
        /*
            android.graphics.Matrix r5 = new android.graphics.Matrix
            r5.<init>()
            if (r11 == 0) goto L92
            com.lynx.component.svg.parser.PreserveAspectRatio$Alignment r0 = r11.LIZ
            if (r0 == 0) goto L92
            float r6 = r9.LIZJ
            float r0 = r10.LIZJ
            float r6 = r6 / r0
            float r2 = r9.LIZLLL
            float r0 = r10.LIZLLL
            float r2 = r2 / r0
            float r0 = r10.LIZ
            float r4 = -r0
            float r0 = r10.LIZIZ
            float r3 = -r0
            com.lynx.component.svg.parser.PreserveAspectRatio r0 = com.lynx.component.svg.parser.PreserveAspectRatio.LIZJ
            boolean r0 = r11.equals(r0)
            if (r0 == 0) goto L31
            float r1 = r9.LIZ
            float r0 = r9.LIZIZ
            r5.preTranslate(r1, r0)
            r5.preScale(r6, r2)
            r5.preTranslate(r4, r3)
            return r5
        L31:
            com.lynx.component.svg.parser.PreserveAspectRatio$Scale r1 = r11.LIZIZ
            com.lynx.component.svg.parser.PreserveAspectRatio$Scale r0 = com.lynx.component.svg.parser.PreserveAspectRatio.Scale.slice
            if (r1 != r0) goto L8d
            float r2 = java.lang.Math.max(r6, r2)
        L3b:
            float r8 = r9.LIZJ
            float r8 = r8 / r2
            float r1 = r9.LIZLLL
            float r1 = r1 / r2
            int[] r6 = X.C2368671Hh8.LIZ
            com.lynx.component.svg.parser.PreserveAspectRatio$Alignment r0 = r11.LIZ
            int r0 = r0.ordinal()
            r0 = r6[r0]
            r7 = 1073741824(0x40000000, float:2.0)
            switch(r0) {
                case 1: goto L87;
                case 2: goto L87;
                case 3: goto L87;
                case 4: goto L83;
                case 5: goto L83;
                case 6: goto L83;
                default: goto L50;
            }
        L50:
            com.lynx.component.svg.parser.PreserveAspectRatio$Alignment r0 = r11.LIZ
            int r0 = r0.ordinal()
            r6 = r6[r0]
            r0 = 2
            if (r6 == r0) goto L7d
            r0 = 3
            if (r6 == r0) goto L79
            r0 = 5
            if (r6 == r0) goto L7d
            r0 = 6
            if (r6 == r0) goto L79
            r0 = 7
            if (r6 == r0) goto L7d
            r0 = 8
            if (r6 == r0) goto L79
        L6b:
            float r1 = r9.LIZ
            float r0 = r9.LIZIZ
            r5.preTranslate(r1, r0)
            r5.preScale(r2, r2)
            r5.preTranslate(r4, r3)
            return r5
        L79:
            float r0 = r10.LIZLLL
            float r0 = r0 - r1
            goto L81
        L7d:
            float r0 = r10.LIZLLL
            float r0 = r0 - r1
            float r0 = r0 / r7
        L81:
            float r3 = r3 - r0
            goto L6b
        L83:
            float r0 = r10.LIZJ
            float r0 = r0 - r8
            goto L8b
        L87:
            float r0 = r10.LIZJ
            float r0 = r0 - r8
            float r0 = r0 / r7
        L8b:
            float r4 = r4 - r0
            goto L50
        L8d:
            float r2 = java.lang.Math.min(r6, r2)
            goto L3b
        L92:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2368781HhJ.LIZJ(X.1GZi, X.1GZi, com.lynx.component.svg.parser.PreserveAspectRatio):android.graphics.Matrix");
    }

    public final void LJJIIJZLJL(C2368861HhR c2368861HhR, PreserveAspectRatio preserveAspectRatio, Bitmap bitmap) {
        float fLJFF;
        float fLJII;
        int i = 0;
        if (bitmap == null) {
            LJIIJJI("Could not locate image '%s'", c2368861HhR.LJIIIZ);
            return;
        }
        C2338591GZi c2338591GZi = new C2338591GZi(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
        LJJIJL(this.LJ, c2368861HhR);
        if (!LJIIIIZZ() || !LJJIL()) {
            return;
        }
        Matrix matrix = c2368861HhR.LJIILJJIL;
        if (matrix != null) {
            this.LIZ.concat(matrix);
        }
        C2368801HhL c2368801HhL = c2368861HhR.LJIIJ;
        if (c2368801HhL != null) {
            fLJFF = c2368801HhL.LJFF(this);
        } else {
            fLJFF = 0.0f;
        }
        C2368801HhL c2368801HhL2 = c2368861HhR.LJIIJJI;
        if (c2368801HhL2 != null) {
            fLJII = c2368801HhL2.LJII(this);
        } else {
            fLJII = 0.0f;
        }
        float fLJFF2 = c2368861HhR.LJIIL.LJFF(this);
        float fLJFF3 = c2368861HhR.LJIILIIL.LJFF(this);
        C2368811HhM c2368811HhM = this.LJ;
        c2368811HhM.LJFF = new C2338591GZi(fLJFF, fLJII, fLJFF2, fLJFF3);
        if (!c2368811HhM.LIZ.o.booleanValue()) {
            C2338591GZi c2338591GZi2 = this.LJ.LJFF;
            LJJIIZ(c2338591GZi2.LIZ, c2338591GZi2.LIZIZ, c2338591GZi2.LIZJ, c2338591GZi2.LIZLLL);
        }
        c2368861HhR.LJI = this.LJ.LJFF;
        LJJIJIIJIL(c2368861HhR);
        LIZLLL(c2368861HhR, c2368861HhR.LJI);
        boolean zLJJI = LJJI();
        LJJIJLIJ();
        this.LIZ.save();
        this.LIZ.concat(LIZJ(this.LJ.LJFF, c2338591GZi, preserveAspectRatio));
        if (this.LJ.LIZ.B != SVG.Style.RenderQuality.optimizeSpeed) {
            i = 2;
        }
        this.LIZ.drawBitmap(bitmap, 0.0f, 0.0f, new Paint(i));
        this.LIZ.restore();
        if (zLJJI) {
            LJJIJ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0100 A[PHI: r5 r19 r20
      0x0100: PHI (r5v6 float) = (r5v4 float), (r5v11 float) binds: [B:71:0x00f0, B:44:0x0085] A[DONT_GENERATE, DONT_INLINE]
      0x0100: PHI (r19v10 float) = (r19v8 float), (r19v13 float) binds: [B:71:0x00f0, B:44:0x0085] A[DONT_GENERATE, DONT_INLINE]
      0x0100: PHI (r20v10 float) = (r20v8 float), (r20v13 float) binds: [B:71:0x00f0, B:44:0x0085] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(boolean r27, X.C2338591GZi r28, X.C2347891Goi r29) {
        /*
            Method dump skipped, instructions count: 944
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2368781HhJ.LJII(boolean, X.1GZi, X.1Goi):void");
    }

    public final C2338591GZi LJIL(C2368801HhL c2368801HhL, C2368801HhL c2368801HhL2, C2368801HhL c2368801HhL3, C2368801HhL c2368801HhL4) {
        float fLJFF;
        float fLJFF2;
        float fLJII;
        float fLJII2 = 0.0f;
        if (c2368801HhL != null) {
            fLJFF = c2368801HhL.LJFF(this);
        } else {
            fLJFF = 0.0f;
        }
        if (c2368801HhL2 != null) {
            fLJII2 = c2368801HhL2.LJII(this);
        }
        C2368811HhM c2368811HhM = this.LJ;
        C2338591GZi c2338591GZi = c2368811HhM.LJI;
        if (c2338591GZi == null) {
            c2338591GZi = c2368811HhM.LJFF;
        }
        if (c2368801HhL3 != null) {
            fLJFF2 = c2368801HhL3.LJFF(this);
        } else {
            fLJFF2 = c2338591GZi.LIZJ;
        }
        if (c2368801HhL4 != null) {
            fLJII = c2368801HhL4.LJII(this);
        } else {
            fLJII = c2338591GZi.LIZLLL;
        }
        return new C2338591GZi(fLJFF, fLJII2, fLJFF2, fLJII);
    }

    public final void LJJIIZ(float f, float f2, float f3, float f4) {
        float fLJFF = f3 + f;
        float fLJII = f4 + f2;
        C2369011Hhg c2369011Hhg = this.LJ.LIZ.p;
        if (c2369011Hhg != null) {
            f += c2369011Hhg.LIZLLL.LJFF(this);
            f2 += this.LJ.LIZ.p.LIZ.LJII(this);
            fLJFF -= this.LJ.LIZ.p.LIZIZ.LJFF(this);
            fLJII -= this.LJ.LIZ.p.LIZJ.LJII(this);
        }
        this.LIZ.clipRect(f, f2, fLJFF, fLJII);
    }

    public final void LJJIFFI(C2368981Hhd c2368981Hhd, C2338591GZi c2338591GZi, C2338591GZi c2338591GZi2, PreserveAspectRatio preserveAspectRatio) {
        LJI("Svg render", new Object[0]);
        if (c2338591GZi.LIZJ != 0.0f && c2338591GZi.LIZLLL != 0.0f) {
            if (preserveAspectRatio == null && (preserveAspectRatio = c2368981Hhd.LJIIIIZZ) == null) {
                preserveAspectRatio = new PreserveAspectRatio(PreserveAspectRatio.Alignment.none, PreserveAspectRatio.Scale.meet);
            }
            LJJIJL(this.LJ, c2368981Hhd);
            if (!LJIIIIZZ()) {
                return;
            }
            C2368811HhM c2368811HhM = this.LJ;
            c2368811HhM.LJFF = c2338591GZi;
            if (!c2368811HhM.LIZ.o.booleanValue()) {
                C2338591GZi c2338591GZi3 = this.LJ.LJFF;
                LJJIIZ(c2338591GZi3.LIZ, c2338591GZi3.LIZIZ, c2338591GZi3.LIZJ, c2338591GZi3.LIZLLL);
            }
            LIZLLL(c2368981Hhd, this.LJ.LJFF);
            if (c2338591GZi2 != null) {
                this.LIZ.concat(LIZJ(this.LJ.LJFF, c2338591GZi2, preserveAspectRatio));
                this.LJ.LJI = c2368981Hhd.LJIIIZ;
            } else {
                Canvas canvas = this.LIZ;
                C2338591GZi c2338591GZi4 = this.LJ.LJFF;
                canvas.translate(c2338591GZi4.LIZ, c2338591GZi4.LIZIZ);
            }
            boolean zLJJI = LJJI();
            LJJIJLIJ();
            LJJIII(c2368981Hhd);
            if (zLJJI) {
                LJJIJ();
            }
            LJJIJIIJIL(c2368981Hhd);
        }
    }
}
