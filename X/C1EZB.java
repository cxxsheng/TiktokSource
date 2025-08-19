package X;

import Y.AUListenerS231S0100000_49;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import android.widget.TextView;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParentHelper;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.smartrefresh.layout.constant.RefreshState;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.experiment.GoneViewODFirstFeedExperiment;
import com.ss.android.ugc.aweme.lancet.RemoveViewLancet;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import t.TimonTransmit;

/* renamed from: X.1EZB, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EZB extends ViewGroup implements InterfaceC2285931ESu, NestedScrollingParent {
    public static final ViewGroup.MarginLayoutParams V3 = new ViewGroup.MarginLayoutParams(-1, -1);
    public boolean A;
    public boolean B;
    public final boolean C;
    public C1EZR C1;
    public RefreshState C2;
    public boolean C3;
    public final boolean D;
    public final boolean E;
    public final boolean F;
    public final boolean G;
    public RefreshState G2;
    public MotionEvent G3;
    public final boolean H;
    public C1EZZ H0;
    public final int H1;
    public long H2;
    public Runnable H3;
    public final boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final boolean f4823J;
    public boolean K;
    public final boolean L;
    public C1EZY L0;
    public final int L1;
    public final boolean M;
    public final boolean N;

    /* renamed from: O, reason: collision with root package name */
    public final boolean f4824O;
    public boolean P;
    public C1EZP P0;
    public final float P1;
    public int P2;
    public ValueAnimator P3;
    public final boolean Q;
    public final boolean R;
    public boolean S;
    public boolean T;
    public final float T1;
    public int T2;
    public boolean U;
    public final boolean V;
    public int V0;
    public final float V1;
    public boolean V2;
    public final boolean W;
    public final int a;
    public int b;
    public boolean b1;
    public final float b2;
    public int c;
    public int d;
    public final int e;
    public final int f;
    public final int g;
    public final int[] g1;
    public C1ET5 g2;
    public float h;
    public float i;
    public float j;
    public float k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public char f4825m;
    public boolean n;
    public boolean o;
    public boolean o3;
    public final int p;
    public final NestedScrollingChildHelper p1;
    public C1ET4 p2;
    public final int q;
    public final int r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public final int f4826t;
    public final int u;
    public final NestedScrollingParentHelper u1;
    public C1EZ3 u2;
    public int v;
    public int v1;
    public Paint v2;
    public final Scroller w;
    public final VelocityTracker x;
    public C1EZR x1;
    public final TransmitHandler x2;
    public final InterpolatorC2287501EYv y;
    public int y1;
    public final C1EZC y2;
    public final int[] z;

    public static void setDefaultRefreshFooterCreator(InterfaceC2287551EZa interfaceC2287551EZa) {
    }

    public static void setDefaultRefreshHeaderCreator(InterfaceC2287561EZb interfaceC2287561EZb) {
    }

    public static void setDefaultRefreshInitializer(InterfaceC2287571EZc interfaceC2287571EZc) {
    }

    public ViewGroup getLayout() {
        return this;
    }

    public RefreshState getState() {
        return this.C2;
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.u1.getNestedScrollAxes();
    }

    public C1ET4 getRefreshFooter() {
        C1ET4 c1et4 = this.p2;
        if (!(c1et4 instanceof C1ET4)) {
            return null;
        }
        return c1et4;
    }

    public C1ET5 getRefreshHeader() {
        C1ET5 c1et5 = this.g2;
        if (!(c1et5 instanceof C1ET5)) {
            return null;
        }
        return c1et5;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        if (this.P) {
            if (this.f4823J || this.A || this.B) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.V2 = false;
        this.y2.LIZIZ(0, true);
        LJIILJJIL(RefreshState.None);
        TransmitHandler transmitHandler = this.x2;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        }
        this.U = true;
        this.H3 = null;
        ValueAnimator valueAnimator = this.P3;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.P3.removeAllUpdateListeners();
            this.P3.cancel();
            this.P3 = null;
        }
        this.o3 = false;
    }

    @Override // android.view.View
    public void computeScroll() {
        final float currVelocity;
        RefreshState refreshState;
        this.w.getCurrY();
        if (this.w.computeScrollOffset()) {
            int finalY = this.w.getFinalY();
            if (finalY >= 0 ? finalY <= 0 || ((!this.B && !this.f4823J) || !this.u2.LIZIZ()) : (!this.A && !this.f4823J) || !this.u2.LIZJ()) {
                this.C3 = true;
                invalidate();
                return;
            }
            if (this.C3) {
                if (finalY > 0) {
                    currVelocity = -this.w.getCurrVelocity();
                } else {
                    currVelocity = this.w.getCurrVelocity();
                }
                if (this.P3 == null) {
                    if (currVelocity > 0.0f && ((refreshState = this.C2) == RefreshState.Refreshing || refreshState == RefreshState.TwoLevel)) {
                        final int i = this.v1;
                        this.H3 = new Runnable(currVelocity, i) { // from class: X.1EZF
                            public CallbackRunnable _d_p;
                            public int a;
                            public final int b;
                            public long c = AnimationUtils.currentAnimationTimeMillis();
                            public float d;
                            public float e;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1EZB c1ezb = this.f;
                                if (c1ezb.H3 == this && !c1ezb.C2.isFinishing) {
                                    if (Math.abs(c1ezb.b) >= Math.abs(this.b)) {
                                        if (this.b != 0) {
                                            double d = this.e;
                                            this.a = this.a + 1;
                                            this.e = (float) (d * Math.pow(0.44999998807907104d, r0 * 2));
                                        } else {
                                            double d2 = this.e;
                                            this.a = this.a + 1;
                                            this.e = (float) (d2 * Math.pow(0.8500000238418579d, r0 * 2));
                                        }
                                    } else {
                                        double d3 = this.e;
                                        this.a = this.a + 1;
                                        this.e = (float) (d3 * Math.pow(0.949999988079071d, r0 * 2));
                                    }
                                    long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                                    float f = this.e * (((jCurrentAnimationTimeMillis - this.c) * 1.0f) / 1000.0f);
                                    if (Math.abs(f) >= 1.0f) {
                                        this.c = jCurrentAnimationTimeMillis;
                                        float f2 = this.d + f;
                                        this.d = f2;
                                        this.f.LJIILIIL(f2);
                                        this.f.x2.postDelayed(this, 10);
                                        return;
                                    }
                                    C1EZB c1ezb2 = this.f;
                                    RefreshState refreshState2 = c1ezb2.G2;
                                    if (refreshState2.isDragging) {
                                        if (refreshState2.isHeader) {
                                            c1ezb2.y2.LIZJ(RefreshState.PullDownCanceled);
                                        } else if (refreshState2.isFooter) {
                                            c1ezb2.y2.LIZJ(RefreshState.PullUpCanceled);
                                        }
                                    }
                                    C1EZB c1ezb3 = this.f;
                                    c1ezb3.H3 = null;
                                    if (Math.abs(c1ezb3.b) < Math.abs(this.b)) {
                                        return;
                                    }
                                    int iMin = Math.min(Math.max((int) (Math.abs(this.f.b - this.b) / InterpolatorC2287501EYv.LIZIZ), 30), 100) * 10;
                                    C1EZB c1ezb4 = this.f;
                                    c1ezb4.LJII(this.b, 0, iMin, c1ezb4.y);
                                }
                            }

                            {
                                this.e = currVelocity;
                                this.b = i;
                                this.f.x2.postDelayed(this, 10);
                                if (currVelocity > 0.0f) {
                                    this.f.y2.LIZJ(RefreshState.PullDownToRefresh);
                                } else {
                                    this.f.y2.LIZJ(RefreshState.PullUpToLoad);
                                }
                            }
                        };
                    } else if (currVelocity < 0.0f && (this.C2 == RefreshState.Loading || ((this.G && this.S && this.T && LJIIJJI(this.B)) || (this.K && !this.S && LJIIJJI(this.B) && this.C2 != RefreshState.Refreshing)))) {
                        final int i2 = -this.y1;
                        this.H3 = new Runnable(currVelocity, i2) { // from class: X.1EZF
                            public CallbackRunnable _d_p;
                            public int a;
                            public final int b;
                            public long c = AnimationUtils.currentAnimationTimeMillis();
                            public float d;
                            public float e;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1EZB c1ezb = this.f;
                                if (c1ezb.H3 == this && !c1ezb.C2.isFinishing) {
                                    if (Math.abs(c1ezb.b) >= Math.abs(this.b)) {
                                        if (this.b != 0) {
                                            double d = this.e;
                                            this.a = this.a + 1;
                                            this.e = (float) (d * Math.pow(0.44999998807907104d, r0 * 2));
                                        } else {
                                            double d2 = this.e;
                                            this.a = this.a + 1;
                                            this.e = (float) (d2 * Math.pow(0.8500000238418579d, r0 * 2));
                                        }
                                    } else {
                                        double d3 = this.e;
                                        this.a = this.a + 1;
                                        this.e = (float) (d3 * Math.pow(0.949999988079071d, r0 * 2));
                                    }
                                    long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                                    float f = this.e * (((jCurrentAnimationTimeMillis - this.c) * 1.0f) / 1000.0f);
                                    if (Math.abs(f) >= 1.0f) {
                                        this.c = jCurrentAnimationTimeMillis;
                                        float f2 = this.d + f;
                                        this.d = f2;
                                        this.f.LJIILIIL(f2);
                                        this.f.x2.postDelayed(this, 10);
                                        return;
                                    }
                                    C1EZB c1ezb2 = this.f;
                                    RefreshState refreshState2 = c1ezb2.G2;
                                    if (refreshState2.isDragging) {
                                        if (refreshState2.isHeader) {
                                            c1ezb2.y2.LIZJ(RefreshState.PullDownCanceled);
                                        } else if (refreshState2.isFooter) {
                                            c1ezb2.y2.LIZJ(RefreshState.PullUpCanceled);
                                        }
                                    }
                                    C1EZB c1ezb3 = this.f;
                                    c1ezb3.H3 = null;
                                    if (Math.abs(c1ezb3.b) < Math.abs(this.b)) {
                                        return;
                                    }
                                    int iMin = Math.min(Math.max((int) (Math.abs(this.f.b - this.b) / InterpolatorC2287501EYv.LIZIZ), 30), 100) * 10;
                                    C1EZB c1ezb4 = this.f;
                                    c1ezb4.LJII(this.b, 0, iMin, c1ezb4.y);
                                }
                            }

                            {
                                this.e = currVelocity;
                                this.b = i2;
                                this.f.x2.postDelayed(this, 10);
                                if (currVelocity > 0.0f) {
                                    this.f.y2.LIZJ(RefreshState.PullDownToRefresh);
                                } else {
                                    this.f.y2.LIZJ(RefreshState.PullUpToLoad);
                                }
                            }
                        };
                    } else if (this.b == 0 && this.I) {
                        final int i3 = 0;
                        this.H3 = new Runnable(currVelocity, i3) { // from class: X.1EZF
                            public CallbackRunnable _d_p;
                            public int a;
                            public final int b;
                            public long c = AnimationUtils.currentAnimationTimeMillis();
                            public float d;
                            public float e;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1EZB c1ezb = this.f;
                                if (c1ezb.H3 == this && !c1ezb.C2.isFinishing) {
                                    if (Math.abs(c1ezb.b) >= Math.abs(this.b)) {
                                        if (this.b != 0) {
                                            double d = this.e;
                                            this.a = this.a + 1;
                                            this.e = (float) (d * Math.pow(0.44999998807907104d, r0 * 2));
                                        } else {
                                            double d2 = this.e;
                                            this.a = this.a + 1;
                                            this.e = (float) (d2 * Math.pow(0.8500000238418579d, r0 * 2));
                                        }
                                    } else {
                                        double d3 = this.e;
                                        this.a = this.a + 1;
                                        this.e = (float) (d3 * Math.pow(0.949999988079071d, r0 * 2));
                                    }
                                    long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                                    float f = this.e * (((jCurrentAnimationTimeMillis - this.c) * 1.0f) / 1000.0f);
                                    if (Math.abs(f) >= 1.0f) {
                                        this.c = jCurrentAnimationTimeMillis;
                                        float f2 = this.d + f;
                                        this.d = f2;
                                        this.f.LJIILIIL(f2);
                                        this.f.x2.postDelayed(this, 10);
                                        return;
                                    }
                                    C1EZB c1ezb2 = this.f;
                                    RefreshState refreshState2 = c1ezb2.G2;
                                    if (refreshState2.isDragging) {
                                        if (refreshState2.isHeader) {
                                            c1ezb2.y2.LIZJ(RefreshState.PullDownCanceled);
                                        } else if (refreshState2.isFooter) {
                                            c1ezb2.y2.LIZJ(RefreshState.PullUpCanceled);
                                        }
                                    }
                                    C1EZB c1ezb3 = this.f;
                                    c1ezb3.H3 = null;
                                    if (Math.abs(c1ezb3.b) < Math.abs(this.b)) {
                                        return;
                                    }
                                    int iMin = Math.min(Math.max((int) (Math.abs(this.f.b - this.b) / InterpolatorC2287501EYv.LIZIZ), 30), 100) * 10;
                                    C1EZB c1ezb4 = this.f;
                                    c1ezb4.LJII(this.b, 0, iMin, c1ezb4.y);
                                }
                            }

                            {
                                this.e = currVelocity;
                                this.b = i3;
                                this.f.x2.postDelayed(this, 10);
                                if (currVelocity > 0.0f) {
                                    this.f.y2.LIZJ(RefreshState.PullDownToRefresh);
                                } else {
                                    this.f.y2.LIZJ(RefreshState.PullUpToLoad);
                                }
                            }
                        };
                    }
                }
            }
            this.w.forceFinished(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0096  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onFinishInflate() {
        /*
            r10 = this;
            super.onFinishInflate()
            int r6 = super.getChildCount()
            r9 = 3
            if (r6 > r9) goto L9a
            r5 = -1
            r8 = -1
            r7 = 0
            r3 = 0
        Le:
            r2 = 1
            r4 = 2
            if (r7 >= r6) goto L32
            android.view.View r1 = LIZ(r7, r10)
            boolean r0 = X.InterpolatorC2287501EYv.LIZLLL(r1)
            if (r0 == 0) goto L25
            if (r3 < r4) goto L20
            if (r7 != r2) goto L25
        L20:
            r8 = r7
            r3 = 2
        L22:
            int r7 = r7 + 1
            goto Le
        L25:
            boolean r0 = r1 instanceof X.C1ET2
            if (r0 != 0) goto L22
            if (r3 >= r2) goto L22
            if (r7 <= 0) goto L30
            r3 = 1
        L2e:
            r8 = r7
            goto L22
        L30:
            r3 = 0
            goto L2e
        L32:
            if (r8 < 0) goto L96
            X.1EZ3 r1 = new X.1EZ3
            android.view.View r0 = LIZ(r8, r10)
            r1.<init>(r0)
            r10.u2 = r1
            if (r8 != r2) goto L91
            if (r6 == r9) goto L44
            r4 = -1
        L44:
            r3 = 0
        L45:
            r2 = 0
        L46:
            if (r2 >= r6) goto L99
            android.view.View r1 = LIZ(r2, r10)
            if (r2 == r3) goto L5a
            if (r2 == r4) goto L6c
            if (r3 != r5) goto L6c
            X.1ET5 r0 = r10.g2
            if (r0 != 0) goto L6c
            boolean r0 = r1 instanceof X.C1ET5
            if (r0 == 0) goto L6c
        L5a:
            boolean r0 = r1 instanceof X.C1ET5
            if (r0 == 0) goto L65
            X.1ET5 r1 = (X.C1ET5) r1
        L60:
            r10.g2 = r1
        L62:
            int r2 = r2 + 1
            goto L46
        L65:
            X.1AKP r0 = new X.1AKP
            r0.<init>(r1)
            r1 = r0
            goto L60
        L6c:
            if (r2 == r4) goto L74
            if (r4 != r5) goto L62
            boolean r0 = r1 instanceof X.C1ET4
            if (r0 == 0) goto L62
        L74:
            boolean r0 = r10.B
            if (r0 != 0) goto L8f
            boolean r0 = r10.U
            if (r0 == 0) goto L8f
            r0 = 0
        L7d:
            r10.B = r0
            boolean r0 = r1 instanceof X.C1ET4
            if (r0 == 0) goto L88
            X.1ET4 r1 = (X.C1ET4) r1
        L85:
            r10.p2 = r1
            goto L62
        L88:
            X.1AKO r0 = new X.1AKO
            r0.<init>(r1)
            r1 = r0
            goto L85
        L8f:
            r0 = 1
            goto L7d
        L91:
            if (r6 != r4) goto L96
            r3 = -1
            r4 = 1
            goto L45
        L96:
            r3 = -1
            r4 = -1
            goto L45
        L99:
            return
        L9a:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "Most only support three sub view"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1EZB.onFinishInflate():void");
    }

    public final void LJIILL() {
        RefreshState refreshState = this.C2;
        RefreshState refreshState2 = RefreshState.TwoLevel;
        if (refreshState == refreshState2) {
            if (this.v > -1000 && this.b > getMeasuredHeight() / 2) {
                ValueAnimator valueAnimatorLIZ = this.y2.LIZ(getMeasuredHeight());
                if (valueAnimatorLIZ != null) {
                    valueAnimatorLIZ.setDuration(this.e);
                    return;
                }
                return;
            }
            if (!this.n) {
                return;
            }
            C1EZC c1ezc = this.y2;
            C1EZB c1ezb = c1ezc.LIZ;
            if (c1ezb.C2 != refreshState2) {
                return;
            }
            c1ezb.y2.LIZJ(RefreshState.TwoLevelFinish);
            if (c1ezc.LIZ.b == 0) {
                c1ezc.LIZIZ(0, false);
                c1ezc.LIZ.LJIILJJIL(RefreshState.None);
                return;
            } else {
                c1ezc.LIZ(0).setDuration(c1ezc.LIZ.e);
                return;
            }
        }
        RefreshState refreshState3 = RefreshState.Loading;
        if (refreshState == refreshState3 || (this.G && this.S && this.T && this.b < 0 && LJIIJJI(this.B))) {
            int i = this.b;
            int i2 = -this.y1;
            if (i < i2) {
                this.y2.LIZ(i2);
                return;
            } else {
                if (i <= 0) {
                    return;
                }
                this.y2.LIZ(0);
                return;
            }
        }
        RefreshState refreshState4 = this.C2;
        RefreshState refreshState5 = RefreshState.Refreshing;
        if (refreshState4 == refreshState5) {
            int i3 = this.b;
            int i4 = this.v1;
            if (i3 > i4) {
                this.y2.LIZ(i4);
                return;
            } else {
                if (i3 >= 0) {
                    return;
                }
                this.y2.LIZ(0);
                return;
            }
        }
        if (refreshState4 == RefreshState.PullDownToRefresh) {
            this.y2.LIZJ(RefreshState.PullDownCanceled);
            return;
        }
        if (refreshState4 == RefreshState.PullUpToLoad) {
            this.y2.LIZJ(RefreshState.PullUpCanceled);
            return;
        }
        if (refreshState4 == RefreshState.ReleaseToRefresh) {
            this.y2.LIZJ(refreshState5);
            return;
        }
        if (refreshState4 == RefreshState.ReleaseToLoad) {
            this.y2.LIZJ(refreshState3);
            return;
        }
        if (refreshState4 == RefreshState.ReleaseToTwoLevel) {
            this.y2.LIZJ(RefreshState.TwoLevelReleased);
            return;
        }
        if (refreshState4 == RefreshState.RefreshReleased) {
            if (this.P3 != null) {
                return;
            }
            this.y2.LIZ(this.v1);
        } else if (refreshState4 == RefreshState.LoadReleased) {
            if (this.P3 != null) {
                return;
            }
            this.y2.LIZ(-this.y1);
        } else {
            if (this.b == 0) {
                return;
            }
            this.y2.LIZ(0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        C1ET4 c1et4;
        super.onAttachedToWindow();
        boolean z = true;
        this.V2 = true;
        if (!isInEditMode()) {
            if (this.g2 == null) {
                LJIJI(new C2285911ESs(getContext()));
            }
            if (this.p2 == null) {
                boolean z2 = this.B;
                LJIJ(new C2285941ESv(getContext()));
                this.B = z2;
            } else {
                if (!this.B && this.U) {
                    z = false;
                }
                this.B = z;
            }
            if (this.u2 == null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
                    C1ET5 c1et5 = this.g2;
                    if ((c1et5 == null || viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != c1et5.getView()) && ((c1et4 = this.p2) == null || viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != c1et4.getView())) {
                        this.u2 = new C1EZ3(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    }
                }
            }
            if (this.u2 == null) {
                int iLIZJ = InterpolatorC2287501EYv.LIZJ(20.0f);
                TextView textView = new TextView(getContext());
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText(R.string.__res_0x7f118523);
                super.addView(textView, 0, new C2285981ESz(-1));
                C1EZ3 c1ez3 = new C1EZ3(textView);
                this.u2 = c1ez3;
                c1ez3.a.setPadding(iLIZJ, iLIZJ, iLIZJ, iLIZJ);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, this.p);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, this.q);
            this.u2.LJI();
            C1EZ3 c1ez32 = this.u2;
            c1ez32.i.LIZJ = this.f4824O;
            c1ez32.LJII(this.y2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            if (this.b != 0) {
                LJIILJJIL(RefreshState.None);
                C1EZ3 c1ez33 = this.u2;
                this.b = 0;
                c1ez33.LJ(0, this.r, this.s);
            }
        }
        int[] iArr = this.z;
        if (iArr != null) {
            C1ET5 c1et52 = this.g2;
            if (c1et52 != null) {
                c1et52.setPrimaryColors(iArr);
            }
            C1ET4 c1et42 = this.p2;
            if (c1et42 != null) {
                c1et42.setPrimaryColors(this.z);
            }
        }
        C1EZ3 c1ez34 = this.u2;
        if (c1ez34 != null) {
            super.bringChildToFront(c1ez34.a);
        }
        C1ET5 c1et53 = this.g2;
        if (c1et53 != null && c1et53.getSpinnerStyle().LIZ) {
            super.bringChildToFront(this.g2.getView());
        }
        C1ET4 c1et43 = this.p2;
        if (c1et43 != null && c1et43.getSpinnerStyle().LIZ) {
            super.bringChildToFront(this.p2.getView());
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.P = z;
        this.p1.setNestedScrollingEnabled(z);
    }

    public final boolean LJIIJJI(boolean z) {
        if (z && !this.L) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C2285981ESz(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onStopNestedScroll(View view) {
        this.u1.onStopNestedScroll(view);
        this.b1 = false;
        this.V0 = 0;
        LJIILL();
        this.p1.stopNestedScroll();
    }

    public void setViceState(RefreshState refreshState) {
        RefreshState refreshState2 = this.C2;
        if (refreshState2.isDragging && refreshState2.isHeader != refreshState.isHeader) {
            LJIILJJIL(RefreshState.None);
        }
        if (this.G2 != refreshState) {
            this.G2 = refreshState;
        }
    }

    public final boolean LJIIJ(int i) {
        if (i == 0) {
            if (this.P3 != null) {
                RefreshState refreshState = this.C2;
                if (refreshState.isFinishing || refreshState == RefreshState.TwoLevelReleased) {
                    return true;
                }
                if (refreshState == RefreshState.PullDownCanceled) {
                    this.y2.LIZJ(RefreshState.PullDownToRefresh);
                } else if (refreshState == RefreshState.PullUpCanceled) {
                    this.y2.LIZJ(RefreshState.PullUpToLoad);
                }
                this.P3.cancel();
                this.P3 = null;
            }
            this.H3 = null;
        }
        if (this.P3 != null) {
            return true;
        }
        return false;
    }

    public final void LJIILJJIL(RefreshState refreshState) {
        RefreshState refreshState2 = this.C2;
        if (refreshState2 != refreshState) {
            this.C2 = refreshState;
            this.G2 = refreshState;
            C1ET5 c1et5 = this.g2;
            C1ET4 c1et4 = this.p2;
            C1EZP c1ezp = this.P0;
            if (c1et5 != null) {
                c1et5.LJIILJJIL(this, refreshState2, refreshState);
            }
            if (c1et4 != null) {
                c1et4.LJIILJJIL(this, refreshState2, refreshState);
            }
            if (c1ezp != null) {
                c1ezp.LJIILJJIL(this, refreshState2, refreshState);
            }
            if (refreshState == RefreshState.LoadFinish) {
                this.o3 = false;
                return;
            }
            return;
        }
        if (this.G2 == refreshState2) {
            return;
        }
        this.G2 = refreshState2;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setStateLoading(final boolean z) {
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: X.1EZS
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.b.setStateDirectLoading(z);
            }
        };
        LJIILJJIL(RefreshState.LoadReleased);
        ValueAnimator valueAnimatorLIZ = this.y2.LIZ(-this.y1);
        if (valueAnimatorLIZ != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorLIZ, animatorListenerAdapter);
        }
        C1ET4 c1et4 = this.p2;
        if (c1et4 != null) {
            int i = this.y1;
            c1et4.LJIILIIL(this, i, (int) (this.T1 * i));
        }
        C1EZP c1ezp = this.P0;
        if (c1ezp != null && (this.p2 instanceof C1ET4)) {
            c1ezp.LJI();
        }
        if (valueAnimatorLIZ == null) {
            animatorListenerAdapter.onAnimationEnd(null);
        }
    }

    public void setStateRefreshing(final boolean z) {
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: X.1EZJ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.b.H2 = System.currentTimeMillis();
                this.b.LJIILJJIL(RefreshState.Refreshing);
                C1EZB c1ezb = this.b;
                C1EZZ c1ezz = c1ezb.H0;
                if (c1ezz != null) {
                    if (z) {
                        c1ezz.LJIIJ(c1ezb);
                    }
                } else if (c1ezb.P0 == null) {
                    c1ezb.LJIIIZ(3000, Boolean.FALSE, true);
                }
                C1EZB c1ezb2 = this.b;
                C1ET5 c1et5 = c1ezb2.g2;
                if (c1et5 != null) {
                    int i = c1ezb2.v1;
                    c1et5.LJIIZILJ(c1ezb2, i, (int) (c1ezb2.P1 * i));
                }
                C1EZB c1ezb3 = this.b;
                C1EZP c1ezp = c1ezb3.P0;
                if (c1ezp != null && (c1ezb3.g2 instanceof C1ET5)) {
                    if (z) {
                        c1ezp.LJIIJ(c1ezb3);
                    }
                    this.b.P0.LIZJ();
                }
            }
        };
        LJIILJJIL(RefreshState.RefreshReleased);
        ValueAnimator valueAnimatorLIZ = this.y2.LIZ(this.v1);
        if (valueAnimatorLIZ != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorLIZ, animatorListenerAdapter);
        }
        C1ET5 c1et5 = this.g2;
        if (c1et5 != null) {
            int i = this.v1;
            c1et5.LJIILIIL(this, i, (int) (this.P1 * i));
        }
        C1EZP c1ezp = this.P0;
        if (c1ezp != null && (this.g2 instanceof C1ET5)) {
            c1ezp.LIZLLL();
        }
        if (valueAnimatorLIZ == null) {
            animatorListenerAdapter.onAnimationEnd(null);
        }
    }

    public InterfaceC2285931ESu LJIIZILJ(View view) {
        C1EZ3 c1ez3 = this.u2;
        if (c1ez3 != null) {
            View view2 = c1ez3.a;
            RemoveViewLancet.addHookInfoIfEnabled(this, view2);
            super.removeView(view2);
        }
        this.u2 = new C1EZ3(view);
        super.addView(view, getChildCount(), new C2285981ESz(-1));
        if (this.V2) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, this.p);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, this.q);
            this.u2.LJI();
            C1EZ3 c1ez32 = this.u2;
            c1ez32.i.LIZJ = this.f4824O;
            c1ez32.LJII(this.y2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        C1ET5 c1et5 = this.g2;
        if (c1et5 != null && c1et5.getSpinnerStyle().LIZ) {
            super.bringChildToFront(this.g2.getView());
        }
        C1ET4 c1et4 = this.p2;
        if (c1et4 != null && c1et4.getSpinnerStyle().LIZ) {
            super.bringChildToFront(this.p2.getView());
        }
        return this;
    }

    public final void LJIJ(C1ET4 c1et4) {
        boolean z;
        C1ET4 c1et42;
        C1ET4 c1et43 = this.p2;
        if (c1et43 != null) {
            View view = c1et43.getView();
            RemoveViewLancet.addHookInfoIfEnabled(this, view);
            super.removeView(view);
        }
        this.p2 = c1et4;
        this.o3 = false;
        this.T2 = 0;
        this.T = false;
        C1EZR c1ezr = this.C1;
        if (c1ezr.LIZIZ) {
            c1ezr = C1EZR.LJII[c1ezr.LIZ - 1];
            if (c1ezr.LIZIZ) {
                c1ezr = C1EZR.LIZJ;
            }
        }
        this.C1 = c1ezr;
        if (this.U && !this.B) {
            z = false;
        } else {
            z = true;
        }
        this.B = z;
        if (c1et4.getSpinnerStyle().LIZ) {
            super.addView(this.p2.getView(), getChildCount(), new C2285981ESz(-2));
        } else {
            super.addView(this.p2.getView(), 0, new C2285981ESz(-2));
        }
        int[] iArr = this.z;
        if (iArr != null && (c1et42 = this.p2) != null) {
            c1et42.setPrimaryColors(iArr);
        }
    }

    public final void LJIJI(C1ET5 c1et5) {
        C1ET5 c1et52;
        C1ET5 c1et53 = this.g2;
        if (c1et53 != null) {
            View view = c1et53.getView();
            RemoveViewLancet.addHookInfoIfEnabled(this, view);
            super.removeView(view);
        }
        this.g2 = c1et5;
        this.P2 = 0;
        C1EZR c1ezr = this.x1;
        if (c1ezr.LIZIZ) {
            c1ezr = C1EZR.LJII[c1ezr.LIZ - 1];
            if (c1ezr.LIZIZ) {
                c1ezr = C1EZR.LIZJ;
            }
        }
        this.x1 = c1ezr;
        if (c1et5.getSpinnerStyle().LIZ) {
            super.addView(this.g2.getView(), getChildCount(), new C2285981ESz(-2));
        } else {
            super.addView(this.g2.getView(), 0, new C2285981ESz(-2));
        }
        int[] iArr = this.z;
        if (iArr != null && (c1et52 = this.g2) != null) {
            c1et52.setPrimaryColors(iArr);
        }
    }

    public void setStateDirectLoading(boolean z) {
        RefreshState refreshState = this.C2;
        RefreshState refreshState2 = RefreshState.Loading;
        if (refreshState != refreshState2) {
            this.H2 = System.currentTimeMillis();
            this.o3 = true;
            LJIILJJIL(refreshState2);
            C1EZY c1ezy = this.L0;
            if (c1ezy != null) {
                if (z) {
                    c1ezy.LJIIJJI(this);
                }
            } else if (this.P0 == null) {
                LJIIIIZZ(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, false);
            }
            C1ET4 c1et4 = this.p2;
            if (c1et4 != null) {
                int i = this.y1;
                c1et4.LJIIZILJ(this, i, (int) (this.T1 * i));
            }
            C1EZP c1ezp = this.P0;
            if (c1ezp != null && (this.p2 instanceof C1ET4)) {
                if (z) {
                    c1ezp.LJIIJJI(this);
                }
                this.P0.LJFF();
            }
        }
    }

    public final void LJIILLIIL(boolean z) {
        RefreshState refreshState = this.C2;
        if (refreshState == RefreshState.Refreshing && z) {
            LJIIIZ(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.H2))), 300) << 16, Boolean.TRUE, true);
            return;
        }
        if (refreshState == RefreshState.Loading && z) {
            LJIIIIZZ(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.H2))), 300) << 16, true);
            return;
        }
        if (this.S == z) {
            return;
        }
        this.S = z;
        C1ET4 c1et4 = this.p2;
        if (!(c1et4 instanceof C1ET4)) {
            return;
        }
        if (c1et4.LIZIZ(z)) {
            this.T = true;
            if (!this.S || !this.G || this.b <= 0 || this.p2.getSpinnerStyle() != C1ET0.LIZJ || !LJIIJJI(this.B) || !LJIIL(this.A, this.g2)) {
                return;
            }
            this.p2.getView().setTranslationY(this.b);
            return;
        }
        this.T = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Footer:");
        sb.append(this.p2);
        sb.append(" NoMoreData is not supported");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(new RuntimeException(StringBuilderCache.release(sb)));
    }

    public final void LJIILIIL(float f) {
        RefreshState refreshState;
        if (this.b1 && !this.f4824O && f < 0.0f && !this.u2.LIZIZ()) {
            f = 0.0f;
        }
        RefreshState refreshState2 = this.C2;
        if (refreshState2 == RefreshState.TwoLevel && f > 0.0f) {
            this.y2.LIZIZ(Math.min((int) f, getMeasuredHeight()), true);
        } else if (refreshState2 == RefreshState.Refreshing && f >= 0.0f) {
            float f2 = this.v1;
            if (f < f2) {
                this.y2.LIZIZ((int) f, true);
            } else {
                double d = (this.P1 - 1.0f) * f2;
                int iMax = Math.max((this.g * 4) / 3, getHeight());
                int i = this.v1;
                double d2 = iMax - i;
                double dMax = Math.max(0.0f, (f - i) * this.l);
                double d3 = -dMax;
                if (d2 == 0.0d) {
                    d2 = 1.0d;
                }
                this.y2.LIZIZ(((int) Math.min(d * (1.0d - Math.pow(100.0d, d3 / d2)), dMax)) + this.v1, true);
            }
        } else if (f < 0.0f && (refreshState2 == RefreshState.Loading || ((this.G && this.S && this.T && LJIIJJI(this.B)) || (this.K && !this.S && LJIIJJI(this.B))))) {
            int i2 = this.y1;
            if (f > (-i2)) {
                this.y2.LIZIZ((int) f, true);
            } else {
                double d4 = (this.T1 - 1.0f) * i2;
                int iMax2 = Math.max((this.g * 4) / 3, getHeight());
                int i3 = this.y1;
                double d5 = iMax2 - i3;
                double d6 = -Math.min(0.0f, (i3 + f) * this.l);
                double d7 = -d6;
                if (d5 == 0.0d) {
                    d5 = 1.0d;
                }
                this.y2.LIZIZ(((int) (-Math.min(d4 * (1.0d - Math.pow(100.0d, d7 / d5)), d6))) - this.y1, true);
            }
        } else if (f >= 0.0f) {
            double d8 = this.P1 * this.v1;
            double dMax2 = Math.max(this.g / 2, getHeight());
            double dMax3 = Math.max(0.0f, this.l * f);
            double d9 = -dMax3;
            if (dMax2 == 0.0d) {
                dMax2 = 1.0d;
            }
            this.y2.LIZIZ((int) Math.min(d8 * (1.0d - Math.pow(100.0d, d9 / dMax2)), dMax3), true);
        } else {
            double d10 = this.T1 * this.y1;
            double dMax4 = Math.max(this.g / 2, getHeight());
            double d11 = -Math.min(0.0f, this.l * f);
            double d12 = -d11;
            if (dMax4 == 0.0d) {
                dMax4 = 1.0d;
            }
            this.y2.LIZIZ((int) (-Math.min(d10 * (1.0d - Math.pow(100.0d, d12 / dMax4)), d11)), true);
        }
        if (this.K && !this.S && LJIIJJI(this.B) && f < 0.0f && (refreshState = this.C2) != RefreshState.Refreshing && refreshState != RefreshState.Loading && refreshState != RefreshState.LoadFinish) {
            if (this.R) {
                this.H3 = null;
                this.y2.LIZ(-this.y1);
            }
            setStateDirectLoading(false);
            this.x2.postDelayed(new Runnable() { // from class: X.1EZQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1EZB c1ezb = this.a;
                    C1EZY c1ezy = c1ezb.L0;
                    if (c1ezy != null) {
                        c1ezy.LJIIJJI(c1ezb);
                    } else if (c1ezb.P0 == null) {
                        c1ezb.LJIIIIZZ(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, false);
                    }
                    C1EZB c1ezb2 = this.a;
                    C1EZP c1ezp = c1ezb2.P0;
                    if (c1ezp != null) {
                        c1ezp.LJIIJJI(c1ezb2);
                    }
                }
            }, this.f);
        }
    }

    public boolean LJIJJ(float f) {
        RefreshState refreshState;
        float f2 = f;
        if (f2 == 0.0f) {
            f2 = this.v;
        }
        if (Build.VERSION.SDK_INT > 27 && this.u2 != null) {
            getScaleY();
            View view = this.u2.a;
            if (getScaleY() == -1.0f && view.getScaleY() == -1.0f) {
                f2 = -f2;
            }
        }
        int i = 0;
        if (Math.abs(f2) > this.f4826t) {
            int i2 = this.b;
            if (i2 * f2 < 0.0f) {
                RefreshState refreshState2 = this.C2;
                RefreshState refreshState3 = RefreshState.Refreshing;
                if (refreshState2 == refreshState3 || refreshState2 == RefreshState.Loading || (i2 < 0 && this.S)) {
                    C1EZG c1ezg = new C1EZG(this, f2);
                    RefreshState refreshState4 = this.C2;
                    if (!refreshState4.isFinishing) {
                        if (this.b != 0 && ((!refreshState4.isOpening && (!this.S || !this.G || !this.T || !LJIIJJI(this.B))) || (((this.C2 == RefreshState.Loading || (this.S && this.G && this.T && LJIIJJI(this.B))) && this.b < (-this.y1)) || (this.C2 == refreshState3 && this.b > this.v1)))) {
                            int i3 = this.b;
                            float fPow = c1ezg.b;
                            int i4 = i3;
                            while (true) {
                                if (i3 * i4 <= 0) {
                                    break;
                                }
                                i++;
                                fPow = (float) (fPow * Math.pow(0.98f, (i * 10) / 10.0f));
                                float f3 = ((10 * 1.0f) / 1000.0f) * fPow;
                                if (Math.abs(f3) < 1.0f) {
                                    C1EZB c1ezb = c1ezg.e;
                                    RefreshState refreshState5 = c1ezb.C2;
                                    if (!refreshState5.isOpening || ((refreshState5 == (refreshState = RefreshState.Refreshing) && i4 > c1ezb.v1) || (refreshState5 != refreshState && i4 < (-c1ezb.y1)))) {
                                    }
                                } else {
                                    i4 = (int) (i4 + f3);
                                }
                            }
                            c1ezg = null;
                        }
                        c1ezg.c = AnimationUtils.currentAnimationTimeMillis();
                        c1ezg.e.x2.postDelayed(c1ezg, 10);
                    } else {
                        c1ezg = null;
                    }
                    this.H3 = c1ezg;
                    return true;
                }
                if (refreshState2.isReleaseToOpening) {
                    return true;
                }
            }
            if ((f2 < 0.0f && ((this.I && (this.B || this.f4823J)) || ((this.C2 == RefreshState.Loading && i2 >= 0) || (this.K && LJIIJJI(this.B))))) || (f2 > 0.0f && ((this.I && this.A) || this.f4823J || (this.C2 == RefreshState.Refreshing && this.b <= 0)))) {
                this.C3 = false;
                this.w.fling(0, 0, 0, (int) (-f2), 0, 0, -2147483647, UserPublishActiveness.INVALID_VALUE);
                this.w.computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }

    public C1EZB(Context context) {
        boolean z;
        boolean z2;
        boolean z3;
        C1EZR c1ezr;
        C1EZR c1ezr2;
        super(context, null);
        this.e = 300;
        this.f = 300;
        this.l = 0.5f;
        this.f4825m = 'n';
        this.p = -1;
        this.q = -1;
        this.r = -1;
        this.s = -1;
        this.A = true;
        this.C = true;
        this.D = true;
        this.E = true;
        this.F = true;
        this.H = true;
        this.I = true;
        this.K = true;
        this.M = true;
        this.N = true;
        this.f4824O = true;
        this.P = true;
        this.g1 = new int[2];
        NestedScrollingChildHelper nestedScrollingChildHelper = new NestedScrollingChildHelper(this);
        this.p1 = nestedScrollingChildHelper;
        this.u1 = new NestedScrollingParentHelper(this);
        C1EZR c1ezr3 = C1EZR.LIZJ;
        this.x1 = c1ezr3;
        this.C1 = c1ezr3;
        this.P1 = 2.5f;
        this.T1 = 2.5f;
        this.V1 = 1.0f;
        this.b2 = 1.0f;
        this.y2 = new C1EZC(this);
        RefreshState refreshState = RefreshState.None;
        this.C2 = refreshState;
        this.G2 = refreshState;
        this.H2 = 0L;
        this.P2 = 0;
        this.T2 = 0;
        this.o3 = false;
        this.C3 = false;
        this.G3 = null;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SmartRefreshLayout_<init>_mHandler");
        this.x2 = transmitHandler;
        this.w = new Scroller(context);
        this.x = VelocityTracker.obtain();
        this.g = context.getResources().getDisplayMetrics().heightPixels;
        this.y = new InterpolatorC2287501EYv(0);
        this.a = viewConfiguration.getScaledTouchSlop();
        this.f4826t = viewConfiguration.getScaledMinimumFlingVelocity();
        this.u = viewConfiguration.getScaledMaximumFlingVelocity();
        this.y1 = InterpolatorC2287501EYv.LIZJ(60.0f);
        this.v1 = InterpolatorC2287501EYv.LIZJ(100.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, new int[]{android.R.attr.clipChildren, android.R.attr.clipToPadding, R.attr.__res_0x7f040c94, R.attr.__res_0x7f040c97, R.attr.__res_0x7f040c98, R.attr.__res_0x7f040c99, R.attr.__res_0x7f040ca0, R.attr.__res_0x7f040ca1, R.attr.__res_0x7f040ca2, R.attr.__res_0x7f040ca3, R.attr.__res_0x7f040ca4, R.attr.__res_0x7f040ca5, R.attr.__res_0x7f040ca6, R.attr.__res_0x7f040ca9, R.attr.__res_0x7f040caa, R.attr.__res_0x7f040cab, R.attr.__res_0x7f040cac, R.attr.__res_0x7f040cad, R.attr.__res_0x7f040cae, R.attr.__res_0x7f040cb0, R.attr.__res_0x7f040cb1, R.attr.__res_0x7f040cb2, R.attr.__res_0x7f040cb3, R.attr.__res_0x7f040cb6, R.attr.__res_0x7f040cb7, R.attr.__res_0x7f040cba, R.attr.__res_0x7f040cbb, R.attr.__res_0x7f040cbc, R.attr.__res_0x7f040cbd, R.attr.__res_0x7f040cbe, R.attr.__res_0x7f040cbf, R.attr.__res_0x7f040cc0, R.attr.__res_0x7f040cc1, R.attr.__res_0x7f040cc2, R.attr.__res_0x7f040cc3, R.attr.__res_0x7f040cc6, R.attr.__res_0x7f040cc7});
        if (!typedArrayObtainStyledAttributes.hasValue(1)) {
            super.setClipToPadding(false);
        }
        if (!typedArrayObtainStyledAttributes.hasValue(0)) {
            super.setClipChildren(false);
        }
        this.l = typedArrayObtainStyledAttributes.getFloat(5, 0.5f);
        this.P1 = typedArrayObtainStyledAttributes.getFloat(32, 2.5f);
        this.T1 = typedArrayObtainStyledAttributes.getFloat(27, 2.5f);
        this.V1 = typedArrayObtainStyledAttributes.getFloat(34, 1.0f);
        this.b2 = typedArrayObtainStyledAttributes.getFloat(29, 1.0f);
        this.A = typedArrayObtainStyledAttributes.getBoolean(20, this.A);
        this.f = typedArrayObtainStyledAttributes.getInt(36, 300);
        this.B = typedArrayObtainStyledAttributes.getBoolean(13, this.B);
        this.v1 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(30, this.v1);
        this.y1 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(25, this.y1);
        this.H1 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(31, this.H1);
        this.L1 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(26, this.L1);
        this.Q = typedArrayObtainStyledAttributes.getBoolean(4, this.Q);
        this.R = typedArrayObtainStyledAttributes.getBoolean(3, this.R);
        this.E = typedArrayObtainStyledAttributes.getBoolean(12, true);
        this.F = typedArrayObtainStyledAttributes.getBoolean(11, true);
        this.H = typedArrayObtainStyledAttributes.getBoolean(18, true);
        this.K = typedArrayObtainStyledAttributes.getBoolean(6, this.K);
        this.I = typedArrayObtainStyledAttributes.getBoolean(16, true);
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(19, this.L);
        this.L = z4;
        this.M = typedArrayObtainStyledAttributes.getBoolean(21, true);
        this.N = typedArrayObtainStyledAttributes.getBoolean(22, true);
        this.f4824O = typedArrayObtainStyledAttributes.getBoolean(14, true);
        boolean z5 = typedArrayObtainStyledAttributes.getBoolean(9, this.G);
        this.G = z5;
        this.G = typedArrayObtainStyledAttributes.getBoolean(10, z5);
        this.C = typedArrayObtainStyledAttributes.getBoolean(8, true);
        this.D = typedArrayObtainStyledAttributes.getBoolean(7, true);
        this.f4823J = typedArrayObtainStyledAttributes.getBoolean(17, this.f4823J);
        this.p = typedArrayObtainStyledAttributes.getResourceId(24, -1);
        this.q = typedArrayObtainStyledAttributes.getResourceId(23, -1);
        this.r = typedArrayObtainStyledAttributes.getResourceId(33, -1);
        this.s = typedArrayObtainStyledAttributes.getResourceId(28, -1);
        boolean z6 = typedArrayObtainStyledAttributes.getBoolean(15, this.P);
        this.P = z6;
        nestedScrollingChildHelper.setNestedScrollingEnabled(z6);
        if (!this.U && !typedArrayObtainStyledAttributes.hasValue(13)) {
            z = false;
        } else {
            z = true;
        }
        this.U = z;
        if (!this.V && !typedArrayObtainStyledAttributes.hasValue(12)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.V = z2;
        if (!this.W && !typedArrayObtainStyledAttributes.hasValue(11)) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.W = z3;
        if (typedArrayObtainStyledAttributes.hasValue(30)) {
            c1ezr = C1EZR.LJFF;
        } else {
            c1ezr = this.x1;
        }
        this.x1 = c1ezr;
        if (typedArrayObtainStyledAttributes.hasValue(25)) {
            c1ezr2 = C1EZR.LJFF;
        } else {
            c1ezr2 = this.C1;
        }
        this.C1 = c1ezr2;
        int color = typedArrayObtainStyledAttributes.getColor(2, 0);
        int color2 = typedArrayObtainStyledAttributes.getColor(35, 0);
        if (color2 != 0) {
            if (color != 0) {
                this.z = new int[]{color2, color};
            } else {
                this.z = new int[]{color2};
            }
        } else if (color != 0) {
            this.z = new int[]{0, color};
        }
        if (z4 && !this.U && !this.B) {
            this.B = true;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02d9  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r24) {
        /*
            Method dump skipped, instructions count: 814
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1EZB.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        LJIIZILJ(view);
    }

    public static View LIZ(int i, ViewGroup viewGroup) {
        View childAt = super.getChildAt(i);
        if (childAt instanceof C818160VwR) {
            View viewLIZIZ = ((C818160VwR) childAt).LIZIZ(true);
            GoneViewODFirstFeedExperiment.LIZ(viewLIZIZ.getId(), 2);
            return viewLIZIZ;
        }
        return childAt;
    }

    public final void LJIIIIZZ(int i, boolean z) {
        int i2 = (i << 16) >> 16;
        C1EZE c1eze = new C1EZE(this, i >> 16, z);
        if (i2 > 0) {
            this.x2.postDelayed(c1eze, i2);
        } else {
            c1eze.run();
        }
    }

    public final boolean LJIIL(boolean z, C1ET2 c1et2) {
        if (!z && !this.L && c1et2 != null && c1et2.getSpinnerStyle() != C1ET0.LIZLLL) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a7  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMeasure(int r18, int r19) {
        /*
            Method dump skipped, instructions count: 766
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1EZB.onMeasure(int, int):void");
    }

    public final void LJIIIZ(int i, final Boolean bool, final boolean z) {
        final int i2 = i >> 16;
        int i3 = (i << 16) >> 16;
        Runnable runnable = new Runnable() { // from class: X.1EZD
            public CallbackRunnable _d_p;
            public int a;

            @Override // java.lang.Runnable
            public final void run() {
                C1EZ3 c1ez3LJFF = null;
                if (this.a == 0) {
                    C1EZB c1ezb = this.e;
                    RefreshState refreshState = c1ezb.C2;
                    RefreshState refreshState2 = RefreshState.None;
                    if (refreshState == refreshState2 && c1ezb.G2 == RefreshState.Refreshing) {
                        c1ezb.G2 = refreshState2;
                    } else {
                        ValueAnimator valueAnimator = c1ezb.P3;
                        if (valueAnimator != null && refreshState.isHeader && (refreshState.isDragging || refreshState == RefreshState.RefreshReleased)) {
                            c1ezb.P3 = null;
                            valueAnimator.cancel();
                            this.e.y2.LIZJ(refreshState2);
                        } else if (refreshState == RefreshState.Refreshing && c1ezb.g2 != null && c1ezb.u2 != null) {
                            this.a = 1;
                            c1ezb.x2.postDelayed(this, i2);
                            this.e.LJIILJJIL(RefreshState.RefreshFinish);
                            if (bool == Boolean.FALSE) {
                                this.e.LJIILLIIL(false);
                            }
                        }
                    }
                    if (bool == Boolean.TRUE) {
                        this.e.LJIILLIIL(true);
                        return;
                    }
                    return;
                }
                C1EZB c1ezb2 = this.e;
                int iLJIIIZ = c1ezb2.g2.LJIIIZ(c1ezb2, z);
                C1EZB c1ezb3 = this.e;
                C1EZP c1ezp = c1ezb3.P0;
                if (c1ezp != null && (c1ezb3.g2 instanceof C1ET5)) {
                    c1ezp.LJIIL();
                }
                if (iLJIIIZ >= Integer.MAX_VALUE) {
                    return;
                }
                C1EZB c1ezb4 = this.e;
                if (c1ezb4.n || c1ezb4.b1) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C1EZB c1ezb5 = this.e;
                    if (c1ezb5.n) {
                        float f = c1ezb5.k;
                        c1ezb5.i = f;
                        c1ezb5.d = 0;
                        c1ezb5.n = false;
                        super/*android.view.ViewGroup*/.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 0, c1ezb5.j, (f + c1ezb5.b) - (c1ezb5.a * 2), 0));
                        C1EZB c1ezb6 = this.e;
                        super/*android.view.ViewGroup*/.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 2, c1ezb6.j, c1ezb6.k + c1ezb6.b, 0));
                    }
                    C1EZB c1ezb7 = this.e;
                    if (c1ezb7.b1) {
                        c1ezb7.V0 = 0;
                        super/*android.view.ViewGroup*/.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 1, c1ezb7.j, c1ezb7.k, 0));
                        C1EZB c1ezb8 = this.e;
                        c1ezb8.b1 = false;
                        c1ezb8.d = 0;
                    }
                }
                C1EZB c1ezb9 = this.e;
                int i4 = c1ezb9.b;
                if (i4 > 0) {
                    ValueAnimator valueAnimatorLJII = c1ezb9.LJII(0, iLJIIIZ, c1ezb9.f, c1ezb9.y);
                    C1EZB c1ezb10 = this.e;
                    if (c1ezb10.N) {
                        c1ez3LJFF = c1ezb10.u2.LJFF(c1ezb10.b);
                    }
                    if (valueAnimatorLJII == null || c1ez3LJFF == null) {
                        return;
                    }
                    valueAnimatorLJII.addUpdateListener(c1ez3LJFF);
                    return;
                }
                if (i4 < 0) {
                    c1ezb9.LJII(0, iLJIIIZ, c1ezb9.f, c1ezb9.y);
                } else {
                    c1ezb9.y2.LIZIZ(0, false);
                    this.e.y2.LIZJ(RefreshState.None);
                }
            }
        };
        if (i3 > 0) {
            this.x2.postDelayed(runnable, i3);
        } else {
            runnable.run();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        if ((!this.o3 || f2 <= 0.0f) && !LJIJJ(-f2) && !this.p1.dispatchNestedPreFling(f, f2)) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.u1.onNestedScrollAccepted(view, view2, i);
        this.p1.startNestedScroll(i & 2);
        this.V0 = this.b;
        this.b1 = true;
        LJIIJ(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if (isEnabled() && isNestedScrollingEnabled() && (i & 2) != 0) {
            if (this.f4823J || this.A || this.B) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        View view2;
        Paint paint;
        Paint paint2;
        C1EZ3 c1ez3 = this.u2;
        if (c1ez3 != null) {
            view2 = c1ez3.a;
        } else {
            view2 = null;
        }
        C1ET5 c1et5 = this.g2;
        if (c1et5 != null && c1et5.getView() == view) {
            if (!LJIIJJI(this.A) || (!this.H && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int iMax = Math.max(view2.getTop() + view2.getPaddingTop() + this.b, view.getTop());
                int i = this.P2;
                if (i != 0 && (paint2 = this.v2) != null) {
                    paint2.setColor(i);
                    if (this.g2.getSpinnerStyle().LIZIZ) {
                        iMax = view.getBottom();
                    } else if (this.g2.getSpinnerStyle() == C1ET0.LIZJ) {
                        iMax = view.getBottom() + this.b;
                    }
                    canvas.drawRect(0.0f, view.getTop(), getWidth(), iMax, this.v2);
                }
                if (this.C && this.g2.getSpinnerStyle() == C1ET0.LIZLLL) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), iMax);
                    boolean zDrawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return zDrawChild;
                }
            }
        }
        C1ET4 c1et4 = this.p2;
        if (c1et4 != null && c1et4.getView() == view) {
            if (!LJIIJJI(this.B) || (!this.H && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int iMin = Math.min((view2.getBottom() - view2.getPaddingBottom()) + this.b, view.getBottom());
                int i2 = this.T2;
                if (i2 != 0 && (paint = this.v2) != null) {
                    paint.setColor(i2);
                    if (this.p2.getSpinnerStyle().LIZIZ) {
                        iMin = view.getTop();
                    } else if (this.p2.getSpinnerStyle() == C1ET0.LIZJ) {
                        iMin = view.getTop() + this.b;
                    }
                    canvas.drawRect(0.0f, iMin, getWidth(), view.getBottom(), this.v2);
                }
                if (this.D && this.p2.getSpinnerStyle() == C1ET0.LIZLLL) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), iMin, view.getRight(), view.getBottom());
                    boolean zDrawChild2 = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return zDrawChild2;
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return this.p1.dispatchNestedFling(f, f2, z);
    }

    public final ValueAnimator LJII(int i, int i2, int i3, Interpolator interpolator) {
        if (this.b == i) {
            return null;
        }
        ValueAnimator valueAnimator = this.P3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.H3 = null;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.b, i);
        this.P3 = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(i3);
        this.P3.setInterpolator(interpolator);
        TimonTransmit.android_animation_Animator_addListener(this.P3, new AnimatorListenerAdapter() { // from class: X.1EZO
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                RefreshState refreshState;
                RefreshState refreshState2;
                C1EZB c1ezb = this.a;
                c1ezb.P3 = null;
                if (c1ezb.b == 0 && (refreshState = c1ezb.C2) != (refreshState2 = RefreshState.None) && !refreshState.isOpening && !refreshState.isDragging) {
                    c1ezb.LJIILJJIL(refreshState2);
                    return;
                }
                RefreshState refreshState3 = c1ezb.C2;
                if (refreshState3 == c1ezb.G2) {
                    return;
                }
                c1ezb.setViceState(refreshState3);
            }
        });
        this.P3.addUpdateListener(new AUListenerS231S0100000_49(this, 28));
        this.P3.setStartDelay(i2);
        this.P3.start();
        return this.P3;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        int i3 = this.V0;
        int i4 = 0;
        if (i2 * i3 > 0) {
            if (Math.abs(i2) > Math.abs(this.V0)) {
                int i5 = this.V0;
                this.V0 = 0;
                i4 = i5;
            } else {
                this.V0 -= i2;
                i4 = i2;
            }
            LJIILIIL(this.V0);
        } else if (i2 > 0 && this.o3) {
            int i6 = i3 - i2;
            this.V0 = i6;
            LJIILIIL(i6);
            i4 = i2;
        }
        this.p1.dispatchNestedPreScroll(i, i2 - i4, iArr, null);
        iArr[1] = iArr[1] + i4;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        RefreshState refreshState;
        boolean zDispatchNestedScroll = this.p1.dispatchNestedScroll(i, i2, i3, i4, this.g1);
        int i5 = i4 + this.g1[1];
        if (i5 >= 0 ? !(i5 <= 0 || (!this.B && !this.f4823J)) : !(!this.A && !this.f4823J)) {
            RefreshState refreshState2 = this.G2;
            if (refreshState2 == RefreshState.None || refreshState2.isOpening) {
                C1EZC c1ezc = this.y2;
                if (i5 > 0) {
                    refreshState = RefreshState.PullUpToLoad;
                } else {
                    refreshState = RefreshState.PullDownToRefresh;
                }
                c1ezc.LIZJ(refreshState);
                if (!zDispatchNestedScroll) {
                    ViewParent parent = getParent();
                    if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).requestDisallowInterceptTouchEvent(true);
                    }
                }
            }
            int i6 = this.V0 - i5;
            this.V0 = i6;
            LJIILIIL(i6);
        }
        if (this.o3 && i2 < 0) {
            this.o3 = false;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iMax;
        int i5;
        int i6;
        boolean z2;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        boolean z3;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        int childCount = super.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View viewLIZ = LIZ(i7, this);
            if (viewLIZ.getVisibility() != 8 && viewLIZ.getTag(R.string.__res_0x7f118522) != viewLIZ) {
                C1EZ3 c1ez3 = this.u2;
                boolean z4 = true;
                if (c1ez3 != null && c1ez3.a == viewLIZ) {
                    if (isInEditMode() && this.H && LJIIJJI(this.A) && this.g2 != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    View view = this.u2.a;
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams;
                    } else {
                        marginLayoutParams3 = V3;
                    }
                    int i8 = marginLayoutParams3.leftMargin + paddingLeft;
                    int i9 = marginLayoutParams3.topMargin + paddingTop;
                    int measuredWidth = view.getMeasuredWidth() + i8;
                    int measuredHeight = view.getMeasuredHeight() + i9;
                    if (z3 && LJIIL(this.E, this.g2)) {
                        int i10 = this.v1;
                        i9 += i10;
                        measuredHeight += i10;
                    }
                    view.layout(i8, i9, measuredWidth, measuredHeight);
                }
                C1ET5 c1et5 = this.g2;
                if (c1et5 != null && c1et5.getView() == viewLIZ) {
                    if (isInEditMode() && this.H && LJIIJJI(this.A)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    View view2 = this.g2.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    } else {
                        marginLayoutParams2 = V3;
                    }
                    int i11 = marginLayoutParams2.leftMargin;
                    int i12 = marginLayoutParams2.topMargin + this.H1;
                    int measuredWidth2 = view2.getMeasuredWidth() + i11;
                    int measuredHeight2 = view2.getMeasuredHeight() + i12;
                    if (!z2 && this.g2.getSpinnerStyle() == C1ET0.LIZJ) {
                        int i13 = this.v1;
                        i12 -= i13;
                        measuredHeight2 -= i13;
                    }
                    view2.layout(i11, i12, measuredWidth2, measuredHeight2);
                }
                C1ET4 c1et4 = this.p2;
                if (c1et4 != null && c1et4.getView() == viewLIZ) {
                    if (!isInEditMode() || !this.H || !LJIIJJI(this.B)) {
                        z4 = false;
                    }
                    View view3 = this.p2.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                    } else {
                        marginLayoutParams = V3;
                    }
                    C1ET0 spinnerStyle = this.p2.getSpinnerStyle();
                    int i14 = marginLayoutParams.leftMargin;
                    int measuredHeight3 = (marginLayoutParams.topMargin + getMeasuredHeight()) - this.L1;
                    if (this.S && this.T && this.G && this.u2 != null && this.p2.getSpinnerStyle() == C1ET0.LIZJ && LJIIJJI(this.B)) {
                        View view4 = this.u2.a;
                        ViewGroup.LayoutParams layoutParams4 = view4.getLayoutParams();
                        if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                            i6 = ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin;
                        } else {
                            i6 = 0;
                        }
                        measuredHeight3 = view4.getMeasuredHeight() + paddingTop + paddingTop + i6;
                    }
                    if (spinnerStyle == C1ET0.LJFF) {
                        measuredHeight3 = marginLayoutParams.topMargin - this.L1;
                    } else {
                        if (!z4 && spinnerStyle != C1ET0.LJ && spinnerStyle != C1ET0.LIZLLL) {
                            if (spinnerStyle.LIZIZ && this.b < 0) {
                                if (LJIIJJI(this.B)) {
                                    i5 = -this.b;
                                } else {
                                    i5 = 0;
                                }
                                iMax = Math.max(i5, 0);
                            }
                        } else {
                            iMax = this.y1;
                        }
                        measuredHeight3 -= iMax;
                    }
                    view3.layout(i14, measuredHeight3, view3.getMeasuredWidth() + i14, view3.getMeasuredHeight() + measuredHeight3);
                }
            }
        }
    }
}
