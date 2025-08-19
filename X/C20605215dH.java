package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.openplatform.auth.ui.AuthViewMode;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15dH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20605215dH extends ConstraintLayout {
    public boolean a;
    public AuthViewMode b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;

    private final DmtTextView getScopeTxtSub() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final ImageView getAuthScopeStateDr() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public final DmtTextView getScopeSubTxt() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final DmtTextView getScopeTxtDtv() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C20605215dH(Context context) {
        this(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.aut.ui.AuthScopeView", "com_ss_android_ugc_aweme_openplatform_auth_ui_AuthScopeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setMode(AuthViewMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.b = mode;
        ViewGroup.LayoutParams layoutParams = getScopeTxtDtv().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        switch (C20606215dR.LIZ[mode.ordinal()]) {
            case 1:
            case 2:
                marginLayoutParams.setMarginStart((int) UIUtils.dip2Px(getContext(), 6.0f));
                getScopeTxtDtv().setTextSize(14.0f);
                getScopeTxtDtv().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.TextSecondary));
                getScopeSubTxt().setVisibility(8);
                getScopeTxtSub().setTextSize(14.0f);
                break;
            case 3:
            case 4:
            case 5:
            case 6:
                int iDip2Px = (int) UIUtils.dip2Px(getContext(), 8.0f);
                UIUtils.dip2Px(getContext(), 4.0f);
                getScopeTxtDtv().setTextSize(17.0f);
                getScopeTxtDtv().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.TextPrimary));
                marginLayoutParams.setMarginStart(iDip2Px);
                getScopeTxtSub().setTextSize(17.0f);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        setAlwaysLight(this.a);
    }

    public final void setAlwaysLight(boolean z) {
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        Drawable drawable5;
        Drawable drawable6;
        Drawable drawable7;
        this.a = z;
        if (z) {
            if (this.b == AuthViewMode.MODE_ORIGIN) {
                getScopeTxtDtv().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#C0161823"));
                getScopeSubTxt().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#C0161823"));
            } else {
                getScopeTxtDtv().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
                getScopeSubTxt().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
            }
        }
        ImageView authScopeStateDr = getAuthScopeStateDr();
        switch (C20606215dR.LIZ[this.b.ordinal()]) {
            case 1:
            case 2:
                StateListDrawable stateListDrawable = new StateListDrawable();
                if (z) {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    drawable4 = C12ZW.LIZJ(context, R.drawable.__res_0x7f084acd);
                } else {
                    drawable4 = getContext().getResources().getDrawable(R.drawable.__res_0x7f084acd);
                }
                stateListDrawable.addState(new int[]{-16842910, -16842913}, drawable4);
                if (z) {
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    drawable5 = C12ZW.LIZJ(context2, R.drawable.__res_0x7f084acb);
                } else {
                    drawable5 = getContext().getResources().getDrawable(R.drawable.__res_0x7f084acb);
                }
                stateListDrawable.addState(new int[]{-16842910, android.R.attr.state_selected}, drawable5);
                if (z) {
                    Context context3 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    drawable6 = C12ZW.LIZJ(context3, R.drawable.__res_0x7f084acc);
                } else {
                    drawable6 = getContext().getResources().getDrawable(R.drawable.__res_0x7f084acc);
                }
                stateListDrawable.addState(new int[]{android.R.attr.state_enabled, -16842913}, drawable6);
                if (z) {
                    Context context4 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    drawable7 = C12ZW.LIZJ(context4, R.drawable.__res_0x7f084aca);
                } else {
                    drawable7 = getContext().getResources().getDrawable(R.drawable.__res_0x7f084aca);
                }
                stateListDrawable.addState(new int[]{android.R.attr.state_enabled, android.R.attr.state_selected}, drawable7);
                authScopeStateDr.setImageDrawable(stateListDrawable);
                return;
            case 3:
            case 4:
            case 5:
            case 6:
                StateListDrawable stateListDrawable2 = new StateListDrawable();
                if (z) {
                    Context context5 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                    drawable = C12ZW.LIZJ(context5, R.drawable.__res_0x7f084acd);
                } else {
                    drawable = getContext().getResources().getDrawable(R.drawable.__res_0x7f084acd);
                }
                stateListDrawable2.addState(new int[]{-16842910, -16842913}, drawable);
                Drawable drawable8 = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082b91);
                if (drawable8 != null) {
                    DrawableCompat.wrap(drawable8);
                    Drawable drawableMutate = drawable8.mutate();
                    Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                    if (z) {
                        DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
                    } else {
                        DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060187));
                    }
                    stateListDrawable2.addState(new int[]{-16842910, android.R.attr.state_selected}, drawableMutate);
                }
                if (z) {
                    Context context6 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                    drawable2 = C12ZW.LIZJ(context6, R.drawable.__res_0x7f084acc);
                } else {
                    drawable2 = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f084acc);
                }
                stateListDrawable2.addState(new int[]{android.R.attr.state_enabled, -16842913}, drawable2);
                if (z) {
                    Context context7 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                    drawable3 = C12ZW.LIZJ(context7, R.drawable.__res_0x7f084aca);
                } else {
                    drawable3 = getContext().getResources().getDrawable(R.drawable.__res_0x7f084aca);
                }
                stateListDrawable2.addState(new int[]{android.R.attr.state_enabled, android.R.attr.state_selected}, drawable3);
                authScopeStateDr.setImageDrawable(stateListDrawable2);
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20605215dH(Context context, int i) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        AuthViewMode authViewMode = AuthViewMode.MODE_ORIGIN;
        this.b = authViewMode;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 426));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 428));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 427));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 429));
        ViewGroup.inflate(context, R.layout.__res_0x7f0d2729, this);
        setMode(authViewMode);
    }
}
