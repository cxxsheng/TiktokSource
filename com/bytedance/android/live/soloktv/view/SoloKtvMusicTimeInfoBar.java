package com.bytedance.android.live.soloktv.view;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SoloKtvMusicTimeInfoBar extends LinearLayout {
    public final Lazy a;
    public final Lazy b;
    public final boolean c;

    public final TextView getMTvCountDown() {
        return (TextView) this.b.getValue();
    }

    public final TextView getMTvDuration() {
        return (TextView) this.a.getValue();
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.sol.v.SoloKtvMusicTimeInfoBar", "com_bytedance_android_live_soloktv_view_SoloKtvMusicTimeInfoBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SoloKtvMusicTimeInfoBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS526S0200000_1(context, this, 6));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS526S0200000_1(context, this, 5));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040dcb});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.c = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        setOrientation(0);
        addView(getMTvCountDown());
        View view = new View(context);
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#96ffffff"));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(UtilityKotlinExtentionsKt.LJIIJ(1), UtilityKotlinExtentionsKt.LJIIJ(12));
        layoutParams.leftMargin = UtilityKotlinExtentionsKt.LJIIJ(3);
        layoutParams.rightMargin = UtilityKotlinExtentionsKt.LJIIJ(3);
        layoutParams.topMargin = UtilityKotlinExtentionsKt.LJIIJ(3);
        layoutParams.bottomMargin = UtilityKotlinExtentionsKt.LJIIJ(3);
        layoutParams.gravity = 16;
        addView(view, layoutParams);
        addView(getMTvDuration());
    }
}
