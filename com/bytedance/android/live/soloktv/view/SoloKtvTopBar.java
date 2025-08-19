package com.bytedance.android.live.soloktv.view;

import X.C0XNL;
import X.C653560PdX;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class SoloKtvTopBar extends FrameLayout {
    public View a;
    public TextView b;
    public final int c;
    public int d;

    public final View getBackArrow() {
        return this.a;
    }

    public final int getCOMMON_PADDING() {
        return this.c;
    }

    public final TextView getJumpTips() {
        return this.b;
    }

    public final int getRightMenuTyp() {
        return this.d;
    }

    public final void LIZIZ() {
        int i = this.d;
        if (i != 2) {
            if (i == 3) {
                TextView textView = new TextView(getContext());
                textView.setText(R.string.__res_0x7f11af92);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#e6ffffff"));
                textView.setTextSize(13.0f);
                this.b = textView;
                textView.setBackgroundResource(R.drawable.__res_0x7f0871d3);
                textView.setPadding(UtilityKotlinExtentionsKt.LJIIJ(16), UtilityKotlinExtentionsKt.LJIIJ(4), UtilityKotlinExtentionsKt.LJIIJ(16), UtilityKotlinExtentionsKt.LJIIJ(4));
                textView.setGravity(17);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 8388629;
                ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = UtilityKotlinExtentionsKt.LJIIJ(15);
                addView(textView, layoutParams);
                return;
            }
            return;
        }
        TextView textView2 = new TextView(getContext());
        textView2.setTypeface(Typeface.DEFAULT_BOLD);
        textView2.setText(R.string.__res_0x7f11af97);
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
        textView2.setTextSize(12.0f);
        textView2.setShadowLayer(2.0f, 3.0f, 5.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1f000000"));
        this.b = textView2;
        textView2.setBackgroundResource(R.drawable.__res_0x7f0871c7);
        textView2.setPadding(UtilityKotlinExtentionsKt.LJIIJ(9), (int) UtilityKotlinExtentionsKt.LJIIIZ(3.5f), UtilityKotlinExtentionsKt.LJIIJ(9), (int) UtilityKotlinExtentionsKt.LJIIIZ(3.5f));
        textView2.setGravity(17);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 8388629;
        ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = UtilityKotlinExtentionsKt.LJIIJ(15);
        addView(textView2, layoutParams2);
    }

    public final void setBackArrow(View view) {
        this.a = view;
    }

    public final void setJumpTips(TextView textView) {
        this.b = textView;
    }

    public final void setRightMenuType(int i) {
        this.d = i;
        TextView textView = this.b;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, textView);
        }
        LIZIZ();
    }

    public final void LIZ(Function0<Unit> dialogCancleCallback) {
        Intrinsics.checkNotNullParameter(dialogCancleCallback, "dialogCancleCallback");
        C653560PdX c653560PdX = C653560PdX.LIZ;
        Context context = getContext();
        ALambdaS846S0100000_15 aLambdaS846S0100000_15 = new ALambdaS846S0100000_15(this, 253);
        c653560PdX.getClass();
        C653560PdX.LJIIJJI(context, "开启KTV直播间，和更多人一起唱", "取消", "确定", "to_live", dialogCancleCallback, aLambdaS846S0100000_15);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.sol.v.SoloKtvTopBar", "com_bytedance_android_live_soloktv_view_SoloKtvTopBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SoloKtvTopBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(10);
        this.c = iLJIIJ;
        this.d = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040b05});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.d = typedArrayObtainStyledAttributes.getInt(0, 1);
        typedArrayObtainStyledAttributes.recycle();
        View view = new View(getContext());
        this.a = view;
        view.setPadding(iLJIIJ, iLJIIJ, iLJIIJ, iLJIIJ);
        view.setBackgroundResource(R.drawable.__res_0x7f086e52);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(UtilityKotlinExtentionsKt.LJIIJ(24), UtilityKotlinExtentionsKt.LJIIJ(24));
        layoutParams.gravity = 8388627;
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = UtilityKotlinExtentionsKt.LJIIJ(16);
        addView(view, layoutParams);
        View view2 = this.a;
        if (view2 != null) {
            KtvUtilsKt.LIZ(UtilityKotlinExtentionsKt.LJIIJ(24), view2);
        }
        LIZIZ();
    }
}
