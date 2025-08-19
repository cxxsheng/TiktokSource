package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.04BA, reason: invalid class name */
/* loaded from: classes12.dex */
public abstract class C04BA extends View implements InterfaceC1881140ywX {
    public final Paint a;
    public int b;
    public float c;
    public float d;
    public int e;
    public long f;
    public float g;
    public long h;
    public final List<Integer> i;
    public final List<Integer> j;

    public abstract void LIZIZ(Canvas canvas, List<Integer> list);

    public final int getBgLineColor$tools_creative_camera_edit_release() {
        return this.b;
    }

    public final float getBgLineHeight$tools_creative_camera_edit_release() {
        return this.c;
    }

    public final long getCurrentDuration$tools_creative_camera_edit_release() {
        return this.h;
    }

    public final int getProgressLineColor$tools_creative_camera_edit_release() {
        return this.e;
    }

    public final float getProgressLineHeight$tools_creative_camera_edit_release() {
        return this.d;
    }

    public final float getPxPerMs$tools_creative_camera_edit_release() {
        return this.g;
    }

    public final long getTotalDuration$tools_creative_camera_edit_release() {
        return this.f;
    }

    private final int getWidthWithoutPadding() {
        return (getMeasuredWidth() - getPaddingRight()) - getPaddingLeft();
    }

    public final void setBgLineColor$tools_creative_camera_edit_release(int i) {
        this.b = i;
    }

    public final void setBgLineHeight$tools_creative_camera_edit_release(float f) {
        this.c = f;
    }

    public final void setCurrentDuration$tools_creative_camera_edit_release(long j) {
        this.h = j;
    }

    public final void setProgressLineColor$tools_creative_camera_edit_release(int i) {
        this.e = i;
    }

    public final void setProgressLineHeight$tools_creative_camera_edit_release(float f) {
        this.d = f;
    }

    public final void setPxPerMs$tools_creative_camera_edit_release(float f) {
        this.g = f;
    }

    public final void setTotalDuration$tools_creative_camera_edit_release(long j) {
        this.f = j;
    }

    @Override // X.InterfaceC1881140ywX
    public final void LJJJLIIL(long j) {
        this.f = j;
        requestLayout();
    }

    @Override // X.InterfaceC1881140ywX
    public final void LIZ(List<Long> chapters) {
        Intrinsics.checkNotNullParameter(chapters, "chapters");
        ((ArrayList) this.i).clear();
        List<Integer> list = this.i;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(chapters, 10));
        Iterator<T> it = chapters.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf((int) ((Number) it.next()).longValue()));
        }
        ((ArrayList) list).addAll(arrayList);
        requestLayout();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.cha3.v.BaseChapterIndicationView", "com_ss_android_ugc_aweme_shortvideo_edit_chapter_view_BaseChapterIndicationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.save();
        canvas.translate(getPaddingLeft(), 0.0f);
        this.a.setStrokeWidth(this.c);
        this.a.setColor(this.b);
        this.a.setStyle(Paint.Style.STROKE);
        this.a.setStrokeCap(Paint.Cap.ROUND);
        float f = 2;
        canvas.drawLine(this.c / f, getMeasuredHeight() / f, getWidthWithoutPadding() - (this.c / f), getMeasuredHeight() / f, this.a);
        long j = this.h;
        long j2 = this.f;
        if (j >= 60 && j2 != 0) {
            this.a.setStrokeWidth(this.d);
            this.a.setColor(this.e);
            this.a.setStyle(Paint.Style.STROKE);
            this.a.setStrokeCap(Paint.Cap.ROUND);
            float f2 = this.d;
            canvas.drawLine(this.d / f, getMeasuredHeight() / f, (f2 / f) + Math.max(((getWidthWithoutPadding() * j) / j2) - f2, 0.0f), getMeasuredHeight() / f, this.a);
        }
        LIZIZ(canvas, this.j);
        canvas.restore();
    }

    public C04BA(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new Paint(1);
        this.b = 654311423;
        float f = 2;
        this.c = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.d = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.e = -1;
        this.i = new ArrayList();
        this.j = new ArrayList();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f != 0) {
            this.g = getWidthWithoutPadding() / this.f;
            ((ArrayList) this.j).clear();
            List<Integer> list = this.j;
            List<Integer> list2 = this.i;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<Integer> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf((int) (it.next().intValue() * this.g)));
            }
            ((ArrayList) list).addAll(CollectionsKt___CollectionsKt.toList(arrayList));
        }
    }
}
