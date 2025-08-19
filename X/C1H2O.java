package X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.GestureDetectorCompat;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1H2O, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H2O {
    public final Context LIZ;
    public final View LIZIZ;
    public final InterfaceC728950Sbq LIZJ;
    public float LIZLLL;
    public float LJ;
    public float LJFF;
    public float LJI;
    public float LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public float LJIIJJI;
    public float LJIIL;
    public final GestureDetectorCompat LJIILIIL;

    public final void LIZ(MotionEvent event) {
        boolean z;
        int actionIndex;
        int i;
        float degrees;
        boolean z2;
        float f;
        Intrinsics.checkNotNullParameter(event, "event");
        int actionMasked = event.getActionMasked();
        int pointerCount = event.getPointerCount();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 5) {
                    if (actionMasked == 6) {
                        this.LIZJ.onPointerUp();
                    }
                } else {
                    this.LIZJ.onPointerDown();
                }
            } else {
                this.LIZLLL = 0.0f;
                this.LJ = 0.0f;
                this.LJFF = 0.0f;
                this.LJI = 0.0f;
                this.LJII = 0.0f;
                this.LJIIIIZZ = 0.0f;
                this.LJIIIZ = 0.0f;
                this.LJIIJ = 0.0f;
                this.LJIIJJI = 0.0f;
                this.LJIIL = 0.0f;
                this.LIZJ.onUp(event);
            }
            if (event.getPointerCount() <= 1) {
            }
            if (actionMasked == 1 && actionMasked != 3) {
                if (actionMasked == 0 || actionMasked == 6 || actionMasked == 5 || (actionMasked == 2 && this.LIZLLL == 0.0f && this.LJ == 0.0f)) {
                    z = true;
                } else {
                    z = false;
                }
                if (actionMasked == 6) {
                    actionIndex = event.getActionIndex();
                    i = pointerCount - 1;
                } else {
                    actionIndex = -1;
                    i = pointerCount;
                }
                float x = 0.0f;
                float y = 0.0f;
                for (int i2 = 0; i2 < pointerCount; i2++) {
                    if (actionIndex != i2) {
                        x += event.getX(i2);
                        y += event.getY(i2);
                    }
                }
                float f2 = i;
                float f3 = x / f2;
                float f4 = y / f2;
                float fAbs = 0.0f;
                float fAbs2 = 0.0f;
                for (int i3 = 0; i3 < pointerCount; i3++) {
                    if (actionIndex != i3) {
                        fAbs += Math.abs(event.getX(i3) - f3);
                        fAbs2 += Math.abs(event.getY(i3) - f4);
                    }
                }
                float f5 = 2;
                float fHypot = (float) Math.hypot((fAbs / f2) * f5, (fAbs2 / f2) * f5);
                int i4 = 0;
                loop2: while (true) {
                    if (i4 < pointerCount) {
                        if (actionIndex != i4) {
                            for (int i5 = i4 + 1; i5 < pointerCount; i5++) {
                                if (actionIndex != i5) {
                                    double d = 360;
                                    degrees = ((float) ((Math.toDegrees(Math.atan2(event.getY(i4) - event.getY(i5), event.getX(i4) - event.getX(i5))) + d) % d)) + 0.0f;
                                    break loop2;
                                }
                            }
                        }
                        i4++;
                    } else {
                        degrees = 0.0f;
                        break;
                    }
                }
                if (z) {
                    this.LJII = fHypot;
                    this.LJIIIIZZ = fHypot;
                    this.LJIIIZ = degrees;
                    this.LJIIJ = degrees;
                    this.LIZLLL = f3;
                    this.LJ = f4;
                    this.LJFF = f3;
                    this.LJI = f4;
                }
                if (actionMasked == 0) {
                    this.LIZLLL = f3;
                    this.LJFF = f3;
                    this.LJ = f4;
                    this.LJI = f4;
                    return;
                }
                if (actionMasked != 2) {
                    return;
                }
                this.LIZLLL = f3;
                this.LJ = f4;
                this.LJII = fHypot;
                this.LJIIIZ = degrees;
                float f6 = this.LJIIIIZZ;
                if (f6 == 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    this.LJIIIIZZ = fHypot;
                } else if (f6 > 0.0f && fHypot / f6 != 1.0f) {
                    InterfaceC728950Sbq interfaceC728950Sbq = this.LIZJ;
                    if (f6 > 0.0f) {
                        f = fHypot / f6;
                    } else {
                        f = 1.0f;
                    }
                    interfaceC728950Sbq.onScale(f);
                    this.LJIIIIZZ = this.LJII;
                }
                if (this.LJIIJ != 0.0f && Math.abs((int) (this.LJIIIZ - r1)) < 350.0f) {
                    if (Math.abs((int) (this.LJIIIZ - this.LJIIJ)) >= 1.0f) {
                        this.LIZJ.onRotation((int) (this.LJIIIZ - this.LJIIJ));
                        this.LJIIJ = this.LJIIIZ;
                    }
                } else {
                    this.LJIIJ = this.LJIIIZ;
                }
                if (Math.abs(this.LIZLLL - this.LJFF) < 1.0f && Math.abs(this.LJ - this.LJI) < 1.0f) {
                    return;
                }
                this.LIZJ.LJJIIZ(this.LIZLLL - this.LJFF, this.LJ - this.LJI, pointerCount);
                this.LJFF = this.LIZLLL;
                this.LJI = this.LJ;
                return;
            }
        }
        this.LIZJ.onDown(event);
        this.LJIILIIL.onTouchEvent(event);
        if (actionMasked == 1) {
        }
    }

    public C1H2O(Context mContext, View view, InterfaceC728950Sbq mListener) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.LIZ = mContext;
        this.LIZIZ = view;
        this.LIZJ = mListener;
        GestureDetectorCompat gestureDetectorCompat = new GestureDetectorCompat(mContext, new GestureDetector.SimpleOnGestureListener() { // from class: X.1H2Q
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.LIZJ.onLongPress(e);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C1H2O c1h2o = this.a;
                c1h2o.LJIIJJI = e.getX();
                c1h2o.LJIIL = e.getY();
                return false;
            }
        });
        gestureDetectorCompat.setOnDoubleTapListener(new GestureDetector.OnDoubleTapListener() { // from class: X.1H2P
            public final float a;

            @Override // android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return false;
            }

            @Override // android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return this.b.LIZJ.onSingleTapConfirmed(e);
            }

            {
                this.a = ViewConfiguration.get(this.b.LIZ).getScaledDoubleTapSlop() * ViewConfiguration.get(this.b.LIZ).getScaledDoubleTapSlop();
            }

            @Override // android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTapEvent(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (e.getAction() != 1) {
                    return false;
                }
                int measuredWidth = this.b.LIZIZ.getMeasuredWidth();
                int measuredHeight = this.b.LIZIZ.getMeasuredHeight();
                int i = measuredWidth / 10;
                int i2 = measuredHeight / 10;
                float x = e.getX() - this.b.LJIIJJI;
                float y = e.getY() - this.b.LJIIL;
                if ((x * x) + (y * y) >= this.a) {
                    return false;
                }
                float f = i;
                if (e.getX() < f || measuredWidth - e.getX() < f) {
                    return false;
                }
                float f2 = i2;
                if (e.getY() < f2 || measuredHeight - e.getY() < f2) {
                    return false;
                }
                return this.b.LIZJ.onDoubleClick(e);
            }
        });
        this.LJIILIIL = gestureDetectorCompat;
    }
}
