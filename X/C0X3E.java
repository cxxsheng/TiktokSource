package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.facebook.drawee.drawable.ScalingUtils;

/* renamed from: X.0X3E, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X3E extends Drawable implements C0X3G {
    public static final boolean A;
    public static final float B;

    /* renamed from: t, reason: collision with root package name */
    public static final boolean f2415t;
    public static final boolean u;
    public static final boolean v;
    public static final boolean w;
    public static final boolean x;
    public static final boolean y;
    public static final boolean z;
    public ScalingUtils.ScaleType e;

    /* renamed from: m, reason: collision with root package name */
    public int f2416m;
    public int n;
    public int o;
    public int p;
    public int q;
    public long r;
    public String s;
    public final int h = 80;
    public final Paint i = new Paint(1);
    public final Matrix j = new Matrix();
    public final Rect k = new Rect();
    public final RectF l = new RectF();
    public int b = -1;
    public int c = -1;
    public int d = -1;
    public int f = -1;
    public int g = -1;
    public String a = "none";

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        f2415t = true;
        u = true;
        v = true;
        w = true;
        x = true;
        y = true;
        z = true;
        A = true;
        B = 1.0f;
    }

    public C0X3E() {
        invalidateSelf();
        this.r = -1L;
        this.s = null;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        int i;
        super.onBoundsChange(rect);
        int iMin = Math.min(40, Math.max(10, Math.min(rect.width() / 8, rect.height() / 9)));
        Paint paint = this.i;
        float f = B;
        paint.setTextSize(iMin * f);
        int i2 = (int) ((iMin + 8) * f);
        this.o = i2;
        int i3 = this.h;
        if (i3 == 80) {
            this.o = -i2;
        }
        this.f2416m = rect.left + 10;
        if (i3 == 80) {
            i = rect.bottom - 10;
        } else {
            i = rect.top + 10 + 10;
        }
        this.n = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0152  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void draw(android.graphics.Canvas r22) {
        /*
            Method dump skipped, instructions count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0X3E.draw(android.graphics.Canvas):void");
    }

    public final void LIZ(Canvas canvas, String str, Object... objArr) {
        canvas.drawText(String.format(str, objArr), this.p, this.q, this.i);
        this.q += this.o;
    }
}
