package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.0Wjx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835900Wjx extends View {
    public String a;
    public PorterDuffXfermode b;
    public PorterDuffXfermode c;
    public RectF d;
    public int e;
    public int f;
    public int g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public Paint l;

    /* renamed from: m, reason: collision with root package name */
    public int f2382m;
    public int n;

    public String getText() {
        return this.a;
    }

    public void setText(String str) {
        if (str != null && !str.equals(this.a)) {
            this.a = str;
            requestLayout();
            invalidate();
            setContentDescription(str);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.HollowTextView", "com_ss_android_ugc_aweme_base_ui_HollowTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (!TextUtils.isEmpty(this.a)) {
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), null);
            if (this.c == null) {
                this.c = new PorterDuffXfermode(PorterDuff.Mode.SRC);
            }
            this.l.setXfermode(this.c);
            if (this.g > 0) {
                if (this.d == null) {
                    this.d = new RectF();
                }
                RectF rectF = this.d;
                rectF.left = 0.0f;
                rectF.top = 0.0f;
                rectF.right = this.f2382m;
                rectF.bottom = this.n;
                int i = this.g;
                canvas.drawRoundRect(rectF, i, i, this.l);
                if (!this.h) {
                    int i2 = this.g;
                    canvas.drawRect(0.0f, 0.0f, i2, i2, this.l);
                }
                if (!this.i) {
                    canvas.drawRect(r4 - r3, 0.0f, this.f2382m, this.g, this.l);
                }
                if (!this.j) {
                    int i3 = this.n;
                    canvas.drawRect(0.0f, i3 - r3, this.g, i3, this.l);
                }
                if (!this.k) {
                    int i4 = this.f2382m;
                    int i5 = this.g;
                    canvas.drawRect(i4 - i5, r3 - i5, i4, this.n, this.l);
                }
            } else {
                canvas.drawRect(0.0f, 0.0f, this.f2382m, this.n, this.l);
            }
            if (this.b == null) {
                this.b = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
            }
            this.l.setXfermode(this.b);
            canvas.drawText(this.a, getPaddingLeft(), (((int) (this.n - this.l.getFontMetrics().ascent)) >> 1) - 2, this.l);
            canvas.restoreToCount(iSaveLayer);
        }
    }

    public C835900Wjx(Context context, C835910Wjy c835910Wjy) {
        super(context);
        this.a = null;
        this.e = c835910Wjy.LIZ;
        this.f = c835910Wjy.LIZIZ;
        this.g = c835910Wjy.LIZJ;
        this.h = c835910Wjy.LIZLLL;
        this.i = c835910Wjy.LJ;
        this.j = c835910Wjy.LJFF;
        this.k = c835910Wjy.LJI;
        Paint paint = new Paint();
        this.l = paint;
        paint.setTextSize(this.e);
        this.l.setAntiAlias(true);
        this.l.setFakeBoldText(true);
        this.l.setColor(this.f);
        this.l.setAntiAlias(true);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.f2382m = ((int) this.l.measureText(this.a)) + getPaddingLeft() + getPaddingRight();
        this.n = this.e + getPaddingTop() + getPaddingBottom();
        int iMin = this.f2382m;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 1073741824) {
                iMin = size;
            }
        } else {
            iMin = Math.min(iMin, size);
        }
        this.f2382m = iMin;
        int iMin2 = this.n;
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 == 1073741824) {
                iMin2 = size2;
            }
        } else {
            iMin2 = Math.min(iMin2, size2);
        }
        this.n = iMin2;
        setMeasuredDimension(this.f2382m, iMin2);
    }
}
