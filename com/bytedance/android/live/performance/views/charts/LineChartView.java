package com.bytedance.android.live.performance.views.charts;

import X.C0XNL;
import X.C1621630sBy;
import X.C1804920wxb;
import X.C1804930wxc;
import X.C1804940wxd;
import X.C637190OsE;
import Y.AComparatorS814S0100000_35;
import Y.ARunnableS371S0100000_35;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.Button;
import com.GlobalProxyLancet;
import com.bytedance.android.live.performance.views.charts.LineChartView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import defpackage.v2;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public class LineChartView extends SurfaceView implements SurfaceHolder.Callback {
    public static final /* synthetic */ int K = 0;
    public SurfaceHolder A;
    public C637190OsE B;
    public int C;
    public boolean D;
    public boolean E;
    public boolean F;
    public int G;
    public Button H;
    public Button I;

    /* renamed from: J, reason: collision with root package name */
    public C1804940wxd f6028J;
    public AsyncContext _async_context;
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Path f;
    public Path g;
    public int h;
    public int i;
    public final List<Data> j;
    public final List<C1804920wxb> k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f6029m;
    public int n;
    public int o;
    public int p;
    public double q;
    public double r;
    public double s;

    /* renamed from: t, reason: collision with root package name */
    public int f6030t;
    public final int u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public boolean z;

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
    }

    private int getTableStart() {
        return this.l + this.p;
    }

    private float getViewDrawHeight() {
        return getMeasuredHeight() * 0.618f;
    }

    public int getDataCount() {
        List<Data> list = this.j;
        if (list == null) {
            return 0;
        }
        return ((ArrayList) list).size();
    }

    private int getTableEnd() {
        int size;
        int i = this.l;
        int i2 = this.f6029m;
        if (((ArrayList) this.k).isEmpty()) {
            size = 0;
        } else {
            size = ((ArrayList) this.k).size() - 1;
        }
        return i + (i2 * size) + this.p;
    }

    public final void LJFF() {
        Path path = this.f;
        if (path != null) {
            path.reset();
        }
        Path path2 = this.g;
        if (path2 != null) {
            path2.reset();
        }
        this.f6029m = (int) C1621630sBy.LIZIZ(30.0f);
        this.p = (int) C1621630sBy.LIZIZ(15.0f);
        this.f6030t = (int) C1621630sBy.LIZIZ(8.0f);
        int i = this.p;
        this.l = i * 2;
        this.o = i;
        this.n = i;
    }

    public final void LJIIIIZZ() {
        double d;
        double d2;
        if (!((ArrayList) this.j).isEmpty()) {
            d = ((Data) Collections.max(this.j, new AComparatorS814S0100000_35(this, 1))).a;
        } else {
            d = 0.0d;
        }
        this.q = LJI(d);
        if (!((ArrayList) this.j).isEmpty()) {
            d2 = ((Data) Collections.min(this.j, new AComparatorS814S0100000_35(this, 2))).a;
        } else {
            d2 = 0.0d;
        }
        double dLJI = LJI(d2);
        this.r = dLJI;
        double d3 = this.q;
        double d4 = (d3 - dLJI) / 2.0d;
        this.s = d4;
        if (d4 == 0.0d) {
            d4 = d3 * 2.0d;
        }
        this.s = d4;
        this.s = LJI(d4);
        if (C1804930wxc.LIZ()) {
            LJFF();
            requestLayout();
            postInvalidate();
            return;
        }
        TimonTransmit.android_view_View_post(this, new ARunnableS371S0100000_35(this, 29));
    }

    public final void LJII() {
        SurfaceHolder holder = getHolder();
        this.A = holder;
        holder.setFormat(-2);
        SurfaceHolder surfaceHolder = this.A;
        CallbackContextCarrier.captureAndSet(this);
        surfaceHolder.addCallback(this);
        setZOrderOnTop(true);
        Paint paint = new Paint();
        this.a = paint;
        paint.setAntiAlias(true);
        this.a.setStyle(Paint.Style.STROKE);
        this.a.setColor(this.u);
        this.a.setStrokeWidth(C1621630sBy.LIZIZ(1.0f));
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setAntiAlias(true);
        this.b.setStyle(Paint.Style.FILL);
        this.b.setColor(this.v);
        this.b.setStrokeWidth(C1621630sBy.LIZIZ(4.0f));
        Paint paint3 = new Paint();
        this.c = paint3;
        paint3.setAntiAlias(true);
        this.c.setStyle(Paint.Style.STROKE);
        this.c.setColor(this.w);
        this.c.setStrokeWidth(C1621630sBy.LIZIZ(0.25f));
        Paint paint4 = new Paint();
        this.d = paint4;
        paint4.setAntiAlias(true);
        this.d.setStyle(Paint.Style.FILL);
        this.d.setTextAlign(Paint.Align.CENTER);
        this.d.setColor(this.x);
        this.d.setTextSize(C1621630sBy.LJJIJIIJIL(5.0f));
        Paint paint5 = new Paint();
        this.e = paint5;
        paint5.setAntiAlias(true);
        this.e.setStyle(Paint.Style.FILL);
        this.e.setTextAlign(Paint.Align.CENTER);
        this.e.setColor(this.y);
        this.e.setTextSize(C1621630sBy.LJJIJIIJIL(5.0f));
        this.f = new Path();
        this.g = new Path();
        LJFF();
    }

    public void setBackwardButton(Button button) {
        if (button == null) {
            return;
        }
        this.H = button;
    }

    public void setForwardButton(Button button) {
        if (button == null) {
            return;
        }
        this.I = button;
    }

    public void setWidth(int i) {
        if (i <= 0) {
            return;
        }
        this.h = i;
    }

    public static double LJI(double d) {
        double dPow = Math.pow(10.0d, 2);
        return Math.ceil(d * dPow) / dPow;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.z = false;
        C637190OsE c637190OsE = this.B;
        if (c637190OsE != null) {
            c637190OsE.interrupt();
        }
    }

    public static class Data implements Parcelable {
        public static final Parcelable.Creator<Data> CREATOR = new Parcelable.Creator<Data>() { // from class: X.0wxa
            @Override // android.os.Parcelable.Creator
            public final LineChartView.Data[] newArray(int i) {
                return new LineChartView.Data[i];
            }

            @Override // android.os.Parcelable.Creator
            public final LineChartView.Data createFromParcel(Parcel parcel) {
                return new LineChartView.Data(parcel);
            }
        };
        public final double a;
        public final Date b;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public Data(Parcel parcel) {
            this.a = parcel.readDouble();
            this.b = (Date) parcel.readSerializable();
        }

        public Data(double d, Date date) {
            this.a = d;
            this.b = date;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeDouble(this.a);
            parcel.writeSerializable(this.b);
        }
    }

    public void setCurrentDataShowRange(C1804940wxd c1804940wxd) {
        if (c1804940wxd == null) {
            return;
        }
        this.f6028J = c1804940wxd;
        c1804940wxd.LIZ = false;
        c1804940wxd.LIZIZ = 0;
        c1804940wxd.LIZJ = UserPublishActiveness.INVALID_VALUE;
        c1804940wxd.LIZLLL = -1;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0OsE, java.lang.Thread] */
    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            this.z = true;
            ?? r0 = new TransmitThread() { // from class: X.0OsE
                public CallbackRunnable _d_p;

                @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay((IContextGetter) this);
                        LIZLLL();
                    } finally {
                        StackCarrier.restore((IContextGetter) this);
                    }
                }

                public final void LIZLLL() throws InterruptedException {
                    while (true) {
                        try {
                            LineChartView lineChartView = this.u;
                            if (lineChartView.z) {
                                Canvas canvasLockHardwareCanvas = lineChartView.A.getSurface().lockHardwareCanvas();
                                this.u.LIZIZ(canvasLockHardwareCanvas);
                                this.u.A.getSurface().unlockCanvasAndPost(canvasLockHardwareCanvas);
                                Thread.sleep(16L);
                            } else {
                                return;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.pe.vie3.cha25.LineChartView$1", "com_bytedance_android_live_performance_views_charts_LineChartView$1_fork_by_async_run", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            return;
                        }
                    }
                }
            };
            this.B = r0;
            ThreadMethodProxy.start(r0);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public final boolean LIZ(boolean z) {
        C1804940wxd c1804940wxd;
        if (((ArrayList) this.j).isEmpty() || (c1804940wxd = this.f6028J) == null) {
            return false;
        }
        boolean z2 = this.D;
        if (z2 && this.E) {
            return false;
        }
        if (z) {
            if (c1804940wxd.LIZLLL <= 0 || z2) {
                return false;
            }
            return true;
        }
        if (c1804940wxd.LIZJ >= ((ArrayList) this.j).size() || this.E) {
            return false;
        }
        return true;
    }

    public final int LIZLLL(double d) {
        return (int) ((getViewDrawHeight() * ((Math.abs(LJI(d) - this.r) * 100.0d) / (Math.abs(this.q - this.r) * 100.0d))) + this.o + 0.5d);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.pe.vie3.cha25.lin13", "com_bytedance_android_live_performance_views_charts_LineChartView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setData(List<Double> list) {
        if (list == null) {
            return;
        }
        ((ArrayList) this.j).clear();
        for (Double d : list) {
            ((ArrayList) this.j).add(new Data(d.doubleValue(), new Date()));
        }
        LJIIIIZZ();
    }

    public final void LJ(boolean z) {
        C1804940wxd c1804940wxd = this.f6028J;
        if (c1804940wxd == null) {
            return;
        }
        boolean z2 = this.D;
        if (z2 && this.E) {
            return;
        }
        if (z) {
            if (c1804940wxd.LIZIZ > 0 && !z2) {
                c1804940wxd.LIZLLL--;
                c1804940wxd.LIZJ--;
            } else {
                return;
            }
        } else if (c1804940wxd.LIZJ < ((ArrayList) this.j).size() && !this.E) {
            C1804940wxd c1804940wxd2 = this.f6028J;
            c1804940wxd2.LIZLLL++;
            c1804940wxd2.LIZJ++;
        } else {
            if (this.E) {
                this.f6028J.LIZ = false;
                return;
            }
            return;
        }
        this.f6028J.LIZ = true;
        LJIIIIZZ();
    }

    public final void LIZIZ(Canvas canvas) {
        C1804920wxb c1804920wxb;
        Point point;
        float f;
        float f2;
        Date date;
        int i;
        int iMin;
        C1804940wxd c1804940wxd;
        if (canvas == null) {
            return;
        }
        if (this.f == null || this.g == null || this.c == null || this.a == null) {
            LJII();
        }
        this.f.reset();
        this.g.reset();
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        canvas.translate(0.0f, (((this.i + getViewDrawHeight()) + this.n) + this.o) / 2.0f);
        if (this.f6028J != null) {
            ((ArrayList) this.k).clear();
            this.D = false;
            this.E = false;
            if (((ArrayList) this.j).isEmpty()) {
                C1804940wxd c1804940wxd2 = this.f6028J;
                if (c1804940wxd2 != null) {
                    c1804940wxd2.LIZ = false;
                    c1804940wxd2.LIZIZ = 0;
                    c1804940wxd2.LIZJ = UserPublishActiveness.INVALID_VALUE;
                    c1804940wxd2.LIZLLL = -1;
                }
            } else {
                this.G = getTableStart();
                int size = ((ArrayList) this.j).size();
                C1804940wxd c1804940wxd3 = this.f6028J;
                boolean z = c1804940wxd3.LIZ;
                if (z) {
                    i = c1804940wxd3.LIZLLL;
                } else {
                    i = c1804940wxd3.LIZIZ;
                }
                int iMax = Math.max(0, i);
                if (z) {
                    iMin = Math.min(this.f6028J.LIZJ, size);
                } else {
                    iMin = size;
                }
                this.F = false;
                int i2 = iMax;
                while (true) {
                    if (i2 < iMin) {
                        Data data = (Data) ((ArrayList) this.j).get(i2);
                        if (data != null) {
                            int iMax2 = Math.max(iMax, this.f6028J.LIZIZ);
                            if (z || i2 >= iMax2) {
                                int i3 = this.G;
                                if (z) {
                                    iMax2 = iMax;
                                }
                                Point point2 = new Point(i3 + ((i2 - iMax2) * this.f6029m), -LIZLLL(data.a));
                                while (true) {
                                    if ((point2.x > 0 && getMeasuredWidth() - this.p > point2.x) || ((ArrayList) this.k).isEmpty()) {
                                        break;
                                    }
                                    if (!((ArrayList) this.k).isEmpty()) {
                                        ((ArrayList) this.k).remove(0);
                                        Iterator it = ((ArrayList) this.k).iterator();
                                        while (it.hasNext()) {
                                            Point point3 = ((C1804920wxb) it.next()).LIZJ;
                                            if (point3 != null) {
                                                point3.x -= this.f6029m;
                                            }
                                        }
                                    }
                                    point2.x -= this.f6029m;
                                    C1804940wxd c1804940wxd4 = this.f6028J;
                                    if (c1804940wxd4 != null) {
                                        c1804940wxd4.LIZIZ++;
                                    }
                                }
                                if (point2.x <= 0 || getMeasuredWidth() - this.p <= point2.x) {
                                    break;
                                }
                                if (i2 == 0) {
                                    this.D = true;
                                } else if (i2 == size - 1) {
                                    this.E = true;
                                }
                                if (!this.F) {
                                    this.f.moveTo(point2.x, point2.y);
                                    this.F = true;
                                    if (z) {
                                        this.C = i2;
                                    } else {
                                        C1804940wxd c1804940wxd5 = this.f6028J;
                                        if (c1804940wxd5 != null) {
                                            c1804940wxd5.LIZIZ = i2;
                                            c1804940wxd5.LIZLLL = i2;
                                        }
                                    }
                                } else {
                                    this.f.lineTo(point2.x, point2.y);
                                    if (z) {
                                        if (this.E && (c1804940wxd = this.f6028J) != null) {
                                            c1804940wxd.LIZ = false;
                                            c1804940wxd.LIZIZ = this.C;
                                            this.C = 0;
                                        }
                                    } else {
                                        C1804940wxd c1804940wxd6 = this.f6028J;
                                        if (c1804940wxd6 != null) {
                                            c1804940wxd6.LIZJ = i2;
                                        }
                                    }
                                }
                                ((ArrayList) this.k).add(new C1804920wxb(data.a, data.b, point2));
                            }
                        }
                        i2++;
                    } else {
                        if (!z) {
                            this.f6028J.LIZJ = iMin;
                        }
                        TimonTransmit.android_view_View_post(this, new ARunnableS371S0100000_35(this, 28));
                    }
                }
            }
        }
        if (this.g != null) {
            int tableEnd = getTableEnd();
            double d = this.r;
            double d2 = 0.0d;
            if (d <= 0.0d) {
                d2 = d % this.s;
            }
            double d3 = d - d2;
            double d4 = this.q + this.s;
            do {
                f = -LIZLLL(d3);
                this.g.moveTo(this.l, f);
                f2 = tableEnd;
                this.g.lineTo(f2, f);
                String str = String.format(Locale.CHINA, "%.2f", Double.valueOf(d3));
                float f3 = this.l;
                this.d.setTextAlign(Paint.Align.RIGHT);
                Paint.FontMetrics fontMetrics = this.d.getFontMetrics();
                float f4 = fontMetrics.bottom;
                canvas.drawText(str, f3 - this.f6030t, (((f4 - fontMetrics.top) / 2.0f) - f4) + f, this.d);
                d3 += this.s;
            } while (d3 < d4);
            this.g.moveTo(this.l, f);
            this.g.lineTo(this.l, 0.0f);
            this.g.lineTo(f2, 0.0f);
            canvas.drawPath(this.g, this.c);
            if (!((ArrayList) this.k).isEmpty()) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm");
                Iterator it2 = ((ArrayList) this.k).iterator();
                Date date2 = null;
                while (it2.hasNext()) {
                    C1804920wxb c1804920wxb2 = (C1804920wxb) it2.next();
                    try {
                    } catch (Exception e) {
                        e = e;
                        date = date2;
                    }
                    if (c1804920wxb2.LIZJ != null) {
                        int iIndexOf = ((ArrayList) this.k).indexOf(c1804920wxb2);
                        date = c1804920wxb2.LIZIZ;
                        if (iIndexOf == 0) {
                            date2 = date;
                            LIZJ(canvas, simpleDateFormat.format(date), c1804920wxb2.LIZJ.x);
                        } else if (date != null && date2 != null && date.getTime() - date2.getTime() > 5000) {
                            try {
                                LIZJ(canvas, simpleDateFormat.format(date), c1804920wxb2.LIZJ.x);
                            } catch (Exception e2) {
                                e = e2;
                                CatcherTrace.reportThrowable(e, "c.b.a.l.pe.vie3.cha25.lin13", "drarul2xva", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                date2 = date;
                            }
                            date2 = date;
                        }
                    }
                }
            }
        }
        canvas.drawPath(this.f, this.a);
        if (!((ArrayList) this.k).isEmpty()) {
            float fLIZIZ = C1621630sBy.LIZIZ(4.0f) / 2.0f;
            if (((ArrayList) this.k).size() <= ((ArrayList) this.j).size()) {
                Iterator it3 = ((ArrayList) this.k).iterator();
                while (it3.hasNext() && (c1804920wxb = (C1804920wxb) it3.next()) != null && (point = c1804920wxb.LIZJ) != null) {
                    canvas.drawCircle(point.x, point.y, fLIZIZ, this.b);
                    String str2 = String.format(Locale.CHINA, "%.2f", Double.valueOf(c1804920wxb.LIZ));
                    Point point4 = c1804920wxb.LIZJ;
                    float f5 = point4.x;
                    float f6 = point4.y;
                    this.e.setTextAlign(Paint.Align.CENTER);
                    canvas.drawText(str2, f5, f6 - this.f6030t, this.e);
                }
            }
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onMeasure(int i, int i2) {
        int iLIZIZ = this.h;
        if (iLIZIZ <= 0) {
            iLIZIZ = (int) C1621630sBy.LIZIZ(345.0f);
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (1073741824 == mode) {
            size += getPaddingTop() + getPaddingBottom();
        }
        setMeasuredDimension(iLIZIZ, size);
    }

    public LineChartView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.s = 10.0d;
        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#286DD4");
        this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF4081");
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BBBBBB");
        this.w = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        this.x = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        this.y = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#009688");
        this.z = true;
        this.C = 0;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = 0;
        this.H = null;
        this.I = null;
        this.f6028J = null;
        LJII();
    }

    public final void LIZJ(Canvas canvas, String str, float f) {
        this.d.setTextAlign(Paint.Align.CENTER);
        Paint.FontMetrics fontMetrics = this.d.getFontMetrics();
        float f2 = fontMetrics.bottom;
        canvas.drawText(str, f, 0.0f + (((f2 - fontMetrics.top) / 2.0f) - f2) + this.f6030t, this.d);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.h = i;
        this.i = i2;
    }
}
