package X;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.utility.SimpleOnGestureListenerProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1H1A, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H1A extends SimpleOnGestureListenerProxy {
    public final View a;
    public final ViewGroup b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public boolean j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f4958m;
    public int n;
    public float o;
    public float p;
    public float q;
    public float r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public float f4959t;
    public float u;

    @Override // com.bytedance.android.live.utility.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return true;
    }

    public final void LIZ(float f) {
        this.a.setTranslationX(f);
    }

    public final void LIZIZ(float f) {
        this.a.setTranslationY(f);
    }

    public final void LIZJ(float f) {
        if ((f < 0.0f && Math.abs(this.d + f) < this.o) || (f > 0.0f && this.d + f < this.q)) {
            float f2 = this.d + f;
            this.d = f2;
            LIZ(f2);
            return;
        }
        if (f < 0.0f) {
            float fAbs = Math.abs(this.d + f);
            float f3 = this.o;
            if (fAbs > f3) {
                this.d = -f3;
                LIZ(-f3);
                return;
            }
        }
        if (f <= 0.0f) {
            return;
        }
        float f4 = this.d + f;
        float f5 = this.q;
        if (f4 <= f5) {
            return;
        }
        this.d = f5;
        LIZ(f5);
    }

    public final void LIZLLL(float f) {
        if ((f < 0.0f && Math.abs(this.e + f) < this.p) || (f > 0.0f && this.e + f < this.r)) {
            float f2 = this.e + f;
            this.e = f2;
            LIZIZ(f2);
            return;
        }
        if (f < 0.0f) {
            float fAbs = Math.abs(this.e + f);
            float f3 = this.p;
            if (fAbs > f3) {
                this.e = -f3;
                LIZIZ(-f3);
                return;
            }
        }
        if (f <= 0.0f) {
            return;
        }
        float f4 = this.e + f;
        float f5 = this.r;
        if (f4 <= f5) {
            return;
        }
        this.e = f5;
        LIZIZ(f5);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (!this.j) {
            this.j = true;
            this.o = this.a.getLeft();
            this.p = this.a.getTop();
            this.q = this.b.getWidth() - this.a.getRight();
            this.r = this.b.getHeight() - this.a.getBottom();
            this.k = this.a.getWidth();
            int height = this.a.getHeight();
            this.l = height;
            int i = this.k;
            this.h = i;
            this.i = height;
            this.f = i;
            this.g = height;
            this.f4958m = this.b.getWidth();
            this.n = this.b.getHeight();
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent e) {
        float left;
        float width;
        float height;
        Intrinsics.checkNotNullParameter(e, "e");
        float top = 0.0f;
        if (this.f > this.f4958m) {
            left = 0.0f;
        } else {
            left = this.a.getLeft() - ((this.f - this.k) / 2);
        }
        if (this.g <= this.n) {
            top = this.a.getTop() - ((this.g - this.l) / 2);
        }
        float f = this.f;
        int i = this.f4958m;
        if (f > i) {
            width = i;
        } else {
            width = this.b.getWidth() - ((this.b.getWidth() - this.a.getRight()) - ((this.f - this.k) / 2));
        }
        float f2 = this.g;
        int i2 = this.n;
        if (f2 > i2) {
            height = i2;
        } else {
            height = this.b.getHeight() - ((this.b.getHeight() - this.a.getBottom()) - ((this.g - this.l) / 2));
        }
        if (new RectF(left, top, width, height).contains(e.getX(), e.getY())) {
            this.a.performClick();
        }
        return super.onSingleTapUp(e);
    }

    public C1H1A(View targetView, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.a = targetView;
        this.b = viewGroup;
        this.c = 1.0f;
        this.f4959t = 1.0f;
        this.u = 1.0f;
    }

    @Override // com.bytedance.android.live.utility.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        float f3 = -f;
        float f4 = -f2;
        if (!this.s && this.c <= 1.0f) {
            LIZJ(f3);
            LIZLLL(f4);
        } else {
            if (this.f > this.f4958m) {
                LIZJ(f3);
            }
            if (this.g > this.n) {
                LIZLLL(f4);
            }
        }
        return super.onScroll(motionEvent, e2, f3, f4);
    }
}
