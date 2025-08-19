package X;

import android.util.Pair;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.videoshop.widget.CropStrategy;

/* renamed from: X.1GtG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2350711GtG {
    public final View LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public float LJIIIIZZ;
    public int LJIIIZ;
    public CropStrategy LJIIJ;
    public float[] LJIIJJI;
    public boolean LJIILIIL;
    public float LJII = Float.MAX_VALUE;
    public boolean LJIIL = true;
    public boolean LJIILJJIL = true;

    public final float LIZJ() {
        if (this.LJIIIZ != 2) {
            return 1.0f;
        }
        return LIZ();
    }

    public final Pair<Integer, Integer> LIZIZ() {
        int i;
        int i2 = this.LIZIZ;
        if (i2 > 0 && (i = this.LIZJ) > 0) {
            int i3 = this.LJI;
            int i4 = this.LJFF;
            int i5 = (int) (i * ((i4 * 1.0f) / i2));
            if (i5 > i3) {
                i4 = (int) (i2 * ((i3 * 1.0f) / i));
            } else {
                i3 = i5;
            }
            return new Pair<>(Integer.valueOf(i4), Integer.valueOf(i3));
        }
        return new Pair<>(0, 0);
    }

    public final float LIZLLL() {
        return this.LIZ.getLeft() + ((this.LIZ.getWidth() - (this.LIZ.getWidth() * this.LIZ.getScaleX())) / 2.0f) + this.LIZ.getTranslationX();
    }

    public final float LJ() {
        return this.LIZ.getTop() + ((this.LIZ.getHeight() - (this.LIZ.getHeight() * this.LIZ.getScaleY())) / 2.0f) + this.LIZ.getTranslationY();
    }

    public final float LIZ() {
        int i;
        float f;
        float f2;
        int i2 = this.LJFF;
        if (i2 != 0 && (i = this.LIZIZ) != 0) {
            if (this.LJIIJ == null) {
                float f3 = this.LJI / i2;
                float f4 = this.LIZJ / i;
                Pair<Integer, Integer> pairLIZIZ = LIZIZ();
                int iIntValue = ((Integer) pairLIZIZ.first).intValue();
                int iIntValue2 = ((Integer) pairLIZIZ.second).intValue();
                if (f4 > f3) {
                    f = this.LJFF * 1.0f;
                    f2 = iIntValue;
                } else {
                    f = this.LJI * 1.0f;
                    f2 = iIntValue2;
                }
                return f / f2;
            }
            int iIntValue3 = ((Integer) LIZIZ().first).intValue();
            CropStrategy cropStrategy = this.LJIIJ;
            return this.LJFF / ((cropStrategy.LIZIZ - cropStrategy.LIZ) * iIntValue3);
        }
        return 0.0f;
    }

    public final void LJII(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Set TextureLayout. oldTextureLayout=");
        sb.append(this.LJIIIZ);
        sb.append(", newTextureLayout=");
        sb.append(i);
        StringBuilderCache.release(sb);
        if (this.LJIIIZ != i) {
            this.LJIIIZ = i;
            this.LIZ.requestLayout();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Set TextureLayout over. parentSize:");
        sb2.append(this.LJFF);
        sb2.append("*");
        sb2.append(this.LJI);
        sb2.append(", videoSize:");
        sb2.append(this.LIZIZ);
        sb2.append("*");
        sb2.append(this.LIZJ);
        sb2.append(", newScaleFactor:");
        sb2.append(LIZJ());
        sb2.append(", newScaledSize:");
        sb2.append(this.LIZLLL * LIZJ());
        sb2.append("*");
        sb2.append(this.LJ * LIZJ());
        StringBuilderCache.release(sb2);
    }

    public C2350711GtG(View view, InterfaceC2350691GtE interfaceC2350691GtE) {
        this.LIZ = view;
        view.getClass();
    }

    public final boolean LJI(float f, float[] fArr) {
        float f2 = this.LJI;
        float f3 = (((-(f - 1.0f)) / 2.0f) * f2) + fArr[1];
        float f4 = (f2 * f) + f3;
        if (f3 < 2.0f && f4 > r5 - 2) {
            return true;
        }
        return false;
    }

    public final void LJIIIIZZ(int i, int i2) {
        if (this.LIZIZ != i || this.LIZJ != i2) {
            this.LIZIZ = i;
            this.LIZJ = i2;
            this.LIZLLL = 0;
            this.LJ = 0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setVideoSize videoWidth:");
            sb.append(i);
            sb.append(" videoHeight:");
            sb.append(i2);
            StringBuilderCache.release(sb);
            this.LIZ.requestLayout();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.util.Pair<java.lang.Integer, java.lang.Integer> LJFF(int r16, int r17, int r18, int r19) {
        /*
            Method dump skipped, instructions count: 688
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2350711GtG.LJFF(int, int, int, int):android.util.Pair");
    }
}
