package X;

import android.content.Context;
import android.os.Vibrator;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.goldboxentrance.container.view.FloatStaySide;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fRC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class ViewOnTouchListenerC1131350fRC extends FrameLayout implements View.OnTouchListener {
    public static final /* synthetic */ int w = 0;
    public float a;
    public float b;
    public float c;
    public float d;
    public int e;
    public float f;
    public float g;
    public float h;
    public float i;
    public InterfaceC1131360fRD j;
    public InterfaceC1131380fRF k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public long f2948m;
    public boolean n;
    public float o;
    public float p;
    public float q;
    public float r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public FloatStaySide f2949t;
    public boolean u;
    public boolean v;

    public void setOnContentClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public void setOnDragUpListenerNew(InterfaceC1131400fRH listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public void setOnMoveListener(InterfaceC1131390fRG interfaceC1131390fRG) {
    }

    private final float getBottomMargin() {
        return this.i;
    }

    private final float getTopMargin() {
        return this.g;
    }

    public boolean getAutoAdsorption() {
        return this.u;
    }

    public boolean getCanDrag() {
        return this.s;
    }

    public final float getCurrentPosX() {
        return this.q;
    }

    public float getMaxDragX() {
        return this.r;
    }

    public final boolean getStayOnRight() {
        return this.v;
    }

    public FloatStaySide getStaySide() {
        return this.f2949t;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setAutoAdsorption(boolean z) {
        this.u = z;
    }

    public void setCanDrag(boolean z) {
        this.s = z;
    }

    public final void setCurrentPosX(float f) {
        this.q = f;
    }

    public void setMaxDragX(float f) {
        this.r = f;
    }

    public final void setOnPositionChangedListener(InterfaceC1131360fRD interfaceC1131360fRD) {
        this.j = interfaceC1131360fRD;
    }

    public final void setStayOnRight(boolean z) {
        this.v = z;
    }

    public void setOnDragUpListener(InterfaceC1131380fRF listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.k = listener;
    }

    public void setStaySide(FloatStaySide floatStaySide) {
        Intrinsics.checkNotNullParameter(floatStaySide, "<set-?>");
        this.f2949t = floatStaySide;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnTouchListenerC1131350fRC(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.r = 2.14748365E9f;
        this.s = true;
        this.f2949t = FloatStaySide.SideRight;
        this.u = true;
        this.e = ViewConfiguration.get(context).getScaledTouchSlop();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, this);
    }

    public final boolean LIZIZ(MotionEvent motionEvent) {
        if (Math.abs(this.c - motionEvent.getRawX()) <= this.e && Math.abs(this.d - motionEvent.getRawY()) <= this.e) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.gol16.con.v.GoldBoxFloatLayout", "com_bytedance_android_goldboxentrance_container_view_GoldBoxFloatLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (motionEvent != null) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked == 2 && getCanDrag() && LIZIZ(motionEvent)) {
                        this.a = getX() - motionEvent.getRawX();
                        this.b = getY() - motionEvent.getRawY();
                        if (LIZIZ(motionEvent) && !this.n) {
                            this.n = true;
                            setAlpha(0.5f);
                            Object systemService = getContext().getApplicationContext().getSystemService("vibrator");
                            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
                            ((Vibrator) systemService).vibrate(50L);
                        }
                        z = true;
                    }
                } else {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
            } else {
                this.f2948m = System.currentTimeMillis();
                this.c = motionEvent.getRawX();
                this.d = motionEvent.getRawY();
                getParent().requestDisallowInterceptTouchEvent(true);
                this.n = false;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.gol16.con.v.GoldBoxFloatLayout", "com_bytedance_android_goldboxentrance_container_view_GoldBoxFloatLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x01a6  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r13, android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnTouchListenerC1131350fRC.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public final void LIZ(float f, float f2, int i) {
        View view;
        float width;
        float height;
        Object parent = getParent();
        if ((parent instanceof View) && (view = (View) parent) != null) {
            if ((view.getWidth() - getWidth()) - f < this.h) {
                width = (view.getWidth() - this.h) - getWidth();
            } else {
                width = f;
            }
            float f3 = this.f;
            if (f < f3) {
                width = f3;
            }
            if ((view.getHeight() - getHeight()) - f2 < this.i) {
                height = (view.getHeight() - this.i) - getHeight();
            } else {
                height = f2;
            }
            float f4 = this.g;
            if (f2 < f4) {
                height = f4;
            }
            if (i <= 0) {
                if (width <= getMaxDragX()) {
                    setX(width);
                }
                setY(height);
                return;
            }
            LIZJ(this, width, height, i);
        }
    }

    public static void LIZJ(View view, float f, float f2, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.animate().x(f).y(f2).setInterpolator(new DecelerateInterpolator()).setDuration(i).start();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.l = true;
    }
}
