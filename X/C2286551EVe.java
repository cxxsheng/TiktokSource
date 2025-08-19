package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.edit.nlehelper.timeline.bean.FilterBean;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1EVe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2286551EVe extends AbstractC2286521EVb {
    public final FilterBean i;
    public final Paint j;
    public final Paint k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f4822m;
    public final float n;
    public final float o;
    public final RectF p;
    public final RectF q;
    public RunnableC2286571EVg r;
    public InterfaceC2286621EVl s;

    @Override // X.AbstractC2286521EVb
    public final float LIZ() {
        return this.n;
    }

    public final FilterBean getBean() {
        return this.i;
    }

    public final RunnableC2286571EVg getLongTimeClickRunnable() {
        return this.r;
    }

    @Override // X.AbstractC2286521EVb
    public final float LIZIZ() {
        float F;
        float scaleRuler;
        FilterBean filterBean = this.i;
        long j = filterBean.LIZJ;
        if (j == -2) {
            F = getRequest().F();
            scaleRuler = getScaleRuler();
        } else {
            F = j - filterBean.LIZIZ;
            scaleRuler = getScaleRuler();
        }
        return F / scaleRuler;
    }

    @Override // X.AbstractC2286521EVb
    public final void LIZJ() {
        super.LIZJ();
        RectF rectF = this.p;
        rectF.left = 2.0f;
        rectF.top = 0.0f;
        rectF.right = getHopeWidth() - 2.0f;
        RectF rectF2 = this.p;
        float f = this.n;
        rectF2.bottom = f;
        RectF rectF3 = this.q;
        float f2 = rectF2.left;
        float f3 = this.l;
        float f4 = 2;
        rectF3.left = f2 + (f3 / f4);
        rectF3.top = rectF2.top + (f3 / f4);
        rectF3.right = rectF2.right - (f3 / f4);
        rectF3.bottom = f - (f3 / f4);
    }

    public final void setListener(InterfaceC2286621EVl interfaceC2286621EVl) {
        this.s = interfaceC2286621EVl;
    }

    public void setSelectAnimF(float f) {
        invalidate();
    }

    public final void setLongTimeClickRunnable(RunnableC2286571EVg runnableC2286571EVg) {
        Intrinsics.checkNotNullParameter(runnableC2286571EVg, "<set-?>");
        this.r = runnableC2286571EVg;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        RectF rectF = this.p;
        float f = this.o;
        canvas.drawRoundRect(rectF, f, f, this.j);
        RectF rectF2 = this.q;
        float f2 = this.o;
        canvas.drawRoundRect(rectF2, f2, f2, this.k);
    }

    @Override // X.AbstractC2286521EVb, android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.getX();
        int actionMasked = event.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 3) {
                    TimonTransmit.android_view_View_removeCallbacks(this, this.r);
                }
            } else {
                TimonTransmit.android_view_View_removeCallbacks(this, this.r);
                InterfaceC2286621EVl interfaceC2286621EVl = this.s;
                if (interfaceC2286621EVl != null) {
                    Intrinsics.checkNotNull(interfaceC2286621EVl);
                    interfaceC2286621EVl.LIZ(this.i);
                }
            }
        } else {
            getClass();
            event.getX();
            event.getY();
            TimonTransmit.android_view_View_postDelayed(this, this.r, ViewConfiguration.getLongPressTimeout());
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(true, event, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.nlehelper.ti.plu1.cli22.FilterView", "com_ss_android_ugc_aweme_shortvideo_edit_nlehelper_timeline_plug_clip_FilterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(float f, long j) {
        this.d = f;
        this.e = j;
        LIZJ();
        invalidate();
    }

    @Override // X.AbstractC2286521EVb, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.f4822m.measure(View.MeasureSpec.makeMeasureSpec((int) getHopeWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec((int) getHopeHeight(), 1073741824));
        setMeasuredDimension((int) getHopeWidth(), (int) getHopeHeight());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.1EVg] */
    public C2286551EVe(Context context, FilterBean bean, C1EVX request) {
        super(context, request);
        Intrinsics.checkNotNullParameter(bean, "bean");
        Intrinsics.checkNotNullParameter(request, "request");
        this.i = bean;
        Paint paint = new Paint();
        this.j = paint;
        Paint paint2 = new Paint();
        this.k = paint2;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        float fLIZ = C08H5.LIZ(0.5f, context2);
        this.l = fLIZ;
        setWillNotDraw(false);
        paint.setAntiAlias(true);
        paint.setColor(-15658735);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint2.setAntiAlias(true);
        paint2.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(fLIZ);
        TextView textView = new TextView(context);
        textView.setTextSize(12.0f);
        textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        textView.setGravity(19);
        textView.setSingleLine();
        this.f4822m = textView;
        addView(textView);
        paint.setColor(-1317406);
        setAlpha(0.5f);
        textView.setText("Filter");
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        this.n = C08H5.LIZ(20.0f, context3);
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        this.o = C08H5.LIZ(0.0f, context4);
        this.p = new RectF();
        this.q = new RectF();
        this.r = new Runnable() { // from class: X.1EVg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC2286621EVl interfaceC2286621EVl = this.a.s;
                if (interfaceC2286621EVl != null) {
                    Intrinsics.checkNotNull(interfaceC2286621EVl);
                    interfaceC2286621EVl.LIZIZ(this.a.getBean());
                }
            }
        };
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f4822m.layout(20, 0, (int) (getHopeWidth() - 20), (int) getHopeHeight());
    }
}
