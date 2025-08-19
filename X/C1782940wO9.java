package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* renamed from: X.0wO9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1782940wO9 extends View {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public String[] f;
    public String g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f3748m;
    public List<Integer> n;
    public Paint o;
    public Paint p;
    public int q;

    public int getDataSize() {
        return this.f3748m;
    }

    public C1782940wO9(Context context) {
        super(context);
        this.h = -1;
        this.n = new ArrayList();
        this.q = -256;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 2) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            float r0 = r7.getX()
            int r0 = (int) r0
            int r1 = r0 + (-60)
            int r0 = r6.f3748m
            int r1 = r1 * r0
            int r0 = r6.k
            int r1 = r1 / r0
            java.util.List<java.lang.Integer> r0 = r6.n
            int r0 = r0.size()
            r3 = 1
            if (r1 < r0) goto L25
            java.util.List<java.lang.Integer> r0 = r6.n
            int r0 = r0.size()
            if (r0 <= 0) goto L25
            java.util.List<java.lang.Integer> r0 = r6.n
            int r1 = r0.size()
            int r1 = r1 - r3
        L25:
            java.util.List<java.lang.Integer> r0 = r6.n
            java.lang.Object r0 = r0.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r2 = r0.intValue()
            int r1 = r7.getActionMasked()
            if (r1 == 0) goto L50
            if (r1 == r3) goto L4b
            r0 = 2
            if (r1 == r0) goto L50
            boolean r3 = super.onTouchEvent(r7)
        L40:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto L72
            boolean r5 = r0.booleanValue()
            goto L53
        L4b:
            r0 = -1
            r6.h = r0
            r3 = 0
            goto L40
        L50:
            r6.h = r2
            goto L40
        L53:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L65
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L65
            if (r0 == 0) goto L71
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L65
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L65
            if (r0 == 0) goto L71
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L65
            return r5
        L65:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.vi.w.lin13"
            java.lang.String r0 = "com_ss_android_ugc_aweme_video_widget_LineChartView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L71:
            return r5
        L72:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1782940wO9.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.o == null) {
            Paint paint = new Paint();
            this.o = paint;
            paint.setTextSize(20.0f);
            this.o.setColor(-1);
        }
        if (this.p == null) {
            Paint paint2 = new Paint();
            this.p = paint2;
            paint2.setStyle(Paint.Style.STROKE);
            this.p.setAntiAlias(true);
            this.p.setStrokeWidth(1.5f);
            this.p.setColor(this.q);
        }
        if (this.n.size() > 0) {
            List<Integer> list = this.n;
            int iIntValue = list.get(list.size() - 1).intValue();
            int i = this.h;
            if (i >= 0) {
                iIntValue = i;
            }
            canvas.drawText(String.format(Locale.US, "%s: %d", this.g, Integer.valueOf(iIntValue)), 10.0f, 30.0f, this.o);
        }
        float f = this.i;
        canvas.drawLine(f, r3 - this.l, f, this.j, this.p);
        canvas.drawLine(this.i, this.j - this.l, r4 - 3, r3 + 6, this.p);
        canvas.drawLine(this.i, this.j - this.l, r4 + 3, r3 + 6, this.p);
        int i2 = this.l / this.d;
        for (int i3 = 0; i3 < this.f.length; i3++) {
            int i4 = this.i;
            float f2 = this.j - (i3 * i2);
            canvas.drawLine(i4, f2, i4 + 5, f2, this.p);
            canvas.drawText(this.f[i3], this.i - 50, this.j - r3, this.p);
        }
        int i5 = this.i;
        float f3 = this.j;
        canvas.drawLine(i5, f3, i5 + this.k, f3, this.p);
        if (this.n.size() > 1) {
            for (int i6 = 1; i6 < this.n.size(); i6++) {
                int i7 = i6 - 1;
                float f4 = this.i + (this.c * i7);
                int i8 = this.j;
                int iIntValue2 = this.n.get(i7).intValue();
                int i9 = this.e;
                if (iIntValue2 > i9) {
                    iIntValue2 = i9;
                }
                int i10 = this.l;
                float f5 = i8 - ((iIntValue2 * (i10 - (i10 / this.d))) / i9);
                float f6 = this.i + (this.c * i6);
                int i11 = this.j;
                int iIntValue3 = this.n.get(i6).intValue();
                int i12 = this.e;
                if (iIntValue3 > i12) {
                    iIntValue3 = i12;
                }
                int i13 = this.l;
                canvas.drawLine(f4, f5, f6, i11 - ((iIntValue3 * (i13 - (i13 / this.d))) / i12), this.p);
            }
        }
    }
}
