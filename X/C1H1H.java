package X;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: X.1H1H, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H1H implements InterfaceC656450PiC {
    public final Map<Bitmap, C1H1K> LIZ;
    public final C1H1U LIZIZ;
    public final C1H1M LIZJ;
    public int LIZLLL;
    public int LJ;
    public final C1H1P LJFF;
    public C1H1Q LJI;
    public C1H1J LJII;

    public final void finalize() throws Throwable {
        super.finalize();
        LIZ();
    }

    public C1H1H() {
        C1H1F c1h1f = new C1H1F();
        this.LIZ = new WeakHashMap();
        this.LIZIZ = c1h1f;
        c1h1f.LJIJI = new InterfaceC2355151H1a() { // from class: X.1H1V
        };
        c1h1f.LJIJ = new InterfaceC2355161H1b() { // from class: X.1H1W
        };
        this.LIZJ = new C1H1M();
        this.LJFF = new C1H1P();
    }

    public final void LIZ() {
        Iterator it = ((WeakHashMap) this.LIZ).values().iterator();
        while (it.hasNext()) {
            ((C1H1K) it.next()).LJ();
        }
        ((WeakHashMap) this.LIZ).clear();
    }

    public final void LJI(RectF rectF, C660940PpR c660940PpR) {
        C1H1P c1h1p;
        float f = rectF.left;
        float f2 = rectF.top;
        float f3 = rectF.right;
        float f4 = rectF.bottom;
        int[] iArr = c660940PpR.LIZLLL;
        int i = c660940PpR.LJ;
        if (iArr != null) {
            C1H1J c1h1j = this.LJII;
            if (c1h1j == null) {
                this.LJII = new C1H1J(iArr[0], iArr[1], i);
            } else {
                int i2 = iArr[0];
                int i3 = iArr[1];
                c1h1j.LIZ = i2;
                c1h1j.LIZIZ = i3;
                c1h1j.LIZLLL = C1H1J.LIZLLL(c1h1j.LJ());
            }
            c1h1p = this.LJII;
        } else {
            c1h1p = this.LJFF;
        }
        if (c660940PpR.LIZJ == Paint.Style.STROKE) {
            C1H1F c1h1f = (C1H1F) this.LIZIZ;
            c1h1f.LJIIJJI(c1h1p);
            c1h1f.LIZLLL(2, 6, 4, f, f2, f3 - f, f4 - f2, c660940PpR.LIZ, c660940PpR.LIZIZ);
            return;
        }
        C1H1U c1h1u = this.LIZIZ;
        int i4 = c660940PpR.LIZIZ;
        C1H1F c1h1f2 = (C1H1F) c1h1u;
        c1h1f2.LJIIJJI(c1h1p);
        c1h1f2.LIZLLL(5, 0, 4, f, f2, f3 - f, f4 - f2, 0.0f, i4);
    }

    public final C1H1K LJII(Bitmap bitmap, C1H1Q c1h1q) {
        C1H1K c1h1t;
        this.LJI = c1h1q;
        if (!bitmap.isRecycled()) {
            if (!bitmap.isPremultiplied() && bitmap.getConfig() == Bitmap.Config.ARGB_8888 && bitmap.hasAlpha()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Canvas: trying to use a non-premultiplied bitmap ");
                sb.append(bitmap);
                throw new RuntimeException(StringBuilderCache.release(sb));
            }
            if (((WeakHashMap) this.LIZ).containsKey(bitmap)) {
                c1h1t = (C1H1K) ((WeakHashMap) this.LIZ).get(bitmap);
            } else {
                c1h1t = new C1H1T(bitmap);
                ((WeakHashMap) this.LIZ).put(bitmap, c1h1t);
            }
            if (c1h1q instanceof C2355181H1d) {
                c1h1q.getClass();
                if (c1h1t instanceof C1H1Y) {
                    c1h1t.getClass();
                    return null;
                }
                throw null;
            }
            return c1h1t;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Canvas: trying to use a recycled bitmap ");
        sb2.append(bitmap);
        throw new RuntimeException(StringBuilderCache.release(sb2));
    }

    public final void LIZIZ(int i, int i2, Bitmap bitmap) {
        LIZJ(bitmap, i, i2, this.LIZJ);
    }

    public final void LIZLLL(Bitmap bitmap, Rect rect, RectF rectF) {
        LJ(bitmap, new RectF(rect), rectF, this.LIZJ);
    }

    public final void LIZJ(Bitmap bitmap, int i, int i2, C1H1Q c1h1q) {
        C1H1K c1h1kLJII = LJII(bitmap, c1h1q);
        c1h1kLJII.LIZJ();
        c1h1q.LJ(c1h1kLJII);
        C1H1U c1h1u = this.LIZIZ;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        C1H1F c1h1f = (C1H1F) c1h1u;
        c1h1f.getClass();
        if (width > 0 && height > 0) {
            c1h1f.LJIIL(c1h1kLJII.LIZIZ(), c1h1q);
            RectF rectF = c1h1f.LJJIIJZLJL;
            int iLIZJ = c1h1kLJII.LIZJ();
            int iLIZ = c1h1kLJII.LIZ();
            c1h1kLJII.getClass();
            float f = 0;
            rectF.set(f, f, iLIZJ, iLIZ);
            c1h1f.LJJIIZ.set(i, i2, i + width, i2 + height);
            C1H1G.LIZ(c1h1f.LJJIIJZLJL, c1h1kLJII);
            C1H1F.LIZIZ(c1h1f.LJJIIJZLJL, c1h1f.LJJIIZ, c1h1kLJII);
            c1h1f.LJFF(c1h1kLJII, c1h1f.LJJIIJZLJL, c1h1f.LJJIIZ);
        }
    }

    public final void LJ(Bitmap bitmap, RectF rectF, RectF rectF2, C1H1M c1h1m) {
        rectF2.getClass();
        C1H1K c1h1kLJII = LJII(bitmap, c1h1m);
        C1H1F c1h1f = (C1H1F) this.LIZIZ;
        c1h1f.getClass();
        if (rectF2.width() > 0.0f && rectF2.height() > 0.0f) {
            c1h1f.LJIIL(c1h1kLJII.LIZIZ(), c1h1m);
            c1h1f.LJJIIJZLJL.set(rectF);
            c1h1f.LJJIIZ.set(rectF2);
            C1H1G.LIZ(c1h1f.LJJIIJZLJL, c1h1kLJII);
            C1H1F.LIZIZ(c1h1f.LJJIIJZLJL, c1h1f.LJJIIZ, c1h1kLJII);
            c1h1f.LJFF(c1h1kLJII, c1h1f.LJJIIJZLJL, c1h1f.LJJIIZ);
        }
    }

    public final void LJFF(float f, float f2, float f3, float f4, C660940PpR c660940PpR) {
        C1H1F c1h1f = (C1H1F) this.LIZIZ;
        c1h1f.LJIIJJI(this.LJFF);
        c1h1f.LIZLLL(3, 4, 2, f, f2, f3 - f, f4 - f2, c660940PpR.LIZ, c660940PpR.LIZIZ);
    }
}
