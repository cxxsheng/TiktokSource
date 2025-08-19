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
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0frZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class ViewOnTouchListenerC1147700frZ extends FrameLayout implements View.OnTouchListener {
    public FloatStaySide A;
    public boolean B;
    public final int C;
    public boolean D;
    public Context a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public int g;
    public float h;
    public float i;
    public float j;
    public int k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1147710fra f2956m;
    public InterfaceC1131380fRF n;
    public InterfaceC1131400fRH o;
    public boolean p;
    public long q;
    public boolean r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public float f2957t;
    public float u;
    public int v;
    public int w;
    public int x;
    public float y;
    public boolean z;

    public void setOnContentClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public void setOnMoveListener(InterfaceC1131390fRG interfaceC1131390fRG) {
    }

    private final float getBottomMargin() {
        return this.l;
    }

    private final float getTopMargin() {
        return this.i;
    }

    public boolean getAutoAdsorption() {
        return this.B;
    }

    public boolean getCanDrag() {
        return this.z;
    }

    public final float getCurrentPosX() {
        return this.u;
    }

    public final int getGiftTrayBottomMargin() {
        return this.x;
    }

    public final int getMHorizontalMargin() {
        return this.k;
    }

    public float getMaxDragX() {
        return this.y;
    }

    public final int getScreenHeight() {
        return this.w;
    }

    public final int getScreenWidth() {
        return this.v;
    }

    public final boolean getStayOnRight() {
        return this.D;
    }

    public FloatStaySide getStaySide() {
        return this.A;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    private final C17R5 getGoldBoxService() {
        InterfaceC15980067j.LJJLIL.getClass();
        return (C17R5) C1486800ogV.LJ(C15979067i.LIZ(), C17R5.class);
    }

    public void setAutoAdsorption(boolean z) {
        this.B = z;
    }

    public void setCanDrag(boolean z) {
        this.z = z;
    }

    public final void setCurrentPosX(float f) {
        this.u = f;
    }

    public final void setGiftTrayBottomMargin(int i) {
        this.x = i;
    }

    public final void setMHorizontalMargin(int i) {
        this.k = i;
    }

    public void setMaxDragX(float f) {
        this.y = f;
    }

    public final void setOnPositionChangedListener(InterfaceC1147710fra interfaceC1147710fra) {
        this.f2956m = interfaceC1147710fra;
    }

    public final void setScreenHeight(int i) {
        this.w = i;
    }

    public final void setScreenWidth(int i) {
        this.v = i;
    }

    public final void setStayOnRight(boolean z) {
        this.D = z;
    }

    public void setOnDragUpListener(InterfaceC1131380fRF listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.n = listener;
    }

    public void setOnDragUpListenerNew(InterfaceC1131400fRH listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.o = listener;
    }

    public void setStaySide(FloatStaySide floatStaySide) {
        Intrinsics.checkNotNullParameter(floatStaySide, "<set-?>");
        this.A = floatStaySide;
    }

    public final boolean LIZIZ(MotionEvent motionEvent) {
        if (Math.abs(this.d - motionEvent.getRawX()) <= this.g && Math.abs(this.f - motionEvent.getRawY()) <= this.g) {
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
                CatcherTrace.reportThrowable(e, "c.b.a.gol16.con.v.GoldBoxFloatLayoutNew", "com_bytedance_android_goldboxentrance_container_view_GoldBoxFloatLayoutNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnTouchListenerC1147700frZ(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.y = 2.14748365E9f;
        this.z = true;
        this.A = FloatStaySide.SideRight;
        this.B = true;
        this.C = C17R6.LIZ().LIZIZ();
        this.a = context;
        Context context2 = null;
        this.v = UIUtils.getScreenWidth(context.getApplicationContext());
        Context context3 = this.a;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
        } else {
            context2 = context3;
        }
        this.w = UIUtils.getScreenHeight(context2.getApplicationContext());
        this.k = C1621630sBy.LIZJ(4.0f);
        this.g = ViewConfiguration.get(context).getScaledTouchSlop();
        setStaySide(FloatStaySide.SideAuto);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, this);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (motionEvent != null) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked == 2 && getCanDrag() && LIZIZ(motionEvent)) {
                        this.b = getX() - motionEvent.getRawX();
                        this.c = getY() - motionEvent.getRawY();
                        if (LIZIZ(motionEvent) && !this.r) {
                            this.r = true;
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
                this.q = System.currentTimeMillis();
                this.d = motionEvent.getRawX();
                this.f = motionEvent.getRawY();
                this.e = getX();
                getParent().requestDisallowInterceptTouchEvent(true);
                this.r = false;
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
                CatcherTrace.reportThrowable(e, "c.b.a.gol16.con.v.GoldBoxFloatLayoutNew", "com_bytedance_android_goldboxentrance_container_view_GoldBoxFloatLayoutNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0206  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r12, android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 583
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnTouchListenerC1147700frZ.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public final void LIZ(float f, float f2, int i) {
        View view;
        float width;
        float height;
        Object parent = getParent();
        if ((parent instanceof View) && (view = (View) parent) != null) {
            if ((view.getWidth() - getWidth()) - f < this.j) {
                width = (view.getWidth() - this.j) - getWidth();
            } else {
                width = f;
            }
            float f3 = this.h;
            if (f < f3) {
                width = f3;
            }
            if ((view.getHeight() - getHeight()) - f2 < this.l) {
                height = (view.getHeight() - this.l) - getHeight();
            } else {
                height = f2;
            }
            float f4 = this.i;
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
        this.p = true;
    }
}
