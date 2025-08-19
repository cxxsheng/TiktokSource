package X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08SB, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08SB extends ConstraintLayout {
    public final Lazy a;
    public final Lazy b;

    private final ImageView getDot() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    private final DuxTextView getText() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    public final void setText(int i) {
        getText().setText(i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C08SB(Context context) {
        this(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        getText().setText(str);
    }

    public final void setTextColor(int i) {
        getText().setTextColor(i);
        getDot().setImageTintList(ColorStateList.valueOf(i));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ver16.ui.VerifiedExchangeScopeDesItem", "com_ss_android_ugc_aweme_openplatform_verifiedexchange_ui_VerifiedExchangeScopeDesItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08SB(Context context, int i) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 607));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 606));
        ViewGroup.inflate(context, R.layout.__res_0x7f0d274d, this);
    }
}
