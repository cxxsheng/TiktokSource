package com.bytedance.android.livesdk.chatroom.ui;

import X.C0XNL;
import X.C1621630sBy;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes16.dex */
public class DouyinLoadingLayout extends FrameLayout {
    public LiveDoubleColorBallAnimationView a;
    public TextView b;

    public final void LIZIZ() {
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = this.a;
        if (liveDoubleColorBallAnimationView == null) {
            return;
        }
        liveDoubleColorBallAnimationView.startAnimate();
    }

    public final void LIZJ() {
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = this.a;
        if (liveDoubleColorBallAnimationView == null) {
            return;
        }
        liveDoubleColorBallAnimationView.stopAnimate();
    }

    public void setLoadingText(int i) {
        setLoadingText(C1621630sBy.LJJIII(i));
    }

    public DouyinLoadingLayout(Context context) throws Throwable {
        super(context);
        LIZ(context, null);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = this.a;
        if (liveDoubleColorBallAnimationView == null) {
            return;
        }
        liveDoubleColorBallAnimationView.setVisibility(i);
    }

    public void setLoadingText(String str) {
        if (this.b == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.b.setVisibility(8);
        } else {
            this.b.setVisibility(0);
            this.b.setText(str);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.DouyinLoadingLayout", "com_bytedance_android_livesdk_chatroom_ui_DouyinLoadingLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public DouyinLoadingLayout(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        LIZ(context, attributeSet);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.content.Context r18, android.util.AttributeSet r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout.LIZ(android.content.Context, android.util.AttributeSet):void");
    }
}
