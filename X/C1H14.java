package X;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition;
import com.bytedance.android.live.utility.SimpleOnGestureListenerProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1H14, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H14 extends SimpleOnGestureListenerProxy {
    public final View a;
    public final ViewGroup b;
    public final ILivePlayerPosition c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f4956m;
    public int n;
    public int o;
    public float p;
    public float q;
    public float r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4957t;
    public float u;
    public float v;

    @Override // com.bytedance.android.live.utility.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return true;
    }

    public final void LIZ(float f) {
        this.a.setTranslationX(f);
        ILivePlayerPosition iLivePlayerPosition = this.c;
        if (iLivePlayerPosition != null) {
            iLivePlayerPosition.setTranslationX(f);
        }
    }

    public final void LIZIZ(float f) {
        this.a.setTranslationY(f);
        ILivePlayerPosition iLivePlayerPosition = this.c;
        if (iLivePlayerPosition != null) {
            iLivePlayerPosition.setTranslationY(f);
        }
    }

    public final void LIZJ(float f) {
        if ((f < 0.0f && Math.abs(this.e + f) < this.p) || (f > 0.0f && this.e + f < this.r)) {
            float f2 = this.e + f;
            this.e = f2;
            LIZ(f2);
            return;
        }
        if (f < 0.0f) {
            float fAbs = Math.abs(this.e + f);
            float f3 = this.p;
            if (fAbs > f3) {
                this.e = -f3;
                LIZ(-f3);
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
        LIZ(f5);
    }

    public final void LIZLLL(float f) {
        if ((f < 0.0f && Math.abs(this.f + f) < this.q) || (f > 0.0f && this.f + f < this.s)) {
            float f2 = this.f + f;
            this.f = f2;
            LIZIZ(f2);
            return;
        }
        if (f < 0.0f) {
            float fAbs = Math.abs(this.f + f);
            float f3 = this.q;
            if (fAbs > f3) {
                this.f = -f3;
                LIZIZ(-f3);
                return;
            }
        }
        if (f <= 0.0f) {
            return;
        }
        float f4 = this.f + f;
        float f5 = this.s;
        if (f4 <= f5) {
            return;
        }
        this.f = f5;
        LIZIZ(f5);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (!this.k) {
            this.k = true;
            this.p = this.a.getLeft();
            this.q = this.a.getTop();
            this.r = this.b.getWidth() - this.a.getRight();
            this.s = this.b.getHeight() - this.a.getBottom();
            this.l = this.a.getWidth();
            int height = this.a.getHeight();
            this.f4956m = height;
            int i = this.l;
            this.i = i;
            this.j = height;
            this.g = i;
            this.h = height;
            this.n = this.b.getWidth();
            this.o = this.b.getHeight();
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
        if (this.g > this.n) {
            left = 0.0f;
        } else {
            left = this.a.getLeft() - ((this.g - this.l) / 2);
        }
        if (this.h <= this.o) {
            top = this.a.getTop() - ((this.h - this.f4956m) / 2);
        }
        float f = this.g;
        int i = this.n;
        if (f > i) {
            width = i;
        } else {
            width = this.b.getWidth() - ((this.b.getWidth() - this.a.getRight()) - ((this.g - this.l) / 2));
        }
        float f2 = this.h;
        int i2 = this.o;
        if (f2 > i2) {
            height = i2;
        } else {
            height = this.b.getHeight() - ((this.b.getHeight() - this.a.getBottom()) - ((this.h - this.f4956m) / 2));
        }
        if (new RectF(left, top, width, height).contains(e.getX(), e.getY())) {
            this.a.performClick();
        }
        return super.onSingleTapUp(e);
    }

    public C1H14(View targetView, ViewGroup viewGroup, ILivePlayerPosition iLivePlayerPosition) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.a = targetView;
        this.b = viewGroup;
        this.c = iLivePlayerPosition;
        this.d = 1.0f;
        this.u = 1.0f;
        this.v = 1.0f;
    }

    @Override // com.bytedance.android.live.utility.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        float f3 = -f;
        float f4 = -f2;
        if (!this.f4957t && this.d <= 1.0f) {
            LIZJ(f3);
            LIZLLL(f4);
        } else {
            if (this.g > this.n) {
                LIZJ(f3);
            }
            if (this.h > this.o) {
                LIZLLL(f4);
            }
        }
        return super.onScroll(motionEvent, e2, f3, f4);
    }
}
