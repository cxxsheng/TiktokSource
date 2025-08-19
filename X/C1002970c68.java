package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.RoundClipHelper;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxLayout;
import defpackage.v2;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use DopFlexboxLayout instead")
/* renamed from: X.0c68, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1002970c68 extends FlexboxLayout implements InterfaceC999930c1E, InterfaceC969680bER {
    public C0O9G s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f2783t;

    public final C0O9G getListener() {
        return this.s;
    }

    private final RoundClipHelper getHelper() {
        return (RoundClipHelper) this.f2783t.getValue();
    }

    public final void setListener(C0O9G c0o9g) {
        this.s = c0o9g;
    }

    @Override // X.InterfaceC999930c1E
    public void setOnInterceptListener(C0O9G c0o9g) {
        this.s = c0o9g;
    }

    public void setRadius(List<Float> list) {
        C969670bEQ.LIZ(this, list);
    }

    public void setBorderColor(int i) {
        getHelper().LJIIJ = i;
    }

    public void setBorderWidth(float f) {
        getHelper().LJIIIZ = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1002970c68(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f2783t = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 186));
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        getHelper().LJ(canvas);
        super.onDraw(canvas);
        getHelper().LIZIZ(canvas);
    }

    public void setRadius(int i) {
        getHelper().LJFF(i);
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sha1.im.dsl.lay.fle3.DiamondFlexboxLayout", "com_ss_android_ugc_aweme_basicmodule_shark_impl_dsl_layout_flex_DiamondFlexboxLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        C0O9G c0o9g = this.s;
        if (c0o9g != null) {
            c0o9g.onInterceptTouchEvent(this, ev);
        }
        Boolean boolValueOf = Boolean.valueOf(super.onInterceptTouchEvent(ev));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sha1.im.dsl.lay.fle3.DiamondFlexboxLayout", "com_ss_android_ugc_aweme_basicmodule_shark_impl_dsl_layout_flex_DiamondFlexboxLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIILIIL(float f, float f2, float f3, float f4) {
        getHelper().LJI(f, f2, f3, f4);
    }

    @Override // X.InterfaceC969680bER
    public final void setRadius(int i, int i2, int i3, int i4) {
        getHelper().LJI(i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ((RectF) getHelper().LIZIZ.getValue()).set(0.0f, 0.0f, i, i2);
    }
}
