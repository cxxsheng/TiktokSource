package X;

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.core.view.GestureDetectorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.lang.reflect.Field;

/* renamed from: X.1FYc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class GestureDetectorOnGestureListenerC2312791FYc extends FrameLayout implements GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, ScaleGestureDetector.OnScaleGestureListener, View.OnTouchListener {
    public InterfaceC2312851FYi a;
    public GestureDetectorCompat b;
    public ScaleGestureDetector c;
    public C1FYP d;
    public C1FYK e;
    public float f;
    public float g;
    public float h;
    public float i;
    public boolean j;
    public float k;

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }

    public InterfaceC2312851FYi getOnGestureListener() {
        return this.a;
    }

    public float getProtectY() {
        return this.k;
    }

    public ScaleGestureDetector getScaleGestureDetector() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    public void setOnGestureListener(InterfaceC2312851FYi interfaceC2312851FYi) {
        this.a = interfaceC2312851FYi;
    }

    public void setSloppyExtra(int i) {
        this.d.LJIIJJI = i;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        InterfaceC2312851FYi interfaceC2312851FYi = this.a;
        if (interfaceC2312851FYi != null && interfaceC2312851FYi.onScaleBegin(scaleGestureDetector)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        InterfaceC2312851FYi interfaceC2312851FYi = this.a;
        if (interfaceC2312851FYi != null) {
            interfaceC2312851FYi.onScaleEnd(this.f);
        }
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        InterfaceC2312851FYi interfaceC2312851FYi = this.a;
        if (interfaceC2312851FYi != null && interfaceC2312851FYi.onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        return false;
    }

    public void setProtectY(float f) {
        this.k = (f * 17.0f) / 20.0f;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        InterfaceC2312851FYi interfaceC2312851FYi = this.a;
        if (interfaceC2312851FYi != null) {
            boolean zOnScale = interfaceC2312851FYi.onScale(scaleGestureDetector);
            if (zOnScale) {
                this.f = scaleGestureDetector.getScaleFactor();
            }
            return zOnScale;
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        this.h = motionEvent.getX();
        this.i = motionEvent.getY();
        InterfaceC2312851FYi interfaceC2312851FYi = this.a;
        if (interfaceC2312851FYi != null && interfaceC2312851FYi.onSingleTapUp(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onInterceptTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.cre48.ed.ges.ges6", "com_bytedance_createx_editor_gesture_GestureLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            return false;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int i = measuredWidth / 10;
        int i2 = measuredHeight / 10;
        if (this.a == null) {
            return false;
        }
        float x = motionEvent.getX() - this.h;
        float y = motionEvent.getY() - this.i;
        if ((x * x) + (y * y) >= this.g) {
            return false;
        }
        float f = i;
        if (motionEvent.getX() >= f && measuredWidth - motionEvent.getX() >= f) {
            float f2 = i2;
            if (motionEvent.getY() >= f2 && measuredHeight - motionEvent.getY() >= f2) {
                return this.a.onDoubleClick(motionEvent);
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.c.onTouchEvent(motionEvent);
        this.d.LIZJ(motionEvent);
        this.e.LIZJ(motionEvent);
        if ((motionEvent.getAction() & 255) == 0) {
            this.j = false;
        }
        if (motionEvent.getPointerCount() > 1) {
            this.j = true;
        }
        if (!this.j) {
            this.b.onTouchEvent(motionEvent);
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.cre48.ed.ges.ges6", "com_bytedance_createx_editor_gesture_GestureLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public GestureDetectorOnGestureListenerC2312791FYc(Context context) {
        super(context, null, 0);
        this.f = 1.0f;
        this.k = 1000.0f;
        C1FYS c1fys = new C1FYS() { // from class: X.1FYd
            @Override // X.C1FYS, X.C1FYR
            public final void LIZ(C1FYP c1fyp) {
                float fLJI = c1fyp.LJI();
                InterfaceC2312851FYi interfaceC2312851FYi = this.LIZ.a;
                if (interfaceC2312851FYi != null) {
                    interfaceC2312851FYi.onRotationEnd(fLJI);
                }
            }

            @Override // X.C1FYS, X.C1FYR
            public final boolean LIZIZ(C1FYP c1fyp) {
                float fLJI = c1fyp.LJI();
                InterfaceC2312851FYi interfaceC2312851FYi = this.LIZ.a;
                if (interfaceC2312851FYi != null) {
                    interfaceC2312851FYi.onRotation(fLJI);
                    return true;
                }
                return true;
            }

            @Override // X.C1FYS, X.C1FYR
            public final void LIZJ(C1FYP c1fyp) {
                InterfaceC2312851FYi interfaceC2312851FYi = this.LIZ.a;
                if (interfaceC2312851FYi != null) {
                    interfaceC2312851FYi.onRotationBegin(c1fyp);
                }
            }
        };
        C1FYM c1fym = new C1FYM() { // from class: X.1FYe
            @Override // X.C1FYM
            public final boolean onMove(C1FYK c1fyk) {
                InterfaceC2312851FYi interfaceC2312851FYi = this.LIZ.a;
                if (interfaceC2312851FYi != null) {
                    interfaceC2312851FYi.onMove(c1fyk);
                    return true;
                }
                return true;
            }

            @Override // X.C1FYM
            public final void onMoveEnd(C1FYK c1fyk) {
                InterfaceC2312851FYi interfaceC2312851FYi = this.LIZ.a;
                if (interfaceC2312851FYi != null) {
                    interfaceC2312851FYi.onMoveEnd(c1fyk);
                }
            }

            @Override // X.C1FYM
            public final void onMoveBegin(C1FYK c1fyk, float f, float f2) {
                InterfaceC2312851FYi interfaceC2312851FYi = this.LIZ.a;
                if (interfaceC2312851FYi != null) {
                    interfaceC2312851FYi.onMoveBegin(c1fyk, f, f2);
                }
            }
        };
        Context applicationContext = context.getApplicationContext();
        this.d = new C1FYP(applicationContext, c1fys);
        this.e = new C1FYK(applicationContext, c1fym);
        GestureDetectorCompat gestureDetectorCompat = new GestureDetectorCompat(applicationContext, this);
        this.b = gestureDetectorCompat;
        gestureDetectorCompat.setIsLongpressEnabled(false);
        this.b.setOnDoubleTapListener(this);
        this.c = new ScaleGestureDetector(applicationContext, this);
        float scaledDoubleTapSlop = ViewConfiguration.get(getContext()).getScaledDoubleTapSlop();
        this.g = scaledDoubleTapSlop * scaledDoubleTapSlop;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, this);
        try {
            Field declaredField = this.c.getClass().getDeclaredField("mSpanSlop");
            declaredField.setAccessible(true);
            int iIntValue = ((Integer) declaredField.get(this.c)).intValue();
            Field declaredField2 = this.c.getClass().getDeclaredField("mMinSpan");
            declaredField2.setAccessible(true);
            declaredField2.set(this.c, Integer.valueOf(iIntValue * 6));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cre48.ed.ges.ges6", "inlay", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.a == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                if (action != 5) {
                    if (action == 6) {
                        this.a.onPointerUp();
                    }
                } else {
                    this.a.onPointerDown();
                }
            } else {
                this.a.onUp(motionEvent);
            }
        } else {
            this.a.onDown(motionEvent);
        }
        this.a.onTouchEvent(motionEvent);
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        InterfaceC2312851FYi interfaceC2312851FYi = this.a;
        if (interfaceC2312851FYi != null && interfaceC2312851FYi.onFling(motionEvent, motionEvent2, f, f2)) {
            return true;
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        InterfaceC2312851FYi interfaceC2312851FYi;
        if (motionEvent == null || motionEvent2 == null || (interfaceC2312851FYi = this.a) == null) {
            return false;
        }
        interfaceC2312851FYi.onScroll(motionEvent, motionEvent2, f, f2);
        return true;
    }
}
