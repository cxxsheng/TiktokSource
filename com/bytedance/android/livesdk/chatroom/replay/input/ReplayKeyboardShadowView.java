package com.bytedance.android.livesdk.chatroom.replay.input;

import X.C0XNL;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes34.dex */
public class ReplayKeyboardShadowView extends View {
    public Activity a;
    public boolean b;
    public boolean c;
    public int d;
    public final boolean e;
    public boolean f;
    public boolean g;

    public void setIsAnchor(boolean z) {
        this.g = z;
    }

    public void setIsPortrait(boolean z) {
        this.f = z;
    }

    public void setShowStatusBar(boolean z) {
        this.c = z;
    }

    public void setActivity(Activity activity) {
        this.a = activity;
        this.b = DigHoleScreenUtil.LIZIZ(activity, this.f, this.g);
        this.d = UIUtils.getStatusBarHeight(activity);
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.e) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (this.a != null) {
            if (this.c || this.b) {
                motionEvent.offsetLocation(0.0f, this.d);
            }
            if (this.a.getWindow() != null) {
                return super.dispatchTouchEvent(motionEvent);
            }
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.inp.ReplayKeyboardShadowView", "com_bytedance_android_livesdk_chatroom_replay_input_ReplayKeyboardShadowView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ReplayKeyboardShadowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = true;
    }
}
