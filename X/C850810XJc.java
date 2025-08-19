package X;

import Y.ATListenerS448S0200000_20;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.Size;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XJc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C850810XJc extends View {
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final ATListenerS448S0200000_20 E;
    public boolean a;
    public Size b;
    public List<RectF> c;
    public int d;
    public List<RectF> e;
    public final float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f2435m;
    public float n;
    public final long o;
    public float p;
    public final int q;
    public final int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f2436t;
    public final Path u;
    public InterfaceC837520WmZ v;
    public final CopyOnWriteArraySet<InterfaceC850860XJh> w;
    public final CopyOnWriteArraySet<InterfaceC850850XJg> x;
    public final Lazy y;
    public final Lazy z;

    public final List<RectF> getAbsDetectionList() {
        return this.e;
    }

    public final List<RectF> getDetectionList() {
        return this.c;
    }

    public final float getPadding() {
        return this.f;
    }

    public final int getSelectedIndex() {
        return this.d;
    }

    public final Size getTargetSize() {
        return this.b;
    }

    private final Paint getClearPaint() {
        return (Paint) this.z.getValue();
    }

    private final Paint getIndexPaint() {
        return (Paint) this.C.getValue();
    }

    private final ValueAnimator getRectAnimator() {
        return (ValueAnimator) this.y.getValue();
    }

    private final Paint getStrokePaint() {
        return (Paint) this.A.getValue();
    }

    private final Paint getTextPaint() {
        return (Paint) this.D.getValue();
    }

    private final Paint getUnselectedPaint() {
        return (Paint) this.B.getValue();
    }

    public final void LIZIZ() {
        float f;
        Size size = this.b;
        if (size == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<RectF> list = this.c;
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                RectF rectF = (RectF) obj;
                if (this.s && i == this.d) {
                    f = this.g;
                } else {
                    f = this.h;
                }
                int width = size.getWidth();
                int height = size.getHeight();
                RectF rectFLJFF = C1195720h71.LJFF(rectF, width, height);
                int i3 = (int) f;
                RectF rectFLJ = C1195720h71.LJ(i3, i3, new PointF(rectFLJFF.centerX(), rectFLJFF.centerY()));
                float fMin = Math.min(rectFLJFF.left, rectFLJ.left);
                float fMin2 = Math.min(rectFLJFF.top, rectFLJ.top);
                float fMax = Math.max(rectFLJFF.right, rectFLJ.right);
                float fMax2 = Math.max(rectFLJFF.bottom, rectFLJ.bottom);
                float f2 = this.f;
                if (fMin < f2) {
                    fMax += f2 - fMin;
                    fMin = f2;
                }
                if (fMin2 < f2) {
                    fMax2 += f2 - fMin2;
                    fMin2 = f2;
                }
                float f3 = width;
                float f4 = f3 - f2;
                if (fMax > f4) {
                    fMin -= fMax - f4;
                    fMax = f4;
                }
                float f5 = height;
                float f6 = f5 - f2;
                if (fMax2 > f6) {
                    fMin2 -= fMax2 - f6;
                    fMax2 = f6;
                }
                arrayList.add(new RectF(Math.max(fMin, this.f), Math.max(fMin2, this.f), Math.min(fMax, f3 - this.f), Math.min(fMax2, f5 - this.f)));
                i = i2;
            }
        }
        this.e = arrayList;
    }

    public final void setMoving(boolean z) {
        this.a = z;
    }

    public final void setNoNumberLimit(int i) {
        this.f2436t = i;
    }

    public final void setBorderLineLength(float f) {
        this.l = UIUtils.dip2Px(f);
    }

    public final void setDetectionNumberMargin(float f) {
        this.f2435m = UIUtils.dip2Px(f);
    }

    public final void setDetectionNumberRadius(float f) {
        this.n = UIUtils.dip2Px(f);
    }

    public final void setMinSelectRectDistance(float f) {
        this.g = UIUtils.dip2Px(f);
    }

    public final void setMinUnSelectedRectDistance(float f) {
        this.h = UIUtils.dip2Px(f);
    }

    public final void setNumberCenterDistance(float f) {
        this.i = UIUtils.dip2Px(f);
    }

    public final void setSelectRadius(float f) {
        this.k = UIUtils.dip2Px(f);
    }

    public final void setStrategy(InterfaceC837520WmZ selectStrategy) {
        Intrinsics.checkNotNullParameter(selectStrategy, "selectStrategy");
        this.v = selectStrategy;
    }

    public final void setTargetSize(Size size) {
        Intrinsics.checkNotNullParameter(size, "size");
        this.b = size;
    }

    public final void setUnselectedRadius(float f) {
        this.j = UIUtils.dip2Px(f);
    }

    public final void setBorderStrokeWidth(float f) {
        getStrokePaint().setStrokeWidth(UIUtils.dip2Px(f));
    }

    public final void setEnableSelectDetection(boolean z) {
        this.s = z;
        if (!z) {
            setAllowClickDetection(false);
        }
    }

    public final void setUnSelectStrokeWidth(float f) {
        getUnselectedPaint().setStrokeWidth(UIUtils.dip2Px(f));
    }

    public final void setAllowClickDetection(boolean z) {
        if (!this.s) {
            return;
        }
        if (z) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, this.E);
        } else {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, null);
        }
    }

    public final void setDetectionList(List<? extends RectF> list) {
        if (list == null || Intrinsics.areEqual(this.c, list)) {
            return;
        }
        this.c = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        LIZIZ();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.basecore.com3.AIQuestionRectView", "com_ss_android_ugc_aweme_search_ai_basecore_component_AIQuestionRectView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setSelectedIndex(int i) {
        List<RectF> list;
        RectF rectF;
        if (i >= 0 && (list = this.c) != null && i < list.size()) {
            this.d = i;
            LIZIZ();
            if (this.s) {
                InterfaceC837520WmZ interfaceC837520WmZ = this.v;
                if (interfaceC837520WmZ != null && !interfaceC837520WmZ.LIZ()) {
                    invalidate();
                } else {
                    getRectAnimator().start();
                }
            }
            List<RectF> list2 = this.c;
            if (list2 != null && (rectF = list2.get(i)) != null) {
                Iterator<InterfaceC850850XJg> it = this.x.iterator();
                while (it.hasNext()) {
                    it.next().LIZ(i, rectF);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C850810XJc(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = UIUtils.dip2Px(1.5f);
        this.g = UIUtils.dip2Px(28.0f);
        this.h = UIUtils.dip2Px(28.0f);
        this.i = UIUtils.dip2Px(28.0f);
        this.j = UIUtils.dip2Px(4.0f);
        this.k = UIUtils.dip2Px(6.0f);
        this.l = UIUtils.dip2Px(6.0f);
        this.f2435m = UIUtils.dip2Px(6.0f);
        this.n = UIUtils.dip2Px(8.0f);
        this.o = 200L;
        this.p = 1.0f;
        this.q = -871075073;
        this.r = 1463433786;
        this.s = true;
        this.u = new Path();
        this.w = new CopyOnWriteArraySet<>();
        this.x = new CopyOnWriteArraySet<>();
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 651));
        this.z = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(863));
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(811));
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(812));
        this.C = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(544));
        this.D = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(545));
        this.E = new ATListenerS448S0200000_20(this, 1);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int size;
        List<RectF> list;
        List<RectF> list2;
        RectF rectF;
        int size2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        int i = 0;
        canvas.drawARGB(46, 0, 0, 0);
        if (this.s && (((list = this.e) == null || !((ArrayList) list).isEmpty()) && (list2 = this.e) != null && (rectF = (RectF) CollectionsKt___CollectionsKt.getOrNull(list2, this.d)) != null)) {
            float f = this.p;
            float f2 = this.g;
            RectF rectFLJ = C1195720h71.LJ((int) (((rectF.width() - f2) * f) + f2), (int) (f2 + ((rectF.height() - f2) * f)), new PointF(rectF.centerX(), rectF.centerY()));
            List<RectF> list3 = this.e;
            if (list3 != null) {
                size2 = ((ArrayList) list3).size();
            } else {
                size2 = 0;
            }
            float f3 = this.k;
            canvas.drawRoundRect(rectFLJ, f3, f3, getClearPaint());
            float f4 = this.l + this.k;
            Path path = this.u;
            path.reset();
            path.moveTo(rectFLJ.left, rectFLJ.top + f4);
            path.lineTo(rectFLJ.left, rectFLJ.top + this.k);
            float f5 = rectFLJ.left;
            float f6 = rectFLJ.top;
            float f7 = 2;
            float f8 = this.k * f7;
            path.arcTo(f5, f6, f8 + f5, f6 + f8, 180.0f, 90.0f, true);
            path.lineTo(rectFLJ.left + f4, rectFLJ.top);
            path.moveTo(rectFLJ.right - f4, rectFLJ.top);
            path.lineTo(rectFLJ.right - this.k, rectFLJ.top);
            float f9 = rectFLJ.right;
            float f10 = this.k * f7;
            float f11 = rectFLJ.top;
            path.arcTo(f9 - f10, f11, f9, f11 + f10, 270.0f, 90.0f, true);
            path.lineTo(rectFLJ.right, rectFLJ.top + f4);
            path.moveTo(rectFLJ.right, rectFLJ.bottom - f4);
            path.lineTo(rectFLJ.right, rectFLJ.bottom - this.k);
            float f12 = rectFLJ.right;
            float f13 = this.k * f7;
            float f14 = rectFLJ.bottom;
            path.arcTo(f12 - f13, f14 - f13, f12, f14, 0.0f, 90.0f, true);
            path.lineTo(rectFLJ.right - f4, rectFLJ.bottom);
            path.moveTo(rectFLJ.left + f4, rectFLJ.bottom);
            path.lineTo(rectFLJ.left + this.k, rectFLJ.bottom);
            float f15 = rectFLJ.left;
            float f16 = rectFLJ.bottom;
            float f17 = this.k * f7;
            path.arcTo(f15, f16 - f17, f15 + f17, f16, 90.0f, 90.0f, true);
            path.lineTo(rectFLJ.left, rectFLJ.bottom - f4);
            canvas.drawPath(this.u, getStrokePaint());
            LIZ(canvas, rectFLJ, this.d, size2);
        }
        if (!this.a) {
            List<RectF> list4 = this.e;
            if (list4 != null) {
                size = ((ArrayList) list4).size();
            } else {
                size = 0;
            }
            List<RectF> list5 = this.e;
            if (list5 != null) {
                Iterator it = ((ArrayList) list5).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    RectF rectF2 = (RectF) next;
                    if (!this.s || i != this.d) {
                        float f18 = this.j;
                        canvas.drawRoundRect(rectF2, f18, f18, getUnselectedPaint());
                        LIZ(canvas, rectF2, i, size);
                    }
                    i = i2;
                }
            }
        }
        canvas.restoreToCount(iSaveLayer);
    }

    public final void LIZ(Canvas canvas, RectF rectF, int i, int i2) {
        float f;
        float f2;
        if (i2 <= this.f2436t) {
            return;
        }
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float f3 = this.i;
        if (fWidth <= f3) {
            f = rectF.left + (fWidth / 2);
        } else {
            f = (rectF.right - this.f2435m) - this.n;
        }
        if (fHeight <= f3) {
            f2 = rectF.top + (fHeight / 2);
        } else {
            f2 = rectF.top + this.f2435m + this.n;
        }
        if (this.s && i == this.d) {
            getIndexPaint().setColor(this.q);
        } else {
            getIndexPaint().setColor(this.r);
        }
        canvas.drawCircle(f, f2, this.n, getIndexPaint());
        canvas.drawText(String.valueOf(i + 1), f, (f2 - getTextPaint().getFontMetricsInt().descent) + ((r3 - r5.ascent) / 2), getTextPaint());
    }
}
