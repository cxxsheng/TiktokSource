package X;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.core.view.GestureDetectorCompat;
import com.GlobalProxyLancet;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import java.lang.ref.WeakReference;
import t.TimonTransmit;

/* renamed from: X.1EUK, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EUK implements View.OnTouchListener, C1EUO {
    public final C1EUL h;
    public final GestureDetectorCompat i;
    public C1EUH p;
    public final WeakReference<DraweeView<GenericDraweeHierarchy>> q;
    public View.OnLongClickListener r;
    public final float[] a = new float[9];
    public final RectF b = new RectF();
    public final Interpolator c = new AccelerateDecelerateInterpolator();
    public float d = 1.0f;
    public float e = 1.75f;
    public float f = 3.0f;
    public long g = 200;
    public boolean j = true;
    public int k = 2;
    public int l = 5;

    /* renamed from: m, reason: collision with root package name */
    public final Matrix f4815m = new Matrix();
    public int n = -1;
    public int o = -1;
    public boolean s = false;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4816t = true;

    public final DraweeView<GenericDraweeHierarchy> LJII() {
        return this.q.get();
    }

    public final void LIZIZ() {
        DraweeView<GenericDraweeHierarchy> draweeViewLJII = LJII();
        if (draweeViewLJII != null && LJ()) {
            draweeViewLJII.invalidate();
        }
    }

    @Override // X.C1EUO
    public final void LIZJ() {
        DraweeView<GenericDraweeHierarchy> draweeViewLJII = LJII();
        if (draweeViewLJII != null && LJIIIIZZ() < this.d) {
            LJ();
            RectF rectFLJI = LJI(this.f4815m);
            if (rectFLJI != null) {
                TimonTransmit.android_view_View_post(draweeViewLJII, new C1EUM(this, LJIIIIZZ(), this.d, rectFLJI.centerX(), rectFLJI.centerY()));
            }
        }
    }

    public final float LJIIIIZZ() {
        this.f4815m.getValues(this.a);
        float fPow = (float) Math.pow(this.a[0], 2.0d);
        this.f4815m.getValues(this.a);
        return (float) Math.sqrt(fPow + ((float) Math.pow(this.a[3], 2.0d)));
    }

    public final boolean LJ() {
        int height;
        float f;
        int width;
        RectF rectFLJI = LJI(this.f4815m);
        if (rectFLJI == null) {
            return false;
        }
        float fHeight = rectFLJI.height();
        float fWidth = rectFLJI.width();
        DraweeView<GenericDraweeHierarchy> draweeViewLJII = LJII();
        if (draweeViewLJII != null) {
            height = (draweeViewLJII.getHeight() - draweeViewLJII.getPaddingTop()) - draweeViewLJII.getPaddingBottom();
        } else {
            height = 0;
        }
        float f2 = height;
        float f3 = 0.0f;
        if (fHeight <= f2) {
            f = ((f2 - fHeight) / 2.0f) - rectFLJI.top;
            this.l = 5;
        } else {
            float f4 = rectFLJI.top;
            if (f4 > 0.0f) {
                f = -f4;
                this.l = 3;
            } else {
                float f5 = rectFLJI.bottom;
                if (f5 < f2) {
                    f = f2 - f5;
                    this.l = 4;
                } else {
                    this.l = -1;
                    f = 0.0f;
                }
            }
        }
        DraweeView<GenericDraweeHierarchy> draweeViewLJII2 = LJII();
        if (draweeViewLJII2 != null) {
            width = (draweeViewLJII2.getWidth() - draweeViewLJII2.getPaddingLeft()) - draweeViewLJII2.getPaddingRight();
        } else {
            width = 0;
        }
        float f6 = width;
        if (fWidth <= f6) {
            f3 = ((f6 - fWidth) / 2.0f) - rectFLJI.left;
            this.k = 2;
        } else {
            float f7 = rectFLJI.left;
            if (f7 > 0.0f) {
                f3 = -f7;
                this.k = 0;
            } else {
                float f8 = rectFLJI.right;
                if (f8 < f6) {
                    f3 = f6 - f8;
                    this.k = 1;
                } else {
                    this.k = -1;
                }
            }
        }
        this.f4815m.postTranslate(f3, f);
        return true;
    }

    public final RectF LJI(Matrix matrix) {
        DraweeView<GenericDraweeHierarchy> draweeViewLJII = LJII();
        if (draweeViewLJII != null) {
            int i = this.o;
            if (i == -1 && this.n == -1) {
                return null;
            }
            this.b.set(0.0f, 0.0f, i, this.n);
            ((GenericDraweeHierarchy) draweeViewLJII.getHierarchy()).getActualImageBounds(this.b);
            matrix.mapRect(this.b);
            return this.b;
        }
        return null;
    }

    public C1EUK(DraweeView<GenericDraweeHierarchy> draweeView) {
        this.q = new WeakReference<>(draweeView);
        ((GenericDraweeHierarchy) draweeView.getHierarchy()).setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(draweeView, this);
        this.h = new C1EUL(draweeView.getContext(), this);
        GestureDetectorCompat gestureDetectorCompat = new GestureDetectorCompat(draweeView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.1EUN
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
                super.onLongPress(motionEvent);
                C1EUK c1euk = this.a;
                View.OnLongClickListener onLongClickListener = c1euk.r;
                if (onLongClickListener != null) {
                    onLongClickListener.onLongClick(c1euk.LJII());
                }
            }
        });
        this.i = gestureDetectorCompat;
        gestureDetectorCompat.setOnDoubleTapListener(new C1EUJ(this));
    }

    @Override // X.C1EUO
    public final void LIZ(float f, float f2) {
        DraweeView<GenericDraweeHierarchy> draweeViewLJII = LJII();
        if (draweeViewLJII != null && !this.h.c.isInProgress()) {
            this.f4815m.postTranslate(f, f2);
            LIZIZ();
            ViewParent parent = draweeViewLJII.getParent();
            if (parent != null && this.s) {
                this.s = false;
                if (this.j && !this.h.c.isInProgress()) {
                    if (this.f4816t) {
                        int i = this.k;
                        if (i != 2) {
                            if (i == 0) {
                                if (f < 1.0f) {
                                    return;
                                }
                            } else if (i != 1 || f > -1.0f) {
                                return;
                            }
                        }
                        parent.requestDisallowInterceptTouchEvent(false);
                        return;
                    }
                    int i2 = this.l;
                    if (i2 != 5) {
                        if (i2 == 3) {
                            if (f2 < 1.0f) {
                                return;
                            }
                        } else if (i2 != 4 || f2 > -1.0f) {
                            return;
                        }
                    }
                    parent.requestDisallowInterceptTouchEvent(false);
                    return;
                }
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    @Override // X.C1EUO
    public final void onFling(float f, float f2) {
        int width;
        int height;
        int i;
        int iRound;
        int i2;
        int iRound2;
        DraweeView<GenericDraweeHierarchy> draweeViewLJII = LJII();
        if (draweeViewLJII == null) {
            return;
        }
        C1EUH c1euh = new C1EUH(this, draweeViewLJII.getContext());
        this.p = c1euh;
        DraweeView<GenericDraweeHierarchy> draweeViewLJII2 = LJII();
        if (draweeViewLJII2 != null) {
            width = (draweeViewLJII2.getWidth() - draweeViewLJII2.getPaddingLeft()) - draweeViewLJII2.getPaddingRight();
        } else {
            width = 0;
        }
        DraweeView<GenericDraweeHierarchy> draweeViewLJII3 = LJII();
        if (draweeViewLJII3 != null) {
            height = (draweeViewLJII3.getHeight() - draweeViewLJII3.getPaddingTop()) - draweeViewLJII3.getPaddingBottom();
        } else {
            height = 0;
        }
        int i3 = (int) f;
        int i4 = (int) f2;
        LJ();
        RectF rectFLJI = LJI(this.f4815m);
        if (rectFLJI != null) {
            int iRound3 = Math.round(-rectFLJI.left);
            float f3 = width;
            if (f3 < rectFLJI.width()) {
                iRound = Math.round(rectFLJI.width() - f3);
                i = 0;
            } else {
                i = iRound3;
                iRound = iRound3;
            }
            int iRound4 = Math.round(-rectFLJI.top);
            float f4 = height;
            if (f4 < rectFLJI.height()) {
                iRound2 = Math.round(rectFLJI.height() - f4);
                i2 = 0;
            } else {
                i2 = iRound4;
                iRound2 = iRound4;
            }
            c1euh.b = iRound3;
            c1euh.c = iRound4;
            if (iRound3 != iRound || iRound4 != iRound2) {
                c1euh.a.fling(iRound3, iRound4, i3, i4, i, iRound, i2, iRound2, 0, 0);
            }
        }
        TimonTransmit.android_view_View_post(draweeViewLJII, this.p);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0089  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r16, android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1EUK.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public static void LJFF(float f, float f2, float f3) {
        if (f < f2) {
            if (f2 < f3) {
                return;
            } else {
                throw new IllegalArgumentException("MidZoom has to be less than MaxZoom");
            }
        }
        throw new IllegalArgumentException("MinZoom has to be less than MidZoom");
    }

    @Override // X.C1EUO
    public final void LIZLLL(float f, float f2, float f3) {
        if (LJIIIIZZ() > 0.7f || f > 1.0f) {
            if (LJIIIIZZ() < this.f || f < 1.0f) {
                this.f4815m.postScale(f, f, f2, f3);
                LIZIZ();
            }
        }
    }

    public final void LJIIIZ(float f, float f2, float f3, boolean z) {
        DraweeView<GenericDraweeHierarchy> draweeViewLJII = LJII();
        if (draweeViewLJII != null && f >= this.d && f <= this.f) {
            if (z) {
                TimonTransmit.android_view_View_post(draweeViewLJII, new C1EUM(this, LJIIIIZZ(), f, f2, f3));
            } else {
                this.f4815m.setScale(f, f, f2, f3);
                LIZIZ();
            }
        }
    }
}
