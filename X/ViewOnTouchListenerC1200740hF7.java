package X;

import android.graphics.Matrix;
import android.graphics.PointF;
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

/* renamed from: X.0hF7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class ViewOnTouchListenerC1200740hF7 implements View.OnTouchListener, C1EUO {
    public final C1200760hF9 i;
    public final GestureDetectorCompat j;
    public final WeakReference<DraweeView<GenericDraweeHierarchy>> q;
    public View.OnLongClickListener s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC1200100hE5 f3057t;
    public boolean v;
    public final float[] a = new float[9];
    public final RectF b = new RectF();
    public final Interpolator c = new AccelerateDecelerateInterpolator();
    public float d = 0.0f;
    public float e = 1.0f;
    public float f = 1.75f;
    public float g = 3.0f;
    public long h = 200;
    public boolean k = false;
    public boolean l = true;

    /* renamed from: m, reason: collision with root package name */
    public int f3056m = 2;
    public final Matrix n = new Matrix();
    public int o = -1;
    public int p = -1;
    public C1199050hCO r = null;
    public final PointF u = new PointF();

    @Override // X.C1EUO
    public final void onFling(float f, float f2) {
    }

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
        if (draweeViewLJII != null && LJIIIIZZ() < this.e) {
            LJ();
            RectF rectFLJI = LJI(this.n);
            if (rectFLJI != null) {
                TimonTransmit.android_view_View_post(draweeViewLJII, new RunnableC1200750hF8(this, LJIIIIZZ(), this.e, rectFLJI.centerX(), rectFLJI.centerY()));
            }
        }
    }

    public final float LJIIIIZZ() {
        this.n.getValues(this.a);
        float fPow = (float) Math.pow(this.a[0], 2.0d);
        this.n.getValues(this.a);
        return (float) Math.sqrt(fPow + ((float) Math.pow(this.a[3], 2.0d)));
    }

    public final boolean LJ() {
        int height;
        float f;
        float f2;
        float f3;
        int width;
        RectF rectFLJI = LJI(this.n);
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
        float f4 = height;
        float f5 = 0.0f;
        if (fHeight > f4) {
            if (fHeight < f4) {
                f4 = (f4 - fHeight) / 2.0f;
                f2 = rectFLJI.top;
            } else {
                f = rectFLJI.top;
                if (f <= 0.0f) {
                    f2 = rectFLJI.bottom;
                    if (f2 >= f4) {
                        f3 = 0.0f;
                    }
                }
                f3 = -f;
            }
            f3 = f4 - f2;
        } else {
            f = rectFLJI.top;
            if (f <= 0.0f) {
                if (height > 0) {
                    f2 = rectFLJI.bottom;
                    int i = this.r.b;
                    if (f2 < i) {
                        f4 = i;
                        f3 = f4 - f2;
                    }
                }
                f3 = 0.0f;
            }
            f3 = -f;
        }
        DraweeView<GenericDraweeHierarchy> draweeViewLJII2 = LJII();
        if (draweeViewLJII2 != null) {
            width = (draweeViewLJII2.getWidth() - draweeViewLJII2.getPaddingLeft()) - draweeViewLJII2.getPaddingRight();
        } else {
            width = 0;
        }
        float f6 = width;
        if (fWidth <= f6) {
            f5 = ((f6 - fWidth) / 2.0f) - rectFLJI.left;
            this.f3056m = 2;
        } else {
            float f7 = rectFLJI.left;
            if (f7 > 0.0f) {
                f5 = -f7;
                this.f3056m = 0;
            } else {
                float f8 = rectFLJI.right;
                if (f8 < f6) {
                    f5 = f6 - f8;
                    this.f3056m = 1;
                } else {
                    this.f3056m = -1;
                    if (f3 > 0.0f && f3 <= this.r.c) {
                        this.f3056m = 3;
                    } else {
                        int i2 = this.r.c;
                        if (f3 > i2) {
                            f3 -= i2;
                        }
                    }
                }
            }
        }
        if (this.f3056m != 3) {
            this.n.postTranslate(f5, f3);
        }
        PointF pointF = this.u;
        pointF.x = f5;
        pointF.y = f3;
        return true;
    }

    public ViewOnTouchListenerC1200740hF7(DraweeView<GenericDraweeHierarchy> draweeView) {
        this.q = new WeakReference<>(draweeView);
        ((GenericDraweeHierarchy) draweeView.getHierarchy()).setActualImageScaleType(ScalingUtils.ScaleType.FIT_START);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(draweeView, this);
        this.i = new C1200760hF9(draweeView.getContext(), this);
        this.j = new GestureDetectorCompat(draweeView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.0hFA
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
                super.onLongPress(motionEvent);
                ViewOnTouchListenerC1200740hF7 viewOnTouchListenerC1200740hF7 = this.a;
                View.OnLongClickListener onLongClickListener = viewOnTouchListenerC1200740hF7.s;
                if (onLongClickListener != null) {
                    onLongClickListener.onLongClick(viewOnTouchListenerC1200740hF7.LJII());
                }
            }
        });
    }

    public final RectF LJI(Matrix matrix) {
        DraweeView<GenericDraweeHierarchy> draweeViewLJII = LJII();
        if (draweeViewLJII != null) {
            int i = this.p;
            if (i == -1 && this.o == -1) {
                return null;
            }
            this.b.set(0.0f, 0.0f, i, this.o);
            ((GenericDraweeHierarchy) draweeViewLJII.getHierarchy()).getActualImageBounds(this.b);
            matrix.mapRect(this.b);
            if (draweeViewLJII.getWidth() > 0 && draweeViewLJII.getHeight() > 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(draweeViewLJII, new int[2]);
                this.b.offset(0.0f, r2[1]);
            }
            return this.b;
        }
        return null;
    }

    @Override // X.C1EUO
    public final void LIZ(float f, float f2) {
        DraweeView<GenericDraweeHierarchy> draweeViewLJII;
        if (this.v && (draweeViewLJII = LJII()) != null) {
            this.i.getClass();
            this.n.postTranslate(f, f2);
            LIZIZ();
            InterfaceC1200100hE5 interfaceC1200100hE5 = this.f3057t;
            if (interfaceC1200100hE5 != null) {
                PointF pointF = this.u;
                interfaceC1200100hE5.LIZ(pointF.x + f, f2 + pointF.y);
            }
            ViewParent parent = draweeViewLJII.getParent();
            if (parent == null) {
                return;
            }
            if (this.l) {
                this.i.getClass();
                if (!this.k) {
                    int i = this.f3056m;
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
            }
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0094  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r9, android.view.MotionEvent r10) {
        /*
            r8 = this;
            X.0hCO r0 = r8.r
            int r1 = r0.a
            r6 = 3
            r3 = 0
            if (r1 == r6) goto Lc9
            r0 = 4
            if (r1 == r0) goto Lc9
            int r0 = r10.getAction()
            if (r0 != 0) goto L2e
            X.0hCO r2 = r8.r
            int r1 = r2.a
            r0 = 5
            if (r1 != r0) goto L2e
            com.facebook.drawee.view.DraweeView r0 = r8.LJII()
            android.content.Context r0 = r0.getContext()
            boolean r0 = r2.Yk1(r0, r10)
            if (r0 == 0) goto L2e
            android.view.ViewParent r0 = r9.getParent()
            r0.requestDisallowInterceptTouchEvent(r3)
            return r3
        L2e:
            int r0 = androidx.core.view.MotionEventCompat.getActionMasked(r10)
            r2 = 1
            if (r0 == 0) goto Lbe
            if (r0 == r2) goto Lb3
            if (r0 == r6) goto Lb3
        L39:
            X.0hF9 r0 = r8.i
            r0.getClass()
            X.0hF9 r5 = r8.i
            boolean r4 = r5.LIZLLL
            int r1 = r10.getAction()
            if (r1 == 0) goto L9f
            if (r1 == r2) goto L94
            r0 = 2
            if (r1 == r0) goto L65
            if (r1 == r6) goto L94
        L4f:
            X.0hF9 r0 = r8.i
            r0.getClass()
            if (r4 != 0) goto L5d
            X.0hF9 r0 = r8.i
            boolean r0 = r0.LIZLLL
            if (r0 != 0) goto L5d
            r3 = 1
        L5d:
            r8.k = r3
            androidx.core.view.GestureDetectorCompat r0 = r8.j
            r0.onTouchEvent(r10)
            return r2
        L65:
            float r7 = r10.getY()
            float r0 = r5.LJ
            float r6 = r7 - r0
            boolean r0 = r5.LIZLLL
            if (r0 != 0) goto L7e
            float r1 = java.lang.Math.abs(r6)
            float r0 = r5.LIZ
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L92
            r0 = 1
        L7c:
            r5.LIZLLL = r0
        L7e:
            boolean r0 = r5.LIZLLL
            if (r0 == 0) goto L4f
            X.1EUO r1 = r5.LIZIZ
            r0 = 0
            r1.LIZ(r0, r6)
            r5.LJ = r7
            android.view.VelocityTracker r0 = r5.LIZJ
            if (r0 == 0) goto L4f
            r0.addMovement(r10)
            goto L4f
        L92:
            r0 = 0
            goto L7c
        L94:
            android.view.VelocityTracker r0 = r5.LIZJ
            if (r0 == 0) goto L4f
            r0.recycle()
            r0 = 0
            r5.LIZJ = r0
            goto L4f
        L9f:
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r5.LIZJ = r0
            if (r0 == 0) goto Laa
            r0.addMovement(r10)
        Laa:
            float r0 = r10.getY()
            r5.LJ = r0
            r5.LIZLLL = r3
            goto L4f
        Lb3:
            android.view.ViewParent r0 = r9.getParent()
            if (r0 == 0) goto L39
            r0.requestDisallowInterceptTouchEvent(r3)
            goto L39
        Lbe:
            android.view.ViewParent r0 = r9.getParent()
            if (r0 == 0) goto L39
            r0.requestDisallowInterceptTouchEvent(r2)
            goto L39
        Lc9:
            android.view.ViewParent r0 = r9.getParent()
            r0.requestDisallowInterceptTouchEvent(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnTouchListenerC1200740hF7.onTouch(android.view.View, android.view.MotionEvent):boolean");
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
        if (LJIIIIZZ() < this.g || f < 1.0f) {
            this.n.postScale(f, f, f2, f3);
            LIZIZ();
        }
    }
}
