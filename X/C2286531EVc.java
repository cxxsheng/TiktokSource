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
import com.ss.android.ugc.aweme.shortvideo.edit.nlehelper.timeline.bean.SlotBean;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1EVc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2286531EVc extends AbstractC2286521EVb {
    public final SlotBean i;
    public final Paint j;
    public final Paint k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f4819m;
    public final float n;
    public final float o;
    public final RectF p;
    public final RectF q;
    public RunnableC2286581EVh r;
    public InterfaceC2286631EVm s;

    @Override // X.AbstractC2286521EVb
    public final float LIZ() {
        return this.n;
    }

    public final SlotBean getBean() {
        return this.i;
    }

    public final RunnableC2286581EVh getLongTimeClickRunnable() {
        return this.r;
    }

    @Override // X.AbstractC2286521EVb
    public final float LIZIZ() {
        float F;
        float scaleRuler;
        SlotBean slotBean = this.i;
        long j = slotBean.LIZJ;
        if (j == -2) {
            F = getRequest().F();
            scaleRuler = getScaleRuler();
        } else {
            F = j - slotBean.LIZIZ;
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

    public final void setListener(InterfaceC2286631EVm interfaceC2286631EVm) {
        this.s = interfaceC2286631EVm;
    }

    public void setSelectAnimF(float f) {
        invalidate();
    }

    public final void setLongTimeClickRunnable(RunnableC2286581EVh runnableC2286581EVh) {
        Intrinsics.checkNotNullParameter(runnableC2286581EVh, "<set-?>");
        this.r = runnableC2286581EVh;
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
                InterfaceC2286631EVm interfaceC2286631EVm = this.s;
                if (interfaceC2286631EVm != null) {
                    Intrinsics.checkNotNull(interfaceC2286631EVm);
                    interfaceC2286631EVm.LIZIZ(this.i);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.nlehelper.ti.plu1.cli22.SlotView", "com_ss_android_ugc_aweme_shortvideo_edit_nlehelper_timeline_plug_clip_SlotView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
        this.f4819m.measure(View.MeasureSpec.makeMeasureSpec((int) getHopeWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec((int) getHopeHeight(), 1073741824));
        setMeasuredDimension((int) getHopeWidth(), (int) getHopeHeight());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v33, types: [X.1EVh] */
    public C2286531EVc(Context context, SlotBean bean, C1EVX request) {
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
        float fLIZ = C08H5.LIZ(1.0f, context2);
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
        this.f4819m = textView;
        addView(textView);
        bean.getClass();
        textView.setText(bean.LIZLLL.name());
        switch (C1101330eem.LIZ[bean.LIZLLL.ordinal()]) {
            case 1:
                paint.setColor(-18530);
                float f = bean.LJ;
                if (f >= 0.0f) {
                    textView.append(String.valueOf(Math.round(f * 100)));
                    break;
                }
                break;
            case 2:
                paint.setColor(-595333);
                break;
            case 3:
                paint.setColor(-4989040);
                break;
            case 4:
                paint.setColor(-9382747);
                float f2 = bean.LJ;
                if (f2 >= 0.0f) {
                    textView.append(String.valueOf(Math.round(f2 * 100)));
                    break;
                }
                break;
            case 5:
                paint.setColor(-8060987);
                break;
            case 6:
                paint.setColor(-24395);
                break;
            case 7:
                paint.setColor(-24395);
                break;
        }
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        this.n = C08H5.LIZ(50.0f, context3);
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        this.o = C08H5.LIZ(5.0f, context4);
        this.p = new RectF();
        this.q = new RectF();
        this.r = new Runnable() { // from class: X.1EVh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC2286631EVm interfaceC2286631EVm = this.a.s;
                if (interfaceC2286631EVm != null) {
                    Intrinsics.checkNotNull(interfaceC2286631EVm);
                    interfaceC2286631EVm.LIZ(this.a.getBean());
                }
            }
        };
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f4819m.layout(20, 0, (int) (getHopeWidth() - 20), (int) getHopeHeight());
    }
}
