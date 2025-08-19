package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mate.common.guide.MateListGuideCardView;
import com.ss.android.ugc.aweme.mate.common.guide.MateListGuideVM;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FFm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391230FFm extends FrameLayout implements C0FRO {
    public C391220FFl a;
    public final Lazy b;
    public final Lazy c;

    @Override // X.C0FRO
    public int getGuideShowWay() {
        return 2;
    }

    private final C0FRJ getGuideLogic() {
        return (C0FRJ) this.c.getValue();
    }

    public final MateListGuideCardView getCardView() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (MateListGuideCardView) value;
    }

    public final void LIZIZ(MateListGuideVM mateListGuideVM) {
        getGuideLogic().LIZ(mateListGuideVM);
    }

    public final void setCardMarginTop(int i) {
        getCardView().setCardMarginTop(i);
    }

    @Override // X.C0FRO
    public final void LIZ(boolean z) {
        this.a.getClass();
        this.a = new C391220FFl(z);
        ViewExtentionKt.LIZIZ(getCardView(), z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C391230FFm(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new C391220FFl(false);
        this.b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS839S0100000_8(this, 346));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 347));
        View.inflate(context, R.layout.__res_0x7f0d132d, this);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat1.com.gu.MateGuideView", "com_ss_android_ugc_aweme_mate_common_guide_MateGuideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
