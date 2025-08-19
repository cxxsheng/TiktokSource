package X;

import Y.ACListenerS53S0100000_16;
import Y.ARunnableS353S0100000_17;
import Y.AUListenerS0S0100004_17;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.interact.view.StickerHelpBoxView;
import com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerView;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0SyI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public class C742870SyI extends FrameLayout {
    public long A;
    public int B;
    public boolean C;
    public boolean D;
    public C726610SVk E;
    public PointF F;
    public InteractStickerStruct G;
    public C1FXB H;
    public Context a;
    public float b;
    public float c;
    public int d;
    public int e;
    public StickerHelpBoxView f;
    public View g;
    public InterfaceC742920SyN h;
    public boolean i;
    public boolean j;
    public boolean k;
    public final PointF l;

    /* renamed from: m, reason: collision with root package name */
    public final PointF f2263m;
    public long n;
    public final Runnable o;
    public boolean p;
    public int q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f2264t;
    public boolean u;
    public boolean v;
    public boolean w;
    public float x;
    public float y;
    public boolean z;

    public boolean LIZIZ() {
        return this instanceof RecordFlashMobStickerView;
    }

    public boolean LJIIIIZZ() {
        return true;
    }

    public void LJIIIZ() {
    }

    public View getDrawView() {
        return null;
    }

    public View getContentView() {
        return this.g;
    }

    public InteractStickerStruct getInteractStickerStruct() {
        return this.G;
    }

    public boolean getLockMode() {
        return this.f2264t;
    }

    public float getRotateAngle() {
        return this.c;
    }

    public float getScale() {
        return this.b;
    }

    public PointF[] getFourAnglePoint() {
        return this.f.getFourAnglePoint();
    }

    public RectF getViewPositionRect() {
        return this.f.getViewBoxRect();
    }

    public C1FXB LIZJ() {
        final C742950SyQ c742950SyQ = new C742950SyQ(this);
        return new C1FXB(this, c742950SyQ) { // from class: X.0QQF
            @Override // X.C1FXB
            public final View LIZLLL() {
                LinearLayout linearLayoutLIZJ = LIZJ();
                LinearLayout linearLayoutLIZ = LIZ(R.drawable.__res_0x7f080616, R.string.__res_0x7f1120f3);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayoutLIZ, new ACListenerS53S0100000_16(this, 165));
                linearLayoutLIZJ.addView(linearLayoutLIZ);
                if (this.LJII) {
                    LinearLayout linearLayoutLIZ2 = LIZ(R.drawable.__res_0x7f083328, R.string.__res_0x7f11230c);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayoutLIZ2, new ACListenerS53S0100000_16(this, 166));
                    linearLayoutLIZJ.addView(linearLayoutLIZ2);
                }
                return linearLayoutLIZJ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this, c742950SyQ);
                Intrinsics.checkNotNullParameter(this, "contentView");
            }
        };
    }

    public final boolean LJFF() {
        if (!this.i && !this.j && !this.k) {
            return false;
        }
        return true;
    }

    public int getContentViewHeight() {
        return (int) (this.g.getMeasuredHeight() * this.b);
    }

    public int getContentViewWidth() {
        return (int) (this.g.getMeasuredWidth() * this.b);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C1FXB c1fxb = this.H;
        if (c1fxb != null) {
            ((ArrayList) C1FXB.LJIIIIZZ).add(c1fxb);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1FXB c1fxb = this.H;
        if (c1fxb != null) {
            ((ArrayList) C1FXB.LJIIIIZZ).remove(c1fxb);
        }
    }

    public final boolean LJIILIIL() {
        if (!this.i && System.currentTimeMillis() - this.A >= 300) {
            return false;
        }
        return true;
    }

    public final boolean LJIJI() {
        if (!this.i && System.currentTimeMillis() - this.A >= 300) {
            return false;
        }
        return true;
    }

    public PointF getCenterViewPoint() {
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(this.g, rect);
        rect.centerX();
        return new PointF(rect.exactCenterX(), rect.exactCenterY());
    }

    public PointF getContentViewPoint() {
        return new PointF(this.g.getX(), this.g.getY());
    }

    public final boolean LJIJJ() {
        if (!LJIIIIZZ()) {
            return false;
        }
        boolean z = this.f.l;
        if (z && this.D) {
            LJ(false);
        }
        this.D = false;
        this.r = false;
        if (!this.v) {
            if (z) {
                return true;
            }
        } else if (this.s) {
            return true;
        }
        return false;
    }

    public final void LJJ() {
        if (!LJIIIIZZ()) {
            return;
        }
        StickerHelpBoxView stickerHelpBoxView = this.f;
        boolean z = this.w;
        if (!stickerHelpBoxView.l) {
            stickerHelpBoxView.n = z;
            stickerHelpBoxView.l = true;
            stickerHelpBoxView.invalidate();
            InterfaceC743000SyV interfaceC743000SyV = stickerHelpBoxView.p;
            if (interfaceC743000SyV != null) {
                interfaceC743000SyV.O2(true, false);
            }
        }
        Runnable runnable = this.o;
        if (runnable != null) {
            TimonTransmit.android_view_View_removeCallbacks(this.f, runnable);
        }
        TimonTransmit.android_view_View_postDelayed(this.f, this.o, PageSessionHandleDelay.DEFAULT);
    }

    public void LJJIII() {
        Rect rect = new Rect();
        int measuredWidth = this.g.getMeasuredWidth();
        int measuredHeight = this.g.getMeasuredHeight();
        int x = (int) this.g.getX();
        int y = (int) this.g.getY();
        rect.set(x, y, measuredWidth + x, measuredHeight + y);
        this.f.a.set(rect);
        this.f.LIZIZ(this.b, this.c);
        this.f.setStickerShowHelpboxCallback(new InterfaceC743000SyV() { // from class: X.0SyO
            @Override // X.InterfaceC743000SyV
            public final void O2(boolean z, boolean z2) {
                C742870SyI c742870SyI = this.LIZ;
                InterfaceC742920SyN interfaceC742920SyN = c742870SyI.h;
                if (interfaceC742920SyN != null) {
                    if (z) {
                        if (c742870SyI.LJIIIIZZ()) {
                            c742870SyI.h.LJI(true);
                        }
                    } else {
                        interfaceC742920SyN.LJI(false);
                    }
                }
                c742870SyI.LIZLLL(z, z2);
            }
        });
    }

    public final void LIZ() {
        float f;
        float f2;
        LJJIII();
        this.f.LIZ();
        InterfaceC742920SyN interfaceC742920SyN = this.h;
        if (interfaceC742920SyN != null) {
            PointF pointFLJFF = interfaceC742920SyN.LJFF();
            f = pointFLJFF.x;
            f2 = pointFLJFF.y;
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        float x = this.g.getX() + f;
        float y = this.g.getY() + f2;
        InterfaceC742920SyN interfaceC742920SyN2 = this.h;
        if (interfaceC742920SyN2 != null && this.f2264t && !interfaceC742920SyN2.LJII(f, f2)) {
            return;
        }
        this.g.setX(x);
        this.g.setY(y);
        StickerHelpBoxView stickerHelpBoxView = this.f;
        stickerHelpBoxView.a.offset(f, f2);
        stickerHelpBoxView.invalidate();
    }

    public void LJIL() {
        PointF pointF = this.F;
        if (pointF == null) {
            return;
        }
        float x = pointF.x - this.g.getX();
        float y = this.F.y - this.g.getY();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L).setInterpolator(new InterpolatorC729390ScY(1.8f));
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0100004_17(x, y, this, 0));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(valueAnimatorOfFloat);
        animatorSet.start();
    }

    public void setBlockMode(boolean z) {
        this.u = z;
    }

    public void setInteractStruct(InteractStickerStruct interactStickerStruct) {
        this.G = interactStickerStruct;
    }

    public void setLockMode(boolean z) {
        this.f2264t = z;
    }

    public void setStickerEditListener(InterfaceC742920SyN interfaceC742920SyN) {
        this.h = interfaceC742920SyN;
    }

    public final boolean LJIILLIIL(C1FYP c1fyp) {
        boolean zLJI = LJI(c1fyp.LJIILJJIL, c1fyp.LJIILL);
        this.j = zLJI;
        return zLJI;
    }

    public boolean LJIIZILJ(ScaleGestureDetector scaleGestureDetector) {
        if (this.k) {
            LJJIFFI(scaleGestureDetector.getScaleFactor());
            return true;
        }
        return false;
    }

    public final void LJ(boolean z) {
        StickerHelpBoxView stickerHelpBoxView = this.f;
        if (stickerHelpBoxView.l) {
            stickerHelpBoxView.l = false;
            stickerHelpBoxView.invalidate();
            InterfaceC743000SyV interfaceC743000SyV = stickerHelpBoxView.p;
            if (interfaceC743000SyV != null) {
                interfaceC743000SyV.O2(false, z);
            }
        }
    }

    public final boolean LJII(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        return LJI(motionEvent.getX(), motionEvent.getY());
    }

    public boolean LJIILL(float f) {
        if (this.j) {
            LJJI(Boolean.TRUE, (float) Math.toDegrees(f));
            return true;
        }
        return false;
    }

    public final void LJJII(float f) {
        float f2 = this.b * f;
        this.b = f2;
        this.g.setScaleX(f2);
        this.g.setScaleY(this.b);
        this.f.LIZIZ(this.b, this.c);
    }

    public final boolean LJIIJJI(MotionEvent motionEvent) {
        if (!LJIIIIZZ()) {
            return false;
        }
        LJIIJ(motionEvent.getX(), motionEvent.getY());
        StickerHelpBoxView stickerHelpBoxView = this.f;
        PointF pointF = this.l;
        return C733580SjJ.LIZ(pointF.x, pointF.y, stickerHelpBoxView.j, stickerHelpBoxView.b);
    }

    public final boolean LJIJ(ScaleGestureDetector scaleGestureDetector) {
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.A;
        if (jCurrentTimeMillis < 300) {
            this.A = System.currentTimeMillis();
        }
        if (LJI(scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY()) && jCurrentTimeMillis > 300) {
            z = true;
        } else {
            z = false;
        }
        this.k = z;
        return z;
    }

    public final void LJJIFFI(float f) {
        InterfaceC742920SyN interfaceC742920SyN = this.h;
        if (interfaceC742920SyN != null && this.f2264t && !interfaceC742920SyN.LJIIIIZZ(f)) {
            return;
        }
        float f2 = this.b * f;
        this.b = f2;
        float f3 = this.x;
        if (f2 > f3) {
            this.b = f3;
            return;
        }
        float f4 = this.y;
        if (f2 < f4) {
            this.b = f4;
            return;
        }
        this.g.setScaleX(f2);
        this.g.setScaleY(this.b);
        this.f.LIZIZ(this.b, this.c);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.int3.v.InteractStickerBaseView", "com_ss_android_ugc_aweme_editSticker_interact_view_InteractStickerBaseView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public boolean LJIIL(MotionEvent motionEvent) {
        this.v = false;
        if (!LJIIIIZZ()) {
            return false;
        }
        PointF centerViewPoint = getCenterViewPoint();
        this.E = new C726610SVk(this.c, this.b, Float.valueOf(centerViewPoint.x).floatValue(), Float.valueOf(centerViewPoint.y).floatValue());
        this.C = false;
        this.r = false;
        boolean zLJI = LJI(motionEvent.getX(), motionEvent.getY());
        this.i = zLJI;
        if (zLJI) {
            this.q = 3;
        } else {
            this.q = -1;
        }
        if (this.q != -1) {
            this.r = true;
        }
        if (!this.r) {
            LJ(false);
        }
        LJIIJ(motionEvent.getX(), motionEvent.getY());
        this.n = System.currentTimeMillis();
        return this.r;
    }

    public boolean LJIILJJIL(C1FYK c1fyk) {
        if (!LJIIIIZZ() || !LJFF()) {
            return false;
        }
        if (Math.abs(c1fyk.LJIIJ.x) + Math.abs(c1fyk.LJIIJ.y) < 1.0f) {
            return true;
        }
        if (this.f.l) {
            this.C = true;
        }
        this.B = (int) (Math.abs(c1fyk.LJIIJ.x) + Math.abs(c1fyk.LJIIJ.y));
        PointF pointF = c1fyk.LJIIJ;
        LJJIIJ(pointF.x, pointF.y, Boolean.TRUE);
        LJIIJ(this.g.getX() + (this.g.getWidth() / 2), this.g.getY() + (this.g.getHeight() / 2));
        this.l.x += this.d;
        if (LJFF() && this.h != null) {
            RectF rectF = new RectF(this.f.getHelpBoxRect());
            InterfaceC742920SyN interfaceC742920SyN = this.h;
            PointF pointF2 = this.l;
            interfaceC742920SyN.LIZLLL(pointF2.x, pointF2.y, rectF, null, this, false);
        }
        if (!this.p) {
            this.p = this.f.l;
        }
        LJ(false);
        return true;
    }

    public boolean LJIJJLI(MotionEvent motionEvent) {
        boolean z;
        if (!LJIIIIZZ()) {
            return false;
        }
        LJIIJ(motionEvent.getX(), motionEvent.getY());
        this.f2263m.set(motionEvent.getRawX(), motionEvent.getRawY());
        StickerHelpBoxView stickerHelpBoxView = this.f;
        PointF pointF = this.l;
        this.s = C733580SjJ.LIZ(pointF.x, pointF.y, stickerHelpBoxView.j, stickerHelpBoxView.b);
        LJIIJ(this.g.getX() + (this.g.getWidth() / 2), this.g.getY() + (this.g.getHeight() / 2));
        this.l.x += this.d;
        if (this.q != -1) {
            if (this.h != null) {
                LJIIIZ();
                RectF rectF = new RectF(this.f.getHelpBoxRect());
                PointF centerViewPoint = getCenterViewPoint();
                C726610SVk c726610SVk = this.E;
                if (c726610SVk != null) {
                    c726610SVk.LIZJ = centerViewPoint.x - c726610SVk.LIZJ;
                    c726610SVk.LIZLLL = centerViewPoint.y - c726610SVk.LIZLLL;
                }
                InterfaceC742920SyN interfaceC742920SyN = this.h;
                PointF pointF2 = this.l;
                if (interfaceC742920SyN.LIZLLL(pointF2.x, pointF2.y, rectF, c726610SVk, this, true) != 1) {
                    LJIL();
                }
            }
            if (System.currentTimeMillis() - this.n > 300) {
                LJIIIZ();
                if (this.p) {
                    LJJ();
                    this.p = false;
                }
            }
            if (System.currentTimeMillis() - this.n < 300) {
                LJIIIZ();
                if (this.f.l || (this.C && this.B < 2)) {
                    if (this.h != null && this.s) {
                        new C738060SqX().LIZ.storeBoolean("interact_sticker_hint_set", true);
                        this.h.onClick();
                        this.v = true;
                    }
                    LJ(false);
                } else {
                    LJJ();
                }
            }
            InterfaceC742920SyN interfaceC742920SyN2 = this.h;
            if (interfaceC742920SyN2 != null) {
                interfaceC742920SyN2.LIZIZ(true, false, LIZIZ());
            }
            z = true;
        } else {
            if (this.j && this.h != null) {
                LJIIIZ();
                RectF rectF2 = new RectF(this.f.getHelpBoxRect());
                PointF centerViewPoint2 = getCenterViewPoint();
                C726610SVk c726610SVk2 = this.E;
                if (c726610SVk2 != null) {
                    c726610SVk2.LIZJ = centerViewPoint2.x - c726610SVk2.LIZJ;
                    c726610SVk2.LIZLLL = centerViewPoint2.y - c726610SVk2.LIZLLL;
                }
                InterfaceC742920SyN interfaceC742920SyN3 = this.h;
                PointF pointF3 = this.l;
                interfaceC742920SyN3.LIZLLL(pointF3.x, pointF3.y, rectF2, c726610SVk2, this, true);
                this.h.LIZIZ(true, true, LIZIZ());
            }
            z = false;
        }
        if (this.i) {
            this.A = System.currentTimeMillis();
        }
        this.D = true ^ this.r;
        this.i = false;
        this.k = false;
        this.j = false;
        this.r = false;
        this.q = -1;
        return z;
    }

    public final boolean LJI(float f, float f2) {
        LJIIJ(f, f2);
        StickerHelpBoxView stickerHelpBoxView = this.f;
        PointF pointF = this.l;
        return C733580SjJ.LIZ(pointF.x, pointF.y, stickerHelpBoxView.j, stickerHelpBoxView.b);
    }

    public final void LJIIJ(float f, float f2) {
        this.l.set(f, f2);
        this.l.offset(-this.d, -this.e);
    }

    public void LIZLLL(boolean z, boolean z2) {
        if (this.H == null) {
            return;
        }
        if (z && LJIIIIZZ()) {
            C742340SxR c742340SxR = new C742340SxR();
            C1FXB c1fxb = this.H;
            RectF helpBoxRect = this.f.getHelpBoxRect();
            PointF pointF = this.f2263m;
            c1fxb.LJFF(helpBoxRect, (int) pointF.x, (int) pointF.y, this.f.getRotateAngle(), c742340SxR);
            return;
        }
        if (z2) {
            this.H.LJ(false);
        } else {
            this.H.LJ(true);
        }
    }

    public void LJJIIJZLJL(float f, float f2) {
        float x = this.g.getX() + f;
        float y = this.g.getY() + f2;
        this.g.setX(x);
        this.g.setY(y);
        StickerHelpBoxView stickerHelpBoxView = this.f;
        stickerHelpBoxView.a.offset(f, f2);
        stickerHelpBoxView.invalidate();
    }

    public C742870SyI(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 1.0f;
        this.l = new PointF();
        this.f2263m = new PointF();
        this.o = new ARunnableS353S0100000_17(this, 0);
        this.q = -1;
        this.s = false;
        this.f2264t = false;
        this.u = false;
        this.v = false;
        this.w = true;
        this.x = 11.0f;
        this.y = 0.4f;
        this.z = false;
        this.A = 0L;
        this.B = 0;
        this.C = false;
        this.D = false;
    }

    public final void LJJI(Boolean bool, float f) {
        int iLIZIZ;
        if (this.h != null) {
            if (bool.booleanValue()) {
                iLIZIZ = this.h.LIZIZ(false, true, LIZIZ());
            } else {
                iLIZIZ = -1;
            }
            if (this.f2264t && !this.h.LIZJ(f)) {
                return;
            }
            if (4 == iLIZIZ) {
                f = this.h.LIZ(f).floatValue();
            }
        }
        float f2 = this.c - f;
        this.c = f2;
        this.g.setRotation(f2);
        this.f.LIZIZ(this.b, this.c);
    }

    public final void LJJIIJ(float f, float f2, Boolean bool) {
        int iLIZIZ;
        if (this.h != null && bool.booleanValue() && -1 != (iLIZIZ = this.h.LIZIZ(false, false, LIZIZ()))) {
            PointF pointFLJIIJ = this.h.LJIIJ(f, f2, LIZIZ());
            if (3 == iLIZIZ) {
                f = pointFLJIIJ.x;
                f2 = pointFLJIIJ.y;
            }
        }
        float x = this.g.getX() + f;
        float y = this.g.getY() + f2;
        InterfaceC742920SyN interfaceC742920SyN = this.h;
        if (interfaceC742920SyN != null && this.f2264t) {
            if (!interfaceC742920SyN.LJII(f, f2)) {
                if (this.u) {
                    return;
                }
                if (this.F == null) {
                    this.F = new PointF(this.g.getX(), this.g.getY());
                }
            } else {
                this.F = null;
            }
        }
        this.g.setX(x);
        this.g.setY(y);
        StickerHelpBoxView stickerHelpBoxView = this.f;
        stickerHelpBoxView.a.offset(f, f2);
        stickerHelpBoxView.invalidate();
    }

    public C742870SyI(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = 1.0f;
        this.l = new PointF();
        this.f2263m = new PointF();
        this.o = new ARunnableS353S0100000_17(this, 0);
        this.q = -1;
        this.s = false;
        this.f2264t = false;
        this.u = false;
        this.v = false;
        this.w = true;
        this.x = 11.0f;
        this.y = 0.4f;
        this.z = false;
        this.A = 0L;
        this.B = 0;
        this.C = false;
        this.D = false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.z != z) {
            this.z = z;
            LJJIII();
        }
    }
}
