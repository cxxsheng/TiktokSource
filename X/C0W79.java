package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W79, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0W79 extends C953970ap6 implements C0W7A {
    public final Lazy i;

    private final C0W7A getTransitionViewHolder() {
        return (C0W7A) this.i.getValue();
    }

    @Override // X.C0W7A
    public void setDressIconAlpha(float f) {
        C0W7A transitionViewHolder = getTransitionViewHolder();
        if (transitionViewHolder != null) {
            transitionViewHolder.setDressIconAlpha(f);
        }
    }

    @Override // X.C0W7A
    public void setDressIconScale(float f) {
        C0W7A transitionViewHolder = getTransitionViewHolder();
        if (transitionViewHolder != null) {
            transitionViewHolder.setDressIconScale(f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0W79(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 31));
    }

    @Override // X.C953970ap6, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.sta7.hon1.ite.dressup.DressUpHonourCardView", "com_bytedance_android_live_profile_standard_honour_items_dressup_DressUpHonourCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
