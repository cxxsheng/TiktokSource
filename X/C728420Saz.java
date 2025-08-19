package X;

import O.O;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Vibrator;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Saz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C728420Saz extends FrameLayout implements InterfaceC726650SVo {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f2213m = 0;
    public RectF a;
    public final int b;
    public final Paint c;
    public final DashPathEffect d;
    public final float e;
    public final float f;
    public float g;
    public RectF h;
    public final Vibrator i;
    public int j;
    public final Lazy k;
    public boolean l;

    @Override // X.InterfaceC726650SVo
    public View getContentView() {
        return this;
    }

    public final float getDeltaX() {
        return this.g;
    }

    public boolean getEnableFakeFeedView() {
        return this.l;
    }

    public final RectF getMBorderRect() {
        return this.a;
    }

    public final float getMDeltaX() {
        return this.g;
    }

    private final InterfaceC730060Sdd getMFakeFeedView() {
        return (InterfaceC730060Sdd) this.k.getValue();
    }

    private final float getLeftViewXMargin() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (UIUtils.isRTL(context)) {
            return this.b;
        }
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        return UIUtils.dip2Px(context2, 8.0f);
    }

    private final float getRightViewXMargin() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (UIUtils.isRTL(context)) {
            float width = getWidth();
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            return width - UIUtils.dip2Px(context2, 8.0f);
        }
        return getWidth() - this.b;
    }

    @Override // X.InterfaceC726650SVo
    public final void LIZIZ() {
        LJIIIIZZ(false);
        LJFF(false);
        LJIIL(false);
        LJIIJ(false);
        LJII(false);
        LJIILJJIL(false);
        LJI(false);
        LJIILIIL(false);
        LJIIIZ(false);
        LJIIJJI(false);
        InterfaceC730060Sdd mFakeFeedView = getMFakeFeedView();
        if (mFakeFeedView != null) {
            mFakeFeedView.LIZ(false);
        }
        InterfaceC730060Sdd mFakeFeedView2 = getMFakeFeedView();
        if (mFakeFeedView2 != null) {
            mFakeFeedView2.LIZIZ(false);
        }
    }

    public final void LJ() {
        int iLIZLLL;
        LIZIZ();
        Intrinsics.checkNotNullExpressionValue(getContext(), "getContext(...)");
        if (getLayoutParams() == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -1));
        }
        float leftViewXMargin = getLeftViewXMargin();
        float f = this.f;
        float rightViewXMargin = getRightViewXMargin();
        InterfaceC726820SWf interfaceC726820SWf = C728550SbC.LIZLLL;
        if (interfaceC726820SWf != null) {
            iLIZLLL = interfaceC726820SWf.LIZLLL();
        } else {
            iLIZLLL = 0;
        }
        this.a = new RectF(leftViewXMargin, f, rightViewXMargin, (C706770RhA.LJI(r6) - iLIZLLL) - this.e);
    }

    public final void LJIILL() {
        Vibrator vibrator = this.i;
        if (vibrator != null) {
            try {
                vibrator.vibrate(30L);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.edi.st.int3.def44", "vib1", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.log(6, "vibrator", O.C("in DefaultBorderLineView: ", th.getMessage()));
            }
        }
    }

    public final void setDeltaX(float f) {
        this.g = f;
    }

    public void setEnableFakeFeedView(boolean z) {
        this.l = z;
    }

    public final void setMBorderRect(RectF rectF) {
        this.a = rectF;
    }

    public final void setMDeltaX(float f) {
        this.g = f;
    }

    public final void LJFF(boolean z) {
        int i;
        if (z) {
            if ((this.j & 64) != 64) {
                LJIILL();
            }
            i = this.j | 64;
        } else {
            i = this.j & (-65);
        }
        this.j = i;
        postInvalidate();
    }

    public final void LJI(boolean z) {
        int i;
        if (z) {
            if ((this.j & 8) != 8) {
                LJIILL();
            }
            i = this.j | 8;
        } else {
            i = this.j & (-9);
        }
        this.j = i;
        postInvalidate();
    }

    public final void LJII(boolean z) {
        int i;
        if (z) {
            i = this.j | 32;
        } else {
            i = this.j & (-33);
        }
        this.j = i;
        postInvalidate();
    }

    public final void LJIIIIZZ(boolean z) {
        int i;
        if (z) {
            if ((this.j & 256) != 256) {
                LJIILL();
            }
            i = this.j | 256;
        } else {
            i = this.j & (-257);
        }
        this.j = i;
        postInvalidate();
    }

    public final void LJIIIZ(boolean z) {
        int i;
        if (z) {
            if ((this.j & 2) != 2) {
                LJIILL();
            }
            i = this.j | 2;
        } else {
            i = this.j & (-3);
        }
        this.j = i;
        postInvalidate();
    }

    public final void LJIIJ(boolean z) {
        int i;
        if (z) {
            if ((this.j & 128) != 128) {
                LJIILL();
            }
            i = this.j | 128;
        } else {
            i = this.j & (-129);
        }
        this.j = i;
        postInvalidate();
    }

    public final void LJIIJJI(boolean z) {
        int i;
        if (z) {
            if ((this.j & 1) != 1) {
                LJIILL();
            }
            i = this.j | 1;
        } else {
            i = this.j & (-2);
        }
        this.j = i;
        postInvalidate();
    }

    public final void LJIIL(boolean z) {
        int i;
        if (z) {
            if ((this.j & 512) != 512) {
                LJIILL();
            }
            i = this.j | 512;
        } else {
            i = this.j & (-513);
        }
        this.j = i;
        postInvalidate();
    }

    public final void LJIILIIL(boolean z) {
        int i;
        if (z) {
            if ((this.j & 4) != 4) {
                LJIILL();
            }
            i = this.j | 4;
        } else {
            i = this.j & (-5);
        }
        this.j = i;
        postInvalidate();
    }

    public final void LJIILJJIL(boolean z) {
        int i;
        if (z) {
            i = this.j | 16;
        } else {
            i = this.j & (-17);
        }
        this.j = i;
        postInvalidate();
    }

    @Override // X.InterfaceC726650SVo
    public final float LIZ(float f) {
        if (Math.abs(f - 0.0f) < 1.0f) {
            return 0.0f;
        }
        if (Math.abs(Math.abs(f) - 90.0f) < 1.0f) {
            return 90.0f;
        }
        if (Math.abs(f - 45.0f) < 1.0f) {
            return 45.0f;
        }
        if (Math.abs(f - (-45.0f)) < 1.0f) {
            return -45.0f;
        }
        return f;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.edi.st.int3.def44", "com_ss_android_ugc_aweme_teen_edit_sticker_interact_DefaultBorderLineView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C728420Saz(FragmentActivity context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.c = paint;
        this.h = new RectF();
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS542S0200000_17(context, this, 38));
        int iDip2Px = (int) UIUtils.dip2Px(context, 1.5f);
        this.b = (int) UIUtils.dip2Px(context, 56.0f);
        paint.setColor(-16717825);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(iDip2Px);
        setWillNotDraw(false);
        this.e = UIUtils.dip2Px(context, 201.0f);
        this.f = UIUtils.dip2Px(context, 86.0f);
        this.d = new DashPathEffect(new float[]{UIUtils.dip2Px(context, 2.0f), UIUtils.dip2Px(context, 1.0f)}, 0.0f);
        Object systemService = context.getSystemService("vibrator");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        this.i = (Vibrator) systemService;
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Sb3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJ();
            }
        });
        this.l = true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        RectF rectF;
        RectF rectF2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.c.setPathEffect(null);
        if ((this.j & 256) == 256) {
            canvas.drawLine(getLeftViewXMargin(), 0.0f, getLeftViewXMargin(), getHeight(), this.c);
        }
        if ((this.j & 128) == 128) {
            canvas.drawLine(getRightViewXMargin(), 0.0f, getRightViewXMargin(), getHeight(), this.c);
        }
        if ((this.j & 64) == 64) {
            canvas.drawLine(0.0f, getHeight() - this.e, getWidth(), getHeight() - this.e, this.c);
        }
        if ((this.j & 512) == 512) {
            canvas.drawLine(0.0f, this.f, getWidth(), this.f, this.c);
        }
        if ((this.j & 32) == 32) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas.drawLine(0.0f, getHeight() / 2.0f, getWidth(), getHeight() / 2.0f, this.c);
        }
        if ((this.j & 16) == 16) {
            canvas.drawLine(getWidth() / 2.0f, 0.0f, getWidth() / 2.0f, getHeight(), this.c);
        }
        this.c.setPathEffect(this.d);
        if ((this.j & 8) == 8 && (rectF2 = this.h) != null) {
            Intrinsics.checkNotNull(rectF2);
            float fCenterY = rectF2.centerY();
            float width = getWidth();
            RectF rectF3 = this.h;
            Intrinsics.checkNotNull(rectF3);
            canvas.drawLine(0.0f, fCenterY, width, rectF3.centerY(), this.c);
        }
        if ((this.j & 4) == 4 && (rectF = this.h) != null) {
            Intrinsics.checkNotNull(rectF);
            float fCenterX = rectF.centerX();
            RectF rectF4 = this.h;
            Intrinsics.checkNotNull(rectF4);
            canvas.drawLine(fCenterX, 0.0f, rectF4.centerX(), getHeight(), this.c);
        }
        if ((this.j & 2) == 2 && this.h != null) {
            float height = getHeight();
            float height2 = getHeight();
            RectF rectF5 = this.h;
            Intrinsics.checkNotNull(rectF5);
            float fCenterY2 = height2 - rectF5.centerY();
            RectF rectF6 = this.h;
            Intrinsics.checkNotNull(rectF6);
            float fCenterX2 = height - (fCenterY2 + rectF6.centerX());
            RectF rectF7 = this.h;
            Intrinsics.checkNotNull(rectF7);
            float fCenterX3 = rectF7.centerX();
            float height3 = getHeight();
            RectF rectF8 = this.h;
            Intrinsics.checkNotNull(rectF8);
            canvas.drawLine(0.0f, fCenterX2, fCenterX3 + (height3 - rectF8.centerY()), getHeight(), this.c);
        }
        if ((this.j & 1) == 1 && this.h != null) {
            float width2 = getWidth();
            float height4 = getHeight();
            float width3 = getWidth();
            RectF rectF9 = this.h;
            Intrinsics.checkNotNull(rectF9);
            float fCenterX4 = width3 - rectF9.centerX();
            float height5 = getHeight();
            RectF rectF10 = this.h;
            Intrinsics.checkNotNull(rectF10);
            float fCenterY3 = height4 - (fCenterX4 + (height5 - rectF10.centerY()));
            float width4 = getWidth();
            float width5 = getWidth();
            RectF rectF11 = this.h;
            Intrinsics.checkNotNull(rectF11);
            float fCenterX5 = width5 - rectF11.centerX();
            float height6 = getHeight();
            RectF rectF12 = this.h;
            Intrinsics.checkNotNull(rectF12);
            canvas.drawLine(width2, fCenterY3, width4 - (fCenterX5 + (height6 - rectF12.centerY())), getHeight(), this.c);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0128  */
    @Override // X.InterfaceC726650SVo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZJ(android.graphics.PointF[] r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C728420Saz.LIZJ(android.graphics.PointF[], boolean):int");
    }

    @Override // X.InterfaceC726650SVo
    public final PointF LIZLLL(PointF[] pointFArr, float f, float f2) {
        RectF rectFLIZ = C726640SVn.LIZ(pointFArr);
        rectFLIZ.offset(this.g, 0.0f);
        PointF pointF = new PointF();
        pointF.x = f;
        pointF.y = f2;
        float f3 = 2;
        if (Math.abs(((Math.abs(rectFLIZ.bottom - rectFLIZ.top) / f3) + rectFLIZ.top) - (getHeight() / 2.0f)) < 1.0f) {
            float f4 = rectFLIZ.bottom;
            float f5 = rectFLIZ.top;
            pointF.y = (getHeight() / 2.0f) - (((f4 - f5) / f3) + f5);
        }
        if (Math.abs(((Math.abs(rectFLIZ.right - rectFLIZ.left) / f3) + rectFLIZ.left) - (getWidth() / 2.0f)) < 1.0f) {
            float f6 = rectFLIZ.right;
            float f7 = rectFLIZ.left;
            pointF.x = (getWidth() / 2.0f) - (((f6 - f7) / f3) + f7);
        }
        return pointF;
    }
}
