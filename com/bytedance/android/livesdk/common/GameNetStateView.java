package com.bytedance.android.livesdk.common;

import X.C0XNL;
import X.C1621630sBy;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class GameNetStateView extends LinearLayout {
    public final TextView a;
    public final ImageView b;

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
                CatcherTrace.reportThrowable(e, "c.b.a.li.com.GameNetStateView", "com_bytedance_android_livesdk_common_GameNetStateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void updateState(boolean z) {
        if (z) {
            TextView textView = this.a;
            if (textView != null) {
                textView.setText("游戏运行网络现已恢复正常");
            }
            ImageView imageView = this.b;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f0870fc);
                return;
            }
            return;
        }
        TextView textView2 = this.a;
        if (textView2 != null) {
            textView2.setText("游戏运行不稳定，请切换网络试试");
        }
        ImageView imageView2 = this.b;
        if (imageView2 == null) {
            return;
        }
        imageView2.setImageResource(R.drawable.__res_0x7f0870fb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GameNetStateView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        attributeSet = (i2 & 2) != 0 ? null : attributeSet;
        i = (i2 & 4) != 0 ? 0 : i;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, i);
        setOrientation(0);
        setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08642e));
        setPadding(UtilityKotlinExtentionsKt.LJIIJ(8), 0, UtilityKotlinExtentionsKt.LJIIJ(8), 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        layoutParams.gravity = 16;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setGravity(17);
        textView.setTextSize(10.0f);
        textView.setTextColor(C1621630sBy.LJ(R.color.white));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(C1621630sBy.LIZJ(16.0f), C1621630sBy.LIZJ(16.0f));
        layoutParams2.gravity = 16;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
        imageView.setImageResource(R.drawable.__res_0x7f0870fc);
        addView(imageView);
        addView(textView);
    }
}
