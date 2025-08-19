package com.bytedance.android.livesdk.chatroom.ui;

import X.C0E4J;
import X.C0XNL;
import X.C1254720ieB;
import X.C1261570ipE;
import X.C1621630sBy;
import X.C19758612Cf;
import X.C2294391Ekc;
import X.InterfaceC1621510sBm;
import X.InterfaceC21230217vt;
import X.RunnableC2294371Eka;
import X.ViewOnClickListenerC303160Bnj;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class LiveSwitchButton extends View implements Checkable {
    public static final int H0 = (int) LIZIZ(58.0f);
    public static final int L0 = (int) LIZIZ(36.0f);
    public float A;
    public Paint B;
    public Paint C;
    public C2294391Ekc D;
    public C2294391Ekc E;
    public C2294391Ekc F;
    public int G;
    public ValueAnimator H;
    public final ArgbEvaluator I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f6348J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f6349O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public InterfaceC1621510sBm S;
    public View.OnClickListener T;
    public InterfaceC21230217vt U;
    public long V;
    public final RunnableC2294371Eka W;
    public int a;
    public int b;
    public int c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f6350m;
    public int n;
    public int o;
    public int p;
    public float q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public float f6351t;
    public float u;
    public float v;
    public float w;
    public int x;
    public int y;
    public float z;

    @Override // android.view.View
    public final void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
    }

    public boolean getEnableTouchEvent() {
        return this.R;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f6348J;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        LJ(true, true);
    }

    public final void LIZ() {
        InterfaceC1621510sBm interfaceC1621510sBm = this.S;
        if (interfaceC1621510sBm != null) {
            this.Q = true;
            interfaceC1621510sBm.onCheckedChanged(this, isChecked());
        }
        this.Q = false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (C19758612Cf.LIZ.getValue().booleanValue() && this.T == null) {
            toggle();
        }
        return super.performClick();
    }

    public final void LIZLLL() {
        boolean z;
        int i = this.G;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        if (z || i == 1 || i == 3) {
            if (this.H.isRunning()) {
                this.H.cancel();
            }
            this.G = 3;
            this.E.LIZ(this.D);
            if (isChecked()) {
                setCheckedViewState(this.F);
            } else {
                setUncheckViewState(this.F);
            }
            this.H.start();
        }
    }

    public void setCheckedButtonColor(int i) {
        this.y = i;
    }

    public void setEnableDrag(boolean z) {
        this.L = z;
    }

    public void setEnableEffect(boolean z) {
        this.K = z;
    }

    public void setEnableTouchEvent(boolean z) {
        this.R = z;
    }

    public void setOnCheckedChangeListener(InterfaceC1621510sBm interfaceC1621510sBm) {
        this.S = interfaceC1621510sBm;
    }

    public void setSwitchBackgroundColor(int i) {
        this.k = i;
    }

    public void setToggleEventInterceptor(InterfaceC21230217vt interfaceC21230217vt) {
        this.U = interfaceC21230217vt;
    }

    public void setUncheckButtonColor(int i) {
        this.x = i;
    }

    public static float LIZIZ(float f) {
        return TypedValue.applyDimension(1, f, C1621630sBy.LJIIJ());
    }

    private void setCheckedViewState(C2294391Ekc c2294391Ekc) {
        c2294391Ekc.LIZLLL = this.d;
        c2294391Ekc.LIZIZ = this.f6350m;
        c2294391Ekc.LIZJ = this.o;
        c2294391Ekc.LIZ = this.A;
        this.B.setColor(this.y);
    }

    private void setUncheckViewState(C2294391Ekc c2294391Ekc) {
        c2294391Ekc.LIZLLL = 0.0f;
        c2294391Ekc.LIZIZ = this.l;
        c2294391Ekc.LIZJ = 0;
        c2294391Ekc.LIZ = this.z;
        this.B.setColor(this.x);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (z == isChecked()) {
            postInvalidate();
        } else {
            LJ(this.K, false);
        }
    }

    public void setShadowEffect(boolean z) {
        if (this.M == z) {
            return;
        }
        this.M = z;
        if (z) {
            this.B.setShadowLayer(this.a, 0.0f, this.b, this.c);
        } else {
            this.B.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        }
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        View.OnClickListener viewOnClickListenerC303160Bnj;
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            viewOnClickListenerC303160Bnj = new C0E4J(this, onClickListener);
        } else {
            viewOnClickListenerC303160Bnj = onClickListener;
        }
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && (iUITrackerServiceLIZ.enableClickHook() || ViewClickLancet.isUserMonkeyFunc(iUITrackerServiceLIZ))) {
            viewOnClickListenerC303160Bnj = new OnClickListenerDelegate(this, viewOnClickListenerC303160Bnj);
        }
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && LocalTest.get().isAdSnapShotInited()) {
            viewOnClickListenerC303160Bnj = new AdViewOnClickDelegate(viewOnClickListenerC303160Bnj);
        } else {
            if (viewOnClickListenerC303160Bnj != null) {
            }
            super.setOnClickListener(viewOnClickListenerC303160Bnj);
            this.T = onClickListener;
        }
        if (C1254720ieB.LIZIZ) {
            viewOnClickListenerC303160Bnj = new ViewOnClickListenerC303160Bnj(viewOnClickListenerC303160Bnj);
        }
        super.setOnClickListener(viewOnClickListenerC303160Bnj);
        this.T = onClickListener;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.C.setStrokeWidth(this.n);
        this.C.setStyle(Paint.Style.FILL);
        this.C.setColor(this.k);
        float f = this.f;
        float f2 = this.g;
        float f3 = this.h;
        float f4 = this.i;
        float f5 = this.d;
        canvas.drawRoundRect(f, f2, f3, f4, f5, f5, this.C);
        this.C.setStyle(Paint.Style.STROKE);
        this.C.setColor(this.l);
        float f6 = this.f;
        float f7 = this.g;
        float f8 = this.h;
        float f9 = this.i;
        float f10 = this.d;
        canvas.drawRoundRect(f6, f7, f8, f9, f10, f10, this.C);
        if (this.N) {
            int i = this.r;
            float f11 = this.s;
            float f12 = this.h - this.f6351t;
            float f13 = this.j;
            float f14 = this.u;
            Paint paint = this.C;
            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(i);
            paint.setStrokeWidth(f11);
            canvas.drawCircle(f12, f13, f14, paint);
        }
        float f15 = this.D.LIZLLL * 0.5f;
        this.C.setStyle(Paint.Style.STROKE);
        this.C.setColor(this.D.LIZIZ);
        this.C.setStrokeWidth(this.n + (f15 * 2.0f));
        float f16 = this.f + f15;
        float f17 = this.g + f15;
        float f18 = this.h - f15;
        float f19 = this.i - f15;
        float f20 = this.d;
        canvas.drawRoundRect(f16, f17, f18, f19, f20, f20, this.C);
        this.C.setStyle(Paint.Style.FILL);
        this.C.setStrokeWidth(1.0f);
        float f21 = this.f;
        float f22 = this.g;
        float f23 = this.d * 2.0f;
        canvas.drawArc(f21, f22, f21 + f23, f22 + f23, 90.0f, 180.0f, true, this.C);
        float f24 = this.f;
        float f25 = this.d;
        float f26 = this.g;
        canvas.drawRect(f24 + f25, f26, this.D.LIZ, f26 + (f25 * 2.0f), this.C);
        if (this.N) {
            int i2 = this.D.LIZJ;
            float f27 = this.p;
            float f28 = this.f + this.d;
            float f29 = f28 - this.v;
            float f30 = this.j;
            float f31 = this.q;
            Paint paint2 = this.C;
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setColor(i2);
            paint2.setStrokeWidth(f27);
            canvas.drawLine(f29, f30 - f31, f28 - this.w, f30 + f31, paint2);
        }
        float f32 = this.D.LIZ;
        float f33 = this.j;
        canvas.drawCircle(f32, f33, this.e, this.B);
        this.C.setStyle(Paint.Style.STROKE);
        this.C.setStrokeWidth(1.0f);
        this.C.setColor(-2236963);
        canvas.drawCircle(f32, f33, this.e, this.C);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (isEnabled() && !this.R) {
            View.OnClickListener onClickListener = this.T;
            if (onClickListener != null) {
                onClickListener.onClick(this);
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 0) {
                    if (actionMasked != 1) {
                        if (actionMasked != 2) {
                            if (actionMasked == 3) {
                                this.f6349O = false;
                                TimonTransmit.android_view_View_removeCallbacks(this, this.W);
                                int i = this.G;
                                if (i == 1 || i == 3 || i == 2) {
                                    LIZLLL();
                                }
                            }
                        } else {
                            float x = motionEvent.getX();
                            int i2 = this.G;
                            if (i2 != 1 && i2 != 3) {
                                if (i2 == 2) {
                                    float fMax = Math.max(0.0f, Math.min(1.0f, x / getWidth()));
                                    C2294391Ekc c2294391Ekc = this.D;
                                    float f = this.z;
                                    c2294391Ekc.LIZ = f + ((this.A - f) * fMax);
                                    c2294391Ekc.LIZIZ = ((Integer) this.I.evaluate(fMax, Integer.valueOf(this.l), Integer.valueOf(this.f6350m))).intValue();
                                    postInvalidate();
                                }
                            } else {
                                float fMax2 = Math.max(0.0f, Math.min(1.0f, x / getWidth()));
                                C2294391Ekc c2294391Ekc2 = this.D;
                                float f2 = this.z;
                                c2294391Ekc2.LIZ = f2 + ((this.A - f2) * fMax2);
                            }
                        }
                    } else {
                        this.f6349O = false;
                        TimonTransmit.android_view_View_removeCallbacks(this, this.W);
                        if (System.currentTimeMillis() - this.V <= 300) {
                            if (C19758612Cf.LIZ.getValue().booleanValue()) {
                                performClick();
                            } else {
                                toggle();
                            }
                        } else {
                            int i3 = this.G;
                            if (i3 == 2) {
                                if (Math.max(0.0f, Math.min(1.0f, motionEvent.getX() / getWidth())) > 0.5f) {
                                    z = true;
                                }
                                if (z == isChecked()) {
                                    LIZLLL();
                                } else {
                                    this.f6348J = z;
                                    if (this.H.isRunning()) {
                                        this.H.cancel();
                                    }
                                    this.G = 4;
                                    this.E.LIZ(this.D);
                                    if (isChecked()) {
                                        setCheckedViewState(this.F);
                                    } else {
                                        setUncheckViewState(this.F);
                                    }
                                    this.H.start();
                                }
                            } else if (i3 == 1 || i3 == 3) {
                                LIZLLL();
                            }
                        }
                    }
                } else {
                    this.f6349O = true;
                    this.V = System.currentTimeMillis();
                    TimonTransmit.android_view_View_removeCallbacks(this, this.W);
                    TimonTransmit.android_view_View_postDelayed(this, this.W, 100L);
                }
                z = true;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.LiveSwitchButton", "com_bytedance_android_livesdk_chatroom_ui_LiveSwitchButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode == 0 || mode == Integer.MIN_VALUE) {
            i = View.MeasureSpec.makeMeasureSpec(H0, 1073741824);
        }
        if (mode2 == 0 || mode2 == Integer.MIN_VALUE) {
            i2 = View.MeasureSpec.makeMeasureSpec(L0, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    public final void LJ(boolean z, boolean z2) {
        InterfaceC21230217vt interfaceC21230217vt;
        if (!isEnabled()) {
            return;
        }
        if (z2 && (interfaceC21230217vt = this.U) != null && interfaceC21230217vt.LIZ(!this.f6348J).booleanValue()) {
            return;
        }
        if (!this.Q) {
            if (!this.P) {
                this.f6348J = !this.f6348J;
                if (z2) {
                    LIZ();
                    return;
                }
                return;
            }
            if (this.H.isRunning()) {
                this.H.cancel();
            }
            if (this.K && z) {
                this.G = 5;
                this.E.LIZ(this.D);
                if (isChecked()) {
                    setUncheckViewState(this.F);
                } else {
                    setCheckedViewState(this.F);
                }
                this.H.start();
                return;
            }
            this.f6348J = !this.f6348J;
            if (isChecked()) {
                setCheckedViewState(this.D);
            } else {
                setUncheckViewState(this.D);
            }
            postInvalidate();
            if (z2) {
                LIZ();
                return;
            }
            return;
        }
        throw new RuntimeException("should NOT switch the state in method: [onCheckedChanged]!");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x005c  */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.1Eka] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveSwitchButton(android.content.Context r13, android.util.AttributeSet r14) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public static int LIZJ(TypedArray typedArray, int i, int i2) {
        if (typedArray == null) {
            return i2;
        }
        return typedArray.getColor(i, i2);
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(0, 0, 0, 0);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float fMax = Math.max(this.a + this.b, this.n);
        float f = i2 - fMax;
        float f2 = i - fMax;
        float f3 = (f - fMax) * 0.5f;
        this.d = f3;
        this.e = f3 - this.n;
        this.f = fMax;
        this.g = fMax;
        this.h = f2;
        this.i = f;
        this.j = (f + fMax) * 0.5f;
        this.z = fMax + f3;
        this.A = f2 - f3;
        if (isChecked()) {
            setCheckedViewState(this.D);
        } else {
            setUncheckViewState(this.D);
        }
        this.P = true;
        postInvalidate();
    }
}
