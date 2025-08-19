package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Piu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C656890Piu extends RecyclerView {
    public final TransmitHandler a;
    public final ArrayList<Function2<Integer, Integer, Unit>> b;
    public Function2<? super Integer, ? super Integer, Unit> c;
    public final RunnableC656900Piv d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public RectF i;
    public final RectF j;
    public final RectF k;
    public final Paint l;

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        return 0.0f;
    }

    public final boolean getFadingEdgeEnable() {
        return this.g;
    }

    public final Function2<Integer, Integer, Unit> getOnSizeChangedListener() {
        return this.c;
    }

    public final boolean getTouchable() {
        return this.h;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.clear();
    }

    public final void setFadingEdgeEnable(boolean z) {
        this.g = z;
    }

    public final void setOnSizeChangedListener(Function2<? super Integer, ? super Integer, Unit> function2) {
        this.c = function2;
    }

    public final void setTouchable(boolean z) {
        this.h = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void smoothScrollToPosition(int i) {
        final Context context = getContext();
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0hfT
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int getHorizontalSnapPreference() {
                return -1;
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int getVerticalSnapPreference() {
                return -1;
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                return super.calculateSpeedPerPixel(displayMetrics) * 5;
            }
        };
        linearSmoothScroller.setTargetPosition(i);
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && layoutManager != null) {
            layoutManager.startSmoothScroll(linearSmoothScroller);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        if (!this.h) {
            zOnInterceptTouchEvent = false;
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.lyricv2.v.KtvScrollLyricViewV2", "com_bytedance_android_livesdk_ktvimpl_base_lyricv2_view_KtvScrollLyricViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.lyricv2.v.KtvScrollLyricViewV2", "com_bytedance_android_livesdk_ktvimpl_base_lyricv2_view_KtvScrollLyricViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C656890Piu(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "KtvScrollLyricViewV2_<init>_mHandler");
        this.a = transmitHandler;
        this.b = new ArrayList<>();
        this.d = new RunnableC656900Piv(this);
        this.g = true;
        this.h = true;
        this.j = new RectF();
        this.k = new RectF();
        Paint paint = new Paint();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        this.l = paint;
        setVerticalFadingEdgeEnabled(true);
    }

    public final void LJIJJLI(Function2<? super Integer, ? super Integer, Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        int iMax = Math.max(getMeasuredWidth(), this.e);
        int iMax2 = Math.max(this.f, getMeasuredHeight());
        if (iMax <= 0 && iMax2 <= 0) {
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("post getSizeTask");
            sb.append(", invoke class :");
            sb.append(C656890Piu.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
            this.b.add(cb);
            return;
        }
        cb.invoke(Integer.valueOf(getMeasuredWidth()), Integer.valueOf(getMeasuredHeight()));
        if (getVisibility() == 0) {
            return;
        }
        String strLIZIZ2 = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("KtvScrollLyricView visible state is invisible");
        sb2.append(", invoke class :");
        sb2.append(C656890Piu.class.getSimpleName());
        ALogger.e(strLIZIZ2, StringBuilderCache.release(sb2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        super.draw(canvas);
        RectF rectF = this.i;
        if (rectF != null) {
            this.j.setEmpty();
            this.k.setEmpty();
            if (rectF.top > 0.0f) {
                RectF rectF2 = this.j;
                rectF2.left = 0.0f;
                rectF2.top = 0.0f;
                rectF2.right = rectF.right;
                rectF2.bottom = rectF.top;
            }
            if (rectF.bottom < getHeight()) {
                RectF rectF3 = this.k;
                rectF3.left = 0.0f;
                rectF3.top = rectF.bottom;
                rectF3.right = rectF.right;
                rectF3.bottom = getHeight();
            }
            if (!this.j.isEmpty()) {
                canvas.drawRect(this.j, this.l);
            }
            if (!this.k.isEmpty()) {
                canvas.drawRect(this.k, this.l);
            }
        }
        canvas.restoreToCount(iSaveLayer);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        QmiHandler.removeCallbacks2(this.a, this.d);
        if (this.g) {
            setFadingEdgeLength(i2 / 5);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSizeChanged w:");
        sb.append(i);
        sb.append(", h:");
        sb.append(i2);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(C656890Piu.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        this.e = i;
        this.f = i2;
        this.d.run();
        Function2<? super Integer, ? super Integer, Unit> function2 = this.c;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(i), Integer.valueOf(i2));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }
}
