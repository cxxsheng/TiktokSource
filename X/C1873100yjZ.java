package X;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.tempo2.view.TempoFrameLayout;
import com.bytedance.locallife.tempo2.view.TempoHorizontalScrollView;
import com.bytedance.locallife.tempo2.view.TempoScroll;
import com.bytedance.locallife.tempo2.view.TempoScrollView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0yjZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1873100yjZ extends TempoFrameLayout {
    public final TempoScroll a;
    public final Lazy<TempoScrollView> b;
    public final Lazy<TempoHorizontalScrollView> c;

    @Override // com.bytedance.locallife.tempo2.view.TempoFrameLayout, android.view.View
    public final void draw(Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        super.draw(c);
    }

    @Override // com.bytedance.locallife.tempo2.view.TempoFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.v.ScrollContainerView", "com_bytedance_locallife_tempo2_view_ScrollContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJII(int i) {
        if (this.c.isInitialized()) {
            TempoHorizontalScrollView value = this.c.getValue();
            value.scrollTo(RangesKt___RangesKt.coerceAtMost(i, this.a.LJ.getWidth() - value.getWidth()) + this.a.LJJIII, 0);
        }
        if (this.b.isInitialized()) {
            TempoScrollView value2 = this.b.getValue();
            value2.scrollTo(0, RangesKt___RangesKt.coerceAtMost(i, this.a.LJ.getHeight() - value2.getHeight()) + this.a.LJJII);
        }
    }

    public final void LJIIIIZZ(int i) {
        if (this.c.isInitialized()) {
            TempoHorizontalScrollView value = this.c.getValue();
            value.smoothScrollTo(RangesKt___RangesKt.coerceAtMost(i, this.a.LJ.getWidth() - value.getWidth()) + this.a.LJJIII, 0);
        }
        if (this.b.isInitialized()) {
            TempoScrollView value2 = this.b.getValue();
            value2.smoothScrollTo(0, RangesKt___RangesKt.coerceAtMost(i, this.a.LJ.getHeight() - value2.getHeight()) + this.a.LJJII);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1873100yjZ(Context context, TempoScroll tempoScroll) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tempoScroll, "tempoScroll");
        this.a = tempoScroll;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS562S0200000_37(context, this, 87));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS562S0200000_37(context, this, 86));
    }
}
