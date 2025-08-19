package X;

import Y.AUListenerS213S0100000_29;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.List;

/* renamed from: X.0mEg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1392670mEg extends FrameLayout {
    public static final int s = (int) UIUtils.dip2Px(CukaieManifest.LIZ(), 3.0f);
    public List<TimeSpeedModelExtension> a;
    public long b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    public long j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f3306m;
    public long n;
    public long o;
    public boolean p;
    public String q;
    public int r;

    public void LIZJ() {
        throw null;
    }

    private long getLongVideoAnchorPosition() {
        return (long) (((this.f3306m * 1.0d) * this.j) / this.n);
    }

    public void setAnchorDuration(long j) {
        this.f3306m = j;
    }

    public void setNeedDrawAnchor(boolean z) {
        this.p = z;
    }

    public void setMaxDuration(long j) {
        this.n = j;
        requestLayout();
    }

    public void setAnchorString(String str) {
        this.q = str;
        this.o = (long) this.i.measureText(str);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.clo.cam1.ui.progress.MomentProgressSegmentView", "com_ss_android_ugc_closefriends_camera_ui_progress_MomentProgressSegmentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(Canvas canvas) {
        InterfaceC1772420w7B interfaceC1772420w7BLJIIIIZZ = C1795780wir.LIZ().LJIIIIZZ();
        boolean zLJ = interfaceC1772420w7BLJIIIIZZ.LJ();
        boolean zLJIIZILJ = interfaceC1772420w7BLJIIIIZZ.LJIIZILJ();
        if ((!zLJ || !zLJIIZILJ) && this.n > 30000 && this.b < this.f3306m) {
            canvas.drawRect(getLongVideoAnchorPosition() - 2, 0.0f, r2 + 2, this.k, this.f);
            canvas.drawText(this.q, r0 - (this.o / 2), (getY() + (this.k * 2)) - C706770RhA.LJIILIIL(getContext()), this.i);
        }
    }

    public void LIZIZ(Canvas canvas) {
        if (this.a != null) {
            long jCalculateRealTime = 0;
            for (int i = 0; i < this.a.size(); i++) {
                TimeSpeedModelExtension timeSpeedModelExtension = this.a.get(i);
                jCalculateRealTime += TimeSpeedModelExtension.calculateRealTime(timeSpeedModelExtension.getDuration(), timeSpeedModelExtension.getSpeed());
                int i2 = (int) (((jCalculateRealTime * 1.0d) * r4) / this.n);
                if (i2 < this.j) {
                    canvas.drawRect(i2 - s, 0.0f, i2, this.k, this.f);
                }
            }
            LIZ(canvas);
            return;
        }
        if (this.p) {
            LIZ(canvas);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.r == 2) {
            LIZJ();
            return;
        }
        long j = this.b;
        long j2 = this.j;
        long j3 = this.n;
        long j4 = (long) (((j * 1.0d) * j2) / j3);
        if (j <= j3) {
            float f = this.l;
            canvas.drawLine(j4, f, j2, f, this.c);
        }
        if (j4 > 0) {
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, this.l, this.k);
            float f2 = this.l;
            canvas.drawCircle(f2, f2, f2, this.d);
            canvas.restore();
            canvas.drawRect(this.l, 0.0f, Math.min(j4, this.j - r4), this.k, this.d);
        }
        if (this.b > this.n) {
            canvas.save();
            canvas.clipRect(r0 - this.l, 0.0f, this.j, this.k);
            long j5 = this.j;
            float f3 = this.l;
            canvas.drawCircle(j5 - r3, f3, f3, this.d);
            canvas.restore();
        }
        LIZIZ(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.j = getMeasuredWidth();
        long measuredHeight = getMeasuredHeight() / 3;
        this.k = measuredHeight;
        this.l = measuredHeight >> 1;
    }

    public C1392670mEg(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f3306m = 15000L;
        this.n = 15000L;
        this.q = "15s";
        this.r = 1;
        setWillNotDraw(false);
        C1795780wir.LIZ().LJIIIIZZ().LJJI();
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(UIUtils.dip2Px(context, 6.0f));
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06163e));
        Paint paint2 = new Paint(1);
        this.e = paint2;
        paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061692));
        paint2.setAlpha(86);
        Paint paint3 = new Paint(1);
        this.d = paint3;
        paint3.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061692));
        new Paint(1).setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06175d));
        new Paint(1).setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0618b8));
        Paint paint4 = new Paint(1);
        this.f = paint4;
        paint4.setStyle(Paint.Style.FILL);
        paint4.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06145f));
        Paint paint5 = new Paint(1);
        this.g = paint5;
        paint5.setStyle(Paint.Style.FILL);
        paint5.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06145f));
        Paint paint6 = new Paint(1);
        this.h = paint6;
        paint6.setStyle(Paint.Style.FILL);
        paint6.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06145f));
        Paint paint7 = new Paint(1);
        this.i = paint7;
        paint7.setStyle(Paint.Style.FILL);
        paint7.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06145f));
        paint7.setTextSize(UIUtils.sp2px(12.0f));
        paint7.setShadowLayer(4.0f, 0.0f, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061773));
        this.o = (long) paint7.measureText(this.q);
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(350L);
        duration.setRepeatCount(-1);
        duration.setRepeatMode(2);
        duration.addUpdateListener(new AUListenerS213S0100000_29(this, 118));
        ValueAnimator.ofFloat(0.0f, 1.0f, 0.0f).setDuration(700L).addUpdateListener(new AUListenerS213S0100000_29(this, 119));
    }
}
