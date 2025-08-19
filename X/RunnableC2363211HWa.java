package X;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.OverScroller;
import android.widget.Scroller;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.1HWa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class RunnableC2363211HWa implements Runnable {
    public CallbackRunnable _d_p;
    public boolean a;
    public final OverScroller b;
    public final OverScroller c;
    public final Scroller d;
    public final Scroller e;
    public final Scroller f;
    public InterfaceC2363331HWm g;
    public int h;
    public int i;
    public int j;
    public int k;
    public final RectF l = new RectF();

    /* renamed from: m, reason: collision with root package name */
    public final InterpolatorC2363271HWg f4992m;
    public final /* synthetic */ C1HWW n;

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
        C1HWW c1hww = this.n;
        Matrix matrix = c1hww.g;
        RectF rectF = c1hww.E;
        matrix.postTranslate(-rectF.left, -rectF.top);
        C1HWW c1hww2 = this.n;
        Matrix matrix2 = c1hww2.g;
        PointF pointF = c1hww2.K;
        matrix2.postTranslate(pointF.x, pointF.y);
        C1HWW c1hww3 = this.n;
        c1hww3.g.postTranslate(-c1hww3.B, -c1hww3.C);
        C1HWW c1hww4 = this.n;
        Matrix matrix3 = c1hww4.g;
        float f = c1hww4.x;
        PointF pointF2 = c1hww4.K;
        matrix3.postRotate(f, pointF2.x, pointF2.y);
        C1HWW c1hww5 = this.n;
        Matrix matrix4 = c1hww5.g;
        float f2 = c1hww5.y;
        PointF pointF3 = c1hww5.f4987J;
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
            C1HWW c1hww = this.n;
            c1hww.z += currX;
            c1hww.A += currY;
            this.j = this.b.getCurrX();
            this.k = this.b.getCurrY();
            z = false;
        }
        if (this.c.computeScrollOffset()) {
            int currX2 = this.c.getCurrX() - this.h;
            int currY2 = this.c.getCurrY() - this.i;
            this.h = this.c.getCurrX();
            this.i = this.c.getCurrY();
            C1HWW c1hww2 = this.n;
            c1hww2.z += currX2;
            c1hww2.A += currY2;
            z = false;
        }
        if (this.f.computeScrollOffset()) {
            this.n.x = this.f.getCurrX();
            z = false;
        }
        if (this.e.computeScrollOffset() || this.n.M != null) {
            float currX3 = this.e.getCurrX() / 10000.0f;
            float currY3 = this.e.getCurrY() / 10000.0f;
            C1HWW c1hww3 = this.n;
            Matrix matrix = c1hww3.i;
            RectF rectF = c1hww3.F;
            matrix.setScale(currX3, currY3, (rectF.left + rectF.right) / 2.0f, this.g.LIZ());
            C1HWW c1hww4 = this.n;
            c1hww4.i.mapRect(this.l, c1hww4.F);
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
        C1HWW c1hww5 = this.n;
        if (c1hww5.v) {
            RectF rectF6 = c1hww5.F;
            float f = rectF6.left;
            if (f > 0.0f) {
                c1hww5.z = (int) (c1hww5.z - f);
            } else if (rectF6.right < c1hww5.D.width()) {
                C1HWW c1hww6 = this.n;
                c1hww6.z -= (int) (c1hww6.D.width() - this.n.F.right);
            }
            z2 = true;
        }
        C1HWW c1hww7 = this.n;
        if (c1hww7.w) {
            RectF rectF7 = c1hww7.F;
            float f2 = rectF7.top;
            if (f2 > 0.0f) {
                c1hww7.A = (int) (c1hww7.A - f2);
            } else if (rectF7.bottom < c1hww7.D.height()) {
                C1HWW c1hww8 = this.n;
                c1hww8.A -= (int) (c1hww8.D.height() - this.n.F.bottom);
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

    public RunnableC2363211HWa(C1HWW c1hww) {
        this.n = c1hww;
        InterpolatorC2363271HWg interpolatorC2363271HWg = new InterpolatorC2363271HWg();
        this.f4992m = interpolatorC2363271HWg;
        Context context = c1hww.getContext();
        this.b = new OverScroller(context, interpolatorC2363271HWg);
        this.d = new Scroller(context, interpolatorC2363271HWg);
        this.c = new OverScroller(context, interpolatorC2363271HWg);
        this.e = new Scroller(context, interpolatorC2363271HWg);
        this.f = new Scroller(context, interpolatorC2363271HWg);
    }

    public final void LIZJ(float f, float f2) {
        this.d.startScroll((int) (f * 10000.0f), 0, (int) ((f2 - f) * 10000.0f), 0, this.n.a);
    }
}
