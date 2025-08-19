package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.05X7, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05X7 extends FrameLayout {
    public int a;
    public int b;
    public Function2<? super Integer, ? super Integer, Unit> c;
    public int d;
    public int e;

    public final int getOldMeasureHeight() {
        return this.b;
    }

    public final int getOldMeasureWidth() {
        return this.a;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
    }

    public final void LIZ() {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        Function2<? super Integer, ? super Integer, Unit> function2;
        int size = View.MeasureSpec.getSize(this.d);
        int size2 = View.MeasureSpec.getSize(this.e);
        boolean z = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("wSize:");
        sb.append(size);
        BdpLogger.i("OneCardApp", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("hSize:");
        sb2.append(size2);
        BdpLogger.i("OneCardApp", StringBuilderCache.release(sb2));
        if (size == 0) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        } else if (View.MeasureSpec.getMode(this.d) == 1073741824) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
        }
        if (size2 == 0) {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        } else if (View.MeasureSpec.getMode(this.d) == 1073741824) {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2, 1073741824);
        } else {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE);
        }
        forceLayout();
        measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        if (getMeasuredWidth() != this.a || getMeasuredHeight() != this.b) {
            z = false;
        }
        this.a = getMeasuredWidth();
        this.b = getMeasuredHeight();
        if (!z) {
            layout((int) getX(), (int) getY(), ((int) getX()) + getMeasuredWidth(), ((int) getY()) + getMeasuredHeight());
            if (getWidth() > 0 && getHeight() > 0 && (function2 = this.c) != null) {
                function2.invoke(Integer.valueOf(getWidth()), Integer.valueOf(getHeight()));
            }
        }
    }

    public C05X7(Context context) {
        super(context);
    }

    public final void setOldMeasureHeight(int i) {
        this.b = i;
    }

    public final void setOldMeasureWidth(int i) {
        this.a = i;
    }

    public final void setTask(Function2<? super Integer, ? super Integer, Unit> function2) {
        this.c = function2;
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
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.one1.ly.OneCardFrameLayout", "com_bytedance_bdp_app_onecard_lynx_OneCardFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.d = i;
        this.e = i2;
        super.onMeasure(i, i2);
    }
}
