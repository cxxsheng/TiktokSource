package X;

import Y.ACListenerS88S0100000_52;
import Y.AObjectS529S0100000_52;
import Y.AObjectS53S0000000_52;
import Y.AUListenerS208S0100000_23;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.property.RecordLivePhotoShootButtonStyleA;
import com.ss.android.ugc.aweme.property.RecordLivePhotoShootButtonStyleB;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecordBigText;
import com.ss.android.ugc.aweme.setting.TakePhotoAnimationConfigExperiment;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.shootsource.CameraShootSource;
import com.ss.android.ugc.aweme.shortvideo.widget.NewQuickShootRecordLayout;
import com.ss.android.ugc.aweme.shortvideo.widget.QuickShootClickRecordTimeLimit1S;
import com.ss.android.ugc.aweme.shortvideo.widget.SplitShootClickRecordTimeExperiment;
import com.ss.android.ugc.aweme.shortvideo.widget.live.LiveAnimation;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import t.TimonTransmit;

/* renamed from: X.1IGp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractViewOnTouchListenerC2384681IGp extends AbstractC706800RhD implements View.OnTouchListener {
    public static int w4 = 350;
    public Paint A;
    public SweepGradient B;
    public Matrix C;
    public boolean C1;
    public final LiveAnimation C2;
    public boolean C3;
    public int D;
    public int E;
    public int F;
    public int G;
    public int G2;
    public float G3;
    public int H;
    public boolean H0;
    public final ArgbEvaluator H1;
    public long H2;
    public float H3;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f5033J;
    public int K;
    public int L;
    public boolean L0;
    public DashPathEffect L1;
    public int M;
    public ShortVideoContext N;

    /* renamed from: O, reason: collision with root package name */
    public float f5034O;
    public float P;
    public boolean P0;
    public ImageView P1;
    public boolean P2;
    public final int P3;
    public long Q;
    public long R;
    public int S;
    public final int T;
    public FrameLayout T1;
    public long T2;
    public final RectF U;
    public boolean V;
    public long V0;
    public float V1;
    public float V2;
    public final float V3;
    public long W;
    public long b1;
    public float b2;
    public final int b4;
    public final int[] g1;
    public float g2;
    public final int k4;
    public List<? extends C1IH2> l4;
    public boolean m4;
    public final boolean n;
    public RunnableC2384751IGw n4;
    public final String o;
    public float o3;
    public ScaleGestureDetector o4;
    public float p;
    public boolean p1;
    public float p2;
    public C1FYZ p4;
    public float q;
    public InterfaceC2384761IGx q4;
    public float r;
    public C1IH3 r4;
    public float s;
    public InterfaceC2384731IGu s4;

    /* renamed from: t, reason: collision with root package name */
    public int f5035t;
    public CameraShootSource t4;
    public int u;
    public boolean u1;
    public boolean u2;
    public final ACListenerS88S0100000_52 u4;
    public int v;
    public boolean v1;
    public boolean v2;
    public boolean v4;
    public int w;
    public int x;
    public Activity x1;
    public boolean x2;
    public Paint y;
    public InterfaceC688550Qss y1;
    public final int[] y2;
    public Paint z;

    @Override // X.C0R00
    public boolean LJI() {
        return false;
    }

    @Override // X.C0R00
    public boolean LJII() {
        return false;
    }

    public void LJJIJL(Canvas canvas, float f, float f2, Paint paint) {
    }

    public void LJJIL(Canvas canvas) {
    }

    public void LJJIZ(Canvas canvas) {
    }

    public void LJJJ(Canvas canvas) {
    }

    public void LJJJJJ() {
    }

    public void LJJJJJL() {
    }

    @Override // X.C0R00
    public void setPhotoModeStopRecordInterceptor(C0R0K c0r0k) {
    }

    @Override // X.C0R00
    public void setQuickRecordIconRes(int i) {
    }

    @Override // X.C0R00
    public final boolean LJIIIZ() {
        return this.v4;
    }

    @Override // X.C0R00
    public boolean LJIJJ() {
        return this.v1;
    }

    @Override // X.C0R00
    public int getCurrentScaleMode() {
        return this.w;
    }

    @Override // X.C0R00
    public int getLastMode() {
        return this.v;
    }

    @Override // X.C0R00
    public int getMode() {
        return this.u;
    }

    @Override // X.C0R00
    public void LJFF() {
        LJJJI();
        this.v2 = true;
    }

    public void LJJIIZI() {
        LJJIIZ(4);
    }

    public final void LJJJJIZL() {
        this.P2 = false;
        this.C3 = false;
    }

    @Override // X.C0R00
    public final void LIZ() {
        ((ValueAnimator) this.C2.LJIIZILJ.getValue()).cancel();
    }

    @Override // X.C0R00
    public final void LIZJ() {
        if (this.x == 1) {
            LJJIIJZLJL(0);
            this.L0 = true;
        }
    }

    @Override // X.C0R00
    public final void LJIIJ() {
        if (this.u != 5) {
            return;
        }
        LJJJJLI(this.v, this.p1, this.C1);
    }

    public final boolean LJJJJI() {
        if (!LJII() && !this.u1) {
            return false;
        }
        return true;
    }

    public final void LJJJJL() {
        int i = this.S;
        if (i != -1) {
            this.u = i;
            LJJJLZIJ();
            this.S = -1;
            invalidate();
        }
    }

    @Override // X.C0R00
    public void LJIILIIL() {
        LJJJJL();
        int i = this.f5035t;
        if (i == 3 || i == 2) {
            LJJIIZ(4);
            this.v4 = false;
        }
    }

    @Override // X.C0R00
    public void LJIIZILJ() {
        Paint paint = this.y;
        if (paint != null && this.z != null) {
            paint.setColor(this.D);
            this.z.setColor(this.E);
        }
    }

    @Override // X.C0R00
    public void LJIJ() {
        if (this.P1 != null && LJI()) {
            this.P1.setVisibility(0);
        }
    }

    @Override // X.C0R00
    public void LJIJI() {
        int i = this.f5035t;
        if (i == 1) {
            LJJIIZ(2);
            invalidate();
        } else if (i == 3 || i == 2) {
            LJJIIZ(4);
        }
    }

    public void LJJJI() {
        if (this.P1 != null && LJI()) {
            this.P1.setVisibility(8);
        }
    }

    public final boolean LJJJJ() {
        if (System.currentTimeMillis() - this.W < 300) {
            return true;
        }
        return false;
    }

    public void LJJJJZ() {
        Paint paint = this.y;
        if (paint != null && this.z != null) {
            paint.setColor(this.F);
            this.z.setColor(this.G);
        }
    }

    public DashPathEffect getDashPathEffect() {
        if (this.L1 == null) {
            this.L1 = new DashPathEffect(new float[]{5.0f, 5.0f}, 0.0f);
        }
        return this.L1;
    }

    @Override // X.C0R00
    public void LJIILJJIL() {
        LJJJJL();
        setHasBeenMoveScaled(false);
        this.s4.LIZLLL();
        int i = this.f5035t;
        if (i == 3 || i == 2) {
            LJJIIZ(4);
        }
        CameraShootSource cameraShootSource = this.t4;
        if (cameraShootSource == null || !cameraShootSource.LJFF()) {
            this.s4.LJI(true);
        }
        this.V0 = System.currentTimeMillis();
        invalidate();
    }

    public final void LJJJJLL() {
        Paint paint = this.y;
        if (paint != null && this.z != null) {
            paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061692));
            this.z.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061183));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0R00
    public long getActionDownTime() {
        InterfaceC688550Qss interfaceC688550Qss = this.y1;
        if (interfaceC688550Qss != null && interfaceC688550Qss.JW0().getValue() != 0) {
            return ((Long) this.y1.JW0().getValue()).longValue();
        }
        return this.b1;
    }

    public final void LJJJLIIL() {
        TakePhotoAnimationConfigExperiment takePhotoAnimationConfigExperiment = TakePhotoAnimationConfigExperiment.INSTANCE;
        long animationDuring = takePhotoAnimationConfigExperiment.getConfig().getAnimationDuring();
        if (animationDuring <= 0) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, takePhotoAnimationConfigExperiment.getConfig().getAnimationScale());
        valueAnimatorOfFloat.setDuration(animationDuring);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS208S0100000_23(this, 14));
        valueAnimatorOfFloat.start();
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new C1017150cT0(this));
    }

    public final void LJJJLZIJ() {
        if (LJII()) {
            w4 = ((Number) QuickShootClickRecordTimeLimit1S.LIZ.getValue()).intValue();
            return;
        }
        int i = this.N.x2;
        if (8 != i && 10 != i && 11 != i && 14 != i) {
            w4 = 350;
            return;
        }
        w4 = ((Number) SplitShootClickRecordTimeExperiment.LIZ.getValue()).intValue();
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("duration_time=");
        sb.append(w4);
        C1G59.LIZLLL(c1339120kqJ, "split_shoot_click_record_time", StringBuilderCache.release(sb));
    }

    @Override // X.C0R00
    public void setActivity(Activity activity) {
        this.x1 = activity;
    }

    @Override // X.C0R00
    public void setCameraShootSource(CameraShootSource cameraShootSource) {
        this.t4 = cameraShootSource;
    }

    @Override // X.C0R00
    public void setCurrentScaleMode(int i) {
        this.w = i;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
    }

    @Override // X.C0R00
    public void setIsRecording(boolean z) {
        this.v4 = z;
    }

    @Override // X.C0R00
    public void setLiveRecordingDuration(int i) {
        this.G2 = i;
    }

    @Override // X.C0R00
    public void setOnGestureListener(C1FYZ c1fyz) {
        this.p4 = c1fyz;
    }

    @Override // X.C0R00
    public void setOnLongPressedClickListenerList(List<? extends C1IH2> list) {
        this.l4 = list;
    }

    @Override // X.C0R00
    public void setPressRecordGestureListener(InterfaceC2384761IGx interfaceC2384761IGx) {
        this.q4 = interfaceC2384761IGx;
    }

    @Override // X.C0R00
    public void setRecordEffectLoadingListener(C1IH3 c1ih3) {
        this.r4 = c1ih3;
    }

    @Override // X.C0R00
    public void setRecordLogicCallbackApi(InterfaceC688550Qss interfaceC688550Qss) {
        this.y1 = interfaceC688550Qss;
    }

    @Override // X.C0R00
    public void setRecordOnStickerPanel(boolean z) {
        this.P0 = z;
    }

    @Override // X.C0R00
    public void setScaleGestureDetector(ScaleGestureDetector scaleGestureDetector) {
        this.o4 = scaleGestureDetector;
    }

    @Override // X.C0R00
    public void setShortVideoContext(ShortVideoContext shortVideoContext) {
        this.N = shortVideoContext;
    }

    @Override // X.C0R00
    public void setShotScreenNewMode(boolean z) {
        this.v1 = z;
    }

    @Override // X.C0R00
    public final void LIZLLL(int i) {
        InterfaceC2384731IGu interfaceC2384731IGu = this.s4;
        if (interfaceC2384731IGu != null) {
            interfaceC2384731IGu.LJIIIIZZ(i);
        }
    }

    @Override // X.C0R00
    public void setColorSchemeBackground(FrameLayout frameLayout) {
        this.T1 = frameLayout;
        LJJJJJ();
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        throw new UnsupportedOperationException();
    }

    @Override // X.C0R00
    public void LJIIL(int i) {
        LJIL(this, this.u4);
        this.S = this.u;
        this.u = i;
        LJJJLZIJ();
    }

    @Override // X.C0R00
    public void setColorSchemeIcon(ImageView imageView) {
        this.P1 = imageView;
        LJJJJJL();
        LJIJ();
    }

    @Override // X.C0R00
    public void setColorSchemeIconRes(int i) {
        ImageView imageView = this.P1;
        if (imageView == null) {
            return;
        }
        imageView.setImageResource(i);
    }

    @Override // X.C0R00
    public void setHasBeenMoveScaled(boolean z) {
        this.V = z;
        this.W = System.currentTimeMillis();
    }

    @Override // X.C0R00
    public void setRecordListener(final InterfaceC2384731IGu interfaceC2384731IGu) {
        if (interfaceC2384731IGu != null) {
            this.s4 = new InterfaceC2384731IGu(interfaceC2384731IGu) { // from class: X.1IGs
                public final InterfaceC2384731IGu a;

                @Override // X.InterfaceC2384731IGu
                public final void LIZIZ() {
                    this.a.LIZIZ();
                }

                @Override // X.InterfaceC2384731IGu
                public final void LIZJ() {
                    this.a.LIZJ();
                }

                @Override // X.InterfaceC2384731IGu
                public final void LIZLLL() {
                    this.a.LIZLLL();
                }

                @Override // X.InterfaceC2384731IGu
                public final void LJ() {
                    LJI(false);
                }

                @Override // X.InterfaceC2384731IGu
                public final void shotScreen() {
                    this.a.shotScreen();
                }

                @Override // X.InterfaceC2384731IGu
                public final void onRecordStart() {
                    if (!this.b.v4) {
                        this.a.onRecordStart();
                        this.b.v4 = true;
                    }
                }

                @Override // X.InterfaceC2384731IGu
                public final void LIZ(int i) {
                    this.a.LIZ(i);
                }

                @Override // X.InterfaceC2384731IGu
                public final void LJFF(float f) {
                    this.a.LJFF(f);
                }

                @Override // X.InterfaceC2384731IGu
                public final boolean LJII(int i) {
                    return this.a.LJII(i);
                }

                @Override // X.InterfaceC2384731IGu
                public final void LJIIIIZZ(int i) {
                    this.a.LJIIIIZZ(i);
                }

                @Override // X.InterfaceC2384731IGu
                public final void LJI(boolean z) {
                    if (this.b.v4) {
                        this.a.LJI(z);
                        this.b.v4 = false;
                    }
                }

                {
                    this.a = interfaceC2384731IGu;
                }
            };
        } else {
            this.s4 = null;
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 4 && this.f5035t == 13) {
            LJJIIZ(1);
            this.u = 1;
        }
    }

    public final void LJJIIJZLJL(int i) {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeStatusInCombinedMode ");
        sb.append(this.x);
        sb.append("-->");
        sb.append(i);
        C1G59.LIZLLL(c1339120kqJ, "syz", StringBuilderCache.release(sb));
        this.x = i;
        this.R = SystemClock.uptimeMillis();
    }

    public final void LJJJJZI(boolean z) {
        if (!RecordLivePhotoShootButtonStyleB.LIZ()) {
            return;
        }
        if (!z && !C694900R7l.LIZ()) {
            return;
        }
        LiveAnimation liveAnimation = this.C2;
        AObjectS529S0100000_52 aObjectS529S0100000_52 = new AObjectS529S0100000_52(this, 1);
        AObjectS53S0000000_52 aObjectS53S0000000_52 = new AObjectS53S0000000_52(36);
        liveAnimation.getClass();
        liveAnimation.LIZ = aObjectS529S0100000_52;
        liveAnimation.LIZIZ = aObjectS53S0000000_52;
        ((ValueAnimator) liveAnimation.LJIILLIIL.getValue()).start();
    }

    public final int LJJIFFI(long j) {
        int i;
        int i2;
        if (this.u1) {
            if (this.p1) {
                i = this.D;
                i2 = i;
            } else {
                i = this.F;
                i2 = this.D;
            }
        } else if (this.p1) {
            i = this.D;
            i2 = this.F;
        } else {
            i = this.F;
            i2 = i;
        }
        if (SystemClock.uptimeMillis() - this.Q > 300) {
            return i2;
        }
        return ((Integer) this.H1.evaluate(((r4 - j) * 1.0f) / 300.0f, Integer.valueOf(i), Integer.valueOf(i2))).intValue();
    }

    public final int LJJIIJ(long j) {
        int i;
        int i2;
        if (this.u1) {
            if (this.p1) {
                i = this.E;
                i2 = i;
            } else {
                i = this.G;
                i2 = this.E;
            }
        } else if (this.p1) {
            i = this.E;
            i2 = this.G;
        } else {
            i = this.G;
            i2 = i;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() - j;
        if (jUptimeMillis > 300) {
            return i2;
        }
        return ((Integer) this.H1.evaluate((jUptimeMillis * 1.0f) / 300.0f, Integer.valueOf(i), Integer.valueOf(i2))).intValue();
    }

    public final void LJJIIZ(int i) {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeStatusTo ");
        sb.append(this.f5035t);
        sb.append("-->");
        sb.append(i);
        C1G59.LIZLLL(c1339120kqJ, "syz", StringBuilderCache.release(sb));
        this.f5035t = i;
        this.Q = SystemClock.uptimeMillis();
        if (i == 3) {
            setContentDescription(C739390Ssg.LIZJ(R.string.__res_0x7f11011d));
            setImportantForAccessibility(1);
            performAccessibilityAction(64, null);
            sendAccessibilityEvent(32768);
            return;
        }
        if (i != 10 && i != 1) {
            return;
        }
        setContentDescription(C739390Ssg.LIZJ(R.string.__res_0x7f110127));
    }

    public void LJJIJ(Canvas canvas) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f5035t == 2) {
            LJJJI();
            LJJJJLL();
        }
        if (this.f5035t == 2 && jUptimeMillis - this.Q > 300) {
            LJJIIZ(3);
        }
        if (this.f5035t == 4 && jUptimeMillis - this.Q > 300) {
            LJIJ();
            LJJJJZ();
            LJJIIZ(1);
            invalidate();
        }
        LJJIJIIJI(canvas);
        if (this.f5035t != 1) {
            invalidate();
        }
    }

    public void LJJIJIIJI(Canvas canvas) {
        int iLJJI;
        if (!this.n && this.u1) {
            Paint paint = this.y;
            if (paint != null) {
                paint.setStyle(Paint.Style.STROKE);
                return;
            }
            return;
        }
        int i = this.f5035t;
        long j = this.Q;
        if (i == 1) {
            iLJJI = (int) (this.I * 0.85f);
        } else {
            iLJJI = LJJI(i, j);
        }
        int iLJJ = LJJ(this.f5035t, this.Q);
        this.z.setStrokeWidth(iLJJ - iLJJI);
        this.z.setPathEffect(null);
        canvas.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, (iLJJ + iLJJI) / 2, this.z);
        int iLJJII = LJJII(this.f5035t, this.Q);
        int measuredWidth = getMeasuredWidth() / 2;
        int measuredHeight = getMeasuredHeight() / 2;
        int iLJJIII = LJJIII(this.f5035t, this.Q);
        this.y.setStyle(Paint.Style.FILL);
        RectF rectF = this.U;
        rectF.left = measuredWidth - iLJJIII;
        rectF.top = measuredHeight - iLJJIII;
        rectF.right = measuredWidth + iLJJIII;
        rectF.bottom = measuredHeight + iLJJIII;
        float f = iLJJII;
        canvas.drawRoundRect(rectF, f, f, this.y);
        this.y.setStyle(Paint.Style.STROKE);
    }

    public void LJJIJIL(Canvas canvas) {
        canvas.save();
        canvas.translate(this.f5034O, this.P);
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f5035t == 2) {
            LJJJI();
            LJJJJLL();
        }
        if (this.f5035t == 2 && jUptimeMillis - this.Q > 300) {
            LJJIIZ(3);
            LJJIIJZLJL(0);
        }
        if (this.f5035t == 4) {
            if (jUptimeMillis - this.Q > 300) {
                LJIJ();
                LJJJJZ();
                LJJIIZ(1);
                LJJIIJZLJL(0);
                this.L0 = false;
                this.f5034O = 0.0f;
                this.P = 0.0f;
                invalidate();
            } else {
                this.f5034O = (1.0f - (((jUptimeMillis - r3) * 1.0f) / 300.0f)) * this.f5034O;
                this.P = (1.0f - (((jUptimeMillis - r3) * 1.0f) / 300.0f)) * this.P;
            }
        }
        if (this.f5035t == 3) {
            int i = this.x;
            if (i == 0) {
                if (jUptimeMillis - this.b1 > w4 && !this.L0) {
                    LJJIIJZLJL(2);
                }
            } else if (i == 2 && jUptimeMillis - this.R > 200) {
                LJJIIJZLJL(1);
                this.s4.LIZ(2);
            }
        }
        LJJIJIIJIL(this.x, canvas);
        canvas.restore();
        if (this.f5035t != 1) {
            invalidate();
        }
    }

    public void LJJJIL(Context context) {
        this.H = (int) UIUtils.dip2Px(context, 55.0f);
        this.I = (int) UIUtils.dip2Px(context, 40.0f);
        this.f5033J = (int) UIUtils.dip2Px(context, 40.0f);
        if (C687240Qql.LIZ() && StudioCreateCameraSpecificationsRecordBigText.LIZ() && (this instanceof NewQuickShootRecordLayout)) {
            this.K = (int) UIUtils.dip2Px(context, 63.25f);
            int iDip2Px = (int) UIUtils.dip2Px(context, 46.0f);
            this.L = iDip2Px;
            this.p2 = iDip2Px;
            this.M = (int) UIUtils.dip2Px(context, 46.0f);
            this.V1 = (int) UIUtils.dip2Px(context, 4.6f);
        } else {
            this.K = (int) UIUtils.dip2Px(context, 55.0f);
            this.L = (int) UIUtils.dip2Px(context, 40.0f);
            this.M = (int) UIUtils.dip2Px(context, 40.0f);
        }
        this.f5035t = 1;
        Paint paint = new Paint();
        this.y = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.y.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.z = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.z.setAntiAlias(true);
        LJJJJI();
        this.F = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061692);
        this.G = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.white);
        this.D = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.white);
        this.E = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.white);
        LJJJJZ();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, this);
        setEnabled(false);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [X.1IGw, java.lang.Runnable] */
    public final void LJJJLL(MotionEvent motionEvent) {
        int i;
        boolean zPush = SceneContextTracker.push(this, "tryConsumePointDownAndPointUPEvent", "view");
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0 && actionMasked != 1 && actionMasked != 3) {
            i = this.k4;
            int pointerCount = motionEvent.getPointerCount();
            long jUptimeMillis = SystemClock.uptimeMillis();
            int actionIndex = motionEvent.getActionIndex();
            if (actionMasked == 6) {
                if (pointerCount == 2) {
                    if (this.C3) {
                        LJJJJIZL();
                        i = this.k4;
                    } else {
                        float x = motionEvent.getX(actionIndex) - this.G3;
                        float y = motionEvent.getY(actionIndex) - this.H3;
                        if ((x * x) + (y * y) > this.V3) {
                            LJJJJIZL();
                            i = this.k4;
                        } else if (jUptimeMillis - this.H2 < 200) {
                            float x2 = motionEvent.getX(actionIndex) - this.V2;
                            float y2 = motionEvent.getY(actionIndex) - this.o3;
                            if (this.P2 && jUptimeMillis - this.T2 < this.P3 && (x2 * x2) + (y2 * y2) < this.V3) {
                                LJJJJIZL();
                                i = 0;
                            } else {
                                this.P2 = true;
                                this.T2 = jUptimeMillis;
                                this.V2 = motionEvent.getX(actionIndex);
                                this.o3 = motionEvent.getY(actionIndex);
                                i = this.b4;
                            }
                        } else {
                            i = this.k4;
                            LJJJJIZL();
                        }
                    }
                }
            } else if (actionMasked == 5) {
                if (pointerCount > 2) {
                    this.C3 = true;
                    i = this.k4;
                } else {
                    this.G3 = motionEvent.getX(actionIndex);
                    this.H3 = motionEvent.getY(actionIndex);
                    this.H2 = jUptimeMillis;
                    i = this.k4;
                }
            }
        } else {
            LJJJJIZL();
            i = this.k4;
        }
        if (i == this.b4) {
            int actionIndex2 = motionEvent.getActionIndex();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, new int[2]);
            float x3 = r1[0] + motionEvent.getX(actionIndex2);
            float y3 = r1[1] + motionEvent.getY(actionIndex2);
            Iterator<? extends C1IH2> it = this.l4.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (it.next().LIZJ(x3, y3)) {
                        LJJJJIZL();
                        break;
                    }
                } else {
                    final MotionEvent motionEventObtain = MotionEvent.obtain(System.currentTimeMillis(), System.currentTimeMillis(), 1, x3, y3, 0);
                    ?? r2 = new Runnable(motionEventObtain) { // from class: X.1IGw
                        public CallbackRunnable _d_p;
                        public final MotionEvent a;

                        @Override // java.lang.Runnable
                        public final void run() {
                            AbstractViewOnTouchListenerC2384681IGp abstractViewOnTouchListenerC2384681IGp = this.b;
                            abstractViewOnTouchListenerC2384681IGp.m4 = false;
                            C1FYZ c1fyz = abstractViewOnTouchListenerC2384681IGp.p4;
                            if (c1fyz != null && c1fyz.onSingleTapConfirmed(this.a)) {
                                this.b.LJJJJIZL();
                            }
                        }

                        {
                            this.a = motionEventObtain;
                        }
                    };
                    this.n4 = r2;
                    TimonTransmit.android_view_View_postDelayed(this, r2, this.P3);
                    this.m4 = true;
                    break;
                }
            }
        } else if (i == 0) {
            if (this.m4) {
                TimonTransmit.android_view_View_removeCallbacks(this, this.n4);
                this.m4 = false;
            }
            C1FYZ c1fyz = this.p4;
            if (c1fyz != null) {
                c1fyz.onDoubleClick(motionEvent);
            }
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int i = this.f5035t;
        if (i == 13) {
            if (RecordLivePhotoShootButtonStyleB.LIZ()) {
                LJJJ(canvas);
                return;
            }
            if (RecordLivePhotoShootButtonStyleA.LIZ()) {
                LJJIZ(canvas);
                return;
            }
            if (this.z == null || this.y == null) {
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            float f = this.L;
            float f2 = ((int) (0.98f * f)) - ((int) (this.V1 / 2.0f));
            float f3 = (int) (f * 0.8f);
            float f4 = ((int) (0.6f * f3)) / 2.0f;
            float measuredWidth = getMeasuredWidth() / 2.0f;
            float measuredHeight = getMeasuredHeight() / 2.0f;
            float f5 = this.V1;
            if (this.u1 && LJJJJI()) {
                f3 = this.p2 * 0.8f;
            }
            if (this.A == null || this.B == null || this.C == null) {
                Paint paint = new Paint();
                this.A = paint;
                paint.setAntiAlias(true);
                this.A.setDither(true);
                this.A.setStyle(Paint.Style.STROKE);
                this.A.setStrokeCap(Paint.Cap.ROUND);
                this.A.setStrokeWidth(this.V1);
                this.B = new SweepGradient(measuredWidth, measuredHeight, this.y2, (float[]) null);
                this.C = new Matrix();
            }
            float f6 = (((jUptimeMillis - this.Q) % 1000) / 1000.0f) * 360.0f;
            this.C.setRotate(f6, measuredWidth, measuredHeight);
            this.B.setLocalMatrix(this.C);
            this.A.setShader(this.B);
            this.z.setStrokeWidth(f5);
            this.z.setPathEffect(null);
            canvas.drawCircle(measuredWidth, measuredHeight, f2, this.z);
            this.y.setStrokeWidth(f3);
            canvas.drawCircle(measuredWidth, measuredHeight, f3 / 2.0f, this.y);
            canvas.drawArc(measuredWidth - f4, measuredHeight - f4, measuredWidth + f4, measuredHeight + f4, (f6 + 15.0f) % 360.0f, 330.0f, false, this.A);
            if (1 != this.u) {
                this.u = 1;
            }
            invalidate();
            return;
        }
        if (i == 6) {
            if (!RecordLivePhotoShootButtonStyleB.LIZ()) {
                this.y.setColor(LJJIFFI(this.Q));
                this.z.setColor(LJJIIJ(this.Q));
            }
            LJJIJLIJ(canvas, 1);
            return;
        }
        if (i == 14) {
            this.y.setColor(LJJIFFI(this.Q));
            this.z.setColor(LJJIIJ(this.Q));
            LJJIL(canvas);
            return;
        }
        if (i == 7) {
            this.y.setColor(LJJIFFI(this.Q));
            this.z.setColor(LJJIIJ(this.Q));
            LJJIJLIJ(canvas, 3);
            return;
        }
        if (i == 8) {
            this.y.setColor(LJJIFFI(this.Q));
            this.z.setColor(LJJIIJ(this.Q));
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            long j = this.Q;
            float fUptimeMillis = (int) (this.M * 0.85f * (1.0f - (((SystemClock.uptimeMillis() - j) * 1.0f) / 300.0f)));
            float f7 = this.L;
            this.z.setStrokeWidth(f7 - fUptimeMillis);
            this.z.setPathEffect(null);
            canvas.drawCircle(getMeasuredWidth() >> 1, getMeasuredHeight() >> 1, (f7 + fUptimeMillis) / 2.0f, this.z);
            float f8 = this.L;
            float f9 = (0.8f * f8) + ((((jUptimeMillis2 - this.Q) * 1.0f) / 300.0f) * f8 * 0.2f);
            this.y.setStrokeWidth(f9);
            canvas.drawCircle(getMeasuredWidth() >> 1, getMeasuredHeight() >> 1, f9 / 2.0f, this.y);
            if (jUptimeMillis2 - this.Q > 300) {
                LJJIIZ(1);
                this.u = 0;
            }
            invalidate();
            return;
        }
        int i2 = this.u;
        if (i2 == 0) {
            canvas.save();
            canvas.translate(this.f5034O, this.P);
            long jUptimeMillis3 = SystemClock.uptimeMillis();
            if (this.f5035t == 2 && jUptimeMillis3 - this.Q > 300) {
                LJJIIZ(3);
            }
            if (this.f5035t == 4) {
                long j2 = jUptimeMillis3 - this.Q;
                if (j2 > 300) {
                    LJJIIZ(1);
                    this.f5034O = 0.0f;
                    this.P = 0.0f;
                    invalidate();
                } else {
                    float f10 = 1.0f - ((j2 * 1.0f) / 300.0f);
                    this.f5034O *= f10;
                    this.P = f10 * this.P;
                }
            }
            int iLJJI = LJJI(this.f5035t, this.Q);
            int iLJJ = LJJ(this.f5035t, this.Q);
            this.y.setStrokeWidth(iLJJ - iLJJI);
            canvas.drawCircle(getMeasuredWidth() >> 1, getMeasuredHeight() >> 1, (iLJJ + iLJJI) / 2, this.y);
            if (this.f5035t == 1) {
                super.dispatchDraw(canvas);
            }
            canvas.restore();
            if (this.f5035t != 1) {
                invalidate();
                return;
            }
            return;
        }
        if (i2 == 1) {
            LJJIJ(canvas);
            return;
        }
        if (i2 == 3) {
            LJJIJIL(canvas);
            return;
        }
        if (i2 == 5) {
            LJJIL(canvas);
            return;
        }
        long jUptimeMillis4 = SystemClock.uptimeMillis();
        int i3 = (int) (this.I * 0.85f);
        this.z.setStrokeWidth(r2 - i3);
        this.z.setPathEffect(getDashPathEffect());
        canvas.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, (r2 + i3) / 2, this.z);
        int iLJJII = LJJII(1, this.Q);
        int measuredWidth2 = getMeasuredWidth() / 2;
        int measuredHeight2 = getMeasuredHeight() / 2;
        int iLJJIII = LJJIII(1, this.Q);
        this.y.setStyle(Paint.Style.FILL);
        RectF rectF = this.U;
        rectF.left = measuredWidth2 - iLJJIII;
        rectF.top = measuredHeight2 - iLJJIII;
        rectF.right = measuredWidth2 + iLJJIII;
        rectF.bottom = measuredHeight2 + iLJJIII;
        float f11 = iLJJII;
        canvas.drawRoundRect(rectF, f11, f11, this.y);
        this.y.setStyle(Paint.Style.STROKE);
        this.z.setColor(this.D);
        if (this.f5035t == 3) {
            int i4 = this.I;
            int i5 = (i4 + ((int) (i4 * 0.85f))) / 2;
            canvas.drawArc((getMeasuredWidth() / 2) - i5, (getMeasuredHeight() / 2) - i5, (getMeasuredWidth() / 2) + i5, (getMeasuredHeight() / 2) + i5, -90.0f, ((jUptimeMillis4 - this.Q) * 360) / 1000, false, this.z);
        }
        this.z.setColor(this.G);
        this.z.setPathEffect(getDashPathEffect());
        if (this.f5035t == 1) {
            return;
        }
        if (jUptimeMillis4 - this.Q > 1000) {
            LJJIIZ(1);
            invalidate();
        }
        if (this.f5035t == 1) {
            return;
        }
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0296  */
    @Override // X.AbstractC706800RhD, X.C0R00, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 732
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractViewOnTouchListenerC2384681IGp.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public AbstractViewOnTouchListenerC2384681IGp(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // X.C0R00
    public final void LJIILLIIL(int i, boolean z) {
        LJJJJLI(i, z, true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != 1073741824) {
            size = this.T;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 != 1073741824) {
            size2 = this.T;
        }
        super.onMeasure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.p4 == null || motionEvent.getPointerCount() < 2) {
            return false;
        }
        int action = motionEvent.getAction() & 255;
        if (action != 2) {
            if (action != 5) {
                if (action == 6) {
                    this.p4.onMultiPointerUp(motionEvent, this.g1);
                }
                return false;
            }
            this.p4.onMultiPointerDown(motionEvent, this.g1);
            this.p4.onMultiPointerSingleTapDown(motionEvent, this.g1);
            return false;
        }
        this.p4.onMultiPointerMove(motionEvent, this.g1);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0E4J] */
    public static void LJIL(AbstractC706800RhD abstractC706800RhD, ACListenerS88S0100000_52 aCListenerS88S0100000_52) {
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            aCListenerS88S0100000_52 = new C0E4J(abstractC706800RhD, aCListenerS88S0100000_52);
        }
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && (iUITrackerServiceLIZ.enableClickHook() || ViewClickLancet.isUserMonkeyFunc(iUITrackerServiceLIZ))) {
            aCListenerS88S0100000_52 = new OnClickListenerDelegate(abstractC706800RhD, aCListenerS88S0100000_52);
        }
        View.OnClickListener viewOnClickListenerC823720WCx = new ViewOnClickListenerC823720WCx(aCListenerS88S0100000_52);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && LocalTest.get().isAdSnapShotInited()) {
            viewOnClickListenerC823720WCx = new AdViewOnClickDelegate(viewOnClickListenerC823720WCx);
        }
        if (C1254720ieB.LIZIZ) {
            viewOnClickListenerC823720WCx = new ViewOnClickListenerC303160Bnj(viewOnClickListenerC823720WCx);
        }
        super.setOnClickListener(viewOnClickListenerC823720WCx);
    }

    public final int LJJ(int i, long j) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (i == 2) {
            return this.I + ((int) (((this.H - r4) * (jUptimeMillis - j)) / 300));
        }
        if (i == 3) {
            int i2 = this.I;
            return i2 + (this.H - i2);
        }
        if (i == 4) {
            return this.I + ((int) ((this.H - r4) * (1.0f - (((jUptimeMillis - j) * 1.0f) / 300.0f))));
        }
        if (i == 1) {
            return (int) (this.I * 0.98f);
        }
        return 0;
    }

    public final int LJJI(int i, long j) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (i == 2) {
            return (int) ((this.f5033J * (jUptimeMillis - j)) / 300);
        }
        if (i == 3) {
            return (int) (this.f5033J + ((Math.sin(((jUptimeMillis - j) * 3.141592653589793d) / 700.0d) + 1.0d) * (this.H - this.I) * 0.30000001192092896d));
        }
        if (i == 4) {
            return (int) (this.f5033J * (1.0f - (((jUptimeMillis - j) * 1.0f) / 300.0f)));
        }
        return 0;
    }

    public int LJJII(int i, long j) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (i == 2) {
            int i2 = this.f5033J;
            return (int) ((i2 * 0.1f) + (i2 * 0.7f * (1.0f - (((jUptimeMillis - j) * 1.0f) / 300.0f))));
        }
        if (i == 3) {
            return (int) (this.f5033J * 0.1f);
        }
        if (i == 4) {
            int i3 = this.f5033J;
            return (int) ((i3 * 0.1f) + (((i3 * 0.7f) * (jUptimeMillis - j)) / 300.0f));
        }
        if (i == 1) {
            return (int) (this.f5033J * 0.8f);
        }
        return 0;
    }

    public final int LJJIII(int i, long j) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (i == 2) {
            int i2 = this.f5033J;
            return (int) ((i2 * 0.4f) + (i2 * 0.4f * (1.0f - (((jUptimeMillis - j) * 1.0f) / 300.0f))));
        }
        if (i == 3) {
            return (int) (this.f5033J * 0.4f);
        }
        if (i == 4) {
            int i3 = this.f5033J;
            return (int) ((i3 * 0.4f) + (((i3 * 0.4f) * (jUptimeMillis - j)) / 300.0f));
        }
        if (i == 1) {
            return (int) (this.f5033J * 0.8f);
        }
        return 0;
    }

    public final void LJJIJLIJ(Canvas canvas, int i) {
        if (this.z != null && this.y != null) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            float measuredWidth = getMeasuredWidth() / 2.0f;
            float measuredHeight = getMeasuredHeight() / 2.0f;
            float f = this.L;
            float f2 = this.V1;
            float f3 = ((int) (0.98f * f)) - ((int) (f2 / 2.0f));
            float f4 = (int) (f * 0.8f);
            if (this.u1 && LJJJJI()) {
                f4 = this.p2 * 0.8f;
            }
            this.z.setStrokeWidth(f2);
            this.z.setPathEffect(null);
            if (this.v == 5) {
                LJJIJL(canvas, measuredWidth, measuredHeight, this.z);
            } else {
                canvas.drawCircle(measuredWidth, measuredHeight, f3, this.z);
            }
            this.y.setStrokeWidth(f4);
            canvas.drawCircle(measuredWidth, measuredHeight, f4 / 2.0f, this.y);
            if (jUptimeMillis - this.Q > 300) {
                LJJIIZ(1);
                if (i != 3) {
                    this.u = 1;
                } else {
                    this.u = 3;
                }
            }
            invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0166  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJJIJIIJIL(int r22, android.graphics.Canvas r23) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractViewOnTouchListenerC2384681IGp.LJJIJIIJIL(int, android.graphics.Canvas):void");
    }

    public AbstractViewOnTouchListenerC2384681IGp(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.n = true;
        this.o = "";
        this.u = 3;
        this.v = -1;
        this.S = -1;
        this.T = (int) UIUtils.dip2Px(getContext(), 100.0f);
        this.U = new RectF();
        this.W = 0L;
        this.H0 = false;
        this.L0 = false;
        this.P0 = false;
        this.g1 = new int[]{0, 0};
        this.C1 = true;
        this.H1 = new ArgbEvaluator();
        this.V1 = UIUtils.dip2Px(getContext(), 4.0f);
        this.b2 = UIUtils.dip2Px(getContext(), 60.0f);
        float fDip2Px = UIUtils.dip2Px(getContext(), 40.0f);
        this.g2 = fDip2Px;
        this.p2 = fDip2Px;
        this.u2 = false;
        this.v2 = false;
        this.y2 = new int[]{6118749, -10658467};
        this.C2 = new LiveAnimation();
        this.G2 = 0;
        ViewConfiguration.get(getContext());
        this.P3 = ViewConfiguration.getDoubleTapTimeout();
        float scaledDoubleTapSlop = ViewConfiguration.get(getContext()).getScaledDoubleTapSlop();
        this.V3 = scaledDoubleTapSlop * scaledDoubleTapSlop;
        this.b4 = 1;
        this.k4 = 2;
        this.l4 = new ArrayList();
        this.s4 = new InterfaceC2384731IGu() { // from class: X.1IH1
            @Override // X.InterfaceC2384731IGu
            public final void LIZ(int i2) {
            }

            @Override // X.InterfaceC2384731IGu
            public final /* synthetic */ void LIZIZ() {
            }

            @Override // X.InterfaceC2384731IGu
            public final void LIZJ() {
            }

            @Override // X.InterfaceC2384731IGu
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC2384731IGu
            public final void LJ() {
            }

            @Override // X.InterfaceC2384731IGu
            public final void LJFF(float f) {
            }

            @Override // X.InterfaceC2384731IGu
            public final void LJI(boolean z) {
            }

            @Override // X.InterfaceC2384731IGu
            public final boolean LJII(int i2) {
                return false;
            }

            @Override // X.InterfaceC2384731IGu
            public final void LJIIIIZZ(int i2) {
            }

            @Override // X.InterfaceC2384731IGu
            public final void onRecordStart() {
            }

            @Override // X.InterfaceC2384731IGu
            public final void shotScreen() {
            }
        };
        this.t4 = null;
        this.u4 = new ACListenerS88S0100000_52(this, 0);
        LJJJIL(context);
    }

    public void LJJJJLI(int i, boolean z, boolean z2) {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMode ");
        sb.append(this.u);
        sb.append("-->");
        sb.append(i);
        C1G59.LIZLLL(c1339120kqJ, "syz", StringBuilderCache.release(sb));
        this.p1 = this.u1;
        this.v = this.u;
        this.u = i;
        LJJJLZIJ();
        this.u1 = z;
        this.C1 = z2;
        if (!this.H0) {
            LJIL(this, this.u4);
            this.H0 = !this.H0;
            if (i == 1) {
                LJIIZILJ();
            } else if (i == 3) {
                LJJJJZ();
            } else if (LJIJJ()) {
                LJIIZILJ();
            }
            invalidate();
            return;
        }
        if (this.u == this.v) {
            return;
        }
        LJJJJJL();
        LJIJ();
        LJJJJJ();
        if (i == 1) {
            LJIIZILJ();
            LJIL(this, this.u4);
            LJJJJZI(false);
            LJJIIZ(6);
        } else if (i == 5) {
            LJIIZILJ();
            LJIL(this, this.u4);
            if (this.v != 4) {
                LJJJJZI(true);
            }
            LJJIIZ(14);
        } else if (i == 0) {
            Paint paint = this.y;
            if (paint != null) {
                paint.setColor(this.F);
            }
            Paint paint2 = this.z;
            if (paint2 != null) {
                paint2.setColor(this.G);
            }
            LJIL(this, null);
            LJJIIZ(8);
        } else if (i == 3) {
            LJJJJZ();
            LJIL(this, this.u4);
            LJJJJZI(false);
            LJJIIZ(7);
        } else if (i == 4) {
            LJIIZILJ();
            LJIL(this, this.u4);
            if (RecordLivePhotoShootButtonStyleB.LIZ() || RecordLivePhotoShootButtonStyleA.LIZ()) {
                this.C2.LJIIJJI(new AObjectS529S0100000_52(this, 0), this.G2, new AObjectS53S0000000_52(36));
            }
            LJJIIZ(13);
        } else if (LJIJJ()) {
            LJIIZILJ();
            LJIL(this, this.u4);
            LJJIIZ(6);
        }
        invalidate();
    }
}
