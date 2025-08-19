package com.bytedance.android.livesdk.chatroom.end.relax;

import X.C0B26;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.event.LynxCustomEvent;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class TabLiveGuide extends UIGroup<FrameLayout> {
    public Context context;
    public Integer currentPosition;
    public boolean hasCreateView;
    public Long roomId;
    public C0B26 tabLiveView;
    public FrameLayout wrapperLayout;

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        C0B26 c0b26 = this.tabLiveView;
        if (c0b26 != null) {
            c0b26.LJIIL();
        }
    }

    public final void clickToXTabEvent() {
        LynxCustomEvent lynxCustomEvent = new LynxCustomEvent(getSign(), "clickToXTab");
        if (getLynxContext() != null) {
            getLynxContext().getEventEmitter().sendCustomEvent(lynxCustomEvent);
        }
    }

    public final void hideTabLiveEvent() {
        LynxCustomEvent lynxCustomEvent = new LynxCustomEvent(getSign(), "hideTabLive");
        lynxCustomEvent.addDetail("hideTabLive", Boolean.TRUE);
        if (getLynxContext() != null) {
            getLynxContext().getEventEmitter().sendCustomEvent(lynxCustomEvent);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0077 A[PHI: r12
      0x0077: PHI (r12v3 java.lang.String) = (r12v0 java.lang.String), (r12v5 java.lang.String) binds: [B:28:0x0075, B:26:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0087 A[PHI: r12
      0x0087: PHI (r12v1 java.lang.String) = (r12v0 java.lang.String), (r12v3 java.lang.String), (r12v3 java.lang.String) binds: [B:28:0x0075, B:30:0x007b, B:32:0x0085] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onPropsUpdated() {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.end.relax.TabLiveGuide.onPropsUpdated():void");
    }

    @LynxProp(name = "currentPosition")
    public final void setCurrentPosition(int i) {
        this.currentPosition = Integer.valueOf(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabLiveGuide(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void removeView(LynxBaseUI lynxBaseUI) {
        super.removeView(lynxBaseUI);
        C0B26 c0b26 = this.tabLiveView;
        if (c0b26 != null) {
            c0b26.LJIIL();
        }
    }

    @LynxProp(name = "roomId")
    public final void setRoomId(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.roomId = Long.valueOf(Long.parseLong(roomId));
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public FrameLayout createView(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context, this) { // from class: X.040I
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
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.end.relax.TabLiveGuideWrapperLayout", "com_bytedance_android_livesdk_chatroom_end_relax_TabLiveGuideWrapperLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.widget.FrameLayout, android.view.View
            public final void onMeasure(int i, int i2) {
                super.onMeasure(i, i2);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(this, "tabLiveGuide");
            }
        };
        this.wrapperLayout = frameLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        this.context = context;
        FrameLayout frameLayout2 = this.wrapperLayout;
        Intrinsics.checkNotNull(frameLayout2, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.end.relax.TabLiveGuideWrapperLayout");
        return frameLayout2;
    }

    @LynxUIMethod
    public final void endLiveHide(ReadableMap readableMap, Callback callback) {
        C0B26 c0b26 = this.tabLiveView;
        if (c0b26 != null) {
            c0b26.LJIIJJI();
        }
        if (callback != null) {
            callback.invoke(0);
        }
    }
}
