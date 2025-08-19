package com.bytedance.android.livesdk.chatroom.ui;

import X.C04YG;
import X.C15836061v;
import X.C1621630sBy;
import X.InterfaceC1162204Zt;
import Y.AObjectS78S0200000_22;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.CameraTransitionViewHolder;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class CameraTransitionViewHolder {
    public final View LIZ;
    public final View LIZIZ;
    public final LiveDoubleColorBallAnimationView LIZJ;
    public final DataCenter LIZLLL;
    public boolean LJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State BLACK;
        public static final State FADE_IN;
        public static final State FADE_OUT;
        public static final State IDLE;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("IDLE", 0);
            IDLE = state;
            State state2 = new State("FADE_IN", 1);
            FADE_IN = state2;
            State state3 = new State("BLACK", 2);
            BLACK = state3;
            State state4 = new State("FADE_OUT", 3);
            FADE_OUT = state4;
            State[] stateArr = {state, state2, state3, state4};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }

    public final void LIZIZ() {
        View view = this.LIZIZ;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIJI(view);
        }
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = this.LIZJ;
        if (liveDoubleColorBallAnimationView != null) {
            UtilityKotlinExtentionsKt.LJIJI(liveDoubleColorBallAnimationView);
        }
        View view2 = this.LIZ;
        if (view2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(view2);
        }
        State state = State.IDLE;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.bytedance.android.livesdk.chatroom.ui.VideoViewParams r7) {
        /*
            r6 = this;
            android.view.View r0 = r6.LIZ
            r5 = 0
            if (r0 == 0) goto L7d
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
        L9:
            boolean r0 = r1 instanceof android.widget.FrameLayout.LayoutParams
            if (r0 == 0) goto L7b
            android.widget.FrameLayout$LayoutParams r1 = (android.widget.FrameLayout.LayoutParams) r1
            if (r1 == 0) goto L6a
            int r0 = r7.a
            r1.width = r0
            int r0 = r7.b
            r1.height = r0
            int r0 = r7.c
            r1.topMargin = r0
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r6.LIZLLL
            r4 = 1
            r3 = 0
            if (r2 == 0) goto L2a
            r0 = 1
            boolean r0 = com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt.isMiddlewarePortrait(r2, r0)
            if (r0 != 0) goto L76
        L2a:
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r6.LIZLLL
            if (r0 == 0) goto L74
            boolean r2 = com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt.isMiddlewareAnchor(r0, r3)
        L32:
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r6.LIZLLL
            if (r0 == 0) goto L72
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt.middlewareRoom(r0)
        L3a:
            boolean r0 = com.bytedance.android.livesdk.utils.landscape.LandscapePublicScreenUtils.isSpiltMode(r2, r0)
            if (r0 == 0) goto L76
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r6.LIZLLL
            if (r0 == 0) goto L48
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r5 = com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt.middlewareRoom(r0)
        L48:
            boolean r0 = com.bytedance.android.livesdk.utils.landscape.LandscapePublicScreenUtils.isEnableLandscapeChat(r5)
            if (r0 == 0) goto L76
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Boolean> r0 = X.InterfaceC1584170rDY.LJI
            java.lang.Object r0 = r0.LIZ()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L76
            r0 = 8388629(0x800015, float:1.1754973E-38)
            r1.gravity = r0
            r0 = 1128792064(0x43480000, float:200.0)
            float r0 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIIIZ(r0)
            int r0 = (int) r0
            r1.rightMargin = r0
        L6a:
            android.view.View r0 = r6.LIZ
            if (r0 == 0) goto L71
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r1)
        L71:
            return
        L72:
            r0 = r5
            goto L3a
        L74:
            r2 = 0
            goto L32
        L76:
            r1.gravity = r4
            r1.rightMargin = r3
            goto L6a
        L7b:
            r1 = r5
            goto L6a
        L7d:
            r1 = r5
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.CameraTransitionViewHolder.LIZJ(com.bytedance.android.livesdk.chatroom.ui.VideoViewParams):void");
    }

    public CameraTransitionViewHolder(View transitionView, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(transitionView, "transitionView");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        State state = State.IDLE;
        this.LIZ = transitionView;
        this.LIZLLL = dataCenter;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(transitionView, R.id.mtc);
        this.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = (LiveDoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(transitionView, R.id.loading_view);
        this.LIZJ = liveDoubleColorBallAnimationView;
        LiveAccessibilityHelper.LIZ(transitionView, C1621630sBy.LJJIII(R.string.__res_0x7f11a5ba));
        new C15836061v(dataCenter).a.observe(dataCenter.lifecycleOwner, new AObjectS78S0200000_22(dataCenter, this, 3));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        if (liveDoubleColorBallAnimationView != null) {
            UtilityKotlinExtentionsKt.LJIJI(liveDoubleColorBallAnimationView);
        }
    }

    public final void LIZ(VideoViewParams transitionViewParams, boolean z, boolean z2, final Function0<Unit> switchStream) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtTm1;
        Intrinsics.checkNotNullParameter(transitionViewParams, "transitionViewParams");
        Intrinsics.checkNotNullParameter(switchStream, "switchStream");
        final View view = this.LIZ;
        if (view == null) {
            return;
        }
        this.LJ = z;
        view.animate().cancel();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.LIZLLL, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtTm1 = roomContextLIZLLL.Tm1()) != null) {
            interfaceC1162204ZtTm1.setValue(Boolean.TRUE);
        }
        view.animate().cancel();
        LIZJ(transitionViewParams);
        UtilityKotlinExtentionsKt.LJIL(view);
        if (z2) {
            view.animate().alpha(1.0f).setDuration(150L).withStartAction(new Runnable() { // from class: X.0ZLg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CameraTransitionViewHolder cameraTransitionViewHolder = this.a;
                    View view2 = cameraTransitionViewHolder.LIZIZ;
                    if (view2 != null) {
                        UtilityKotlinExtentionsKt.LJIL(view2);
                    }
                    LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = cameraTransitionViewHolder.LIZJ;
                    if (liveDoubleColorBallAnimationView != null) {
                        UtilityKotlinExtentionsKt.LJIL(liveDoubleColorBallAnimationView);
                    }
                    view.setAlpha(0.0f);
                    CameraTransitionViewHolder cameraTransitionViewHolder2 = this.a;
                    CameraTransitionViewHolder.State state = CameraTransitionViewHolder.State.IDLE;
                    cameraTransitionViewHolder2.getClass();
                    switchStream.invoke();
                }
            }).withEndAction(new Runnable() { // from class: X.0UVq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CameraTransitionViewHolder cameraTransitionViewHolder = this.a;
                    CameraTransitionViewHolder.State state = CameraTransitionViewHolder.State.IDLE;
                    cameraTransitionViewHolder.getClass();
                }
            }).start();
            return;
        }
        UtilityKotlinExtentionsKt.LJIL(view);
        View view2 = this.LIZIZ;
        if (view2 != null) {
            UtilityKotlinExtentionsKt.LJIL(view2);
        }
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = this.LIZJ;
        if (liveDoubleColorBallAnimationView != null) {
            UtilityKotlinExtentionsKt.LJIL(liveDoubleColorBallAnimationView);
        }
        view.setAlpha(1.0f);
        State state = State.IDLE;
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0JZh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                switchStream.invoke();
            }
        });
    }
}
