package X;

import Y.ARunnableS353S0100000_17;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.tools.CukaieManifest;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T0i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public class C744010T0i extends C744030T0k implements C0SWV<TextStickerData> {
    public boolean A;
    public boolean B;
    public boolean C;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2274m;
    public final HandlerC285110Azi n;
    public int o;
    public int p;
    public C744100T0r q;
    public C744060T0n r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public long f2275t;
    public final C1FXB u;
    public final PointF v;
    public C726610SVk w;
    public boolean x;
    public boolean y;
    public boolean z;

    public float getCenterX() {
        return this.a;
    }

    public float getCenterY() {
        return this.b;
    }

    public TextStickerData getData() {
        return this.k;
    }

    public PointF[] getAnglePointList() {
        return this.j.LIZJ();
    }

    public PointF[] getAnglePointListForBlock() {
        return this.j.LIZJ();
    }

    public int getCurAlignTxt() {
        return this.d.LIZLLL;
    }

    public RectF getCurrentHelpBoxRect() {
        return this.j.LIZLLL();
    }

    public RectF getHelpRect() {
        return this.j.LIZJ;
    }

    public float getStickerRotate() {
        return this.d.LIZIZ;
    }

    public float getStickerScale() {
        return this.d.LIZ;
    }

    public String getText() {
        return C744300T1l.LJIIIIZZ(this.f);
    }

    public RectF getTextRect() {
        return this.j.LIZIZ;
    }

    @Override // X.C0SWV
    public final InterfaceC726530SVc LJIIIIZZ() {
        return LJIIJJI().m826clone();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C1FXB c1fxb = this.u;
        if (c1fxb != null) {
            ((ArrayList) C1FXB.LJIIIIZZ).add(c1fxb);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1FXB c1fxb = this.u;
        if (c1fxb != null) {
            ((ArrayList) C1FXB.LJIIIIZZ).remove(c1fxb);
        }
    }

    @Override // X.C0SWV
    public final int LJFF() {
        if (getData() != null && getData().hasTimeData()) {
            return getData().getUiStartTime();
        }
        return 0;
    }

    public final boolean LJJIJIIJIL() {
        if (this.f2274m && getVisibility() == 0) {
            this.r.LIZ();
            if (!this.k.isDisallowAllInteraction()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public int getContentViewHeight() {
        return (int) Math.abs(getMinTextRect().bottom - getMinTextRect().top);
    }

    public int getContentViewWidth() {
        return (int) Math.abs(getMinTextRect().right - getMinTextRect().left);
    }

    @Override // X.C0SWV
    public final int getStartTime() {
        if (getData() != null && getData().hasTimeData()) {
            return getData().getStartTime();
        }
        return 0;
    }

    public final void LJIILL() {
        TextStickerData textStickerData;
        C744060T0n c744060T0n = new C744060T0n();
        this.r = c744060T0n;
        C744100T0r c744100T0r = new C744100T0r();
        this.q = c744100T0r;
        HandlerC285110Azi handlerC285110Azi = this.n;
        c744060T0n.LJIILLIIL = this;
        c744060T0n.LJIILJJIL = handlerC285110Azi;
        c744100T0r.LJIIL = this;
        c744060T0n.LJIJI = new C744090T0q(this);
        if ((this.u instanceof C0RNW) && (textStickerData = this.k) != null && textStickerData.isDisallowEdit()) {
            ((C0RNW) this.u).LJIIJ = false;
        }
    }

    public final void LJJIIZ() {
        if (this.k != null) {
            C744130T0u c744130T0u = this.d;
            boolean z = this.r.LJIIIIZZ;
            c744130T0u.LJI = z;
            if (!z && !this.C) {
                int i = 0;
                if (SystemClock.elapsedRealtime() >= this.f2275t && !this.y) {
                    boolean zIsVisibleWhen = this.k.isVisibleWhen(this.s);
                    if (!zIsVisibleWhen) {
                        i = 8;
                    }
                    if (getVisibility() != i) {
                        setVisibility(i);
                    }
                    this.f2274m = zIsVisibleWhen;
                }
            }
        }
    }

    public RectF getBubbleShowLimitRect() {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
        RectF currentHelpBoxRect = getCurrentHelpBoxRect();
        int i = iArr[0];
        float f = i + currentHelpBoxRect.left;
        int i2 = this.o;
        float f2 = f - i2;
        int i3 = iArr[1];
        float f3 = i3 + currentHelpBoxRect.top;
        int i4 = this.p;
        return new RectF(f2, f3 - i4, (i + currentHelpBoxRect.right) - i2, (i3 + currentHelpBoxRect.bottom) - i4);
    }

    public RectF getMinTextRect() {
        C744040T0l c744040T0l = this.j;
        c744040T0l.getClass();
        RectF rectF = c744040T0l.LIZIZ;
        float f = rectF.left;
        float f2 = c744040T0l.LJIIJJI;
        return new RectF(f + f2, rectF.top + c744040T0l.LJIIZILJ, rectF.right - f2, rectF.bottom - c744040T0l.LJIJ);
    }

    public final void LJIIL() {
        C744100T0r c744100T0r = this.q;
        float f = this.a;
        float f2 = this.b;
        C744130T0u c744130T0u = this.d;
        float f3 = c744130T0u.LIZ;
        float f4 = c744130T0u.LIZIZ;
        c744100T0r.LJI = true;
        c744100T0r.LJII = false;
        c744100T0r.LJIIIIZZ = f;
        c744100T0r.LJIIIZ = f2;
        c744100T0r.LJIIJ = f4;
        c744100T0r.LJIIJJI = f3;
        float f5 = 15;
        c744100T0r.LIZ = f3 / f5;
        c744100T0r.LIZIZ = f4 / f5;
        c744100T0r.LIZJ = (f - c744100T0r.LJ) / f5;
        c744100T0r.LIZLLL = (f2 - c744100T0r.LJFF) / f5;
        c744100T0r.LJIIL.invalidate();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(250L);
        objectAnimatorOfFloat.start();
    }

    public final void LJIILIIL() {
        C744100T0r c744100T0r = this.q;
        c744100T0r.LJII = true;
        c744100T0r.LJI = false;
        float f = 15;
        c744100T0r.LIZ = (-c744100T0r.LJIIJJI) / f;
        c744100T0r.LIZIZ = (-c744100T0r.LJIIJ) / f;
        c744100T0r.LIZJ = (-(c744100T0r.LJIIIIZZ - c744100T0r.LJ)) / f;
        c744100T0r.LIZLLL = (-(c744100T0r.LJIIIZ - c744100T0r.LJFF)) / f;
        c744100T0r.LJIIL.invalidate();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.start();
    }

    public final boolean LJIILLIIL() {
        boolean z;
        if (!this.A && !this.B && !this.z && !this.r.LIZIZ()) {
            z = false;
        } else {
            z = true;
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextStickerView->isCanMove: rC: ");
        sb.append(this.A);
        sb.append(", mSC: ");
        sb.append(this.B);
        sb.append(", mMC: ");
        sb.append(this.z);
        sb.append(", mMH: ");
        sb.append(this.r.LIZIZ());
        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
        return z;
    }

    public TextStickerData LJIIJJI() {
        if (this.k == null) {
            TextStickerData textStickerData = new TextStickerData("", this.g.getFlag(), this.h, this.d.LIZLLL, this.i);
            this.k = textStickerData;
            textStickerData.setTextWrapList(getTextWrapList());
            if (C728670SbO.LIZIZ() != null) {
                C728670SbO.LIZIZ().LIZ(new IllegalStateException("Why are you running here?"));
            }
        }
        this.k.setX(this.a);
        this.k.setLeftAxis(this.c);
        this.k.setY(this.b);
        this.k.setRotation(this.d.LIZIZ);
        this.k.setScale(this.d.LIZ);
        this.k.setTextWrapList(getTextWrapList());
        this.k.setBgMode(this.g.getFlag());
        this.k.setColor(this.h);
        this.k.setAlign(this.d.LIZLLL);
        this.k.setFontTypeWithIdAndPath(this.i);
        this.k.setFontSize(this.d.LJ);
        return this.k;
    }

    public void setCenterX(float f) {
        this.a = f;
    }

    public void setCenterY(float f) {
        this.b = f;
    }

    public void setEnableEdit(boolean z) {
        this.f2274m = z;
    }

    public void setPlayPosition(long j) {
        this.s = j;
    }

    public void setShouldHideView(boolean z) {
        this.y = z;
    }

    public void setOnEditClickListener(InterfaceC744180T0z interfaceC744180T0z) {
        this.r.LIZ = interfaceC744180T0z;
    }

    public void setOnEffectTextGestureListener(C0T1C c0t1c) {
        this.r.LJIJJ = c0t1c;
    }

    @Override // X.C744030T0k
    public final void LIZ(Canvas canvas) {
        this.d.LJI = this.r.LJIIIIZZ;
        super.LIZ(canvas);
    }

    @Override // X.C744030T0k
    public final void LIZLLL(TextStickerData textStickerData) {
        setAnimXY(this.k.getEditCenterPoint());
        super.LIZLLL(textStickerData);
    }

    @Override // X.C0SX1
    public void setAlpha(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.3137255f;
        }
        LJJIIZI(f, false);
    }

    @Override // X.C0SWV
    public final int LIZIZ(int i) {
        if (getData() != null && getData().hasTimeData()) {
            return getData().getUiEndTime();
        }
        return i;
    }

    @Override // X.C0SWV
    public final int LJII(int i) {
        if (getData() != null && getData().hasTimeData()) {
            return getData().getEndTime();
        }
        return i;
    }

    public final void LJJIJ(float f) {
        C744130T0u c744130T0u = this.d;
        c744130T0u.LIZIZ = f;
        if (f > 180.0f) {
            c744130T0u.LIZIZ = f - 360.0f;
        }
        float f2 = c744130T0u.LIZIZ;
        if (f2 < -180.0f) {
            c744130T0u.LIZIZ = f2 + 360.0f;
        }
    }

    public void setAnimXY(Point point) {
        C744100T0r c744100T0r = this.q;
        PointF pointFLJIILJJIL = c744100T0r.LJIIL.LJIILJJIL(point.x, point.y);
        c744100T0r.LJ = pointFLJIILJJIL.x;
        c744100T0r.LJFF = pointFLJIILJJIL.y;
    }

    public void setShowHelpBox(boolean z) {
        this.r.LIZLLL(z);
        if (!z) {
            this.f2275t = SystemClock.elapsedRealtime();
            this.n.postDelayed(new ARunnableS353S0100000_17(this, 1), 1000L);
        }
    }

    public void setTouching(boolean z) {
        if (z == this.C) {
            return;
        }
        this.C = z;
        if (!z) {
            this.f2275t = SystemClock.elapsedRealtime();
            this.n.postDelayed(new ARunnableS353S0100000_17(this, 1), 1000L);
        }
    }

    public final boolean LJJIFFI(C1FYP c1fyp) {
        if (!LJJIJIIJIL()) {
            return false;
        }
        this.A = LJIIZILJ(c1fyp.LJIILJJIL, c1fyp.LJIILL);
        this.r.LIZJ(c1fyp.LJIILJJIL, c1fyp.LJIILL);
        if (!this.A && !this.z && !this.r.LIZIZ()) {
            return false;
        }
        return true;
    }

    public final void LJJII(float f) {
        if (!LJJIJIIJIL()) {
            return;
        }
        C744130T0u c744130T0u = this.d;
        float f2 = c744130T0u.LIZIZ - f;
        c744130T0u.LIZIZ = f2;
        if (f2 > 180.0f) {
            c744130T0u.LIZIZ = f2 - 360.0f;
        }
        float f3 = c744130T0u.LIZIZ;
        if (f3 < -180.0f) {
            c744130T0u.LIZIZ = f3 + 360.0f;
        }
        invalidate();
    }

    public final boolean LJJIIJ(ScaleGestureDetector scaleGestureDetector) {
        if (!LJJIJIIJIL()) {
            return false;
        }
        this.B = LJIIZILJ(scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
        this.r.LIZJ(scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
        if (!this.B && !this.z && !this.r.LIZIZ()) {
            return false;
        }
        return true;
    }

    @Override // X.C744030T0k, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        C744100T0r c744100T0r = this.q;
        C744130T0u c744130T0u = this.d;
        c744100T0r.LIZIZ(c744130T0u.LIZ, c744130T0u.LIZIZ, this.a, this.b);
        C744100T0r c744100T0r2 = this.q;
        C744130T0u c744130T0u2 = this.d;
        c744100T0r2.LIZ(c744130T0u2.LIZ, c744130T0u2.LIZIZ, this.a, this.b);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.v.TextStickerView", "com_ss_android_ugc_aweme_editSticker_text_view_TextStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C744030T0k, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.v.TextStickerView", "com_ss_android_ugc_aweme_editSticker_text_view_TextStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final boolean LJIJJ(MotionEvent motionEvent) {
        if (!LJJIJIIJIL()) {
            return false;
        }
        this.w = new C726610SVk(getStickerRotate(), getStickerScale(), getCenterX(), getCenterY());
        motionEvent.getY();
        motionEvent.getRawY();
        boolean zLIZJ = this.r.LIZJ(motionEvent.getX(), motionEvent.getY());
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextStickerView->onDown: result: ");
        sb.append(zLIZJ);
        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
        if (zLIZJ) {
            setTouching(true);
        }
        return zLIZJ;
    }

    public final boolean LJJI(float f) {
        if (!LJJIJIIJIL()) {
            return false;
        }
        float degrees = (float) Math.toDegrees(f);
        if (Math.abs(degrees) > 10.0f) {
            degrees = 0.0f;
        }
        if (!this.A && !this.z && !this.r.LIZIZ()) {
            return false;
        }
        C744130T0u c744130T0u = this.d;
        C744060T0n c744060T0n = this.r;
        float f2 = c744130T0u.LIZIZ;
        if (-1 != c744060T0n.LIZ.LIZJ(c744060T0n.LJIILLIIL, false, true)) {
            degrees = c744060T0n.LIZ.LIZ(degrees);
        }
        float f3 = f2 - degrees;
        if (f3 > 180.0f) {
            f3 -= 360.0f;
        }
        if (f3 < -180.0f) {
            f3 += 360.0f;
        }
        c744060T0n.LIZLLL(false);
        C0T1C c0t1c = c744060T0n.LJIJJ;
        if (c0t1c != null) {
            c0t1c.LJJJZ();
        }
        c744130T0u.LIZIZ = f3;
        invalidate();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
    
        if (r4.d.LIZ < 0.4f) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIII(android.view.ScaleGestureDetector r5) {
        /*
            r4 = this;
            boolean r0 = r4.LJJIJIIJIL()
            r2 = 0
            if (r0 != 0) goto L8
            return r2
        L8:
            boolean r0 = r4.B
            r3 = 1
            if (r0 != 0) goto L19
            boolean r0 = r4.z
            if (r0 != 0) goto L19
            X.0T0n r0 = r4.r
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto L2e
        L19:
            float r1 = r5.getScaleFactor()
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L2f
            X.0T0u r0 = r4.d
            float r1 = r0.LIZ
            r0 = 1053609165(0x3ecccccd, float:0.4)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L3a
        L2e:
            return r2
        L2f:
            X.0T0u r0 = r4.d
            float r1 = r0.LIZ
            r0 = 1093664768(0x41300000, float:11.0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L3a
            return r2
        L3a:
            X.0T0u r2 = r4.d
            float r1 = r2.LIZ
            float r0 = r5.getScaleFactor()
            float r1 = r1 * r0
            r2.LIZ = r1
            r4.invalidate()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C744010T0i.LJJIII(android.view.ScaleGestureDetector):boolean");
    }

    public final boolean LJJIIJZLJL(MotionEvent motionEvent) {
        boolean z;
        C726610SVk c726610SVk;
        boolean z2;
        int iLIZLLL;
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextStickerView->onUp: rawX: ");
        sb.append(motionEvent.getRawX());
        sb.append(", rawY: ");
        sb.append(motionEvent.getRawY());
        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
        this.v.set(motionEvent.getRawX(), motionEvent.getRawY());
        if (!LJJIJIIJIL()) {
            return false;
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("TextStickerView->onUp: mMoveHandler.isNotIDLEMode()=");
        boolean z3 = true;
        if (this.r.LJIIIZ != 2) {
            z = true;
        } else {
            z = false;
        }
        sb2.append(z);
        sb2.append(",downLocationData=");
        sb2.append(this.w);
        interfaceC699930RQuLJFF2.d(StringBuilderCache.release(sb2));
        if (this.r.LJIIIZ != 2 && (c726610SVk = this.w) != null) {
            float centerX = getCenterX();
            C726610SVk c726610SVk2 = this.w;
            c726610SVk.LIZJ = centerX - c726610SVk2.LIZJ;
            float centerY = getCenterY();
            C726610SVk c726610SVk3 = this.w;
            c726610SVk2.LIZLLL = centerY - c726610SVk3.LIZLLL;
            C744060T0n c744060T0n = this.r;
            c744060T0n.LJIJ = true;
            if (c744060T0n.LIZ != null && c744060T0n.LIZIZ()) {
                RectF helpRect = c744060T0n.LJIILLIIL.getHelpRect();
                C733580SjJ.LIZJ(helpRect.centerX(), helpRect.centerY(), c744060T0n.LJIILLIIL.getStickerRotate(), helpRect);
                C733580SjJ.LIZLLL(c744060T0n.LJIILLIIL.getStickerScale(), helpRect);
                InterfaceC699930RQu interfaceC699930RQuLJFF3 = CukaieManifest.LJFF();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("TextStickerView->processUp: isBeforeMoveHelpBoxStatus: ");
                sb3.append(c744060T0n.LJIIZILJ);
                interfaceC699930RQuLJFF3.d(StringBuilderCache.release(sb3));
                InterfaceC744180T0z interfaceC744180T0z = c744060T0n.LIZ;
                C744010T0i c744010T0i = c744060T0n.LJIILLIIL;
                int i = c744060T0n.LJIIJJI + ((int) c744060T0n.LJI);
                int i2 = c744060T0n.LJIIL + ((int) c744060T0n.LJII);
                c744060T0n.LIZ();
                interfaceC744180T0z.LIZLLL(c744010T0i, helpRect, new C727320SYd(i, i2, true, false, false), c726610SVk3);
                if (c744060T0n.LJIIZILJ) {
                    c744060T0n.LIZ();
                    c744060T0n.LIZLLL(false);
                    c744060T0n.LJIIZILJ = false;
                }
                c744060T0n.LIZ.LIZJ(c744060T0n.LJIILLIIL, true, false);
                z2 = true;
            } else {
                z2 = false;
            }
            if (c744060T0n.LJIILIIL) {
                long jCurrentTimeMillis = System.currentTimeMillis() - c744060T0n.LJFF;
                int iAbs = (int) Math.abs(motionEvent.getX() - (c744060T0n.LIZLLL + c744060T0n.LJIIJJI));
                InterfaceC726820SWf interfaceC726820SWf = C0T31.LIZJ;
                if (interfaceC726820SWf != null) {
                    iLIZLLL = interfaceC726820SWf.LIZLLL();
                } else {
                    iLIZLLL = 0;
                }
                int iAbs2 = (int) Math.abs((motionEvent.getY() - iLIZLLL) - (c744060T0n.LJ + c744060T0n.LJIIL));
                InterfaceC699930RQu interfaceC699930RQuLJFF4 = CukaieManifest.LJFF();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("TextStickerView->processUp: moveTime: ");
                sb4.append(jCurrentTimeMillis);
                sb4.append(", dx: ");
                sb4.append(iAbs);
                sb4.append(", dy: ");
                sb4.append(iAbs2);
                interfaceC699930RQuLJFF4.d(StringBuilderCache.release(sb4));
                if (jCurrentTimeMillis <= 200 && (iAbs <= 5 || iAbs2 <= 5)) {
                    if (!c744060T0n.LJIIIIZZ) {
                        c744060T0n.LIZ();
                        InterfaceC744180T0z interfaceC744180T0z2 = c744060T0n.LIZ;
                        if (interfaceC744180T0z2 != null) {
                            interfaceC744180T0z2.LJI(c744060T0n.LJIILLIIL, false);
                        }
                        c744060T0n.LIZLLL(true);
                    } else {
                        if (c744060T0n.LIZ != null) {
                            new C738060SqX().LIZ.storeBoolean("text_sticker_hint_set", true);
                            c744060T0n.LIZ.LJI(c744060T0n.LJIILLIIL, true);
                        }
                        c744060T0n.LIZLLL(false);
                    }
                    C0T1C c0t1c = c744060T0n.LJIJJ;
                    if (c0t1c != null) {
                        c0t1c.onClick();
                    }
                }
            } else {
                z3 = z2;
            }
            C0T1C c0t1c2 = c744060T0n.LJIJJ;
            if (c0t1c2 != null) {
                c0t1c2.LJJJLZIJ();
            }
            InterfaceC699930RQu interfaceC699930RQuLJFF5 = CukaieManifest.LJFF();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("TextStickerView->processUp: result: ");
            sb5.append(z3);
            interfaceC699930RQuLJFF5.d(StringBuilderCache.release(sb5));
        } else {
            z3 = false;
        }
        this.A = false;
        this.z = false;
        this.B = false;
        C744060T0n c744060T0n2 = this.r;
        c744060T0n2.LJI = 0.0f;
        c744060T0n2.LJII = 0.0f;
        setTouching(false);
        InterfaceC699930RQu interfaceC699930RQuLJFF6 = CukaieManifest.LJFF();
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("TextStickerView->onUp: result: ");
        sb6.append(z3);
        interfaceC699930RQuLJFF6.d(StringBuilderCache.release(sb6));
        return z3;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x023e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIJJLI(X.C1FYK r18) {
        /*
            Method dump skipped, instructions count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C744010T0i.LJIJJLI(X.1FYK):boolean");
    }

    public final void LJJIIZI(float f, boolean z) {
        if (z) {
            setAlpha(1.0f);
        } else {
            setAlpha(f);
        }
    }

    public PointF LJIILJJIL(float f, float f2) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, new int[2]);
        return new PointF(f - r1[0], f2 - r1[1]);
    }

    public final void LJJIJIIJI(int i, int i2) {
        this.o = i;
        this.p = i2;
        C744060T0n c744060T0n = this.r;
        c744060T0n.LJIIJJI = i;
        c744060T0n.LJIIL = i2;
        TextStickerData textStickerData = this.k;
        if (textStickerData != null && textStickerData.getEditCenterPoint() != null) {
            setAnimXY(this.k.getEditCenterPoint());
        }
    }

    public C744010T0i(Context context, TextStickerData textStickerData) {
        super(context, textStickerData);
        this.f2274m = true;
        this.v = new PointF();
        this.x = false;
        C744300T1l.LIZ++;
        this.y = false;
        new C744170T0y(0);
        this.n = null;
        this.d.LJII = false;
        LJIILL();
        C706770RhA.LJIIIZ(context);
        C706770RhA.LJI(context);
        context.getSystemService("vibrator");
    }

    public boolean LJIIZILJ(float f, float f2) {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextStickerView->isContainRect: y: ");
        sb.append(f2);
        sb.append(", deltaY: ");
        sb.append(this.p);
        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
        return LJIJI(f, f2 - this.p, getHelpRect());
    }

    public boolean LJIJ(float f, float f2) {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextStickerView->isContainRotateRect: x: ");
        sb.append(f);
        sb.append(", y:");
        sb.append(f2);
        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
        return LJIJI(f, f2, getHelpRect());
    }

    public final boolean LJIL(float f, float f2) {
        if (!LJJIJIIJIL()) {
            return false;
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextStickerView->getYFromRawY2: ");
        sb.append(f2);
        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
        this.z = LJIIZILJ(f, f2);
        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("TextStickerView->onMoveBegin: ");
        sb2.append(this.z);
        interfaceC699930RQuLJFF2.d(StringBuilderCache.release(sb2));
        this.r.LIZJ(f, f2);
        boolean zLJIILLIIL = LJIILLIIL();
        InterfaceC699930RQu interfaceC699930RQuLJFF3 = CukaieManifest.LJFF();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("TextStickerView->onMoveBegin result: ");
        sb3.append(zLJIILLIIL);
        interfaceC699930RQuLJFF3.d(StringBuilderCache.release(sb3));
        return zLJIILLIIL;
    }

    public final void LJJ(float f, float f2) {
        C744060T0n c744060T0n;
        C744010T0i c744010T0i;
        if (LJJIJIIJIL() && (c744010T0i = (c744060T0n = this.r).LJIILLIIL) != null) {
            float f3 = c744060T0n.LJI + f;
            float f4 = c744060T0n.LJII + f2;
            RectF helpRect = c744010T0i.getHelpRect();
            C733580SjJ.LIZJ(helpRect.centerX(), helpRect.centerY(), c744060T0n.LJIILLIIL.getStickerRotate(), helpRect);
            C733580SjJ.LIZLLL(c744060T0n.LJIILLIIL.getStickerScale(), helpRect);
            c744060T0n.LJIIIZ = 3;
            c744060T0n.LIZIZ = f3 - c744060T0n.LJI;
            c744060T0n.LIZJ = f4 - c744060T0n.LJII;
            C744010T0i c744010T0i2 = c744060T0n.LJIILLIIL;
            c744010T0i2.setCenterX(c744010T0i2.getCenterX() + c744060T0n.LIZIZ);
            C744010T0i c744010T0i3 = c744060T0n.LJIILLIIL;
            c744010T0i3.setCenterY(c744010T0i3.getCenterY() + c744060T0n.LIZJ);
            c744060T0n.LJIILLIIL.invalidate();
            c744060T0n.LJI = f3;
            c744060T0n.LJII = f4;
        }
    }

    @Override // X.C0SWV
    public final void LIZJ(InterfaceC726530SVc interfaceC726530SVc, int i, int i2) {
        LIZLLL((TextStickerData) interfaceC726530SVc);
    }

    public final boolean LJIJI(float f, float f2, RectF rectF) {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextStickerView->isContainRotateRect: x: ");
        sb.append(f);
        sb.append(", y: ");
        sb.append(f2);
        sb.append(", rotate: ");
        sb.append(this.d.LIZIZ);
        sb.append(", rectF: ");
        sb.append(rectF.toString());
        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
        boolean zLIZ = C733580SjJ.LIZ(f, f2, this.d.LIZIZ, rectF);
        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("TextStickerView->isContainRotateRect: result: ");
        sb2.append(zLIZ);
        interfaceC699930RQuLJFF2.d(StringBuilderCache.release(sb2));
        return zLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0T10] */
    public C744010T0i(Context context, HandlerC285110Azi handlerC285110Azi, TextStickerData textStickerData, boolean z) {
        super(context, textStickerData);
        this.f2274m = true;
        this.v = new PointF();
        this.x = false;
        C744300T1l.LIZ++;
        this.y = false;
        new C744170T0y(0);
        this.n = handlerC285110Azi;
        this.d.LJII = z;
        if (C0T31.LIZ().LIZIZ != null) {
            C0RNW c0rnwLIZ = C0T31.LIZ().LIZIZ.LIZ(this, new C0QQD() { // from class: X.0T10
                @Override // X.C0QQD
                public final void LJFF() {
                }

                @Override // X.C0QQD
                public final void LIZ() {
                    C744010T0i c744010T0i = this.LIZ;
                    InterfaceC744180T0z interfaceC744180T0z = c744010T0i.r.LIZ;
                    if (interfaceC744180T0z != null) {
                        interfaceC744180T0z.LJIIIIZZ(c744010T0i);
                    }
                }

                @Override // X.C0QQD
                public final void LIZIZ() {
                    C744010T0i c744010T0i = this.LIZ;
                    InterfaceC744180T0z interfaceC744180T0z = c744010T0i.r.LIZ;
                    if (interfaceC744180T0z != null) {
                        interfaceC744180T0z.LJ(c744010T0i);
                    }
                }

                @Override // X.C0QQD
                public final void LIZJ() {
                    C744010T0i c744010T0i = this.LIZ;
                    InterfaceC744180T0z interfaceC744180T0z = c744010T0i.r.LIZ;
                    if (interfaceC744180T0z != null) {
                        interfaceC744180T0z.LJII(c744010T0i);
                    }
                }

                @Override // X.C0QQD
                public final void LJ() {
                    C744010T0i c744010T0i = this.LIZ;
                    if (c744010T0i.r.LIZ != null) {
                        c744010T0i.getClass();
                        C744010T0i c744010T0i2 = this.LIZ;
                        c744010T0i2.r.LIZ.LJI(c744010T0i2, true);
                    }
                }
            });
            this.u = c0rnwLIZ;
            c0rnwLIZ.LIZJ = this.d.LJII;
        }
        LJIILL();
        C706770RhA.LJIIIZ(context);
        C706770RhA.LJI(context);
        context.getSystemService("vibrator");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0T10] */
    public C744010T0i(FragmentActivity fragmentActivity, HandlerC285110Azi handlerC285110Azi, TextStickerData textStickerData, C744160T0x c744160T0x, C744170T0y c744170T0y) {
        super(fragmentActivity, textStickerData);
        this.f2274m = true;
        this.v = new PointF();
        this.x = false;
        C744300T1l.LIZ++;
        this.y = false;
        this.n = handlerC285110Azi;
        this.d.LJII = c744170T0y.LJFF;
        if (c744170T0y.LJ) {
            C0RNW c0rnwLIZ = c744160T0x.LIZ(this, new C0QQD() { // from class: X.0T10
                @Override // X.C0QQD
                public final void LJFF() {
                }

                @Override // X.C0QQD
                public final void LIZ() {
                    C744010T0i c744010T0i = this.LIZ;
                    InterfaceC744180T0z interfaceC744180T0z = c744010T0i.r.LIZ;
                    if (interfaceC744180T0z != null) {
                        interfaceC744180T0z.LJIIIIZZ(c744010T0i);
                    }
                }

                @Override // X.C0QQD
                public final void LIZIZ() {
                    C744010T0i c744010T0i = this.LIZ;
                    InterfaceC744180T0z interfaceC744180T0z = c744010T0i.r.LIZ;
                    if (interfaceC744180T0z != null) {
                        interfaceC744180T0z.LJ(c744010T0i);
                    }
                }

                @Override // X.C0QQD
                public final void LIZJ() {
                    C744010T0i c744010T0i = this.LIZ;
                    InterfaceC744180T0z interfaceC744180T0z = c744010T0i.r.LIZ;
                    if (interfaceC744180T0z != null) {
                        interfaceC744180T0z.LJII(c744010T0i);
                    }
                }

                @Override // X.C0QQD
                public final void LJ() {
                    C744010T0i c744010T0i = this.LIZ;
                    if (c744010T0i.r.LIZ != null) {
                        c744010T0i.getClass();
                        C744010T0i c744010T0i2 = this.LIZ;
                        c744010T0i2.r.LIZ.LJI(c744010T0i2, true);
                    }
                }
            });
            this.u = c0rnwLIZ;
            c0rnwLIZ.LIZJ = c744170T0y.LJFF;
        }
        LJIILL();
        C706770RhA.LJIIIZ(fragmentActivity);
        C706770RhA.LJI(fragmentActivity);
        fragmentActivity.getSystemService("vibrator");
    }
}
