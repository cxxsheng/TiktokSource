package X;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.evil.view.EvilFrameLayout;
import com.bytedance.ies.ugc.aweme.evil.view.TempoHorizontalScrollView;
import com.bytedance.ies.ugc.aweme.evil.view.TempoScroll;
import com.bytedance.ies.ugc.aweme.evil.view.TempoScrollView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yjY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1873090yjY extends EvilFrameLayout {
    public final Lazy<TempoScrollView> a;
    public final Lazy<TempoHorizontalScrollView> b;
    public final TempoScroll c;

    @Override // com.bytedance.ies.ugc.aweme.evil.view.EvilFrameLayout, android.view.View
    public final void draw(Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        super.draw(c);
    }

    @Override // com.bytedance.ies.ugc.aweme.evil.view.EvilFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.evi.v.ScrollContainerView", "com_bytedance_ies_ugc_aweme_evil_view_ScrollContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1873090yjY(Context context, TempoScroll tempoScroll) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tempoScroll, "tempoScroll");
        this.c = tempoScroll;
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS562S0200000_37(this, context, 53));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS562S0200000_37(this, context, 52));
    }
}
