package com.bytedance.android.livesdk.feed.ui;

import X.C0XNL;
import X.C1053103xO;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ViewSwitcher;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class NoticeViewSwitcher extends ViewSwitcher {
    public final void setCurrentText(CharSequence charSequence) {
        View currentView = getCurrentView();
        Intrinsics.checkNotNull(currentView, "null cannot be cast to non-null type com.bytedance.android.livesdk.feed.ui.NoticeView");
        ((C1053103xO) currentView).setText(charSequence);
    }

    public final void setText(CharSequence charSequence) {
        View nextView = getNextView();
        Intrinsics.checkNotNull(nextView, "null cannot be cast to non-null type com.bytedance.android.livesdk.feed.ui.NoticeView");
        ((C1053103xO) nextView).setText(charSequence);
        showNext();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.f.ui.NoticeViewSwitcher", "com_bytedance_android_livesdk_feed_ui_NoticeViewSwitcher_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public NoticeViewSwitcher(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setFactory(new ViewSwitcher.ViewFactory() { // from class: X.0BOY
            @Override // android.widget.ViewSwitcher.ViewFactory
            public final View makeView() {
                Context context2 = this.LIZ.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                return new C1053103xO(context2, null, 0);
            }
        });
        setInAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.anim_text_in));
        setOutAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.anim_text_out));
    }

    @Override // android.widget.ViewSwitcher, android.widget.ViewAnimator, android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof C1053103xO) {
            super.addView(view, i, layoutParams);
        } else {
            "NoticeViewSwitcher children must be instances of NoticeView".toString();
            throw new IllegalArgumentException("NoticeViewSwitcher children must be instances of NoticeView");
        }
    }
}
