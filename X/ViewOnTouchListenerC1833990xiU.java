package X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xiU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class ViewOnTouchListenerC1833990xiU implements View.OnTouchListener {
    public final InterfaceC1834020xiX a;
    public final View b;
    public final boolean c;
    public double d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public boolean k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final GestureDetector f3801m;

    public final void LIZ() {
        if (this.k) {
            InterfaceC1834020xiX interfaceC1834020xiX = this.a;
            System.currentTimeMillis();
            interfaceC1834020xiX.LIZJ();
        }
        this.b.animate().scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).setDuration(200L).withEndAction(new Runnable() { // from class: X.0xiV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewOnTouchListenerC1833990xiU viewOnTouchListenerC1833990xiU = this.a;
                float width = viewOnTouchListenerC1833990xiU.b.getWidth() / 2;
                float height = this.a.b.getHeight() / 2;
                viewOnTouchListenerC1833990xiU.b.setPivotX(width);
                viewOnTouchListenerC1833990xiU.b.setPivotY(height);
                ViewOnTouchListenerC1833990xiU viewOnTouchListenerC1833990xiU2 = this.a;
                viewOnTouchListenerC1833990xiU2.k = false;
                viewOnTouchListenerC1833990xiU2.a.LIZIZ(1.0f, 1.0f, true);
                this.a.a.LIZ(false);
            }
        }).start();
    }

    public static double LIZIZ(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() == 2) {
            float x = motionEvent.getX(0) - motionEvent.getX(1);
            float y = motionEvent.getY(0) - motionEvent.getY(1);
            return Math.sqrt((x * x) + (y * y));
        }
        return 0.0d;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        int pointerCount = event.getPointerCount();
        int action = event.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        if (action == 5 && pointerCount == 2) {
                            this.k = true;
                            System.currentTimeMillis();
                            this.e = event.getX(0);
                            this.f = event.getX(1);
                            this.g = event.getY(0);
                            this.h = event.getY(1);
                            this.d = LIZIZ(event);
                            this.a.LIZ(true);
                        }
                    } else {
                        if ((Math.abs(this.b.getTranslationY()) > this.b.getHeight() * 0.3d || Math.abs(this.b.getTranslationX()) > this.b.getHeight() * 0.3d) && !this.k) {
                            this.a.LJJJJZ();
                            return false;
                        }
                        LIZ();
                    }
                } else if (pointerCount == 2) {
                    float x = event.getX(0);
                    float x2 = event.getX(1);
                    float y = event.getY(0);
                    float y2 = event.getY(1);
                    float f = x - this.e;
                    float f2 = x2 - this.f;
                    float f3 = y - this.g;
                    float f4 = y2 - this.h;
                    this.e = x;
                    this.f = x2;
                    this.g = y;
                    this.h = y2;
                    if (this.b.getScaleX() > 1.0f) {
                        float scaleX = (f + f2) / this.b.getScaleX();
                        float scaleX2 = (f3 + f4) / this.b.getScaleX();
                        float f5 = -scaleX;
                        float f6 = -scaleX2;
                        float pivotX = this.b.getPivotX() + f5;
                        float pivotY = this.b.getPivotY() + f6;
                        if (pivotX < this.b.getWidth() * (-0.1f)) {
                            pivotX = this.b.getWidth() * (-0.1f);
                        } else if (pivotX > this.b.getWidth() * 1.1f) {
                            pivotX = this.b.getWidth() * 1.1f;
                        }
                        if (pivotY < this.b.getHeight() * (-0.1f)) {
                            pivotY = this.b.getHeight() * (-0.1f);
                        } else if (pivotY > this.b.getHeight() * 1.1f) {
                            pivotY = this.b.getHeight() * 1.1f;
                        }
                        this.b.setPivotX(pivotX);
                        this.b.setPivotY(pivotY);
                    }
                    double dLIZIZ = LIZIZ(event);
                    double d = dLIZIZ - this.d;
                    this.d = dLIZIZ;
                    float scaleX3 = (float) (this.b.getScaleX() + ((5 * d) / v.getWidth()));
                    if (scaleX3 < 1.0f) {
                        this.b.setScaleX(1.0f);
                        this.b.setScaleY(1.0f);
                    } else if (scaleX3 > 5.0f) {
                        this.b.setScaleX(5.0f);
                        this.b.setScaleY(5.0f);
                    } else {
                        this.b.setScaleX(scaleX3);
                        this.b.setScaleY(scaleX3);
                    }
                } else if (pointerCount == 1 && !this.k && !this.c) {
                    float rawX = event.getRawX() - this.i;
                    float rawY = event.getRawY() - this.j;
                    if (rawX >= 0.0f) {
                        this.b.setTranslationX(rawX);
                    }
                    if (rawY >= 0.0f) {
                        this.b.setTranslationY(rawY);
                    }
                    float fMin = Math.min(Math.abs((rawX + rawY) / (this.l + this.b.getHeight())), 0.5f);
                    float fAbs = Math.abs((this.b.getTranslationX() + this.b.getTranslationY()) / (this.b.getHeight() * 0.6f));
                    if (fAbs > 1.0f) {
                        fAbs = 1.0f;
                    }
                    this.a.LIZIZ(1 - fMin, 1.0f - fAbs, false);
                }
            } else {
                if ((Math.abs(this.b.getTranslationY()) > this.b.getHeight() * 0.3d || Math.abs(this.b.getTranslationX()) > this.b.getHeight() * 0.3d) && !this.k) {
                    this.a.LJJJJZ();
                    return false;
                }
                LIZ();
            }
        } else if (pointerCount == 1 && !this.c) {
            this.i = event.getRawX();
            this.j = event.getRawY();
        }
        this.f3801m.onTouchEvent(event);
        return true;
    }

    public ViewOnTouchListenerC1833990xiU(Context context, C1833900xiL callback, RemoteImageView target) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(target, "target");
        this.a = callback;
        this.b = target;
        this.c = false;
        this.l = ScreenUtil.INSTANCE.getScreenHeight();
        this.f3801m = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: X.0xiW
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.a.LJJJJZ();
                return true;
            }
        });
    }
}
