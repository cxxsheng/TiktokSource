package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mate.common.guide.MateListGuideCardView;
import com.ss.android.ugc.aweme.mate.common.guide.MateListGuideVM;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FFn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391240FFn extends FrameLayout implements C0FRO {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public C391250FFo e;
    public final Lazy f;

    @Override // X.C0FRO
    public int getGuideShowWay() {
        return 1;
    }

    private final View getContentView() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final C0FRJ getGuideLogic() {
        return (C0FRJ) this.f.getValue();
    }

    private final TextView getTvBottomSubTitleText() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final TextView getTvBottomText() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final MateListGuideCardView getCardView() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (MateListGuideCardView) value;
    }

    @Override // X.C0FRO
    public final void LIZ(boolean z) {
        FrameLayout.LayoutParams layoutParams;
        int i;
        this.e.getClass();
        this.e = new C391250FFo(z);
        ViewExtentionKt.LIZIZ(getCardView(), z);
        ViewGroup.LayoutParams layoutParams2 = getContentView().getLayoutParams();
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            if (z) {
                i = 48;
            } else {
                i = 17;
            }
            layoutParams.gravity = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getContentView(), layoutParams);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat1.com.gu.MateListEmptyView", "com_ss_android_ugc_aweme_mate_common_guide_MateListEmptyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C391240FFn(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 348));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 349));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 352));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 351));
        this.e = new C391250FFo(false);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 350));
        View.inflate(context, R.layout.__res_0x7f0d132f, this);
    }

    public final void LIZIZ(MateListGuideVM mateListGuideVM) {
        String string;
        getGuideLogic().LIZ(mateListGuideVM);
        if (mateListGuideVM == null) {
            return;
        }
        C0FRM c0frmZk1 = mateListGuideVM.Zk1();
        getTvBottomText().setText(c0frmZk1.LIZIZ());
        getTvBottomSubTitleText().setText(c0frmZk1.LIZ());
        TextView tvBottomSubTitleText = getTvBottomSubTitleText();
        CharSequence text = getTvBottomSubTitleText().getText();
        boolean z = false;
        if (text != null && (string = text.toString()) != null && StringExtKt.isNotNullOrEmpty(string)) {
            z = true;
        }
        ViewExtentionKt.LIZIZ(tvBottomSubTitleText, z);
    }
}
