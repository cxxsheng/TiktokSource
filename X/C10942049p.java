package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.049p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10942049p extends View implements InterfaceC1881140ywX {
    public final Paint a;
    public final Paint b;
    public final float c;
    public final Path d;
    public final Path e;
    public long f;
    public float g;
    public final List<Integer> h;
    public final List<Float> i;

    public final long getTotalDuration$tools_creative_camera_edit_release() {
        return this.f;
    }

    private final int getWidthWithoutPadding() {
        return (getMeasuredWidth() - getPaddingRight()) - getPaddingLeft();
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
        ((ArrayList) this.h).clear();
        List<Integer> list = this.h;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(chapters, 10));
        Iterator<Long> it = chapters.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf((int) it.next().longValue()));
        }
        ((ArrayList) list).addAll(arrayList);
        requestLayout();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.cha42.v.cha43", "com_ss_android_ugc_aweme_shortvideo_edit_chapterdetail_view_ChapterRadiusMaskIndicationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C10942049p(Context context) {
        super(context, null);
        Paint paint = new Paint();
        this.a = paint;
        this.b = new Paint();
        this.c = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.d = new Path();
        this.e = new Path();
        this.h = new ArrayList();
        this.i = new ArrayList();
        if (context != null) {
            try {
                Resources resources = context.getResources();
                if (resources != null) {
                    paint.setColor(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060024)).intValue());
                }
            } catch (Resources.NotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.cha42.v.cha43", "<i", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                this.a.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("FF1B1B1B"));
            }
        }
        this.a.setStyle(Paint.Style.FILL);
        this.b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.b.setColor(0);
        this.b.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Iterator it = ((ArrayList) this.i).iterator();
        while (it.hasNext()) {
            float fFloatValue = ((Number) it.next()).floatValue();
            float height = getHeight();
            this.d.reset();
            this.e.reset();
            float f = this.c;
            float f2 = (-f) + fFloatValue;
            float f3 = f + fFloatValue;
            float f4 = height - f;
            this.d.addRect(f2, 0.0f, f3, f, Path.Direction.CW);
            Path path = this.e;
            float f5 = this.c;
            path.addCircle((-f5) + fFloatValue, f5, f5, Path.Direction.CW);
            Path path2 = this.e;
            float f6 = this.c;
            path2.addCircle(f6 + fFloatValue, f6, f6, Path.Direction.CW);
            this.d.addRect(f2, f4, f3, height, Path.Direction.CW);
            Path path3 = this.e;
            float f7 = this.c;
            path3.addCircle((-f7) + fFloatValue, f4, f7, Path.Direction.CW);
            Path path4 = this.e;
            float f8 = this.c;
            path4.addCircle(fFloatValue + f8, f4, f8, Path.Direction.CW);
            this.d.op(this.e, Path.Op.DIFFERENCE);
            canvas.drawPath(this.d, this.a);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        Object parent = getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        View view = (View) parent;
        setMeasuredDimension(Math.max((view.getMeasuredWidth() - view.getPaddingLeft()) - view.getPaddingRight(), 0), View.getDefaultSize(getSuggestedMinimumHeight(), i2));
        if (this.f != 0) {
            this.g = getWidthWithoutPadding() / this.f;
            ((ArrayList) this.i).clear();
            List<Float> list = this.i;
            List<Integer> list2 = this.h;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<Integer> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(Float.valueOf(it.next().intValue() * this.g));
            }
            ((ArrayList) list).addAll(CollectionsKt___CollectionsKt.toList(arrayList));
        }
    }
}
