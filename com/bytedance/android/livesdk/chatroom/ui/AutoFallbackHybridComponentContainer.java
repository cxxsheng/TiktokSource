package com.bytedance.android.livesdk.chatroom.ui;

import X.C0XNL;
import X.InterfaceC1877207Gt;
import Y.ATListenerS614S0100000_3;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Map;

/* loaded from: classes34.dex */
public class AutoFallbackHybridComponentContainer extends FrameLayout {
    public static final /* synthetic */ int e = 0;
    public String a;
    public Map<String, String> b;
    public HybridCard c;
    public ATListenerS614S0100000_3 d;

    public void setListener(InterfaceC1877207Gt interfaceC1877207Gt) {
    }

    public void setParams(Map<String, String> map) {
        this.b = map;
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
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.ui.AutoFallbackHybridComponentContainer", "com_bytedance_android_livesdk_chatroom_ui_AutoFallbackHybridComponentContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public AutoFallbackHybridComponentContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
