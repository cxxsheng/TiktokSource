package X;

import Y.ACListenerS88S0100000_52;
import android.animation.ArgbEvaluator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.ArrayList;
import java.util.List;
import t.TimonTransmit;

/* renamed from: X.1IGh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class ViewOnTouchListenerC2384601IGh extends C1658406Up implements View.OnTouchListener {
    public boolean A;
    public boolean B;
    public boolean C;
    public Runnable C1;
    public long D;
    public long E;
    public final int[] F;
    public boolean G;
    public boolean H;
    public float H0;
    public ScaleGestureDetector H1;
    public Activity I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f5029J;
    public final ArgbEvaluator K;
    public DashPathEffect L;
    public float L0;
    public InterfaceC2384661IGn L1;
    public ImageView M;
    public FrameLayout N;

    /* renamed from: O, reason: collision with root package name */
    public final boolean f5030O;
    public final boolean P;
    public boolean P0;
    public InterfaceC2384641IGl P1;
    public final float Q;
    public final float R;
    public final float S;
    public boolean T;
    public InterfaceC2384631IGk T1;
    public long U;
    public boolean V;
    public float V0;
    public final ACListenerS88S0100000_52 V1;
    public long W;
    public final boolean a;
    public float b;
    public float b1;
    public boolean b2;
    public float c;
    public float d;
    public float e;
    public int f;
    public int g;
    public final int g1;
    public int h;
    public int i;
    public Paint j;
    public Paint k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f5031m;
    public int n;
    public int o;
    public int p;
    public final float p1;
    public int q;
    public int r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public float f5032t;
    public long u;
    public final int u1;
    public long v;
    public final int v1;
    public final int w;
    public final RectF x;
    public List<Object> x1;
    public boolean y;
    public boolean y1;
    public long z;

    public boolean LJIIZILJ() {
        return false;
    }

    public void LJIJJ() {
    }

    public void LJIJJLI() {
    }

    public void setQuickRecordIconRes(int i) {
    }

    public long getActionDownTime() {
        return this.E;
    }

    public int getCurrentScaleMode() {
        return this.h;
    }

    public int getMode() {
        return this.g;
    }

    public void LJIIIZ() {
        LJIIIIZZ(4);
    }

    public final void LJIJI() {
        this.V = false;
        this.P0 = false;
    }

    public void LJIILL() {
        if (this.M != null && LJIIZILJ()) {
            this.M.setVisibility(8);
        }
    }

    public final boolean LJIJ() {
        if (System.currentTimeMillis() - this.z < 300) {
            return true;
        }
        return false;
    }

    public void LJJ() {
        Paint paint = this.j;
        if (paint != null && this.k != null) {
            paint.setColor(this.n);
            this.k.setColor(this.o);
        }
    }

    public void LJJI() {
        if (this.M != null && LJIIZILJ()) {
            this.M.setVisibility(0);
        }
    }

    public DashPathEffect getDashPathEffect() {
        if (this.L == null) {
            this.L = new DashPathEffect(new float[]{5.0f, 5.0f}, 0.0f);
        }
        return this.L;
    }

    public final void LJIL() {
        Paint paint = this.j;
        if (paint != null && this.k != null) {
            if (this.f5030O) {
                paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061692));
            } else {
                paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06175d));
            }
            this.k.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061183));
        }
    }

    public void setActivity(Activity activity) {
        this.I = activity;
    }

    public void setCurrentScaleMode(int i) {
        this.h = i;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
    }

    public void setOnGestureListener(InterfaceC2384661IGn interfaceC2384661IGn) {
        this.L1 = interfaceC2384661IGn;
    }

    public void setOnLongPressedClickListenerList(List<Object> list) {
        this.x1 = list;
    }

    public void setPressRecordGestureListener(InterfaceC2384641IGl interfaceC2384641IGl) {
        this.P1 = interfaceC2384641IGl;
    }

    public void setRecordOnStickerPanel(boolean z) {
        this.C = z;
    }

    public void setScaleGestureDetector(ScaleGestureDetector scaleGestureDetector) {
        this.H1 = scaleGestureDetector;
    }

    public void setColorSchemeBackground(FrameLayout frameLayout) {
        this.N = frameLayout;
        LJIJJ();
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        throw new UnsupportedOperationException();
    }

    public final void LJII(int i) {
        this.i = i;
        this.v = SystemClock.uptimeMillis();
    }

    public void setColorSchemeIcon(ImageView imageView) {
        this.M = imageView;
        LJIJJLI();
        LJJI();
    }

    public void setColorSchemeIconRes(int i) {
        ImageView imageView = this.M;
        if (imageView == null) {
            return;
        }
        imageView.setImageResource(i);
    }

    public void setHasBeenMoveScaled(boolean z) {
        this.y = z;
        this.z = System.currentTimeMillis();
    }

    public void setRecordListener(final InterfaceC2384631IGk interfaceC2384631IGk) {
        if (interfaceC2384631IGk != null) {
            this.T1 = new InterfaceC2384631IGk(interfaceC2384631IGk) { // from class: X.1IGj
                public final InterfaceC2384631IGk LIZ;

                @Override // X.InterfaceC2384631IGk
                public final void LJ() {
                    LJII();
                }

                @Override // X.InterfaceC2384631IGk
                public final void LIZIZ() {
                    this.LIZ.LIZIZ();
                }

                @Override // X.InterfaceC2384631IGk
                public final void LIZJ() {
                    this.LIZ.LIZJ();
                }

                @Override // X.InterfaceC2384631IGk
                public final void LIZLLL() {
                    this.LIZ.LIZLLL();
                }

                @Override // X.InterfaceC2384631IGk
                public final void LJI() {
                    this.LIZ.LJI();
                }

                @Override // X.InterfaceC2384631IGk
                public final boolean LJIIIIZZ() {
                    return this.LIZ.LJIIIIZZ();
                }

                @Override // X.InterfaceC2384631IGk
                public final void onAudioPremissRejected() {
                    this.LIZ.onAudioPremissRejected();
                }

                @Override // X.InterfaceC2384631IGk
                public final void shotScreen() {
                    this.LIZ.shotScreen();
                }

                @Override // X.InterfaceC2384631IGk
                public final void LJII() {
                    if (this.LIZIZ.b2) {
                        this.LIZ.LJII();
                        this.LIZIZ.b2 = false;
                    }
                }

                @Override // X.InterfaceC2384631IGk
                public final void onRecordStart() {
                    if (!this.LIZIZ.b2) {
                        this.LIZ.onRecordStart();
                        this.LIZIZ.b2 = true;
                    }
                }

                @Override // X.InterfaceC2384631IGk
                public final void LIZ(int i) {
                    this.LIZ.LIZ(i);
                }

                @Override // X.InterfaceC2384631IGk
                public final void LJFF(float f) {
                    this.LIZ.LJFF(f);
                }

                {
                    this.LIZ = interfaceC2384631IGk;
                }
            };
        } else {
            this.T1 = null;
        }
    }

    public final void LJIIIIZZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeStatusTo ");
        sb.append(this.f);
        sb.append("-->");
        sb.append(i);
        C1771850w6G.LIZ("syz", StringBuilderCache.release(sb));
        this.f = i;
        this.u = SystemClock.uptimeMillis();
        if (i == 3) {
            setImportantForAccessibility(1);
            performAccessibilityAction(64, null);
            sendAccessibilityEvent(32768);
        }
    }

    public final int LIZLLL(long j) {
        int i;
        int i2;
        if (this.H) {
            if (this.G) {
                i = this.l;
                i2 = i;
            } else {
                i = this.n;
                i2 = this.l;
            }
        } else if (this.G) {
            i = this.l;
            i2 = this.n;
        } else {
            i = this.n;
            i2 = i;
        }
        if (SystemClock.uptimeMillis() - this.u > 300) {
            return i2;
        }
        return ((Integer) this.K.evaluate(((r4 - j) * 1.0f) / 300.0f, Integer.valueOf(i), Integer.valueOf(i2))).intValue();
    }

    public final int LJI(long j) {
        int i;
        int i2;
        if (this.H) {
            if (this.G) {
                i = this.f5031m;
                i2 = i;
            } else {
                i = this.o;
                i2 = this.f5031m;
            }
        } else if (this.G) {
            i = this.f5031m;
            i2 = this.o;
        } else {
            i = this.o;
            i2 = i;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() - j;
        if (jUptimeMillis > 300) {
            return i2;
        }
        return ((Integer) this.K.evaluate((jUptimeMillis * 1.0f) / 300.0f, Integer.valueOf(i), Integer.valueOf(i2))).intValue();
    }

    public void LJIIJ(Canvas canvas) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f == 2) {
            LJIILL();
            LJIL();
        }
        if (this.f == 2 && jUptimeMillis - this.u > 300) {
            LJIIIIZZ(3);
        }
        if (this.f == 4 && jUptimeMillis - this.u > 300) {
            LJJI();
            LJJ();
            LJIIIIZZ(1);
            invalidate();
        }
        LJIIJJI(canvas);
        if (this.f != 1) {
            invalidate();
        }
    }

    public void LJIIJJI(Canvas canvas) {
        int iLIZJ;
        if (!this.a && this.H) {
            Paint paint = this.j;
            if (paint != null) {
                paint.setStyle(Paint.Style.STROKE);
                return;
            }
            return;
        }
        int i = this.f;
        long j = this.u;
        if (i == 1) {
            iLIZJ = (int) (this.q * 0.85f);
        } else {
            iLIZJ = LIZJ(i, j);
        }
        int iLIZIZ = LIZIZ(this.f, this.u);
        this.k.setStrokeWidth(iLIZIZ - iLIZJ);
        this.k.setPathEffect(null);
        canvas.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, (iLIZIZ + iLIZJ) / 2, this.k);
        int iLJ = LJ(this.f, this.u);
        int measuredWidth = getMeasuredWidth() / 2;
        int measuredHeight = getMeasuredHeight() / 2;
        int iLJFF = LJFF(this.f, this.u);
        this.j.setStyle(Paint.Style.FILL);
        RectF rectF = this.x;
        rectF.left = measuredWidth - iLJFF;
        rectF.top = measuredHeight - iLJFF;
        rectF.right = measuredWidth + iLJFF;
        rectF.bottom = measuredHeight + iLJFF;
        float f = iLJ;
        canvas.drawRoundRect(rectF, f, f, this.j);
        this.j.setStyle(Paint.Style.STROKE);
    }

    public void LJIILIIL(Canvas canvas) {
        canvas.save();
        canvas.translate(this.s, this.f5032t);
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f == 2) {
            LJIILL();
            LJIL();
        }
        if (this.f == 2 && jUptimeMillis - this.u > 300) {
            LJIIIIZZ(3);
            LJII(0);
        }
        if (this.f == 4) {
            if (jUptimeMillis - this.u > 300) {
                LJJI();
                LJJ();
                LJIIIIZZ(1);
                LJII(0);
                this.B = false;
                this.s = 0.0f;
                this.f5032t = 0.0f;
                invalidate();
            } else {
                this.s = (1.0f - (((jUptimeMillis - r3) * 1.0f) / 300.0f)) * this.s;
                this.f5032t = (1.0f - (((jUptimeMillis - r3) * 1.0f) / 300.0f)) * this.f5032t;
            }
        }
        if (this.f == 3) {
            int i = this.i;
            if (i == 0) {
                if (jUptimeMillis - this.E > 350 && !this.B) {
                    LJII(2);
                }
            } else if (i == 2 && jUptimeMillis - this.v > 200) {
                LJII(1);
                this.T1.LIZ(2);
            }
        }
        LJIIL(this.i, canvas);
        canvas.restore();
        if (this.f != 1) {
            invalidate();
        }
    }

    public void LJIILLIIL(Context context) {
        this.p = (int) UIUtils.dip2Px(context, 55.0f);
        this.q = (int) UIUtils.dip2Px(context, 40.0f);
        this.r = (int) UIUtils.dip2Px(context, 40.0f);
        this.f = 1;
        Paint paint = new Paint();
        this.j = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.j.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.k = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.k.setAntiAlias(true);
        if (this.f5030O) {
            this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061692);
        } else {
            this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06175d);
        }
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.white);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.white);
        this.f5031m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.white);
        LJJ();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, this);
        setEnabled(false);
    }

    public final void LJJIFFI(MotionEvent motionEvent) {
        int i;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0 && actionMasked != 1 && actionMasked != 3) {
            i = this.v1;
            int pointerCount = motionEvent.getPointerCount();
            long jUptimeMillis = SystemClock.uptimeMillis();
            int actionIndex = motionEvent.getActionIndex();
            if (actionMasked == 6) {
                if (pointerCount == 2) {
                    if (this.P0) {
                        LJIJI();
                        i = this.v1;
                    } else {
                        float x = motionEvent.getX(actionIndex) - this.V0;
                        float y = motionEvent.getY(actionIndex) - this.b1;
                        if ((x * x) + (y * y) > this.p1) {
                            LJIJI();
                            i = this.v1;
                        } else if (jUptimeMillis - this.U < 200) {
                            float x2 = motionEvent.getX(actionIndex) - this.H0;
                            float y2 = motionEvent.getY(actionIndex) - this.L0;
                            if (this.V && jUptimeMillis - this.W < this.g1 && (x2 * x2) + (y2 * y2) < this.p1) {
                                LJIJI();
                                i = 0;
                            } else {
                                this.V = true;
                                this.W = jUptimeMillis;
                                this.H0 = motionEvent.getX(actionIndex);
                                this.L0 = motionEvent.getY(actionIndex);
                                i = this.u1;
                            }
                        } else {
                            i = this.v1;
                            LJIJI();
                        }
                    }
                }
            } else if (actionMasked == 5) {
                if (pointerCount > 2) {
                    this.P0 = true;
                    i = this.v1;
                } else {
                    this.V0 = motionEvent.getX(actionIndex);
                    this.b1 = motionEvent.getY(actionIndex);
                    this.U = jUptimeMillis;
                    i = this.v1;
                }
            }
        } else {
            LJIJI();
            i = this.v1;
        }
        if (i == this.u1) {
            int actionIndex2 = motionEvent.getActionIndex();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, new int[2]);
            final MotionEvent motionEventObtain = MotionEvent.obtain(System.currentTimeMillis(), System.currentTimeMillis(), 1, r1[0] + motionEvent.getX(actionIndex2), r1[1] + motionEvent.getY(actionIndex2), 0);
            Runnable runnable = new Runnable(motionEventObtain) { // from class: X.1IGm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewOnTouchListenerC2384601IGh viewOnTouchListenerC2384601IGh = this.a;
                    viewOnTouchListenerC2384601IGh.y1 = false;
                    InterfaceC2384661IGn interfaceC2384661IGn = viewOnTouchListenerC2384601IGh.L1;
                    if (interfaceC2384661IGn != null && interfaceC2384661IGn.LJ()) {
                        this.a.LJIJI();
                    }
                }
            };
            this.C1 = runnable;
            TimonTransmit.android_view_View_postDelayed(this, runnable, this.g1);
            this.y1 = true;
            return;
        }
        if (i != 0 || !this.y1) {
            return;
        }
        TimonTransmit.android_view_View_removeCallbacks(this, this.C1);
        this.y1 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int i = this.f;
        if (i == 6) {
            this.j.setColor(LIZLLL(this.u));
            this.k.setColor(LJI(this.u));
            LJIILJJIL(canvas, 1);
            return;
        }
        if (i == 25) {
            this.j.setColor(LIZLLL(this.u));
            this.k.setColor(LJI(this.u));
            LJIILJJIL(canvas, 4);
            return;
        }
        if (i == 7) {
            this.j.setColor(LIZLLL(this.u));
            this.k.setColor(LJI(this.u));
            LJIILJJIL(canvas, 3);
            return;
        }
        if (i == 8) {
            this.j.setColor(LIZLLL(this.u));
            this.k.setColor(LJI(this.u));
            long jUptimeMillis = SystemClock.uptimeMillis();
            long j = this.u;
            float fUptimeMillis = (int) (this.r * 0.85f * (1.0f - (((SystemClock.uptimeMillis() - j) * 1.0f) / 300.0f)));
            float f = this.q;
            this.k.setStrokeWidth(f - fUptimeMillis);
            this.k.setPathEffect(null);
            canvas.drawCircle(getMeasuredWidth() >> 1, getMeasuredHeight() >> 1, (f + fUptimeMillis) / 2.0f, this.k);
            float f2 = this.q;
            float f3 = (0.8f * f2) + ((((jUptimeMillis - this.u) * 1.0f) / 300.0f) * f2 * 0.2f);
            this.j.setStrokeWidth(f3);
            canvas.drawCircle(getMeasuredWidth() >> 1, getMeasuredHeight() >> 1, f3 / 2.0f, this.j);
            if (jUptimeMillis - this.u > 300) {
                LJIIIIZZ(1);
                this.g = 0;
            }
            invalidate();
            return;
        }
        int i2 = this.g;
        if (i2 == 0) {
            canvas.save();
            canvas.translate(this.s, this.f5032t);
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            if (this.f == 2 && jUptimeMillis2 - this.u > 300) {
                LJIIIIZZ(3);
            }
            if (this.f == 4) {
                long j2 = jUptimeMillis2 - this.u;
                if (j2 > 300) {
                    LJIIIIZZ(1);
                    this.s = 0.0f;
                    this.f5032t = 0.0f;
                    invalidate();
                } else {
                    float f4 = 1.0f - ((j2 * 1.0f) / 300.0f);
                    this.s *= f4;
                    this.f5032t = f4 * this.f5032t;
                }
            }
            int iLIZJ = LIZJ(this.f, this.u);
            int iLIZIZ = LIZIZ(this.f, this.u);
            this.j.setStrokeWidth(iLIZIZ - iLIZJ);
            canvas.drawCircle(getMeasuredWidth() >> 1, getMeasuredHeight() >> 1, (iLIZIZ + iLIZJ) / 2, this.j);
            if (this.f == 1) {
                super.dispatchDraw(canvas);
            }
            canvas.restore();
            if (this.f != 1) {
                invalidate();
                return;
            }
            return;
        }
        if (i2 != 1 && i2 != 4) {
            if (i2 == 3) {
                LJIILIIL(canvas);
                return;
            }
            long jUptimeMillis3 = SystemClock.uptimeMillis();
            int i3 = (int) (this.q * 0.85f);
            this.k.setStrokeWidth(r5 - i3);
            this.k.setPathEffect(getDashPathEffect());
            canvas.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, (r5 + i3) / 2, this.k);
            int iLJ = LJ(1, this.u);
            int measuredWidth = getMeasuredWidth() / 2;
            int measuredHeight = getMeasuredHeight() / 2;
            int iLJFF = LJFF(1, this.u);
            this.j.setStyle(Paint.Style.FILL);
            RectF rectF = this.x;
            rectF.left = measuredWidth - iLJFF;
            rectF.top = measuredHeight - iLJFF;
            rectF.right = measuredWidth + iLJFF;
            rectF.bottom = measuredHeight + iLJFF;
            float f5 = iLJ;
            canvas.drawRoundRect(rectF, f5, f5, this.j);
            this.j.setStyle(Paint.Style.STROKE);
            this.k.setColor(this.l);
            if (this.f == 3) {
                int i4 = this.q;
                int i5 = (i4 + ((int) (i4 * 0.85f))) / 2;
                canvas.drawArc((getMeasuredWidth() / 2) - i5, (getMeasuredHeight() / 2) - i5, (getMeasuredWidth() / 2) + i5, (getMeasuredHeight() / 2) + i5, -90.0f, ((jUptimeMillis3 - this.u) * 360) / 1000, false, this.k);
            }
            this.k.setColor(this.o);
            this.k.setPathEffect(getDashPathEffect());
            if (this.f == 1) {
                return;
            }
            if (jUptimeMillis3 - this.u > 1000) {
                LJIIIIZZ(1);
                invalidate();
            }
            if (this.f == 1) {
                return;
            }
            invalidate();
            return;
        }
        LJIIJ(canvas);
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01d0  */
    @Override // X.C1658406Up, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 738
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnTouchListenerC2384601IGh.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != 1073741824) {
            size = this.w;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 != 1073741824) {
            size2 = this.w;
        }
        super.onMeasure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.L1 == null || motionEvent.getPointerCount() != 2) {
            return false;
        }
        int action = motionEvent.getAction() & 255;
        if (action != 2) {
            if (action != 5) {
                if (action == 6) {
                    this.L1.LJII();
                }
                return false;
            }
            this.L1.LJI();
            this.L1.LJIIIIZZ();
            return false;
        }
        this.L1.LJFF();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0E4J] */
    public static void LIZ(C1658406Up c1658406Up, ACListenerS88S0100000_52 aCListenerS88S0100000_52) {
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            aCListenerS88S0100000_52 = new C0E4J(c1658406Up, aCListenerS88S0100000_52);
        }
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && (iUITrackerServiceLIZ.enableClickHook() || ViewClickLancet.isUserMonkeyFunc(iUITrackerServiceLIZ))) {
            aCListenerS88S0100000_52 = new OnClickListenerDelegate(c1658406Up, aCListenerS88S0100000_52);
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

    public final int LIZIZ(int i, long j) {
        float f;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (i == 2) {
            return this.q + ((int) (((this.p - r4) * (jUptimeMillis - j)) / 300));
        }
        if (i == 3) {
            int i2 = this.q;
            return i2 + (this.p - i2);
        }
        if (i == 4) {
            return this.q + ((int) ((this.p - r4) * (1.0f - (((jUptimeMillis - j) * 1.0f) / 300.0f))));
        }
        if (i == 1) {
            float f2 = this.q;
            if (this.P) {
                f = 0.98f;
            } else {
                f = 0.95f;
            }
            return (int) (f2 * f);
        }
        return 0;
    }

    public final int LIZJ(int i, long j) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (i == 2) {
            return (int) ((this.r * (jUptimeMillis - j)) / 300);
        }
        if (i == 3) {
            return (int) (this.r + ((Math.sin(((jUptimeMillis - j) * 3.141592653589793d) / 700.0d) + 1.0d) * (this.p - this.q) * 0.30000001192092896d));
        }
        if (i == 4) {
            return (int) (this.r * (1.0f - (((jUptimeMillis - j) * 1.0f) / 300.0f)));
        }
        return 0;
    }

    public int LJ(int i, long j) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (i == 2) {
            int i2 = this.r;
            return (int) ((i2 * 0.1f) + (i2 * 0.7f * (1.0f - (((jUptimeMillis - j) * 1.0f) / 300.0f))));
        }
        if (i == 3) {
            return (int) (this.r * 0.1f);
        }
        if (i == 4) {
            int i3 = this.r;
            return (int) ((i3 * 0.1f) + (((i3 * 0.7f) * (jUptimeMillis - j)) / 300.0f));
        }
        if (i == 1) {
            return (int) (this.r * 0.8f);
        }
        return 0;
    }

    public final int LJFF(int i, long j) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (i == 2) {
            int i2 = this.r;
            return (int) ((i2 * 0.4f) + (i2 * 0.4f * (1.0f - (((jUptimeMillis - j) * 1.0f) / 300.0f))));
        }
        if (i == 3) {
            return (int) (this.r * 0.4f);
        }
        if (i == 4) {
            int i3 = this.r;
            return (int) ((i3 * 0.4f) + (((i3 * 0.4f) * (jUptimeMillis - j)) / 300.0f));
        }
        if (i == 1) {
            return (int) (this.r * 0.8f);
        }
        return 0;
    }

    public final void LJIILJJIL(Canvas canvas, int i) {
        float f;
        float f2;
        float f3;
        float f4;
        if (this.k != null && this.j != null) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (this.P) {
                float f5 = this.q;
                f4 = this.Q;
                f2 = ((int) (0.98f * f5)) - ((int) (f4 / 2.0f));
                f = (int) (f5 * 0.8f);
                f3 = f;
            } else {
                f = this.r * 0.85f;
                float f6 = this.q;
                f2 = 0.95f * f6;
                f3 = 0.8f * f6;
                f4 = f2 - f;
            }
            this.k.setStrokeWidth(f4);
            this.k.setPathEffect(null);
            float measuredWidth = getMeasuredWidth() / 2;
            float measuredHeight = getMeasuredHeight() / 2;
            if (!this.P) {
                f2 = (f2 + f) / 2.0f;
            }
            canvas.drawCircle(measuredWidth, measuredHeight, f2, this.k);
            this.j.setStrokeWidth(f3);
            canvas.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, f3 / 2.0f, this.j);
            if (jUptimeMillis - this.u > 300) {
                LJIIIIZZ(1);
                if (i != 3) {
                    if (i != 4) {
                        this.g = 1;
                    } else {
                        this.g = 4;
                    }
                } else {
                    this.g = 3;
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
    public void LJIIL(int r22, android.graphics.Canvas r23) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnTouchListenerC2384601IGh.LJIIL(int, android.graphics.Canvas):void");
    }

    public ViewOnTouchListenerC2384601IGh(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = true;
        this.g = 3;
        this.w = (int) UIUtils.dip2Px(getContext(), 100.0f);
        this.x = new RectF();
        this.z = 0L;
        this.A = false;
        this.B = false;
        this.C = false;
        this.F = new int[]{0, 0};
        this.f5029J = true;
        this.K = new ArgbEvaluator();
        C1795780wir.LIZ().LJIIIIZZ().LJJI();
        this.f5030O = true;
        C1795780wir.LIZ().LJIIIIZZ().LJIILIIL();
        this.P = true;
        this.Q = UIUtils.dip2Px(getContext(), 4.0f);
        this.R = UIUtils.dip2Px(getContext(), 60.0f);
        this.S = UIUtils.dip2Px(getContext(), 40.0f);
        ViewConfiguration.get(getContext());
        this.g1 = ViewConfiguration.getDoubleTapTimeout();
        float scaledDoubleTapSlop = ViewConfiguration.get(getContext()).getScaledDoubleTapSlop();
        this.p1 = scaledDoubleTapSlop * scaledDoubleTapSlop;
        this.u1 = 1;
        this.v1 = 2;
        new ArrayList();
        this.T1 = new InterfaceC2384631IGk() { // from class: X.1IGo
            @Override // X.InterfaceC2384631IGk
            public final void LIZ(int i2) {
            }

            @Override // X.InterfaceC2384631IGk
            public final /* synthetic */ void LIZIZ() {
            }

            @Override // X.InterfaceC2384631IGk
            public final void LIZJ() {
            }

            @Override // X.InterfaceC2384631IGk
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC2384631IGk
            public final void LJ() {
            }

            @Override // X.InterfaceC2384631IGk
            public final void LJFF(float f) {
            }

            @Override // X.InterfaceC2384631IGk
            public final void LJI() {
            }

            @Override // X.InterfaceC2384631IGk
            public final void LJII() {
            }

            @Override // X.InterfaceC2384631IGk
            public final boolean LJIIIIZZ() {
                return false;
            }

            @Override // X.InterfaceC2384631IGk
            public final /* synthetic */ void onAudioPremissRejected() {
            }

            @Override // X.InterfaceC2384631IGk
            public final void onRecordStart() {
            }

            @Override // X.InterfaceC2384631IGk
            public final void shotScreen() {
            }
        };
        this.V1 = new ACListenerS88S0100000_52((C2384611IGi) this, 1);
        LJIILLIIL(context);
    }
}
