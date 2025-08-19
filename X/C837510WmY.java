package X;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WmY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C837510WmY extends View {
    public boolean a;
    public Bitmap b;
    public List<RectF> c;
    public int d;
    public List<RectF> e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final float k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public final long f2385m;
    public float n;
    public final int o;
    public final int p;
    public final Path q;
    public InterfaceC837520WmZ r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f2386t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;

    public final List<RectF> getAbsDetectionList() {
        return this.e;
    }

    public final Bitmap getBitmapOfRect() {
        return this.b;
    }

    public final List<RectF> getDetectionList() {
        return this.c;
    }

    public final float getMinSelectRectDistance() {
        return this.g;
    }

    public final float getPadding() {
        return this.f;
    }

    public final int getSelectedIndex() {
        return this.d;
    }

    private final Paint getClearPaint() {
        return (Paint) this.f2386t.getValue();
    }

    private final Paint getIndexPaint() {
        return (Paint) this.w.getValue();
    }

    private final ValueAnimator getRectAnimator() {
        return (ValueAnimator) this.s.getValue();
    }

    private final Paint getStrokePaint() {
        return (Paint) this.u.getValue();
    }

    private final Paint getTextPaint() {
        return (Paint) this.x.getValue();
    }

    private final Paint getUnselectedPaint() {
        return (Paint) this.v.getValue();
    }

    public final void LIZJ() {
        float f;
        Bitmap bitmap = this.b;
        if (bitmap == null) {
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
                if (i == this.d) {
                    f = this.g;
                } else {
                    f = 0.0f;
                }
                arrayList.add(LIZIZ(rectF, bitmap.getWidth(), bitmap.getHeight(), f));
                i = i2;
            }
        }
        this.e = arrayList;
    }

    public final RectF getRecalculateDetection() {
        RectF rectF;
        Bitmap bitmap;
        List<RectF> list = this.e;
        RectF rectF2 = null;
        if (list != null) {
            rectF = (RectF) ((ArrayList) list).get(this.d);
        } else {
            rectF = null;
        }
        List<RectF> list2 = this.c;
        if (list2 != null) {
            rectF2 = list2.get(this.d);
        }
        if (rectF == null || (bitmap = this.b) == null) {
            return rectF2;
        }
        return new RectF(rectF.left / bitmap.getWidth(), rectF.top / bitmap.getHeight(), rectF.right / bitmap.getWidth(), rectF.bottom / bitmap.getHeight());
    }

    public final void setBitmap(Bitmap bitmap) {
        this.b = bitmap;
    }

    public final void setMoving(boolean z) {
        this.a = z;
    }

    public final void setStrategy(InterfaceC837520WmZ selectStrategy) {
        Intrinsics.checkNotNullParameter(selectStrategy, "selectStrategy");
        this.r = selectStrategy;
    }

    public final void setDetectionList(List<? extends RectF> list) {
        if (list == null || Intrinsics.areEqual(this.c, list)) {
            return;
        }
        this.c = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        LIZJ();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.ui.rect.QuestionRectView", "com_ss_android_ugc_aweme_search_visualsearch_ui_rect_QuestionRectView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setSelectedDetectionDirectly(RectF rectF) {
        if (rectF != null) {
            List<RectF> list = this.c;
            if (list != null) {
                list.set(this.d, rectF);
            }
            List<RectF> list2 = this.e;
            if (list2 != null) {
                ((ArrayList) list2).set(this.d, LIZIZ(rectF, getWidth(), getHeight(), this.g));
            }
            invalidate();
        }
    }

    public final void setSelectedIndex(int i) {
        List<RectF> list;
        if (i >= 0 && (list = this.c) != null && i < list.size()) {
            this.d = i;
            LIZJ();
            InterfaceC837520WmZ interfaceC837520WmZ = this.r;
            if (interfaceC837520WmZ != null && !interfaceC837520WmZ.LIZ()) {
                invalidate();
            } else {
                getRectAnimator().start();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C837510WmY(FragmentActivity context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = UIUtils.dip2Px(1.5f);
        this.g = UIUtils.dip2Px(28.0f);
        this.h = UIUtils.dip2Px(4.0f);
        this.i = UIUtils.dip2Px(6.0f);
        this.j = UIUtils.dip2Px(6.0f);
        this.k = UIUtils.dip2Px(6.0f);
        this.l = UIUtils.dip2Px(8.0f);
        this.f2385m = 200L;
        this.o = -871075073;
        this.p = -2143667654;
        this.q = new Path();
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 681));
        this.f2386t = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(893));
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(837));
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(838));
        this.w = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(552));
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(553));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        List<RectF> list;
        List<RectF> list2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        int i = 0;
        canvas.drawARGB(57, 0, 0, 0);
        List<RectF> list3 = this.e;
        if ((list3 == null || !((ArrayList) list3).isEmpty()) && (list = this.e) != null) {
            RectF rectF = (RectF) ((ArrayList) list).get(this.d);
            if (rectF != null) {
                float f = this.n;
                float f2 = this.g;
                RectF rectFLJ = C1195720h71.LJ((int) (((rectF.width() - f2) * f) + f2), (int) (f2 + ((rectF.height() - f2) * f)), new PointF(rectF.centerX(), rectF.centerY()));
                float f3 = this.i;
                canvas.drawRoundRect(rectFLJ, f3, f3, getClearPaint());
                float f4 = this.j + this.i;
                Path path = this.q;
                path.reset();
                path.moveTo(rectFLJ.left, rectFLJ.top + f4);
                path.lineTo(rectFLJ.left, rectFLJ.top + this.i);
                float f5 = rectFLJ.left;
                float f6 = rectFLJ.top;
                float f7 = 2;
                float f8 = this.i * f7;
                path.arcTo(f5, f6, f8 + f5, f6 + f8, 180.0f, 90.0f, true);
                path.lineTo(rectFLJ.left + f4, rectFLJ.top);
                path.moveTo(rectFLJ.right - f4, rectFLJ.top);
                path.lineTo(rectFLJ.right - this.i, rectFLJ.top);
                float f9 = rectFLJ.right;
                float f10 = this.i * f7;
                float f11 = rectFLJ.top;
                path.arcTo(f9 - f10, f11, f9, f11 + f10, 270.0f, 90.0f, true);
                path.lineTo(rectFLJ.right, rectFLJ.top + f4);
                path.moveTo(rectFLJ.right, rectFLJ.bottom - f4);
                path.lineTo(rectFLJ.right, rectFLJ.bottom - this.i);
                float f12 = rectFLJ.right;
                float f13 = this.i * f7;
                float f14 = rectFLJ.bottom;
                path.arcTo(f12 - f13, f14 - f13, f12, f14, 0.0f, 90.0f, true);
                path.lineTo(rectFLJ.right - f4, rectFLJ.bottom);
                path.moveTo(rectFLJ.left + f4, rectFLJ.bottom);
                path.lineTo(rectFLJ.left + this.i, rectFLJ.bottom);
                float f15 = rectFLJ.left;
                float f16 = rectFLJ.bottom;
                float f17 = this.i * f7;
                path.arcTo(f15, f16 - f17, f15 + f17, f16, 90.0f, 90.0f, true);
                path.lineTo(rectFLJ.left, rectFLJ.bottom - f4);
                canvas.drawPath(this.q, getStrokePaint());
                LIZ(canvas, rectFLJ, this.d);
            }
        }
        if (!this.a && (list2 = this.e) != null) {
            Iterator it = ((ArrayList) list2).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                RectF rectF2 = (RectF) next;
                if (i != this.d) {
                    float f18 = this.h;
                    canvas.drawRoundRect(rectF2, f18, f18, getUnselectedPaint());
                    LIZ(canvas, rectF2, i);
                }
                i = i2;
            }
        }
        canvas.restoreToCount(iSaveLayer);
    }

    public final void LIZ(Canvas canvas, RectF rectF, int i) {
        float f;
        float f2;
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float f3 = this.g;
        if (fWidth <= f3) {
            f = rectF.left + (fWidth / 2);
        } else {
            f = (rectF.right - this.k) - this.l;
        }
        if (fHeight <= f3) {
            f2 = rectF.top + (fHeight / 2);
        } else {
            f2 = rectF.top + this.k + this.l;
        }
        if (i == this.d) {
            getIndexPaint().setColor(this.o);
        } else {
            getIndexPaint().setColor(this.p);
        }
        canvas.drawCircle(f, f2, this.l, getIndexPaint());
        canvas.drawText(String.valueOf(i + 1), f, (f2 - getTextPaint().getFontMetricsInt().descent) + ((r3 - r5.ascent) / 2), getTextPaint());
    }

    public final RectF LIZIZ(RectF rectF, int i, int i2, float f) {
        RectF rectFLJFF = C1195720h71.LJFF(rectF, i, i2);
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
        float f3 = i;
        if (fMax > f3 - f2) {
            fMin -= fMax - (f3 - f2);
            fMax = f3 - f2;
        }
        float f4 = i2;
        if (fMax2 > f4 - f2) {
            fMin2 -= fMax2 - (f4 - f2);
            fMax2 = f4 - f2;
        }
        return new RectF(Math.max(fMin, this.f), Math.max(fMin2, this.f), Math.min(fMax, f3 - this.f), Math.min(fMax2, f4 - this.f));
    }
}
