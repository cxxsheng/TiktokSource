package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C839000Wox extends C0W76 implements InterfaceC839070Wp4, InterfaceC839030Wp0 {
    public final Path f;
    public final RectF g;
    public final Paint h;
    public float i;
    public float j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f2390m;
    public boolean n;
    public InterfaceC839020Woz o;
    public boolean p;
    public boolean q;
    public ViewParent r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public float f2391t;
    public VelocityTracker u;

    @Override // X.InterfaceC839070Wp4
    public final void LIZ() {
        this.s = false;
        this.f2391t = 0.0f;
    }

    @Override // X.C0W76, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        if (C0WN4.LIZIZ(this, HostLancetType.WebViewLancet)) {
            super.onDetachedFromWindow();
        } else {
            WebViewPageContextProvider.INSTANCE.removePageContainer(this);
            super.onDetachedFromWindow();
        }
    }

    public final void LJIILL() {
        this.g.set(getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), getScrollX() + getWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) + getHeight());
        this.f.reset();
        this.f.setFillType(Path.FillType.INVERSE_WINDING);
    }

    public final void setEnableTouchEventCheck(boolean z) {
        this.p = z;
        if (z) {
            this.q = true;
        }
    }

    @Override // X.InterfaceC839030Wp0
    public void setOnScrollChangeListener(InterfaceC839020Woz listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.o = listener;
    }

    @Override // X.InterfaceC839070Wp4
    public void setRadius(float f) {
        this.i = f;
        this.n = true;
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C839000Wox(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = new Path();
        this.g = new RectF();
        Paint paint = new Paint(1);
        this.h = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(0);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ViewParent LJIILLIIL(View view) {
        ViewParent viewParent = this.r;
        if (viewParent != null) {
            return viewParent;
        }
        ViewParent parent = view.getParent();
        if (parent == 0) {
            return null;
        }
        boolean zLLIILZL = ((InterfaceC839010Woy) Annie.LJIIIZ(InterfaceC839010Woy.class, "host")).LLIILZL(parent);
        if (!(parent instanceof CoordinatorLayout) && !(parent instanceof ViewPager) && !(parent instanceof AbsListView) && !(parent instanceof ScrollView) && !zLLIILZL && (parent instanceof View)) {
            return LJIILLIIL((View) parent);
        }
        return parent;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005a  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r4) {
        /*
            r3 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r0 = r3.s
            if (r0 == 0) goto L18
            int r1 = r4.getAction()
            r2 = 1
            if (r1 == 0) goto L65
            if (r1 == r2) goto L5a
            r0 = 2
            if (r1 == r0) goto L1d
            r0 = 3
            if (r1 == r0) goto L5a
        L18:
            boolean r0 = super.dispatchTouchEvent(r4)
            return r0
        L1d:
            android.view.VelocityTracker r0 = r3.u
            if (r0 == 0) goto L24
            r0.addMovement(r4)
        L24:
            android.view.VelocityTracker r1 = r3.u
            if (r1 == 0) goto L2d
            r0 = 1000(0x3e8, float:1.401E-42)
            r1.computeCurrentVelocity(r0)
        L2d:
            android.view.VelocityTracker r0 = r3.u
            if (r0 == 0) goto L4c
            float r0 = r0.getYVelocity()
        L35:
            float r1 = java.lang.Math.abs(r0)
            float r0 = r3.f2391t
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L4e
            android.view.ViewParent r1 = r3.LJIILLIIL(r3)
            r3.r = r1
            if (r1 == 0) goto L18
            r0 = 0
            r1.requestDisallowInterceptTouchEvent(r0)
            goto L18
        L4c:
            r0 = 0
            goto L35
        L4e:
            android.view.ViewParent r0 = r3.LJIILLIIL(r3)
            r3.r = r0
            if (r0 == 0) goto L18
            r0.requestDisallowInterceptTouchEvent(r2)
            goto L18
        L5a:
            android.view.VelocityTracker r0 = r3.u
            if (r0 == 0) goto L18
            r0.clear()
            r0.recycle()
            goto L18
        L65:
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r3.u = r0
            android.view.ViewParent r0 = r3.LJIILLIIL(r3)
            r3.r = r0
            if (r0 == 0) goto L18
            r0.requestDisallowInterceptTouchEvent(r2)
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C839000Wox.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // X.C0W76, android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.p && event.getAction() == 0 && !this.q) {
            ViewParent viewParentLJIILLIIL = LJIILLIIL(this);
            this.r = viewParentLJIILLIIL;
            if (viewParentLJIILLIIL != null) {
                viewParentLJIILLIIL.requestDisallowInterceptTouchEvent(true);
            }
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(event));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.v.RoundRectWebView", "com_bytedance_android_annie_card_web_view_RoundRectWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.i == 0.0f) {
            float f = this.j;
            if (f == 0.0f && f == 0.0f && this.l == 0.0f && this.f2390m == 0.0f) {
                if (this.n) {
                    LJIILL();
                    this.f.addRoundRect(this.g, 0.0f, 0.0f, Path.Direction.CW);
                    canvas.drawPath(this.f, this.h);
                    return;
                }
                return;
            }
            LJIILL();
            float f2 = this.j;
            float f3 = this.k;
            float f4 = this.f2390m;
            float f5 = this.l;
            this.f.addRoundRect(this.g, new float[]{f2, f2, f3, f3, f4, f4, f5, f5}, Path.Direction.CW);
            canvas.drawPath(this.f, this.h);
            return;
        }
        LJIILL();
        Path path = this.f;
        RectF rectF = this.g;
        float f6 = this.i;
        path.addRoundRect(rectF, f6, f6, Path.Direction.CW);
        canvas.drawPath(this.f, this.h);
    }

    @Override // X.InterfaceC839070Wp4
    public final void setRadius(float f, float f2, float f3, float f4) {
        this.i = 0.0f;
        this.j = f;
        this.k = f2;
        this.l = f4;
        this.f2390m = f3;
        this.n = true;
        invalidate();
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        if (this.p) {
            if (i2 == 0) {
                this.q = true;
                ViewParent viewParentLJIILLIIL = LJIILLIIL(this);
                if (viewParentLJIILLIIL != null) {
                    viewParentLJIILLIIL.requestDisallowInterceptTouchEvent(false);
                }
            } else {
                this.q = false;
            }
        }
        InterfaceC839020Woz interfaceC839020Woz = this.o;
        if (interfaceC839020Woz != null) {
            interfaceC839020Woz.LIZ(i, i2, i3, i4);
        }
        super.onScrollChanged(i, i2, i3, i4);
    }
}
