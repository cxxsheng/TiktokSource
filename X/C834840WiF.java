package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.text.DynamicLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextPaint;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0WiF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C834840WiF extends View {
    public static final /* synthetic */ int D = 0;
    public C0WEK A;
    public float B;
    public int C;
    public final int a;
    public final int b;
    public final TextPaint c;
    public final TextPaint d;
    public final Paint e;
    public final Paint f;
    public final Rect g;
    public final Rect h;
    public final Rect i;
    public LinearGradient j;
    public LinearGradient k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f2379m;
    public Scroller n;
    public GestureDetector o;
    public final List<CharSequence> p;
    public final List<C834860WiH> q;
    public float r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public float f2380t;
    public float u;
    public float v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    public final int getCurrentSelectedValue() {
        return this.C;
    }

    public final C0WEK getOnChangeListener() {
        return this.A;
    }

    private final int getDistanceNeedToMove() {
        int iAbs;
        float f = this.B;
        float f2 = this.f2380t;
        float f3 = f % f2;
        if (f3 < 0.0f) {
            float fAbs = Math.abs(f3);
            float f4 = this.f2380t;
            if (fAbs > f4 / 2) {
                iAbs = (int) (f4 - Math.abs(f3));
            }
            return -iAbs;
        }
        if (f3 > f2 / 2) {
            return (int) (f2 - f3);
        }
        iAbs = (int) f3;
        return -iAbs;
    }

    public final void LIZIZ() {
        if (this.x && this.w) {
            int distanceNeedToMove = getDistanceNeedToMove();
            Scroller scroller = this.n;
            Scroller scroller2 = null;
            if (scroller == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scroller");
                scroller = null;
            }
            Scroller scroller3 = this.n;
            if (scroller3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scroller");
            } else {
                scroller2 = scroller3;
            }
            scroller.startScroll(scroller2.getCurrX(), (int) this.B, 0, distanceNeedToMove, this.b);
            invalidate();
            this.w = false;
            this.z = false;
            setSelectedIndex(MathKt__MathJVMKt.roundToInt(((this.B + distanceNeedToMove) / this.f2380t) + 2));
            C0WEK c0wek = this.A;
            if (c0wek != null) {
                c0wek.onChange(this.C);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002c A[PHI: r1
      0x002c: PHI (r1v2 float) = (r1v1 float), (r1v3 float) binds: [B:11:0x0024, B:13:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void computeScroll() {
        /*
            r3 = this;
            android.widget.Scroller r0 = r3.n
            r2 = 0
            java.lang.String r1 = "scroller"
            if (r0 != 0) goto Lb
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r2
        Lb:
            boolean r0 = r0.computeScrollOffset()
            if (r0 == 0) goto L48
            r0 = 1
            r3.w = r0
            android.widget.Scroller r0 = r3.n
            if (r0 != 0) goto L46
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
        L1b:
            int r0 = r2.getCurrY()
            float r2 = (float) r0
            float r1 = r3.r
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 < 0) goto L2c
            float r1 = r3.s
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 <= 0) goto L2d
        L2c:
            r2 = r1
        L2d:
            r3.B = r2
            int r0 = r3.getDistanceNeedToMove()
            float r0 = (float) r0
            float r2 = r2 + r0
            float r0 = r3.f2380t
            float r2 = r2 / r0
            r0 = 2
            float r0 = (float) r0
            float r2 = r2 + r0
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r2)
            r3.setSelectedIndex(r0)
            r3.invalidate()
        L45:
            return
        L46:
            r2 = r0
            goto L1b
        L48:
            boolean r0 = r3.z
            if (r0 == 0) goto L45
            r3.LIZIZ()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C834840WiF.computeScroll():void");
    }

    public final void setOnChangeListener(C0WEK c0wek) {
        this.A = c0wek;
    }

    private final void setSelectedIndex(int i) {
        if (i < 0 || i >= ((ArrayList) this.p).size()) {
            i = 0;
        }
        this.C = i;
    }

    public final void setSelectedValue(int i) {
        setSelectedIndex(i);
        this.B = (this.C - 2) * this.f2380t;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z = true;
        if (event.getAction() != 1) {
            z = false;
        }
        this.x = z;
        if (z) {
            LIZIZ();
        }
        GestureDetector gestureDetector = this.o;
        if (gestureDetector == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gestureDetector");
            gestureDetector = null;
        }
        Boolean boolValueOf = Boolean.valueOf(gestureDetector.onTouchEvent(event));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.uic.pic.whe", "com_bytedance_android_uicomponent_picker_WheelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (((ArrayList) this.p).isEmpty()) {
            return;
        }
        int size = this.p.size();
        for (int i = 0; i < size; i++) {
            if (i == this.C) {
                LIZ(i, canvas, this.c);
            } else {
                LIZ(i, canvas, this.d);
            }
        }
        canvas.drawLine(0.0f, this.u, getWidth(), this.u, this.f);
        canvas.drawLine(0.0f, this.v, getWidth(), this.v, this.f);
        if (!this.y) {
            Rect rect = this.h;
            rect.left = 0;
            rect.right = getWidth();
            Rect rect2 = this.h;
            rect2.top = 0;
            rect2.bottom = (int) (2 * this.f2380t);
            Rect rect3 = this.h;
            this.j = new LinearGradient(0.0f, rect3.top, 0.0f, rect3.bottom, this.l, this.f2379m, Shader.TileMode.MIRROR);
            Rect rect4 = this.i;
            rect4.left = 0;
            rect4.right = getWidth();
            Rect rect5 = this.i;
            float f = this.f2380t;
            rect5.top = (int) (3 * f);
            rect5.bottom = (int) (5 * f);
            Rect rect6 = this.i;
            this.k = new LinearGradient(0.0f, rect6.bottom, 0.0f, rect6.top, this.l, this.f2379m, Shader.TileMode.MIRROR);
            this.y = true;
        }
        this.e.setShader(this.j);
        canvas.drawRect(this.h, this.e);
        this.e.setShader(this.k);
        canvas.drawRect(this.i, this.e);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(i, (int) (this.a * this.f2380t));
    }

    public final void LIZJ(List<? extends CharSequence> list, int i) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ((ArrayList) this.p).clear();
        ((ArrayList) this.p).addAll(list);
        int i2 = 0;
        if (i < 0 || i >= list.size()) {
            i = 0;
        }
        setSelectedIndex(i);
        ((ArrayList) this.q).clear();
        this.B = (this.C - 2) * this.f2380t;
        int size = ((ArrayList) this.p).size();
        while (i2 < size) {
            C834860WiH c834860WiH = new C834860WiH();
            CharSequence charSequence = (CharSequence) ((ArrayList) this.p).get(i2);
            Intrinsics.checkNotNullParameter(charSequence, "<set-?>");
            c834860WiH.LIZ = charSequence;
            i2++;
            c834860WiH.LIZIZ = i2 * this.f2380t;
            ((ArrayList) this.q).add(c834860WiH);
        }
        float f = this.f2380t;
        this.s = (((ArrayList) this.p).size() - 3) * f;
        this.r = (-2) * f;
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C834840WiF(Context context, boolean z) throws Resources.NotFoundException {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 5;
        this.b = 100;
        TextPaint textPaint = new TextPaint();
        this.c = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.d = textPaint2;
        Paint paint = new Paint();
        this.e = paint;
        Paint paint2 = new Paint();
        this.f = paint2;
        this.g = new Rect();
        this.h = new Rect();
        this.i = new Rect();
        this.p = new ArrayList();
        this.q = new ArrayList();
        textPaint.setTextSize(getContext().getResources().getDimension(R.dimen.__res_0x7f070e64));
        textPaint2.setTextSize(getContext().getResources().getDimension(R.dimen.__res_0x7f070e68));
        paint2.setStrokeWidth(getContext().getResources().getDimension(R.dimen.__res_0x7f070e61));
        textPaint.setFlags(1);
        textPaint2.setFlags(1);
        if (!z) {
            textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f062304));
            textPaint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f062306));
            paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0622db));
            paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0622e9));
            this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0622c3);
            this.f2379m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0623df);
        } else {
            textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f06230f));
            textPaint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f062313));
            paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0622d3));
            paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0622e9));
            this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0622c2);
            this.f2379m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0623df);
        }
        float dimension = getContext().getResources().getDimension(R.dimen.__res_0x7f070e62);
        this.f2380t = dimension;
        float f = 2 * dimension;
        this.u = f;
        this.v = f + dimension;
        this.o = new GestureDetector(getContext(), new C834870WiI() { // from class: X.0WiG
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f2, float f3) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                C834840WiF c834840WiF = this.a;
                c834840WiF.z = true;
                Scroller scroller = c834840WiF.n;
                Scroller scroller2 = null;
                if (scroller == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scroller");
                    scroller = null;
                }
                Scroller scroller3 = this.a.n;
                if (scroller3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scroller");
                } else {
                    scroller2 = scroller3;
                }
                scroller.startScroll(scroller2.getCurrX(), (int) this.a.B, (int) f2, (int) f3, 0);
                this.a.invalidate();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f2, float f3) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                C834840WiF c834840WiF = this.a;
                c834840WiF.z = true;
                Scroller scroller = c834840WiF.n;
                Scroller scroller2 = null;
                if (scroller == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scroller");
                    scroller = null;
                }
                Scroller scroller3 = this.a.n;
                if (scroller3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scroller");
                } else {
                    scroller2 = scroller3;
                }
                scroller.fling(scroller2.getCurrX(), (int) this.a.B, (int) f2, -((int) (f3 / 1.7d)), 0, 0, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE);
                return true;
            }
        });
        this.n = new Scroller(getContext(), new DecelerateInterpolator(0.604f));
    }

    public final void LIZ(int i, Canvas canvas, TextPaint textPaint) {
        C834860WiH c834860WiH = (C834860WiH) ((ArrayList) this.q).get(i);
        float f = c834860WiH.LIZIZ - this.B;
        if (f > 0.0f && f - this.f2380t < getMeasuredHeight()) {
            CharSequence charSequence = c834860WiH.LIZ;
            int i2 = 0;
            textPaint.getTextBounds(charSequence.toString(), 0, charSequence.length(), this.g);
            int measuredWidth = getMeasuredWidth() - this.g.width();
            if (measuredWidth >= 0) {
                i2 = measuredWidth;
            }
            if (charSequence instanceof String) {
                canvas.drawText((String) charSequence, i2 / 2, f - ((this.f2380t - this.g.height()) / 2), textPaint);
                return;
            }
            if (!(charSequence instanceof SpannableString)) {
                return;
            }
            canvas.save();
            canvas.translate(i2 / 2, (f - ((this.f2380t - this.g.height()) / 2)) - this.g.height());
            try {
                new DynamicLayout(charSequence, textPaint, getWidth(), Layout.Alignment.ALIGN_NORMAL, 0.0f, 0.0f, false).draw(canvas);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.uic.pic.whe", "drait", "java/lang/Exception", ProfileManager.VERSION);
            }
            canvas.restore();
        }
    }
}
