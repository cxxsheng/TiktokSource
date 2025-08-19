package com.bytedance.android.live.broadcast.bgbroadcast.game.window.msgwindow;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.livesdk.chatroom.widget.LiveMessageRecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class GameMsgRecyclerView extends LiveMessageRecyclerView {
    public static final /* synthetic */ int p = 0;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public float f5594m;
    public float n;
    public boolean o;

    public GameMsgRecyclerView() {
        throw null;
    }

    public final float getInitX() {
        return this.f5594m;
    }

    public final float getInitY() {
        return this.n;
    }

    public final int getMaxHeight() {
        return this.l;
    }

    public final void setInitX(float f) {
        this.f5594m = f;
    }

    public final void setInitY(float f) {
        this.n = f;
    }

    public final void setIntercept(boolean z) {
        this.o = z;
    }

    public final void setMaxHeight(int i) {
        this.l = i;
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.LiveMessageRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.wi.msg21.GameMsgRecyclerView", "com_bytedance_android_live_broadcast_bgbroadcast_game_window_msgwindow_GameMsgRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0050  */
    @Override // com.bytedance.android.livesdk.chatroom.widget.LiveMessageRecyclerView, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            android.view.ViewParent r0 = r6.getParent()
            if (r0 == 0) goto L6a
            android.view.ViewParent r4 = r0.getParent()
        Lf:
            int r1 = r7.getAction()
            r3 = 0
            r5 = 1
            if (r1 == 0) goto L56
            if (r1 == r5) goto L50
            r0 = 2
            if (r1 == r0) goto L24
            r0 = 3
            if (r1 == r0) goto L50
        L1f:
            boolean r0 = super.dispatchTouchEvent(r7)
            return r0
        L24:
            float r1 = r7.getX()
            float r0 = r6.f5594m
            float r1 = r1 - r0
            float r2 = java.lang.Math.abs(r1)
            float r1 = r7.getY()
            float r0 = r6.n
            float r1 = r1 - r0
            float r0 = java.lang.Math.abs(r1)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L48
            boolean r0 = r6.o
            if (r0 != 0) goto L48
            if (r4 == 0) goto L1f
            r4.requestDisallowInterceptTouchEvent(r3)
            goto L1f
        L48:
            if (r4 == 0) goto L4d
            r4.requestDisallowInterceptTouchEvent(r5)
        L4d:
            r6.o = r5
            goto L1f
        L50:
            if (r4 == 0) goto L1f
            r4.requestDisallowInterceptTouchEvent(r3)
            goto L1f
        L56:
            float r0 = r7.getX()
            r6.f5594m = r0
            float r0 = r7.getY()
            r6.n = r0
            r6.o = r3
            if (r4 == 0) goto L1f
            r4.requestDisallowInterceptTouchEvent(r5)
            goto L1f
        L6a:
            r4 = 0
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.bgbroadcast.game.window.msgwindow.GameMsgRecyclerView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameMsgRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.l;
        if (i3 > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
    }

    /* loaded from: classes25.dex */
    public static final class Companion {
        /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static void LIZ(android.widget.TextView r5, android.text.Spannable r6, com.bytedance.android.live.base.model.message.IBaseLiveMessage r7) {
            /*
                java.lang.String r0 = "textView"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                java.lang.String r0 = "spannable"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                java.lang.String r0 = "message"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                r5.setText(r6)
                boolean r0 = r7 instanceof com.bytedance.android.live.base.model.message.IRoomMessage
                if (r0 == 0) goto L32
                r1 = r7
                com.bytedance.android.live.base.model.message.IRoomMessage r1 = (com.bytedance.android.live.base.model.message.IRoomMessage) r1
                boolean r0 = r1.isGiftTypeMessage()
                if (r0 == 0) goto L32
                X.09Vi r0 = r1.getRoomMessageExtra()
                if (r0 == 0) goto L31
                com.bytedance.android.livesdk.message.model.RoomMessageExtra r0 = (com.bytedance.android.livesdk.message.model.RoomMessageExtra) r0
                X.09sk r0 = r0.b
                if (r0 == 0) goto L31
                com.bytedance.android.live.base.model.ImageModel r0 = r0.LJII()
                if (r0 != 0) goto L4f
            L31:
                return
            L32:
                boolean r0 = r7 instanceof com.bytedance.android.livesdk.message.model.GiftMessage
                if (r0 == 0) goto L91
                com.bytedance.android.livesdk.message.model.GiftMessage r7 = (com.bytedance.android.livesdk.message.model.GiftMessage) r7
                int r1 = r7.getClientGiftSource()
                r0 = 1
                if (r1 != r0) goto L7e
                com.bytedance.android.livesdk.gift.model.Gift r0 = r7.getGift()
                if (r0 == 0) goto L7e
                com.bytedance.android.livesdk.gift.model.Gift r0 = r7.getGift()
            L49:
                if (r0 == 0) goto L9c
                com.bytedance.android.live.api.IImageModel r0 = r0.getImage()
            L4f:
                io.reactivex.Observable r1 = com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils.LJIIJ(r0)
                X.0sbg r0 = com.bytedance.android.live.core.utils.rxutils.RxUtil.LIZ
                X.0aal r0 = new X.0aal
                r0.<init>()
                io.reactivex.Observable r4 = r1.compose(r0)
                kotlin.jvm.internal.ALambdaS493S0200000_20 r1 = new kotlin.jvm.internal.ALambdaS493S0200000_20
                r0 = 2
                r1.<init>(r6, r5, r0)
                Y.AConsumerS117S0100000_30 r3 = new Y.AConsumerS117S0100000_30
                r0 = 64
                r3.<init>(r1, r0)
                r0 = 14
                kotlin.jvm.internal.AFLambdaS358S0000000_6 r2 = kotlin.jvm.internal.AFLambdaS358S0000000_6.get$arr$(r0)
                kotlin.jvm.internal.AFLambdaS358S0000000_6 r2 = (kotlin.jvm.internal.AFLambdaS358S0000000_6) r2
                Y.AConsumerS117S0100000_30 r1 = new Y.AConsumerS117S0100000_30
                r0 = 64
                r1.<init>(r2, r0)
                r4.subscribe(r3, r1)
                return
            L7e:
                java.lang.Class<com.bytedance.android.live.core.gift.IGiftCoreService> r0 = com.bytedance.android.live.core.gift.IGiftCoreService.class
                com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
                com.bytedance.android.live.core.gift.IGiftCoreService r2 = (com.bytedance.android.live.core.gift.IGiftCoreService) r2
                if (r2 == 0) goto L9c
                long r0 = r7.getGiftId()
                com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol r0 = r2.findLiteGiftById(r0)
                goto L49
            L91:
                boolean r0 = r7 instanceof com.bytedance.android.live.base.model.message.IGiftGroupMessage
                if (r0 == 0) goto L9c
                com.bytedance.android.live.base.model.message.IGiftGroupMessage r7 = (com.bytedance.android.live.base.model.message.IGiftGroupMessage) r7
                com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol r0 = r7.getRealGift()
                goto L49
            L9c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.bgbroadcast.game.window.msgwindow.GameMsgRecyclerView.Companion.LIZ(android.widget.TextView, android.text.Spannable, com.bytedance.android.live.base.model.message.IBaseLiveMessage):void");
        }
    }
}
