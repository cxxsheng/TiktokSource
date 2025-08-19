package X;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.OverScroller;
import android.widget.Scroller;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.1HWZ, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1HWZ implements Runnable {
    public CallbackRunnable _d_p;
    public boolean a;
    public final OverScroller b;
    public final OverScroller c;
    public final Scroller d;
    public final Scroller e;
    public final Scroller f;
    public InterfaceC2363321HWl g;
    public int h;
    public int i;
    public int j;
    public int k;
    public final RectF l = new RectF();

    /* renamed from: m, reason: collision with root package name */
    public final InterpolatorC2363261HWf f4991m;
    public final /* synthetic */ C1HWV n;

    public final void LIZIZ() {
        TimonTransmit.android_view_View_removeCallbacks(this.n, this);
        this.b.abortAnimation();
        this.d.abortAnimation();
        this.c.abortAnimation();
        this.f.abortAnimation();
        this.a = false;
    }

    public final void LIZ() {
        this.n.g.reset();
        C1HWV c1hwv = this.n;
        Matrix matrix = c1hwv.g;
        RectF rectF = c1hwv.E;
        matrix.postTranslate(-rectF.left, -rectF.top);
        C1HWV c1hwv2 = this.n;
        Matrix matrix2 = c1hwv2.g;
        PointF pointF = c1hwv2.K;
        matrix2.postTranslate(pointF.x, pointF.y);
        C1HWV c1hwv3 = this.n;
        c1hwv3.g.postTranslate(-c1hwv3.B, -c1hwv3.C);
        C1HWV c1hwv4 = this.n;
        Matrix matrix3 = c1hwv4.g;
        float f = c1hwv4.x;
        PointF pointF2 = c1hwv4.K;
        matrix3.postRotate(f, pointF2.x, pointF2.y);
        C1HWV c1hwv5 = this.n;
        Matrix matrix4 = c1hwv5.g;
        float f2 = c1hwv5.y;
        PointF pointF3 = c1hwv5.f4983J;
        matrix4.postScale(f2, f2, pointF3.x, pointF3.y);
        this.n.g.postTranslate(r3.z, r3.A);
        this.n.LJIIJJI();
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        boolean z2 = false;
        if (this.d.computeScrollOffset()) {
            this.n.y = this.d.getCurrX() / 10000.0f;
            z = false;
        } else {
            z = true;
        }
        if (this.b.computeScrollOffset()) {
            int currX = this.b.getCurrX() - this.j;
            int currY = this.b.getCurrY() - this.k;
            C1HWV c1hwv = this.n;
            c1hwv.z += currX;
            c1hwv.A += currY;
            this.j = this.b.getCurrX();
            this.k = this.b.getCurrY();
            z = false;
        }
        if (this.c.computeScrollOffset()) {
            int currX2 = this.c.getCurrX() - this.h;
            int currY2 = this.c.getCurrY() - this.i;
            this.h = this.c.getCurrX();
            this.i = this.c.getCurrY();
            C1HWV c1hwv2 = this.n;
            c1hwv2.z += currX2;
            c1hwv2.A += currY2;
            z = false;
        }
        if (this.f.computeScrollOffset()) {
            this.n.x = this.f.getCurrX();
            z = false;
        }
        if (this.e.computeScrollOffset() || this.n.M != null) {
            float currX3 = this.e.getCurrX() / 10000.0f;
            float currY3 = this.e.getCurrY() / 10000.0f;
            C1HWV c1hwv3 = this.n;
            Matrix matrix = c1hwv3.i;
            RectF rectF = c1hwv3.F;
            matrix.setScale(currX3, currY3, (rectF.left + rectF.right) / 2.0f, this.g.LIZ());
            C1HWV c1hwv4 = this.n;
            c1hwv4.i.mapRect(this.l, c1hwv4.F);
            if (currX3 == 1.0f) {
                RectF rectF2 = this.l;
                RectF rectF3 = this.n.D;
                rectF2.left = rectF3.left;
                rectF2.right = rectF3.right;
            }
            if (currY3 == 1.0f) {
                RectF rectF4 = this.l;
                RectF rectF5 = this.n.D;
                rectF4.top = rectF5.top;
                rectF4.bottom = rectF5.bottom;
            }
            this.n.M = this.l;
        }
        if (!z) {
            LIZ();
            if (this.a) {
                TimonTransmit.android_view_View_post(this.n, this);
                return;
            }
            return;
        }
        this.a = false;
        C1HWV c1hwv5 = this.n;
        if (c1hwv5.v) {
            RectF rectF6 = c1hwv5.F;
            float f = rectF6.left;
            if (f > 0.0f) {
                c1hwv5.z = (int) (c1hwv5.z - f);
            } else if (rectF6.right < c1hwv5.D.width()) {
                C1HWV c1hwv6 = this.n;
                c1hwv6.z -= (int) (c1hwv6.D.width() - this.n.F.right);
            }
            z2 = true;
        }
        C1HWV c1hwv7 = this.n;
        if (c1hwv7.w) {
            RectF rectF7 = c1hwv7.F;
            float f2 = rectF7.top;
            if (f2 > 0.0f) {
                c1hwv7.A = (int) (c1hwv7.A - f2);
            } else if (rectF7.bottom < c1hwv7.D.height()) {
                C1HWV c1hwv8 = this.n;
                c1hwv8.A -= (int) (c1hwv8.D.height() - this.n.F.bottom);
            }
        } else {
            if (z2) {
            }
            this.n.invalidate();
            this.n.getClass();
        }
        LIZ();
        this.n.invalidate();
        this.n.getClass();
    }

    public C1HWZ(C1HWV c1hwv) {
        this.n = c1hwv;
        InterpolatorC2363261HWf interpolatorC2363261HWf = new InterpolatorC2363261HWf();
        this.f4991m = interpolatorC2363261HWf;
        Context context = c1hwv.getContext();
        this.b = new OverScroller(context, interpolatorC2363261HWf);
        this.d = new Scroller(context, interpolatorC2363261HWf);
        this.c = new OverScroller(context, interpolatorC2363261HWf);
        this.e = new Scroller(context, interpolatorC2363261HWf);
        this.f = new Scroller(context, interpolatorC2363261HWf);
    }

    public final void LIZJ(float f, float f2) {
        this.d.startScroll((int) (f * 10000.0f), 0, (int) ((f2 - f) * 10000.0f), 0, this.n.a);
    }
}
