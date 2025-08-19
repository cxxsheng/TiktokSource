package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.edit.nlehelper.timeline.bean.FilterBean;
import com.ss.android.ugc.aweme.shortvideo.edit.nlehelper.timeline.bean.SlotBean;
import com.ss.android.ugc.aweme.shortvideo.edit.nlehelper.timeline.bean.TrackBean;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EVd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2286541EVd extends AbstractC2286521EVb {
    public final TrackBean i;
    public LinkedList<SlotBean> j;
    public HashMap<SlotBean, C2286531EVc> k;
    public LinkedList<FilterBean> l;

    /* renamed from: m, reason: collision with root package name */
    public HashMap<FilterBean, C2286551EVe> f4820m;
    public final float n;
    public final float o;
    public final Paint p;
    public final Paint q;
    public final TextView r;
    public final TextView s;

    /* renamed from: t, reason: collision with root package name */
    public final RectF f4821t;
    public RunnableC2286561EVf u;
    public InterfaceC2286591EVi v;

    public final int getXOffset() {
        return 0;
    }

    @Override // X.AbstractC2286521EVb
    public final float LIZ() {
        return this.o;
    }

    public final TrackBean getBean() {
        return this.i;
    }

    public final LinkedList<FilterBean> getFilterBeans() {
        return this.l;
    }

    public final HashMap<FilterBean, C2286551EVe> getFilterViewMap() {
        return this.f4820m;
    }

    public final InterfaceC2286591EVi getListener() {
        return this.v;
    }

    public final RunnableC2286561EVf getLongTimeClickRunnable() {
        return this.u;
    }

    public final LinkedList<SlotBean> getSlotBeans() {
        return this.j;
    }

    public final HashMap<SlotBean, C2286531EVc> getSlotViewMap() {
        return this.k;
    }

    @Override // X.AbstractC2286521EVb
    public final float LIZIZ() {
        return (getRequest().E() / getScaleRuler()) + getParentWidth();
    }

    @Override // X.AbstractC2286521EVb
    public final void LIZJ() {
        super.LIZJ();
        RectF rectF = this.f4821t;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = getHopeWidth();
        this.f4821t.bottom = this.o;
    }

    public final void setListener(InterfaceC2286591EVi interfaceC2286591EVi) {
        this.v = interfaceC2286591EVi;
    }

    public final void setFilterBeans(LinkedList<FilterBean> linkedList) {
        Intrinsics.checkNotNullParameter(linkedList, "<set-?>");
        this.l = linkedList;
    }

    public final void setFilterViewMap(HashMap<FilterBean, C2286551EVe> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.f4820m = map;
    }

    public final void setLongTimeClickRunnable(RunnableC2286561EVf runnableC2286561EVf) {
        Intrinsics.checkNotNullParameter(runnableC2286561EVf, "<set-?>");
        this.u = runnableC2286561EVf;
    }

    public final void setSlotBeans(LinkedList<SlotBean> linkedList) {
        Intrinsics.checkNotNullParameter(linkedList, "<set-?>");
        this.j = linkedList;
    }

    public final void setSlotViewMap(HashMap<SlotBean, C2286531EVc> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.k = map;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float f = 2;
        canvas.drawLine(0.0f, getHopeHeight() - f, getHopeWidth(), getHopeHeight() - f, this.p);
    }

    @Override // X.AbstractC2286521EVb, android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.getX();
        int actionMasked = event.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 3) {
                    QmiHandler.removeCallbacks2(getHandler(), this.u);
                }
            } else {
                QmiHandler.removeCallbacks2(getHandler(), this.u);
                InterfaceC2286591EVi interfaceC2286591EVi = this.v;
                if (interfaceC2286591EVi != null) {
                    Intrinsics.checkNotNull(interfaceC2286591EVi);
                    interfaceC2286591EVi.LIZJ(this.i);
                }
            }
        } else {
            getClass();
            event.getX();
            event.getY();
            getHandler().postDelayed(this.u, ViewConfiguration.getLongPressTimeout());
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(true, event, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.nlehelper.ti.plu1.cli22.TrackView", "com_ss_android_ugc_aweme_shortvideo_edit_nlehelper_timeline_plug_clip_TrackView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(float f, long j) {
        this.d = f;
        this.e = j;
        LIZJ();
        Iterator<SlotBean> it = this.j.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            SlotBean next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C2286531EVc c2286531EVc = this.k.get(next);
            if (c2286531EVc != null) {
                c2286531EVc.LIZLLL(f, j);
            }
        }
        Iterator<FilterBean> it2 = this.l.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            FilterBean next2 = it2.next();
            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
            C2286551EVe c2286551EVe = this.f4820m.get(next2);
            if (c2286551EVe != null) {
                c2286551EVe.LIZLLL(f, j);
            }
        }
        invalidate();
    }

    @Override // X.AbstractC2286521EVb, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Iterator<SlotBean> it = this.j.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            SlotBean next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C2286531EVc c2286531EVc = this.k.get(next);
            if (c2286531EVc != null) {
                c2286531EVc.measure(i, i2);
            }
        }
        Iterator<FilterBean> it2 = this.l.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            FilterBean next2 = it2.next();
            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
            C2286551EVe c2286551EVe = this.f4820m.get(next2);
            if (c2286551EVe != null) {
                c2286551EVe.measure(i, i2);
            }
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) (getParentWidth() / 2), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec((int) getHopeHeight(), 1073741824);
        this.r.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.s.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        setMeasuredDimension((int) getHopeWidth(), (int) getHopeHeight());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v37, types: [X.1EVf] */
    public C2286541EVd(Context context, TrackBean bean, C1EVX request) {
        super(context, request);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bean, "bean");
        Intrinsics.checkNotNullParameter(request, "request");
        this.i = bean;
        this.j = new LinkedList<>();
        this.k = new HashMap<>();
        this.l = new LinkedList<>();
        this.f4820m = new HashMap<>();
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.n = C08H5.LIZ(4.0f, context2);
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        this.o = C08H5.LIZ(58.0f, context3);
        this.p = new Paint();
        this.q = new Paint();
        setWillNotDraw(false);
        Iterator<SlotBean> it = bean.LJI.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            SlotBean next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            SlotBean slotBean = next;
            C2286531EVc c2286531EVc = new C2286531EVc(getContext(), slotBean, request);
            this.j.add(slotBean);
            this.k.put(slotBean, c2286531EVc);
            c2286531EVc.LIZLLL(getScaleRuler(), getLevelTime());
            c2286531EVc.setListener(new InterfaceC2286631EVm() { // from class: X.1EVj
                @Override // X.InterfaceC2286631EVm
                public final void LIZ(SlotBean slotBean2) {
                    Intrinsics.checkNotNullParameter(slotBean2, "slotBean");
                }

                @Override // X.InterfaceC2286631EVm
                public final void LIZIZ(SlotBean slotBean2) {
                    Intrinsics.checkNotNullParameter(slotBean2, "slotBean");
                    InterfaceC2286591EVi listener = this.LIZ.getListener();
                    if (listener != null) {
                        listener.LIZIZ(slotBean2);
                    }
                }
            });
            addView(c2286531EVc);
        }
        Iterator<FilterBean> it2 = this.i.LJII.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            FilterBean next2 = it2.next();
            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
            FilterBean filterBean = next2;
            C2286551EVe c2286551EVe = new C2286551EVe(getContext(), filterBean, request);
            this.l.add(filterBean);
            this.f4820m.put(filterBean, c2286551EVe);
            c2286551EVe.LIZLLL(getScaleRuler(), getLevelTime());
            c2286551EVe.setListener(new InterfaceC2286621EVl() { // from class: X.1EVk
                @Override // X.InterfaceC2286621EVl
                public final void LIZIZ(FilterBean filterBean2) {
                    Intrinsics.checkNotNullParameter(filterBean2, "filterBean");
                }

                @Override // X.InterfaceC2286621EVl
                public final void LIZ(FilterBean filterBean2) {
                    Intrinsics.checkNotNullParameter(filterBean2, "filterBean");
                    InterfaceC2286591EVi listener = this.LIZ.getListener();
                    if (listener != null) {
                        listener.LIZ(filterBean2);
                    }
                }
            });
            addView(c2286551EVe);
        }
        this.p.setColor(-4540232);
        this.p.setStyle(Paint.Style.FILL_AND_STROKE);
        this.p.setStrokeWidth(C08H5.LIZ(1.0f, context));
        this.p.setPathEffect(new DashPathEffect(new float[]{C08H5.LIZ(10.0f, context), C08H5.LIZ(10.0f, context)}, 0.0f));
        this.q.setColor(-14671838);
        this.q.setStyle(Paint.Style.FILL_AND_STROKE);
        TextView textView = new TextView(context);
        textView.setTextSize(12.0f);
        textView.setTextColor(-7829368);
        textView.setGravity(21);
        textView.setSingleLine();
        this.r = textView;
        addView(textView);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(12.0f);
        textView2.setTextColor(-7829368);
        textView2.setGravity(19);
        textView2.setSingleLine();
        this.s = textView2;
        addView(textView2);
        TrackBean trackBean = this.i;
        trackBean.getClass();
        if (trackBean.LIZJ) {
            textView.setText("MainTrack");
        } else {
            textView.setText(trackBean.LJFF);
        }
        if (this.i.LIZLLL) {
            textView2.setText("RewindBase");
        }
        if (this.i.LJ) {
            setAlpha(1.0f);
        } else {
            setAlpha(0.3f);
        }
        this.f4821t = new RectF();
        this.u = new Runnable() { // from class: X.1EVf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.getListener() != null) {
                    InterfaceC2286591EVi listener = this.a.getListener();
                    Intrinsics.checkNotNull(listener);
                    listener.LIZLLL(this.a.getBean());
                }
            }
        };
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f = 2;
        float f2 = 50;
        this.r.layout(0, 0, (int) ((getParentWidth() / f) - f2), (int) getHopeHeight());
        this.s.layout(50, 0, (int) ((getParentWidth() / f) - f2), (int) getHopeHeight());
        Iterator<SlotBean> it = this.j.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            SlotBean next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C2286531EVc c2286531EVc = this.k.get(next);
            if (c2286531EVc != null) {
                int parentWidth = (int) ((getParentWidth() / f) + (r1.LIZIZ / getScaleRuler()));
                int hopeWidth = ((int) c2286531EVc.getHopeWidth()) + parentWidth;
                int i5 = (int) this.n;
                c2286531EVc.layout(parentWidth, i5, hopeWidth, (int) (i5 + c2286531EVc.getHopeHeight()));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("track  - slot ");
                sb.append(parentWidth);
                sb.append(" / ");
                sb.append(hopeWidth);
                sb.append(' ');
                StringBuilderCache.release(sb);
            }
        }
        Iterator<FilterBean> it2 = this.l.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            FilterBean next2 = it2.next();
            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
            C2286551EVe c2286551EVe = this.f4820m.get(next2);
            if (c2286551EVe != null) {
                int parentWidth2 = (int) ((getParentWidth() / f) + (r1.LIZIZ / getScaleRuler()));
                int hopeWidth2 = ((int) c2286551EVe.getHopeWidth()) + parentWidth2;
                int i6 = (int) this.n;
                c2286551EVe.layout(parentWidth2, i6, hopeWidth2, (int) (i6 + c2286551EVe.getHopeHeight()));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("track  - slot ");
                sb2.append(parentWidth2);
                sb2.append(" / ");
                sb2.append(hopeWidth2);
                sb2.append(' ');
                StringBuilderCache.release(sb2);
            }
        }
    }
}
