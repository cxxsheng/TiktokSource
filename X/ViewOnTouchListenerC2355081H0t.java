package X;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.Locale;
import t.TimonTransmit;

/* renamed from: X.1H0t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class ViewOnTouchListenerC2355081H0t implements View.OnTouchListener, View.OnLayoutChangeListener {
    public final ImageView g;
    public C1H12 h;
    public final GestureDetector i;
    public final C2355021H0n j;
    public C1H11 p;
    public View.OnLongClickListener q;
    public InterfaceC1665970tLU r;
    public final C2355091H0u x;
    public InterfaceC1664930tJo y;
    public final Interpolator a = new AccelerateDecelerateInterpolator();
    public final int b = CameraPositionSearchWaitTime.DEFAULT;
    public final float c = 1.0f;
    public final float d = 999.0f;
    public final boolean e = true;
    public boolean f = false;
    public final Matrix k = new Matrix();
    public final Matrix l = new Matrix();

    /* renamed from: m, reason: collision with root package name */
    public final Matrix f4954m = new Matrix();
    public final RectF n = new RectF();
    public final float[] o = new float[9];
    public int s = 2;

    /* renamed from: t, reason: collision with root package name */
    public int f4955t = 2;
    public final boolean u = true;
    public ImageView.ScaleType v = ImageView.ScaleType.FIT_CENTER;
    public String w = "";

    public final Matrix LIZJ() {
        this.l.set(this.k);
        this.l.postConcat(this.f4954m);
        return this.l;
    }

    public final void LJI() {
        if (this.u) {
            LJII(this.g.getDrawable());
            return;
        }
        this.f4954m.reset();
        this.g.setImageMatrix(LIZJ());
        LIZ();
    }

    public final float LIZLLL() {
        this.f4954m.getValues(this.o);
        float fPow = (float) Math.pow(this.o[0], 2.0d);
        this.f4954m.getValues(this.o);
        return (float) Math.sqrt(fPow + ((float) Math.pow(this.o[3], 2.0d)));
    }

    public final boolean LJ() {
        if (Float.parseFloat(String.format(Locale.ENGLISH, "%.1f", Float.valueOf(LIZLLL()))) != this.c) {
            return true;
        }
        return false;
    }

    public final boolean LIZ() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        RectF rectFLIZIZ = LIZIZ(LIZJ());
        if (rectFLIZIZ == null) {
            return false;
        }
        float fHeight = rectFLIZIZ.height();
        float fWidth = rectFLIZIZ.width();
        ImageView imageView = this.g;
        float height = (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
        float f6 = 0.0f;
        if (fHeight <= height) {
            int i = C0X12.LIZ[this.v.ordinal()];
            if (i != 2) {
                if (i != 3) {
                    f4 = (height - fHeight) / 2.0f;
                    f5 = rectFLIZIZ.top;
                } else {
                    f4 = height - fHeight;
                    f5 = rectFLIZIZ.top;
                }
                f = f4 - f5;
            } else {
                f = -rectFLIZIZ.top;
            }
            this.f4955t = 2;
        } else {
            float f7 = rectFLIZIZ.top;
            if (f7 > 0.0f) {
                this.f4955t = 0;
                f = -f7;
            } else {
                float f8 = rectFLIZIZ.bottom;
                if (f8 < height) {
                    this.f4955t = 1;
                    f = height - f8;
                } else {
                    this.f4955t = -1;
                    f = 0.0f;
                }
            }
        }
        ImageView imageView2 = this.g;
        float width = (imageView2.getWidth() - imageView2.getPaddingLeft()) - imageView2.getPaddingRight();
        if (fWidth <= width) {
            int i2 = C0X12.LIZ[this.v.ordinal()];
            if (i2 != 2) {
                if (i2 != 3) {
                    f2 = (width - fWidth) / 2.0f;
                    f3 = rectFLIZIZ.left;
                } else {
                    f2 = width - fWidth;
                    f3 = rectFLIZIZ.left;
                }
                f6 = f2 - f3;
            } else {
                f6 = -rectFLIZIZ.left;
            }
            this.s = 2;
        } else {
            float f9 = rectFLIZIZ.left;
            if (f9 > 0.0f) {
                this.s = 0;
                f6 = -f9;
            } else {
                float f10 = rectFLIZIZ.right;
                if (f10 < width) {
                    f6 = width - f10;
                    this.s = 1;
                } else {
                    this.s = -1;
                }
            }
        }
        this.f4954m.postTranslate(f6, f);
        return true;
    }

    public final RectF LIZIZ(Matrix matrix) {
        if (this.g.getDrawable() != null) {
            this.n.set(0.0f, 0.0f, r1.getIntrinsicWidth(), r1.getIntrinsicHeight());
            matrix.mapRect(this.n);
            return this.n;
        }
        return null;
    }

    public ViewOnTouchListenerC2355081H0t(ImageView imageView) {
        C2355091H0u c2355091H0u = new C2355091H0u(this);
        this.x = c2355091H0u;
        this.y = null;
        this.g = imageView;
        imageView.addOnLayoutChangeListener(this);
        if (imageView.isInEditMode()) {
            return;
        }
        this.j = new C2355021H0n(imageView.getContext(), c2355091H0u);
        GestureDetector gestureDetector = new GestureDetector(imageView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.1H0z
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
                ViewOnTouchListenerC2355081H0t viewOnTouchListenerC2355081H0t = this.a;
                View.OnLongClickListener onLongClickListener = viewOnTouchListenerC2355081H0t.q;
                if (onLongClickListener != null) {
                    onLongClickListener.onLongClick(viewOnTouchListenerC2355081H0t.g);
                }
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                this.a.getClass();
                return false;
            }
        });
        this.i = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new GestureDetector.OnDoubleTapListener() { // from class: X.1H0w
            @Override // android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
                return false;
            }

            @Override // android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent motionEvent) {
                ViewOnTouchListenerC2355081H0t viewOnTouchListenerC2355081H0t = this.a;
                C1H11 c1h11 = viewOnTouchListenerC2355081H0t.p;
                if (c1h11 != null) {
                    c1h11.LJII(viewOnTouchListenerC2355081H0t.LIZLLL(), motionEvent);
                    return true;
                }
                return false;
            }

            @Override // android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                float fLIZLLL = this.a.LIZLLL();
                ViewOnTouchListenerC2355081H0t viewOnTouchListenerC2355081H0t = this.a;
                if (fLIZLLL != viewOnTouchListenerC2355081H0t.c) {
                    viewOnTouchListenerC2355081H0t.LIZ();
                    RectF rectFLIZIZ = viewOnTouchListenerC2355081H0t.LIZIZ(viewOnTouchListenerC2355081H0t.LIZJ());
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    this.a.getClass();
                    if (rectFLIZIZ != null) {
                        if (rectFLIZIZ.contains(x, y)) {
                            rectFLIZIZ.width();
                            rectFLIZIZ.height();
                            C1H11 c1h11 = this.a.p;
                            if (c1h11 != null) {
                                c1h11.LJIIJJI();
                                return true;
                            }
                            return true;
                        }
                        C1H11 c1h112 = this.a.p;
                        if (c1h112 != null) {
                            motionEvent.getX();
                            motionEvent.getY();
                            c1h112.LJIIIZ();
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
        });
    }

    public final void LJII(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        ImageView imageView = this.g;
        float width = (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
        ImageView imageView2 = this.g;
        float height = (imageView2.getHeight() - imageView2.getPaddingTop()) - imageView2.getPaddingBottom();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.k.reset();
        float f = intrinsicWidth;
        float f2 = width / f;
        float f3 = intrinsicHeight;
        float f4 = height / f3;
        ImageView.ScaleType scaleType = this.v;
        if (scaleType == ImageView.ScaleType.CENTER) {
            this.k.postTranslate((width - f) / 2.0f, (height - f3) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            float fMax = Math.max(f2, f4);
            this.k.postScale(fMax, fMax);
            this.k.postTranslate((width - (f * fMax)) / 2.0f, (height - (f3 * fMax)) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
            float fMin = Math.min(1.0f, Math.min(f2, f4));
            this.k.postScale(fMin, fMin);
            this.k.postTranslate((width - (f * fMin)) / 2.0f, (height - (f3 * fMin)) / 2.0f);
        } else {
            RectF rectF = new RectF(0.0f, 0.0f, f, f3);
            RectF rectF2 = new RectF(0.0f, 0.0f, width, height);
            if (((int) 0.0f) % 180 != 0) {
                rectF = new RectF(0.0f, 0.0f, f3, f);
            }
            int i = C0X12.LIZ[this.v.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            this.k.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
                        }
                    } else {
                        this.k.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                    }
                } else {
                    this.k.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                }
            } else {
                this.k.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            }
        }
        this.f4954m.reset();
        this.g.setImageMatrix(LIZJ());
        LIZ();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        if (this.u) {
            boolean z3 = false;
            if (((ImageView) view).getDrawable() != null) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action == 1 || action == 3) {
                        if (LIZLLL() < this.c) {
                            LIZ();
                            RectF rectFLIZIZ = LIZIZ(LIZJ());
                            if (rectFLIZIZ != null) {
                                TimonTransmit.android_view_View_post(view, new RunnableC2355121H0x(this, LIZLLL(), this.c, rectFLIZIZ.centerX(), rectFLIZIZ.centerY()));
                                InterfaceC1665970tLU interfaceC1665970tLU = this.r;
                                if (interfaceC1665970tLU != null) {
                                    interfaceC1665970tLU.LJIIJ();
                                }
                            }
                        } else if (LIZLLL() > 3.0f) {
                            LIZ();
                            RectF rectFLIZIZ2 = LIZIZ(LIZJ());
                            if (rectFLIZIZ2 != null) {
                                TimonTransmit.android_view_View_post(view, new RunnableC2355121H0x(this, LIZLLL(), 3.0f, rectFLIZIZ2.centerX(), rectFLIZIZ2.centerY()));
                                InterfaceC1665970tLU interfaceC1665970tLU2 = this.r;
                                if (interfaceC1665970tLU2 != null) {
                                    interfaceC1665970tLU2.LJIILLIIL();
                                }
                            }
                        }
                    }
                } else {
                    ViewParent parent = view.getParent();
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                }
                C2355021H0n c2355021H0n = this.j;
                if (c2355021H0n != null) {
                    C2355051H0q c2355051H0q = c2355021H0n.LIZJ;
                    boolean z4 = c2355051H0q.LJIIIIZZ;
                    boolean z5 = c2355021H0n.LJ;
                    try {
                        c2355051H0q.LIZJ(motionEvent);
                        c2355021H0n.LIZJ(motionEvent);
                    } catch (IllegalArgumentException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.ui.sca16.photoview.CustomGestureDetector", "otoe", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                    }
                    if (!z4 && !this.j.LIZJ.LJIIIIZZ) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z5 && !this.j.LJ) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z && z2) {
                        z3 = true;
                    }
                    this.f = z3;
                }
                GestureDetector gestureDetector = this.i;
                if (gestureDetector != null && gestureDetector.onTouchEvent(motionEvent) && "commentFeed".equals(this.w)) {
                    return true;
                }
            }
        }
        return LJ();
    }

    public final void LJFF(float f, float f2, float f3, boolean z) {
        if (f >= this.c && f <= this.d) {
            if (z) {
                TimonTransmit.android_view_View_post(this.g, new RunnableC2355121H0x(this, LIZLLL(), f, f2, f3));
                return;
            }
            this.f4954m.setScale(f, f, f2, f3);
            if (!LIZ()) {
                return;
            }
            this.g.setImageMatrix(LIZJ());
            return;
        }
        throw new IllegalArgumentException("Scale must be within the range of minScale and maxScale");
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
            LJII(this.g.getDrawable());
        }
    }
}
