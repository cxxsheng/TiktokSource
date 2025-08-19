package X;

import Y.ARunnableS168S0200000_37;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.xelement.markdown.Markdown;
import com.bytedance.xelement.markdown.MarkdownShadowNode;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import t.TimonTransmit;

/* renamed from: X.1Ehz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2292761Ehz extends AndroidView implements InterfaceC2223331BtI {

    /* renamed from: J, reason: collision with root package name */
    public static final int f4839J = Color.argb(20, 27, 125, ReportExperiment.MASK_REPORT);
    public static final int K = Color.argb(255, 27, 125, ReportExperiment.MASK_REPORT);
    public int A;
    public C2293021EiP B;
    public float C;
    public float D;
    public float E;
    public float F;
    public long G;
    public boolean H;
    public Canvas I;
    public C2292791Ei2 a;
    public WeakReference<LynxBaseUI> b;
    public final HashSet<String> c;
    public boolean d;
    public boolean e;
    public final Path f;
    public final Paint g;
    public int h;
    public int i;
    public int j;
    public final int k;
    public Drawable l;

    /* renamed from: m, reason: collision with root package name */
    public Drawable f4840m;
    public int n;
    public int o;
    public int p;
    public int q;
    public final PointF r;
    public final PointF s;

    /* renamed from: t, reason: collision with root package name */
    public final PointF f4841t;
    public final PointF u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public RunnableC2292781Ei1 z;

    public final void removeCheckLongPressCallback() {
        RunnableC2292781Ei1 runnableC2292781Ei1 = this.z;
        if (runnableC2292781Ei1 == null) {
            return;
        }
        TimonTransmit.android_view_View_removeCallbacks(this, runnableC2292781Ei1);
        this.z = null;
    }

    public String getSelectedText() {
        int i;
        int i2 = this.n;
        if (i2 >= 0 && (i = this.o) > 0 && i > i2) {
            return this.a.LIZ.getContentByCharRange(i2, i);
        }
        return "";
    }

    public final void clearSelection() {
        removeCheckLongPressCallback();
        this.x = false;
        this.y = false;
        this.w = false;
        this.r.set(-1.0f, -1.0f);
        this.s.set(-1.0f, -1.0f);
        this.n = -1;
        this.o = -1;
        this.p = -1;
        this.q = -1;
        this.f.reset();
        if (this.v) {
            invalidate();
            onSelectionChange();
        }
        this.v = false;
    }

    public final void updateSelectStartEnd() {
        int i = this.p;
        boolean z = false;
        if (i != -1 ? i < this.n || this.q < this.o : this.o > this.n) {
            z = true;
        }
        this.d = z;
        int iMin = Math.min(this.n, this.o);
        int iMax = Math.max(this.n, this.o);
        this.o = iMax;
        this.n = iMin;
        this.p = iMin;
        this.q = iMax;
        onSelectionChange();
    }

    public ArrayList<Float>[] getHandlesInfo() {
        if (!this.v) {
            return new ArrayList[0];
        }
        ArrayList<Float> arrayList = new ArrayList<>();
        arrayList.add(Float.valueOf(this.f4841t.x));
        arrayList.add(Float.valueOf(this.f4841t.y));
        arrayList.add(Float.valueOf(50.0f));
        ArrayList<Float> arrayList2 = new ArrayList<>();
        arrayList2.add(Float.valueOf(this.u.x));
        arrayList2.add(Float.valueOf(this.u.y));
        arrayList2.add(Float.valueOf(50.0f));
        return new ArrayList[]{arrayList, arrayList2};
    }

    public final void onSelectionChange() {
        MarkdownShadowNode markdownShadowNode;
        String str;
        C2292791Ei2 c2292791Ei2 = this.a;
        if (c2292791Ei2 != null && (markdownShadowNode = c2292791Ei2.LJ.get()) != null && markdownShadowNode.isBindEvent("selectionchange")) {
            final MarkdownShadowNode markdownShadowNode2 = this.a.LJ.get();
            int i = this.n;
            int i2 = this.o;
            boolean z = this.d;
            final LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(markdownShadowNode2.getSignature(), "selectionchange");
            lynxDetailEvent.addDetail("start", Integer.valueOf(i));
            lynxDetailEvent.addDetail("end", Integer.valueOf(i2));
            if (z) {
                str = "forward";
            } else {
                str = "backward";
            }
            lynxDetailEvent.addDetail("direction", str);
            UIThreadUtils.runOnUiThread(new Runnable() { // from class: X.0zGM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    markdownShadowNode2.getContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
                }
            });
        }
    }

    public void setEffect(C2293021EiP c2293021EiP) {
        this.B = c2293021EiP;
    }

    public void setEnableTextSelection(boolean z) {
        this.e = z;
    }

    public C2292761Ehz(Context context) {
        super(context);
        this.d = true;
        this.f = new Path();
        this.g = new Paint();
        this.n = -1;
        this.o = -1;
        this.p = -1;
        this.q = -1;
        this.r = new PointF(-1.0f, -1.0f);
        this.s = new PointF(-1.0f, -1.0f);
        this.f4841t = new PointF(-1.0f, -1.0f);
        this.u = new PointF(-1.0f, -1.0f);
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = false;
        this.z = null;
        this.A = 0;
        this.B = null;
        this.C = 0.0f;
        this.D = 0.0f;
        Markdown.ensureInitialized();
        setWillNotDraw(false);
        this.c = new HashSet<>();
        this.h = f4839J;
        this.i = K;
        int iRound = Math.round(((LynxContext) context).getScreenMetrics().density * 15.0f);
        this.k = iRound;
        this.j = iRound;
    }

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (!this.f.isEmpty()) {
            int iSave = canvas.save();
            canvas.translate(this.C, this.D);
            canvas.drawPath(this.f, this.g);
            canvas.save();
            canvas.translate(this.f4841t.x - (this.l.getBounds().width() / 2.0f), this.f4841t.y - (this.l.getBounds().height() / 2.0f));
            this.l.draw(canvas);
            canvas.restore();
            canvas.save();
            canvas.translate(this.u.x - (this.f4840m.getBounds().width() / 2.0f), this.u.y - (this.f4840m.getBounds().height() / 2.0f));
            this.f4840m.draw(canvas);
            canvas.restore();
            canvas.restoreToCount(iSave);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0125  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r23) {
        /*
            Method dump skipped, instructions count: 429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2292761Ehz.onDraw(android.graphics.Canvas):void");
    }

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        C2292791Ei2 c2292791Ei2 = this.a;
        if (c2292791Ei2 == null) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else {
            final MarkdownShadowNode markdownShadowNode = c2292791Ei2.LJ.get();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float f = x - this.C;
            float f2 = y - this.D;
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3) {
                            this.E = 0.0f;
                            this.F = 0.0f;
                            this.G = 0L;
                            this.H = false;
                        }
                    } else {
                        float fAbs = Math.abs(f - this.E);
                        float fAbs2 = Math.abs(f2 - this.F);
                        float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
                        if (fAbs > scaledTouchSlop || fAbs2 > scaledTouchSlop) {
                            this.H = false;
                        }
                    }
                } else if (System.currentTimeMillis() - this.G > ViewConfiguration.getLongPressTimeout()) {
                    this.H = false;
                }
            } else {
                this.E = f;
                this.F = f2;
                this.G = System.currentTimeMillis();
                this.H = true;
            }
            if (!this.v && motionEvent.getAction() == 1 && this.H) {
                String[] linkByTouchPosition = this.a.LIZ.getLinkByTouchPosition(f, f2);
                if (linkByTouchPosition != null && linkByTouchPosition.length >= 2) {
                    String str = linkByTouchPosition[0];
                    String str2 = linkByTouchPosition[1];
                    if (markdownShadowNode != null && markdownShadowNode.isBindEvent("link")) {
                        final LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(markdownShadowNode.getSignature(), "link");
                        lynxDetailEvent.addDetail("url", str);
                        lynxDetailEvent.addDetail(MiPushMessage.KEY_CONTENT, str2);
                        UIThreadUtils.runOnUiThread(new Runnable() { // from class: X.0zGL
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                markdownShadowNode.getContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
                            }
                        });
                    }
                }
                String imageByTouchPosition = this.a.LIZ.getImageByTouchPosition(f, f2);
                if (imageByTouchPosition != null) {
                    LynxDetailEvent lynxDetailEvent2 = new LynxDetailEvent(markdownShadowNode.getSignature(), "imageTap");
                    lynxDetailEvent2.addDetail("url", imageByTouchPosition);
                    UIThreadUtils.runOnUiThread(new ARunnableS168S0200000_37(markdownShadowNode, lynxDetailEvent2, 15));
                }
            }
            if (!this.y && !this.x) {
                if (this.a.LIZ.onTouchEvent(motionEvent.getAction(), f, f2) == 1) {
                    requestDisallowInterceptTouchEvent(true);
                    if (this.v) {
                        updateSelectionRange(this.n, this.o);
                    }
                    invalidate();
                } else {
                    requestDisallowInterceptTouchEvent(false);
                }
            }
            if (this.e) {
                if (motionEvent.getAction() == 0) {
                    if (this.v) {
                        this.w = true;
                        PointF pointF = this.f4841t;
                        if (Math.sqrt(Math.pow(pointF.x - f, 2.0d) + Math.pow(pointF.y - f2, 2.0d)) < 50.0d) {
                            adjustStartPosition(f, f2);
                            requestDisallowInterceptTouchEvent(true);
                        } else {
                            PointF pointF2 = this.u;
                            if (Math.sqrt(Math.pow(pointF2.x - f, 2.0d) + Math.pow(pointF2.y - f2, 2.0d)) < 50.0d) {
                                adjustEndPosition(f, f2);
                                requestDisallowInterceptTouchEvent(true);
                            } else {
                                this.w = false;
                            }
                        }
                    }
                    if (!this.y && !this.x) {
                        removeCheckLongPressCallback();
                        RunnableC2292781Ei1 runnableC2292781Ei1 = new RunnableC2292781Ei1(this, f, f2);
                        this.z = runnableC2292781Ei1;
                        TimonTransmit.android_view_View_postDelayed(this, runnableC2292781Ei1, ViewConfiguration.getLongPressTimeout());
                    }
                } else if (motionEvent.getAction() == 2) {
                    RunnableC2292781Ei1 runnableC2292781Ei12 = this.z;
                    if (runnableC2292781Ei12 != null && (Math.abs(f - runnableC2292781Ei12.a) > 1.0f || Math.abs(f2 - this.z.b) > 1.0f)) {
                        removeCheckLongPressCallback();
                    }
                    if (this.x) {
                        adjustStartPosition(f, f2);
                    } else if (this.y) {
                        adjustEndPosition(f, f2);
                    }
                } else if (motionEvent.getAction() == 1 || this.w) {
                    performEndSelection(f, f2);
                } else {
                    removeCheckLongPressCallback();
                }
            }
            if (motionEvent.getAction() == 1) {
                this.E = 0.0f;
                this.F = 0.0f;
                this.G = 0L;
                this.H = false;
            }
            zOnTouchEvent = true;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.xe.mar4.MarkdownView", "com_bytedance_xelement_markdown_MarkdownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final int getOffsetForPosition(float f, float f2) {
        return Math.min(this.a.LIZ.getCharRangeByPoint(f, f2, 0)[0], this.A);
    }

    public final void adjustEndPosition(float f, float f2) {
        this.y = true;
        int offsetForPosition = getOffsetForPosition(f, f2);
        int i = this.n;
        if (offsetForPosition == i) {
            if (offsetForPosition == this.A || (f < this.r.x && offsetForPosition > 0)) {
                offsetForPosition--;
            } else {
                offsetForPosition++;
            }
        }
        updateSelectionRange(i, offsetForPosition);
    }

    public final void adjustStartPosition(float f, float f2) {
        this.x = true;
        int offsetForPosition = getOffsetForPosition(f, f2);
        int i = this.o;
        if (i == offsetForPosition) {
            if (offsetForPosition == this.A || (f < this.s.x && offsetForPosition > 0)) {
                offsetForPosition--;
            } else {
                offsetForPosition++;
            }
        }
        updateSelectionRange(offsetForPosition, i);
    }

    public final void performEndSelection(float f, float f2) {
        requestDisallowInterceptTouchEvent(false);
        if (!this.v) {
            removeCheckLongPressCallback();
            return;
        }
        boolean z = this.y;
        if (!z && !this.x && this.H) {
            clearSelection();
            return;
        }
        if (this.x) {
            adjustStartPosition(f, f2);
            updateSelectStartEnd();
        } else if (z) {
            adjustEndPosition(f, f2);
            updateSelectStartEnd();
        }
        this.x = false;
        this.y = false;
    }

    public final void updateSelectionRange(int i, int i2) {
        if (this.l == null) {
            Context context = getContext();
            this.l = context.getResources().getDrawable(R.drawable.__res_0x7f0844c5);
            this.f4840m = context.getResources().getDrawable(R.drawable.__res_0x7f0844c6);
            this.g.setStyle(Paint.Style.FILL);
        }
        Drawable drawable = this.l;
        int i3 = this.j;
        drawable.setBounds(0, 0, i3, i3);
        Drawable drawable2 = this.f4840m;
        int i4 = this.j;
        drawable2.setBounds(0, 0, i4, i4);
        this.l.setTint(this.i);
        this.f4840m.setTint(this.i);
        this.g.setColor(this.h);
        this.n = i;
        this.o = i2;
        if (i >= 0 && i2 >= 0) {
            ArrayList<RectF> selectionRectByCharPos = this.a.LIZ.getSelectionRectByCharPos(Math.min(i, i2), Math.max(this.n, this.o));
            if (selectionRectByCharPos.size() > 0) {
                this.f.reset();
                RectF rectF = null;
                RectF rectF2 = null;
                for (int i5 = 0; i5 < selectionRectByCharPos.size(); i5++) {
                    if (i5 == 0) {
                        rectF = selectionRectByCharPos.get(i5);
                    }
                    if (i5 == selectionRectByCharPos.size() - 1) {
                        rectF2 = selectionRectByCharPos.get(i5);
                    }
                    this.f.addRect(selectionRectByCharPos.get(i5), Path.Direction.CW);
                }
                this.f.close();
                invalidate();
                this.r.set(rectF.left, rectF.bottom);
                this.s.set(rectF2.right, rectF2.bottom);
                this.f4841t.set(this.r.x - (this.l.getBounds().width() / 2.0f), this.r.y + (this.l.getBounds().height() / 2.0f));
                this.u.set(this.s.x + (this.f4840m.getBounds().width() / 2.0f), this.s.y + (this.f4840m.getBounds().height() / 2.0f));
            }
        }
    }

    public final ArrayList<RectF> LIZIZ(float f, float f2, float f3, float f4, int i) {
        int offsetForPosition;
        int offsetForPosition2;
        if (f >= 0.0f && f2 >= 0.0f && f3 >= 0.0f && f4 >= 0.0f && this.a != null) {
            if (Float.compare(f, f3) == 0 && Float.compare(f2, f4) == 0) {
                int[] charRangeByPoint = this.a.LIZ.getCharRangeByPoint(f, f2, i);
                charRangeByPoint[0] = Math.min(charRangeByPoint[0], this.A);
                offsetForPosition2 = Math.min(charRangeByPoint[1], this.A);
                charRangeByPoint[1] = offsetForPosition2;
                offsetForPosition = charRangeByPoint[0];
            } else {
                offsetForPosition = getOffsetForPosition(f, f2);
                offsetForPosition2 = getOffsetForPosition(f3, f4);
            }
            if (offsetForPosition >= 0 && offsetForPosition2 >= 0) {
                if (offsetForPosition == offsetForPosition2) {
                    if (offsetForPosition == this.A || (offsetForPosition > 0 && f < f3)) {
                        offsetForPosition--;
                    } else {
                        offsetForPosition2++;
                    }
                }
                this.v = true;
                updateSelectionRange(offsetForPosition, offsetForPosition2);
                updateSelectStartEnd();
                int i2 = this.n;
                int i3 = this.o;
                if (i2 <= i3 && i2 >= 0) {
                    return this.a.LIZ.getSelectionRectByCharPos(i2, i3);
                }
                return new ArrayList<>();
            }
            clearSelection();
            return new ArrayList<>();
        }
        clearSelection();
        return new ArrayList<>();
    }
}
