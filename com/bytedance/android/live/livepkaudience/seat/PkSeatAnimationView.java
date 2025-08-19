package com.bytedance.android.live.livepkaudience.seat;

import X.C0XNL;
import X.C316900CNp;
import X.C316910CNq;
import X.InterfaceC663270PtC;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.ui.DynamicEmojiView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PkSeatAnimationView extends FrameLayout {
    public C316910CNq a;
    public View b;
    public DynamicEmojiView c;
    public HSImageView d;

    public final DynamicEmojiView getDynamicEmojiView() {
        return this.c;
    }

    public final HSImageView getEmojiMaskLayer() {
        return this.d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public final SeatAnimTaskState getTaskState() {
        C316910CNq c316910CNq = this.a;
        if (c316910CNq != null) {
            return c316910CNq.LIZ;
        }
        return null;
    }

    public final void setEmojiCallback(InterfaceC663270PtC emojiCallback) {
        Intrinsics.checkNotNullParameter(emojiCallback, "emojiCallback");
        DynamicEmojiView dynamicEmojiView = this.c;
        if (dynamicEmojiView != null) {
            dynamicEmojiView.setEmojiAnimCallback(emojiCallback);
        }
    }

    public final void setTaskChain(C316900CNp taskChain) {
        Intrinsics.checkNotNullParameter(taskChain, "taskChain");
        C316910CNq c316910CNq = this.a;
        if (c316910CNq != null) {
            c316910CNq.LIZIZ = taskChain;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv93.sea388.PkSeatAnimationView", "com_bytedance_android_live_livepkaudience_seat_PkSeatAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PkSeatAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
