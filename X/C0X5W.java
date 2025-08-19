package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Camera;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.Scroller;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X5W, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X5W extends View implements Runnable {
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public boolean H0;
    public final int I;

    /* renamed from: J, reason: collision with root package name */
    public final int f2423J;
    public int K;
    public int L;
    public boolean L0;
    public int M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public int f2424O;
    public int P;
    public boolean P0;
    public int Q;
    public int R;
    public final int S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean V0;
    public boolean W;
    public CallbackRunnable _d_p;
    public final TransmitHandler a;
    public final Paint b;
    public final Scroller c;
    public VelocityTracker d;
    public final Rect e;
    public final Rect f;
    public final Rect g;
    public final Rect h;
    public final Camera i;
    public final Matrix j;
    public final Matrix k;
    public List l;

    /* renamed from: m, reason: collision with root package name */
    public String f2425m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f2426t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;

    public void setOnItemSelectedListener(C0X5X c0x5x) {
    }

    public void setOnWheelChangeListener(C0X5Y c0x5y) {
    }

    public int getCurrentItemPosition() {
        return this.F;
    }

    public int getCurtainColor() {
        return this.y;
    }

    public List getData() {
        return this.l;
    }

    public int getIndicatorColor() {
        return this.x;
    }

    public int getIndicatorSize() {
        return this.w;
    }

    public int getItemAlign() {
        return this.A;
    }

    public int getItemSpace() {
        return this.z;
    }

    public int getItemTextColor() {
        return this.s;
    }

    public int getItemTextSize() {
        return this.u;
    }

    public String getMaximumWidthText() {
        return this.f2425m;
    }

    public int getMaximumWidthTextPosition() {
        return this.P;
    }

    public int getSelectedItemPosition() {
        return this.E;
    }

    public int getSelectedItemTextColor() {
        return this.f2426t;
    }

    public int getVisibleItemCount() {
        return this.n;
    }

    public Typeface getTypeface() {
        Paint paint = this.b;
        if (paint != null) {
            return paint.getTypeface();
        }
        return null;
    }

    public final void LIZ() {
        if (!this.V && this.f2426t == -1) {
            return;
        }
        Rect rect = this.h;
        Rect rect2 = this.e;
        int i = rect2.left;
        int i2 = this.L;
        int i3 = this.C;
        rect.set(i, i2 - i3, rect2.right, i2 + i3);
    }

    public final void LJI() {
        int i = this.A;
        if (i != 1) {
            if (i != 2) {
                this.b.setTextAlign(Paint.Align.CENTER);
                return;
            } else {
                this.b.setTextAlign(Paint.Align.RIGHT);
                return;
            }
        }
        this.b.setTextAlign(Paint.Align.LEFT);
    }

    public final void LJII() {
        int i = this.n;
        if (i >= 2) {
            if (i % 2 == 0) {
                this.n = i + 1;
            }
            int i2 = this.n + 2;
            this.o = i2;
            this.p = i2 / 2;
            return;
        }
        throw new ArithmeticException("Wheel's visible item count can not be less than 2!");
    }

    public final void LIZIZ() {
        int i = this.A;
        if (i != 1) {
            if (i != 2) {
                this.M = this.K;
            } else {
                this.M = this.e.right;
            }
        } else {
            this.M = this.e.left;
        }
        this.N = (int) (this.L - ((this.b.ascent() + this.b.descent()) / 2.0f));
    }

    public final void LIZJ() {
        int size;
        int i = this.E;
        int i2 = this.B;
        int i3 = i * i2;
        if (this.H0) {
            size = Integer.MIN_VALUE;
        } else {
            size = ((-i2) * (this.l.size() - 1)) + i3;
        }
        this.G = size;
        if (this.H0) {
            i3 = UserPublishActiveness.INVALID_VALUE;
        }
        this.H = i3;
    }

    public final void LIZLLL() {
        if (!this.U) {
            return;
        }
        int i = this.w / 2;
        int i2 = this.L;
        int i3 = this.C;
        int i4 = i2 + i3;
        int i5 = i2 - i3;
        Rect rect = this.f;
        Rect rect2 = this.e;
        rect.set(rect2.left, i4 - i, rect2.right, i4 + i);
        Rect rect3 = this.g;
        Rect rect4 = this.e;
        rect3.set(rect4.left, i5 - i, rect4.right, i5 + i);
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list = this.l;
        if (list != null && list.size() != 0) {
            if (this.c.isFinished() && !this.V0) {
                int i = this.B;
                if (i == 0) {
                    return;
                }
                int size = (((-this.f2424O) / i) + this.E) % this.l.size();
                if (size < 0) {
                    size += this.l.size();
                }
                this.F = size;
            }
            if (this.c.computeScrollOffset()) {
                this.f2424O = this.c.getCurrY();
                postInvalidate();
                this.a.postDelayed(this, 16L);
            }
        }
    }

    public final void LJ() {
        this.q = 0;
        this.r = 0;
        if (this.T) {
            this.q = (int) this.b.measureText(String.valueOf(this.l.get(0)));
        } else {
            int i = this.P;
            if (i >= 0 && i < this.l.size()) {
                this.q = (int) this.b.measureText(String.valueOf(this.l.get(this.P)));
            } else if (!TextUtils.isEmpty(this.f2425m)) {
                this.q = (int) this.b.measureText(this.f2425m);
            } else {
                Iterator it = this.l.iterator();
                while (it.hasNext()) {
                    this.q = Math.max(this.q, (int) this.b.measureText(String.valueOf(it.next())));
                }
            }
        }
        Paint.FontMetrics fontMetrics = this.b.getFontMetrics();
        this.r = (int) (fontMetrics.bottom - fontMetrics.top);
    }

    public void setSelectItemTextSize(int i) {
        this.v = i;
    }

    public void setAtmospheric(boolean z) {
        this.W = z;
        invalidate();
    }

    public void setCurtainColor(int i) {
        this.y = i;
        invalidate();
    }

    public void setIndicatorColor(int i) {
        this.x = i;
        invalidate();
    }

    public void setItemTextColor(int i) {
        this.s = i;
        invalidate();
    }

    public void setSelectedItemPosition(int i) {
        LJFF(i, true);
    }

    public void setCurtain(boolean z) {
        this.V = z;
        LIZ();
        invalidate();
    }

    public void setCurved(boolean z) {
        this.L0 = z;
        requestLayout();
        invalidate();
    }

    public void setCyclic(boolean z) {
        this.H0 = z;
        LIZJ();
        invalidate();
    }

    public void setIndicator(boolean z) {
        this.U = z;
        LIZLLL();
        invalidate();
    }

    public void setIndicatorSize(int i) {
        this.w = i;
        LIZLLL();
        invalidate();
    }

    public void setItemAlign(int i) {
        this.A = i;
        LJI();
        LIZIZ();
        invalidate();
    }

    public void setItemSpace(int i) {
        this.z = i;
        requestLayout();
        invalidate();
    }

    public void setSameWidth(boolean z) {
        this.T = z;
        LJ();
        requestLayout();
        invalidate();
    }

    public void setSelectedItemTextColor(int i) {
        this.f2426t = i;
        LIZ();
        invalidate();
    }

    public void setVisibleItemCount(int i) {
        this.n = i;
        LJII();
        requestLayout();
    }

    public void setItemTextSize(int i) {
        this.u = i;
        this.b.setTextSize(i);
        LJ();
        requestLayout();
        invalidate();
    }

    public void setMaximumWidthText(String str) {
        if (str != null) {
            this.f2425m = str;
            LJ();
            requestLayout();
            invalidate();
            return;
        }
        throw new NullPointerException("Maximum width text can not be null!");
    }

    public void setTypeface(Typeface typeface) {
        Paint paint = this.b;
        if (paint != null) {
            paint.setTypeface(typeface);
        }
        LJ();
        requestLayout();
        invalidate();
    }

    public void setData(List list) {
        if (list != null) {
            this.l = list;
            if (this.E <= list.size() - 1 && this.F <= list.size() - 1) {
                this.E = this.F;
            } else {
                int size = list.size() - 1;
                this.F = size;
                this.E = size;
            }
            this.f2424O = 0;
            LJ();
            LIZJ();
            requestLayout();
            invalidate();
            return;
        }
        throw new NullPointerException("WheelPicker's data can not be null!");
    }

    public void setMaximumWidthTextPosition(int i) {
        if (i >= 0 && i < this.l.size()) {
            this.P = i;
            LJ();
            requestLayout();
            invalidate();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Maximum width text Position must in [0, ");
        sb.append(this.l.size());
        sb.append("), but current is ");
        sb.append(i);
        throw new ArrayIndexOutOfBoundsException(StringBuilderCache.release(sb));
    }

    public C0X5W(Context context) {
        super(context, null);
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "WheelPicker_<init>_mHandler");
        this.a = transmitHandler;
        this.I = 50;
        this.f2423J = 8000;
        this.S = 8;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, new int[]{R.attr.__res_0x7f040ec1, R.attr.__res_0x7f040ec2, R.attr.__res_0x7f040f1f, R.attr.__res_0x7f040f20, R.attr.__res_0x7f040f21, R.attr.__res_0x7f040f22, R.attr.__res_0x7f040f23, R.attr.__res_0x7f040f24, R.attr.__res_0x7f040f25, R.attr.__res_0x7f040f26, R.attr.__res_0x7f040f27, R.attr.__res_0x7f040f29, R.attr.__res_0x7f040f2a, R.attr.__res_0x7f040f2b, R.attr.__res_0x7f040f2c, R.attr.__res_0x7f040f2d, R.attr.__res_0x7f040f2e, R.attr.__res_0x7f040f2f, R.attr.__res_0x7f040f30, R.attr.__res_0x7f040f31, R.attr.__res_0x7f040f32});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(7, 0);
        if (resourceId == 0) {
            this.l = new ArrayList();
        } else {
            this.l = Arrays.asList(getResources().getStringArray(resourceId));
        }
        this.n = typedArrayObtainStyledAttributes.getInt(20, 7);
        this.E = typedArrayObtainStyledAttributes.getInt(17, 0);
        this.T = typedArrayObtainStyledAttributes.getBoolean(16, false);
        this.P = typedArrayObtainStyledAttributes.getInt(15, -1);
        this.f2425m = typedArrayObtainStyledAttributes.getString(14);
        this.f2426t = typedArrayObtainStyledAttributes.getColor(18, -1);
        this.s = typedArrayObtainStyledAttributes.getColor(12, -7829368);
        this.H0 = typedArrayObtainStyledAttributes.getBoolean(6, false);
        this.U = typedArrayObtainStyledAttributes.getBoolean(8, false);
        this.x = typedArrayObtainStyledAttributes.getColor(9, -2105377);
        this.V = typedArrayObtainStyledAttributes.getBoolean(3, false);
        this.y = typedArrayObtainStyledAttributes.getColor(4, -1996488705);
        this.W = typedArrayObtainStyledAttributes.getBoolean(2, false);
        this.L0 = typedArrayObtainStyledAttributes.getBoolean(5, false);
        this.A = typedArrayObtainStyledAttributes.getInt(1, 0);
        String string = typedArrayObtainStyledAttributes.getString(0);
        typedArrayObtainStyledAttributes.recycle();
        LJII();
        Paint paint = new Paint(69);
        this.b = paint;
        paint.setTextSize(this.u);
        if (string != null) {
            setTypeface(Typeface.createFromAsset(context.getAssets(), string));
        }
        LJI();
        LJ();
        this.c = new Scroller(getContext());
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.I = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f2423J = viewConfiguration.getScaledMaximumFlingVelocity();
        this.S = viewConfiguration.getScaledTouchSlop();
        this.e = new Rect();
        this.f = new Rect();
        this.g = new Rect();
        this.h = new Rect();
        this.i = new Camera();
        this.j = new Matrix();
        this.k = new Matrix();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        int i3;
        int i4;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        if (getParent() != null) {
                            getParent().requestDisallowInterceptTouchEvent(false);
                        }
                        VelocityTracker velocityTracker = this.d;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                            this.d = null;
                        }
                    }
                } else if (Math.abs(this.R - motionEvent.getY()) < this.S) {
                    this.P0 = true;
                } else {
                    this.P0 = false;
                    this.d.addMovement(motionEvent);
                    float y = motionEvent.getY() - this.Q;
                    if (Math.abs(y) >= 1.0f) {
                        this.f2424O = (int) (this.f2424O + y);
                        this.Q = (int) motionEvent.getY();
                        invalidate();
                    }
                }
            } else {
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
                if (!this.P0 || this.V0) {
                    this.d.addMovement(motionEvent);
                    this.d.computeCurrentVelocity(1000, this.f2423J);
                    this.V0 = false;
                    int yVelocity = (int) this.d.getYVelocity();
                    if (Math.abs(yVelocity) > this.I) {
                        this.c.fling(0, this.f2424O, 0, yVelocity, 0, 0, this.G, this.H);
                        Scroller scroller = this.c;
                        int finalY = scroller.getFinalY();
                        int finalY2 = this.c.getFinalY() % this.B;
                        if (Math.abs(finalY2) > this.C) {
                            if (this.f2424O < 0) {
                                i4 = -this.B;
                            } else {
                                i4 = this.B;
                            }
                            i3 = i4 - finalY2;
                        } else {
                            i3 = -finalY2;
                        }
                        scroller.setFinalY(finalY + i3);
                    } else {
                        Scroller scroller2 = this.c;
                        int i5 = this.f2424O;
                        int i6 = i5 % this.B;
                        if (Math.abs(i6) > this.C) {
                            if (this.f2424O < 0) {
                                i2 = -this.B;
                            } else {
                                i2 = this.B;
                            }
                            i = i2 - i6;
                        } else {
                            i = -i6;
                        }
                        scroller2.startScroll(0, i5, 0, i);
                    }
                    if (!this.H0) {
                        int finalY3 = this.c.getFinalY();
                        int i7 = this.H;
                        if (finalY3 > i7) {
                            this.c.setFinalY(i7);
                        } else {
                            int finalY4 = this.c.getFinalY();
                            int i8 = this.G;
                            if (finalY4 < i8) {
                                this.c.setFinalY(i8);
                            }
                        }
                    }
                    this.a.post(this);
                    VelocityTracker velocityTracker2 = this.d;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        this.d = null;
                    }
                }
            }
        } else {
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            VelocityTracker velocityTracker3 = this.d;
            if (velocityTracker3 == null) {
                this.d = VelocityTracker.obtain();
            } else {
                velocityTracker3.clear();
            }
            this.d.addMovement(motionEvent);
            if (!this.c.isFinished()) {
                this.c.abortAnimation();
                this.V0 = true;
            }
            int y2 = (int) motionEvent.getY();
            this.Q = y2;
            this.R = y2;
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.w.WheelPicker", "com_bytedance_android_live_liveinteract_widget_WheelPicker_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01ef  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r20) {
        /*
            Method dump skipped, instructions count: 602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0X5W.onDraw(android.graphics.Canvas):void");
    }

    public final void LJFF(int i, boolean z) {
        if (z && this.c.isFinished()) {
            int size = getData().size();
            int i2 = i - this.F;
            if (i2 == 0) {
                return;
            }
            if (this.H0 && Math.abs(i2) > size / 2) {
                if (i2 > 0) {
                    size = -size;
                }
                i2 += size;
            }
            Scroller scroller = this.c;
            scroller.startScroll(0, scroller.getCurrY(), 0, (-i2) * this.B);
            this.a.post(this);
            return;
        }
        if (!this.c.isFinished()) {
            this.c.abortAnimation();
        }
        int iMax = Math.max(Math.min(i, this.l.size() - 1), 0);
        this.E = iMax;
        this.F = iMax;
        this.f2424O = 0;
        LIZJ();
        requestLayout();
        invalidate();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = this.q;
        int i4 = this.r;
        int i5 = this.n;
        int i6 = (i4 * i5) + (this.z * (i5 - 1));
        if (this.L0) {
            i6 = (int) ((i6 * 2) / 3.141592653589793d);
        }
        int paddingLeft = i3 + getPaddingLeft() + getPaddingRight();
        int paddingTop = i6 + getPaddingTop() + getPaddingBottom();
        if (mode != 1073741824) {
            if (mode == Integer.MIN_VALUE) {
                size = Math.min(paddingLeft, size);
            } else {
                size = paddingLeft;
            }
        }
        if (mode2 != 1073741824) {
            if (mode2 == Integer.MIN_VALUE) {
                size2 = Math.min(paddingTop, size2);
            } else {
                size2 = paddingTop;
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        this.e.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        this.K = this.e.centerX();
        this.L = this.e.centerY();
        LIZIZ();
        this.D = this.e.height() / 2;
        int iHeight = this.e.height() / this.n;
        this.B = iHeight;
        this.C = iHeight / 2;
        LIZJ();
        LIZLLL();
        LIZ();
    }
}
