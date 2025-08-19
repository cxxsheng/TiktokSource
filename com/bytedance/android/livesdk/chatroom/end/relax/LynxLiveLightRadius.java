package com.bytedance.android.livesdk.chatroom.end.relax;

import X.C1621630sBy;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.widget.roundcorner.RoundCornerFrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.live.LynxLiveLight;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class LynxLiveLightRadius extends LynxLiveLight {
    public LynxLiveLightRadius(LynxContext lynxContext) {
        super(lynxContext);
    }

    @Override // com.bytedance.ies.xelement.live.LynxLiveLight, com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(final Context context) {
        if (context == null) {
            return null;
        }
        RoundCornerFrameLayout roundCornerFrameLayout = new RoundCornerFrameLayout(context) { // from class: X.0WC7
            public final C0WC8 b;

            @Override // android.view.ViewGroup, android.view.View
            public final void onAttachedToWindow() {
                super.onAttachedToWindow();
                TimonTransmit.android_view_View_post(this, this.b);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 6, 0);
                Intrinsics.checkNotNullParameter(context, "context");
                this.b = C0WC8.a;
            }

            @Override // com.bytedance.android.livesdk.widget.roundcorner.RoundCornerFrameLayout, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.end.relax.LynxLiveLightRadius$CustomFrameLayout", "com_bytedance_android_livesdk_chatroom_end_relax_LynxLiveLightRadius$CustomFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(roundCornerFrameLayout, new ViewGroup.LayoutParams(-1, -1));
        int iLIZIZ = (int) C1621630sBy.LIZIZ(2.0f);
        roundCornerFrameLayout.updateRadius(iLIZIZ, iLIZIZ, iLIZIZ, iLIZIZ);
        return roundCornerFrameLayout;
    }

    @Override // com.bytedance.ies.xelement.live.LynxLiveLight
    public final void play(ReadableMap readableMap, Callback callback) {
        super.play(readableMap, callback);
    }

    @Override // com.bytedance.ies.xelement.live.LynxLiveLight
    public final void stop(ReadableMap readableMap, Callback callback) {
        super.stop(readableMap, callback);
    }
}
