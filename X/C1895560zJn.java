package X;

import android.graphics.DashPathEffect;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import com.GlobalProxyLancet;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0zJn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1895560zJn {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public int LJI;
    public boolean LJII;
    public float LJIIIZ;
    public int LJIIJ;
    public DashPathEffect LJIIJJI;
    public RectF LJIIL;
    public float[] LJIILIIL;
    public Path LJIILJJIL;
    public boolean LJIILL;
    public RectF LJIILLIIL;
    public float[] LJIIZILJ;
    public Path LJIJ;
    public boolean LJIJI;
    public RectF LJIJJ;
    public float[] LJIJJLI;
    public Path LJIL;
    public boolean LJJ;
    public C1895580zJp LJJI;
    public Path LJJIFFI;
    public boolean LJJII;
    public RectF LJJIII;
    public float[] LJJIIJ;
    public int LJJIIJZLJL;
    public int LJJIIZ;
    public int LJFF = -1;
    public boolean LJIIIIZZ = true;

    public final C1895580zJp LIZ() {
        C1895580zJp c1895580zJp = this.LJJI;
        if (c1895580zJp == null) {
            C1895580zJp c1895580zJp2 = new C1895580zJp();
            this.LJJI = c1895580zJp2;
            return c1895580zJp2;
        }
        return c1895580zJp;
    }

    public final Path LIZIZ() {
        Path path = this.LJIL;
        if (path == null) {
            Path path2 = new Path();
            this.LJIL = path2;
            return path2;
        }
        return path;
    }

    public final void LIZJ(View view) {
        if (!this.LJJ && this.LJJIIJZLJL == view.getScrollX() && this.LJJIIZ == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view)) {
            return;
        }
        this.LJJIIJZLJL = view.getScrollX();
        this.LJJIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
        this.LJJ = false;
        float f = this.LJIIIZ;
        Path pathLIZIZ = LIZIZ();
        pathLIZIZ.reset();
        RectF rectF = this.LJIJJ;
        if (rectF == null) {
            rectF = new RectF();
            this.LJIJJ = rectF;
        }
        rectF.set(view.getScrollX() + f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view) + f, (view.getScrollX() + view.getWidth()) - f, (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view) + view.getHeight()) - f);
        if (this.LJFF == 0) {
            float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(this.LJI - f, 0.0f);
            pathLIZIZ.addRoundRect(rectF, fCoerceAtLeast, fCoerceAtLeast, Path.Direction.CCW);
            return;
        }
        float f2 = this.LIZ;
        float f3 = this.LIZJ;
        float f4 = this.LIZLLL;
        float f5 = this.LIZIZ;
        float[] fArr = this.LJIJJLI;
        if (fArr == null) {
            fArr = new float[8];
            this.LJIJJLI = fArr;
        }
        float f6 = f2 - f;
        fArr[0] = RangesKt___RangesKt.coerceAtLeast(f6, 0.0f);
        fArr[1] = RangesKt___RangesKt.coerceAtLeast(f6, 0.0f);
        float f7 = f3 - f;
        fArr[2] = RangesKt___RangesKt.coerceAtLeast(f7, 0.0f);
        fArr[3] = RangesKt___RangesKt.coerceAtLeast(f7, 0.0f);
        float f8 = f4 - f;
        fArr[4] = RangesKt___RangesKt.coerceAtLeast(f8, 0.0f);
        fArr[5] = RangesKt___RangesKt.coerceAtLeast(f8, 0.0f);
        float f9 = f5 - f;
        fArr[6] = RangesKt___RangesKt.coerceAtLeast(f9, 0.0f);
        fArr[7] = RangesKt___RangesKt.coerceAtLeast(f9, 0.0f);
        pathLIZIZ.addRoundRect(rectF, fArr, Path.Direction.CCW);
    }

    public final void LIZLLL(int i, int i2, int i3, int i4) {
        if (this.LJIILL) {
            if ((this.LJ && !this.LJII) || this.LJJI != null) {
                this.LJIILL = false;
                RectF rectF = this.LJIIL;
                if (rectF == null) {
                    rectF = new RectF();
                    this.LJIIL = rectF;
                }
                rectF.set(i, i2, i3, i4);
                Path path = this.LJIILJJIL;
                if (path == null) {
                    path = new Path();
                    this.LJIILJJIL = path;
                }
                path.reset();
                if (this.LJFF == 0) {
                    float f = this.LJI;
                    path.addRoundRect(rectF, f, f, Path.Direction.CCW);
                    return;
                }
                float f2 = this.LIZ;
                float f3 = this.LIZJ;
                float f4 = this.LIZLLL;
                float f5 = this.LIZIZ;
                float[] fArr = this.LJIILIIL;
                if (fArr == null) {
                    fArr = new float[8];
                    this.LJIILIIL = fArr;
                }
                fArr[0] = f2;
                fArr[1] = f2;
                fArr[2] = f3;
                fArr[3] = f3;
                fArr[4] = f4;
                fArr[5] = f4;
                fArr[6] = f5;
                fArr[7] = f5;
                path.addRoundRect(rectF, fArr, Path.Direction.CCW);
            }
        }
    }
}
