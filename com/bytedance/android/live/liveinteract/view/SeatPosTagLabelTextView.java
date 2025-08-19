package com.bytedance.android.live.liveinteract.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class SeatPosTagLabelTextView extends AppCompatTextView {
    public SeatPosTagLabelTextView() {
        throw null;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.v.SeatPosTagLabelTextView", "com_bytedance_android_live_liveinteract_view_SeatPosTagLabelTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeatPosTagLabelTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void LJIJJ(SeatPosTagLabelTextView seatPosTagLabelTextView, int i, LinkPlayerInfo linkPlayerInfo) {
        if (LJJ(seatPosTagLabelTextView, linkPlayerInfo, null)) {
            seatPosTagLabelTextView.setVisibility(8);
        } else {
            seatPosTagLabelTextView.setVisibility(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJJ(com.bytedance.android.live.liveinteract.view.SeatPosTagLabelTextView r6, com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r7, com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene r8) {
        /*
            r6.getClass()
            r2 = 1
            if (r7 == 0) goto Lbb
            com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo r0 = r7.getMicPosTagInfo()
            if (r0 == 0) goto Lbb
            long r5 = r0.getTagType()
            r3 = 3
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 != 0) goto Lbb
            r4 = 1
        L17:
            X.0rPs r0 = X.C309360Bxj.LJIIJ()
            X.04Zt r0 = r0.getRoom()
            r3 = 0
            if (r0 == 0) goto Lb8
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            if (r0 == 0) goto Lb8
            java.lang.String r1 = r0.getOwnerUserIdString()
        L2e:
            if (r7 == 0) goto L3a
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r7.getUser()
            if (r0 == 0) goto L3a
            java.lang.String r3 = r0.getIdString()
        L3a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r0 == 0) goto Lb6
            if (r7 == 0) goto Lb6
            boolean r0 = r7.isEnlarged()
            if (r0 == r2) goto Lb6
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            if (r0 == 0) goto L98
            com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter r0 = r0.getLinkUserInfoCenter()
            if (r0 == 0) goto L98
            java.util.List r0 = r0.getOnlineUserList()
            if (r0 == 0) goto L98
            java.util.Iterator r1 = r0.iterator()
        L62:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L98
            java.lang.Object r0 = r1.next()
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = (com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge) r0
            boolean r0 = r0.isEnlarged()
            if (r0 == 0) goto L62
        L74:
            r1 = 1
        L75:
            com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene r0 = com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene.AUDIO_LINK
            if (r8 == r0) goto L8f
            com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene r0 = com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene.AUDIO_LINK_ANCHOR
            if (r8 == r0) goto L8f
            com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene r0 = com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene.AUDIO_LINK_LARGE
            if (r8 == r0) goto L8f
            com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene r0 = com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene.AUDIO_LINK_C_POSITION
            if (r8 == r0) goto L8f
            com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene r0 = com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene.AUDIO_LINK_C_POSITION_V2
            if (r8 == r0) goto L8f
            if (r4 != 0) goto L8e
        L8b:
            if (r1 != 0) goto L8e
        L8d:
            r2 = 0
        L8e:
            return r2
        L8f:
            if (r4 == 0) goto L8b
            boolean r0 = X.C0Q6W.LJJJJJ()
            if (r0 == 0) goto L8e
            goto L8d
        L98:
            X.0Bxd r0 = X.C300510BjS.d
            r0.getClass()
            X.0BjS r0 = X.C309300Bxd.LIZLLL()
            if (r0 == 0) goto Lb6
            X.04Zt r0 = r0.al1()
            if (r0 == 0) goto Lb6
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != r2) goto Lb6
            goto L74
        Lb6:
            r1 = 0
            goto L75
        Lb8:
            r1 = r3
            goto L2e
        Lbb:
            r4 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.view.SeatPosTagLabelTextView.LJJ(com.bytedance.android.live.liveinteract.view.SeatPosTagLabelTextView, com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge, com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x015d, code lost:
    
        if (r10 == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0171, code lost:
    
        if (r3 < 12) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if ((!X.C308510BwM.LJI(null)) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00e8, code lost:
    
        if (r1.getInviteUsersString().isEmpty() != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(int r12, com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r13, com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene r14, java.lang.Boolean r15) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.view.SeatPosTagLabelTextView.LJIJJLI(int, com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge, com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene, java.lang.Boolean):void");
    }
}
