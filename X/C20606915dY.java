package X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.openplatform.auth.ui.AuthViewMode;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15dY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20606915dY extends AbstractC284220AyH {
    public boolean a;
    public final Lazy b;
    public final Lazy c;

    private final DuxCheckBox getAuthFollowCheckBox() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxCheckBox) value;
    }

    private final DuxTextView getAuthFollowText() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C20606915dY(Context context) {
        this(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setOnCheckedChangeListener(InterfaceC675100QTh listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getAuthFollowCheckBox().setOnCheckedChangeListener(listener);
    }

    public final void D1(C1920100zxN bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        getAuthFollowCheckBox().setChecked(bean.LIZ);
        getAuthFollowText().setText(bean.LIZIZ);
    }

    @Override // X.AbstractC284220AyH, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.aut.ui.AuthFollowItemView", "com_ss_android_ugc_aweme_openplatform_auth_ui_AuthFollowItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC284220AyH
    public void setAlwaysLight(boolean z) {
        this.a = z;
        getAuthFollowCheckBox().setAlwaysLight(z);
        if (this.a) {
            getAuthFollowText().setTextColor(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823")));
        } else {
            getAuthFollowText().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060198));
        }
    }

    @Override // X.AbstractC284220AyH
    public void setMode(AuthViewMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNull(getAuthFollowCheckBox().getLayoutParams(), "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ViewGroup.LayoutParams layoutParams = getAuthFollowText().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        switch (C20606515dU.LIZ[mode.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                layoutParams2.endToEnd = -1;
                break;
            case 5:
            case 6:
                layoutParams2.endToEnd = 0;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        setAlwaysLight(this.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20606915dY(Context context, int i) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 420));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 421));
        ViewGroup.inflate(context, R.layout.__res_0x7f0d2725, this);
        setMode(AuthViewMode.MODE_ORIGIN);
    }
}
