package com.bytedance.android.live.liveinteract.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextSwitcher;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class MarqueeTextSwitcher extends TextSwitcher {
    @Override // android.widget.TextSwitcher
    public void setCurrentText(CharSequence charSequence) {
        MarqueeTextView marqueeTextView;
        super.setCurrentText(charSequence);
        View currentView = getCurrentView();
        if ((currentView instanceof MarqueeTextView) && (marqueeTextView = (MarqueeTextView) currentView) != null) {
            marqueeTextView.setOriginText(charSequence);
        }
    }

    @Override // android.widget.TextSwitcher
    public void setText(CharSequence charSequence) {
        MarqueeTextView marqueeTextView;
        super.setText(charSequence);
        View currentView = getCurrentView();
        if ((currentView instanceof MarqueeTextView) && (marqueeTextView = (MarqueeTextView) currentView) != null) {
            marqueeTextView.setOriginText(charSequence);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.v.MarqueeTextSwitcher", "com_bytedance_android_live_liveinteract_view_MarqueeTextSwitcher_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarqueeTextSwitcher(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
