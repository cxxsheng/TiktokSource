package com.bytedance.android.live.liveinteract.common.ui;

import X.C0XNL;
import X.C1752906my;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes12.dex */
public class CustomOnlineFriendsCircleContainer extends RelativeLayout {
    public int a;
    public int b;
    public int c;
    public int d;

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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.com.ui.CustomOnlineFriendsCircleContainer", "com_bytedance_android_live_liveinteract_common_ui_CustomOnlineFriendsCircleContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public CustomOnlineFriendsCircleContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.b = (int) C1752906my.LIZ(getContext(), 18.0f);
        this.a = (int) C1752906my.LIZ(getContext(), 4.0f);
        this.c = (int) C1752906my.LIZ(getContext(), 12.0f);
        this.d = (int) C1752906my.LIZ(getContext(), 3.0f);
    }
}
