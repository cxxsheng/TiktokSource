package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import X.C0XNL;
import X.C1641050shI;
import X.C1646450sq0;
import X.C1646760sqV;
import X.C1646770sqW;
import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LiveGiftViewPagerContainer extends FrameLayout {
    public int a;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LIZ();
    }

    public final void LIZ() {
        if (C1646770sqW.LIZIZ() && C1646770sqW.LIZ() >= 1 && this.a <= 0 && !C1646760sqV.LIZLLL()) {
            this.a = (int) (C1641050shI.LIZ(110) * C1646770sqW.LIZ());
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height += this.a;
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        ViewGroup.LayoutParams layoutParams;
        super.onConfigurationChanged(configuration);
        if (FoldScreenUtils.LJFF() && C1646450sq0.LJIILL().LIZIZ()) {
            if (FoldScreenUtils.LIZ() == 0) {
                LIZ();
            } else {
                if (this.a <= 0 || C1646760sqV.LIZLLL() || (layoutParams = getLayoutParams()) == null) {
                    return;
                }
                layoutParams.height -= this.a;
                this.a = 0;
            }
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v2.v.LiveGiftViewPagerContainer", "com_bytedance_android_livesdk_gift_platform_business_dialog_v2_view_LiveGiftViewPagerContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveGiftViewPagerContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
