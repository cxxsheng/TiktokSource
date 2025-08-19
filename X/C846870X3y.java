package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewConfigurationCompat;
import com.bytedance.android.live.broadcast.view.datapicker.DatePicker;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.0X3y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C846870X3y extends View {
    public static final int U = Color.rgb(0, 150, 136);
    public static final int V = Color.rgb(0, 150, 136);
    public static final int W = Color.rgb(255, 255, 255);
    public RectF A;
    public Rect B;
    public int C;
    public int D;
    public Scroller E;
    public Scroller F;
    public int G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f2418J;
    public int K;
    public int L;
    public int M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public VelocityTracker f2419O;
    public C0X40 P;
    public final Set<String> Q;
    public int R;
    public final float S;
    public String[] T;
    public int a;
    public int b;
    public int c;
    public TextPaint d;
    public TextPaint e;
    public TextPaint f;
    public Paint g;
    public Rect h;
    public C846880X3z[] i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f2420m;
    public float n;
    public int o;
    public int p;
    public int q;
    public float r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public int f2421t;
    public String u;
    public int v;
    public float w;
    public int[] x;
    public int y;
    public int z;

    public final void LIZ() {
        if (this.F.isFinished()) {
            this.f2418J = 0;
            int iRound = (this.j + (Math.round((this.i[0].LIZIZ - this.j) / this.M) * this.M)) - this.i[0].LIZIZ;
            if (iRound != 0) {
                this.F.startScroll(0, 0, 0, iRound, 300);
            }
        }
    }

    public void LIZJ() {
        int i = 0;
        while (true) {
            C846880X3z[] c846880X3zArr = this.i;
            if (i < c846880X3zArr.length) {
                C846880X3z c846880X3z = new C846880X3z((this.y - 3) + i, this.j + (this.M * i));
                int i2 = c846880X3z.LIZ;
                int[] iArr = this.x;
                if (i2 > iArr.length - 1) {
                    c846880X3z.LIZ = i2 - iArr.length;
                } else if (i2 < 0) {
                    c846880X3z.LIZ = i2 + iArr.length;
                }
                c846880X3zArr[i] = c846880X3z;
                i++;
            } else {
                return;
            }
        }
    }

    @Override // android.view.View
    public final void computeScroll() {
        Scroller scroller = this.E;
        if (scroller != null && scroller.isFinished()) {
            if (this.C != 0) {
                this.C = 0;
            }
            scroller = this.F;
            if (scroller.isFinished()) {
                return;
            }
        }
        scroller.computeScrollOffset();
        int currY = scroller.getCurrY();
        this.K = currY;
        int i = currY - this.f2418J;
        this.L = i;
        LIZIZ(i);
        invalidate();
        this.f2418J = this.K;
    }

    public final void LJI() {
        int i;
        int i2 = this.o;
        if (i2 >= 0 && (i = this.p) >= 0) {
            if (i2 > i) {
                this.p = i2;
            }
            if (this.q < i2) {
                this.q = i2;
            }
            int i3 = this.q;
            int i4 = this.p;
            if (i3 > i4) {
                this.q = i4;
            }
            String[] strArr = this.T;
            if (strArr != null) {
                this.x = new int[strArr.length];
            } else {
                this.x = new int[(i4 - i2) + 1];
            }
            int i5 = 0;
            while (true) {
                int[] iArr = this.x;
                if (i5 < iArr.length) {
                    iArr[i5] = this.o + i5;
                    i5++;
                } else {
                    this.y = this.q - this.o;
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException("number can not be negative");
        }
    }

    public final void LIZLLL(int i) {
        this.q = i;
        LJI();
        LIZJ();
        invalidate();
    }

    public final void LJ(int i) {
        this.p = i;
        LJI();
        LIZJ();
        invalidate();
    }

    public final void LJFF(int i) {
        this.o = i;
        LJI();
        LIZJ();
        invalidate();
    }

    public void LIZIZ(int i) {
        C0X40 c0x40;
        int i2 = 0;
        while (true) {
            C846880X3z[] c846880X3zArr = this.i;
            if (i2 < c846880X3zArr.length) {
                C846880X3z c846880X3z = c846880X3zArr[i2];
                int i3 = c846880X3z.LIZIZ + i;
                c846880X3z.LIZIZ = i3;
                int i4 = this.k;
                int i5 = this.M;
                if (i3 >= i4 + i5) {
                    int i6 = this.R + 2;
                    c846880X3z.LIZIZ = i3 - (i5 * i6);
                    c846880X3z.LIZ -= i6;
                    while (true) {
                        C846880X3z c846880X3z2 = this.i[i2];
                        int i7 = c846880X3z2.LIZ;
                        if (i7 >= 0) {
                            break;
                        } else {
                            c846880X3z2.LIZ = i7 + this.x.length;
                        }
                    }
                }
                C846880X3z c846880X3z3 = this.i[i2];
                int i8 = c846880X3z3.LIZIZ;
                int i9 = this.j;
                int i10 = this.M;
                if (i8 <= i9 - i10) {
                    int i11 = this.R + 2;
                    c846880X3z3.LIZIZ = i8 + (i10 * i11);
                    c846880X3z3.LIZ += i11;
                    while (true) {
                        C846880X3z c846880X3z4 = this.i[i2];
                        int i12 = c846880X3z4.LIZ;
                        int[] iArr = this.x;
                        if (i12 <= iArr.length - 1) {
                            break;
                        } else {
                            c846880X3z4.LIZ = i12 - iArr.length;
                        }
                    }
                }
                if (Math.abs(this.i[i2].LIZIZ - (this.b / 2)) < this.M / 4) {
                    int iMin = Math.min(this.i[i2].LIZ, this.x.length - 1);
                    this.y = iMin;
                    int i13 = this.q;
                    if (iMin >= 0) {
                        this.q = this.x[iMin];
                    }
                    int i14 = this.q;
                    if (i13 != i14 && (c0x40 = this.P) != null) {
                        ((DatePicker) c0x40).E1(this, i14);
                    }
                }
                i2++;
            } else {
                return;
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        String strValueOf;
        TextPaint textPaint;
        canvas.drawColor(this.I);
        if (this.s == 0.0f) {
            this.s = this.a;
        }
        int i = this.a;
        if (this.u != null) {
            canvas.drawText(this.u, (int) (((i + this.h.width()) / 2) + (this.S * 4.0f)), ((this.b / 2) + (this.h.height() / 2)) - 4, this.e);
        }
        int i2 = 0;
        while (true) {
            C846880X3z[] c846880X3zArr = this.i;
            if (i2 >= c846880X3zArr.length) {
                break;
            }
            int i3 = c846880X3zArr[i2].LIZ;
            if (i3 >= 0 && i3 <= this.p - this.o) {
                String str = "";
                int[] iArr = this.x;
                if (i3 >= iArr.length) {
                    strValueOf = "";
                } else {
                    String[] strArr = this.T;
                    if (strArr != null) {
                        strValueOf = strArr[i3];
                    } else {
                        strValueOf = String.valueOf(iArr[i3]);
                    }
                }
                int i4 = this.c;
                if (i4 == 1) {
                    str = "年";
                } else if (i4 == 2) {
                    str = "月";
                } else if (i4 == 5) {
                    str = "日";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strValueOf);
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                float f = this.a / 2;
                float fHeight = this.i[i2].LIZIZ + (this.h.height() / 2);
                if (this.i[i2].LIZ == this.y) {
                    textPaint = this.d;
                } else {
                    textPaint = this.f;
                }
                canvas.drawText(strRelease, f, fHeight, textPaint);
                ((HashSet) this.Q).add(strValueOf);
            }
            i2++;
        }
        ((HashSet) this.Q).clear();
        if (1 == this.D && this.E.isFinished()) {
            LIZ();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (isEnabled()) {
            if (this.f2419O == null) {
                this.f2419O = VelocityTracker.obtain();
            }
            this.f2419O.addMovement(motionEvent);
            int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
            this.D = actionMasked;
            if (actionMasked == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
                this.f2418J = (int) motionEvent.getY();
                if (!this.E.isFinished() || !this.F.isFinished()) {
                    this.E.forceFinished(true);
                    this.F.forceFinished(true);
                    if (this.C != 0) {
                        this.C = 0;
                    }
                }
            } else if (2 == actionMasked) {
                int y = (int) motionEvent.getY();
                this.K = y;
                int i = y - this.f2418J;
                this.L = i;
                if (this.N || Math.abs(i) >= this.z) {
                    this.N = true;
                    int i2 = this.L;
                    int i3 = this.z;
                    if (i2 > i3) {
                        this.L = i2 - i3;
                    } else if (i2 < (-i3)) {
                        this.L = i2 + i3;
                    }
                    this.f2418J = this.K;
                    LIZIZ(this.L);
                    if (this.C != 1) {
                        this.C = 1;
                    }
                    invalidate();
                }
            } else if (1 == actionMasked) {
                this.N = false;
                VelocityTracker velocityTracker = this.f2419O;
                velocityTracker.computeCurrentVelocity(1000, this.H);
                int yVelocity = (int) velocityTracker.getYVelocity();
                if (Math.abs(yVelocity) > this.G) {
                    if (yVelocity > 0) {
                        int i4 = (int) (this.n * 10.0f);
                        this.f2418J = 0;
                        this.E.fling(0, 0, 0, yVelocity, 0, 0, 0, i4);
                    } else if (yVelocity < 0) {
                        int i5 = (int) (this.n * 10.0f);
                        this.f2418J = i5;
                        this.E.fling(0, i5, 0, yVelocity, 0, 0, 0, i5);
                    }
                    invalidate();
                    if (this.C != 2) {
                        this.C = 2;
                    }
                } else {
                    LIZ();
                    invalidate();
                }
                this.f2419O.recycle();
                this.f2419O = null;
            }
            z = true;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.v.datapicker.NumberPicker", "com_bytedance_android_live_broadcast_view_datapicker_NumberPicker_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode == 1073741824) {
            this.a = size;
        } else {
            this.a = this.h.width() + getPaddingLeft() + getPaddingRight() + this.B.width() + 6;
        }
        if (mode2 == 1073741824) {
            this.b = size2;
        } else {
            this.b = (this.R * this.h.height()) + ((this.R - 1) * this.f2421t) + getPaddingTop() + getPaddingBottom();
        }
        setMeasuredDimension(this.a, this.b);
        if (this.A == null) {
            RectF rectF = new RectF();
            this.A = rectF;
            rectF.left = 0.0f;
            rectF.right = this.a;
            rectF.top = ((this.b - this.h.height()) - this.f2421t) / 2;
            RectF rectF2 = this.A;
            int iHeight = this.b + this.h.height();
            int i3 = this.f2421t;
            rectF2.bottom = (iHeight + i3) / 2;
            int iHeight2 = i3 + this.h.height();
            this.M = iHeight2;
            int i4 = this.b;
            this.j = (i4 / 2) - (iHeight2 * 3);
            this.k = (i4 / 2) + (iHeight2 * 3);
            LIZJ();
        }
    }

    public C846870X3y(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.c = 1;
        this.D = 3;
        this.Q = new HashSet();
        float f = getResources().getDisplayMetrics().density;
        this.S = f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04017a, R.attr.__res_0x7f040495, R.attr.__res_0x7f0404b4, R.attr.__res_0x7f0404b5, R.attr.__res_0x7f0404fe, R.attr.__res_0x7f040503, R.attr.__res_0x7f040507, R.attr.__res_0x7f040591, R.attr.__res_0x7f0405d3, R.attr.__res_0x7f0405d4, R.attr.__res_0x7f0405d5, R.attr.__res_0x7f040b47, R.attr.__res_0x7f040cf8, R.attr.__res_0x7f040eec}, 0, 0);
        int i = U;
        this.l = typedArrayObtainStyledAttributes.getColor(2, i);
        this.n = typedArrayObtainStyledAttributes.getDimension(3, 32.0f * f);
        this.f2420m = typedArrayObtainStyledAttributes.getColor(4, i);
        this.o = typedArrayObtainStyledAttributes.getInteger(12, 0);
        this.p = typedArrayObtainStyledAttributes.getInteger(7, 0);
        this.q = typedArrayObtainStyledAttributes.getInteger(1, 0);
        this.f2421t = (int) typedArrayObtainStyledAttributes.getDimension(13, 16.0f * f);
        this.u = typedArrayObtainStyledAttributes.getString(8);
        this.v = typedArrayObtainStyledAttributes.getColor(9, V);
        this.w = typedArrayObtainStyledAttributes.getDimension(10, 12.0f * f);
        this.I = W;
        this.R = typedArrayObtainStyledAttributes.getInteger(11, 5);
        this.r = typedArrayObtainStyledAttributes.getDimension(6, f * 2.0f);
        this.s = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        LJI();
        TextPaint textPaint = new TextPaint();
        this.d = textPaint;
        textPaint.setTextSize(this.n);
        this.d.setColor(this.l);
        this.d.setFlags(1);
        this.d.setTextAlign(Paint.Align.CENTER);
        TextPaint textPaint2 = new TextPaint(this.d);
        this.f = textPaint2;
        textPaint2.setColor(Color.argb((int) (Color.alpha(this.l) * 0.3f), Color.red(this.l), Color.green(this.l), Color.blue(this.l)));
        TextPaint textPaint3 = new TextPaint();
        this.e = textPaint3;
        textPaint3.setTextSize(this.w);
        this.e.setColor(this.v);
        this.e.setFlags(1);
        this.e.setTextAlign(Paint.Align.LEFT);
        Paint paint = new Paint();
        this.g = paint;
        paint.setColor(this.f2420m);
        this.g.setStyle(Paint.Style.STROKE);
        this.g.setStrokeWidth(this.r);
        this.h = new Rect();
        this.B = new Rect();
        int length = String.valueOf(this.p).length();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < length; i2++) {
            sb.append("0");
        }
        String string = sb.toString();
        this.d.getTextBounds(string, 0, string.length(), this.h);
        String str = this.u;
        if (str != null) {
            this.e.getTextBounds(str, 0, str.length(), this.B);
        }
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.z = ViewConfigurationCompat.getScaledPagingTouchSlop(viewConfiguration);
        this.G = viewConfiguration.getScaledMinimumFlingVelocity();
        this.H = viewConfiguration.getScaledMaximumFlingVelocity() / 8;
        this.E = new Scroller(getContext(), null);
        this.F = new Scroller(getContext(), new DecelerateInterpolator(2.5f));
        this.i = new C846880X3z[this.R + 4];
    }
}
