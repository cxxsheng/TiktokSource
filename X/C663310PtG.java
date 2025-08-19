package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.SeatAnimationView;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.voicechat.view.VoiceChatRoomAnchorView;
import com.bytedance.android.livesdk.common.AnchorPauseTipsView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0PtG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C663310PtG extends AbstractC663290PtE<C664550PvG> {
    public C664550PvG d;
    public VoiceChatRoomAnchorView e;
    public AnchorPauseTipsView f;

    @Override // X.AbstractC663290PtE
    public final int LJIILIIL() {
        return R.layout.__res_0x7f0d3e05;
    }

    @Override // X.AbstractC663290PtE
    public final String LJIILL() {
        return "MultiLinkRadioMainSeatLayer";
    }

    @Override // X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void onDetach() {
        super.onDetach();
        this.d = null;
        LJIJI(true);
    }

    @Override // X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZ(context);
        this.e = (VoiceChatRoomAnchorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.a93);
        this.f = (AnchorPauseTipsView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.a94);
        VoiceChatRoomAnchorView voiceChatRoomAnchorView = this.e;
        if (voiceChatRoomAnchorView != null) {
            TimonTransmit.android_view_View_post(voiceChatRoomAnchorView, new Runnable() { // from class: X.0Pt0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int measuredWidth;
                    int measuredHeight;
                    List<Integer> list;
                    boolean zBooleanValue;
                    SeatAnimationView seatAnimView;
                    C0CCE value;
                    C0CCE value2;
                    C0C5M c0c5mLJJIII;
                    SeatAnimationView seatAnimView2;
                    VoiceChatRoomAnchorView voiceChatRoomAnchorView2 = this.a.e;
                    boolean z = false;
                    if (voiceChatRoomAnchorView2 != null) {
                        measuredWidth = voiceChatRoomAnchorView2.getMeasuredWidth();
                    } else {
                        measuredWidth = 0;
                    }
                    VoiceChatRoomAnchorView voiceChatRoomAnchorView3 = this.a.e;
                    if (voiceChatRoomAnchorView3 != null) {
                        measuredHeight = voiceChatRoomAnchorView3.getMeasuredHeight();
                    } else {
                        measuredHeight = 0;
                    }
                    VoiceChatRoomAnchorView voiceChatRoomAnchorView4 = this.a.e;
                    if (voiceChatRoomAnchorView4 != null && (seatAnimView2 = voiceChatRoomAnchorView4.getSeatAnimView()) != null) {
                        seatAnimView2.o = measuredWidth;
                        seatAnimView2.p = measuredHeight;
                        SeatAnimationView.LJFF(measuredWidth, measuredHeight, seatAnimView2.e);
                    }
                    InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
                    if (interfaceC1702406epLLIIZ != null && (value2 = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value2.LJJIII()) != null) {
                        list = c0c5mLJJIII.LIZIZ;
                    } else {
                        list = null;
                    }
                    InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ2 = C309360Bxj.LJFF().LLIIZ();
                    if (interfaceC1702406epLLIIZ2 != null && (value = interfaceC1702406epLLIIZ2.getValue()) != null) {
                        value.LJJIII();
                    }
                    Boolean boolIsAnchor = C309360Bxj.LJIIJ().isAnchor();
                    if (boolIsAnchor != null) {
                        zBooleanValue = boolIsAnchor.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    if (this.a.LJIIZILJ() == MicSeatScene.AUDIO_LINK_LARGE) {
                        z = true;
                    }
                    VoiceChatRoomAnchorView voiceChatRoomAnchorView5 = this.a.e;
                    if (voiceChatRoomAnchorView5 != null && (seatAnimView = voiceChatRoomAnchorView5.getSeatAnimView()) != null) {
                        seatAnimView.LIZIZ(C309430Bxq.LJ(), this.a.LJIIZILJ(), z, zBooleanValue, list, measuredWidth, measuredHeight);
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJI(boolean r8) {
        /*
            r7 = this;
            X.0PvG r0 = r7.d
            if (r0 == 0) goto L7b
            X.0CI6 r0 = r0.LJIIJ
            if (r0 == 0) goto L7b
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r5 = r0.LIZ
            if (r5 == 0) goto L7b
            int r0 = r5.getSilenceStatus()
            r3 = 1
            r2 = 0
            if (r0 == 0) goto Ld3
            r6 = 1
        L15:
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r5.getUser()
            r4 = 0
            if (r0 == 0) goto Ld0
            java.lang.String r1 = r0.getIdString()
        L20:
            X.0rPs r0 = X.C309360Bxj.LJIIJ()
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto Lcd
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            if (r0 == 0) goto Lcd
            java.lang.String r0 = r0.getOwnerUserIdString()
        L36:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            boolean r0 = X.C309430Bxq.LJJI()
            if (r0 != 0) goto L51
            X.0CBs r0 = com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService.Companion
            r0.getClass()
            com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService r0 = X.C313810CBs.LIZ()
            if (r0 == 0) goto La6
            boolean r0 = r0.isEngineOn()
            if (r0 != r3) goto La6
        L51:
            boolean r0 = r5.isSelfBackground()
            if (r0 != 0) goto L9c
            com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.base.LayerBackgroundStatus r0 = com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.base.LayerBackgroundStatus.Audio
        L59:
            int[] r1 = X.C663320PtH.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            if (r1 == r3) goto L7c
            r0 = 2
            if (r1 != r0) goto L7b
            com.bytedance.android.live.liveinteract.voicechat.view.VoiceChatRoomAnchorView r0 = r7.e
            if (r0 == 0) goto L6d
            r0.LJ(r2)
        L6d:
            com.bytedance.android.live.liveinteract.voicechat.view.VoiceChatRoomAnchorView r0 = r7.e
            if (r0 == 0) goto L74
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIJI(r0)
        L74:
            com.bytedance.android.livesdk.common.AnchorPauseTipsView r0 = r7.f
            if (r0 == 0) goto L7b
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIL(r0)
        L7b:
            return
        L7c:
            com.bytedance.android.live.liveinteract.voicechat.view.VoiceChatRoomAnchorView r2 = r7.e
            if (r2 == 0) goto L94
            android.view.ViewParent r1 = r2.getParent()
            boolean r0 = r1 instanceof android.widget.FrameLayout
            if (r0 == 0) goto L94
            android.widget.FrameLayout r1 = (android.widget.FrameLayout) r1
            if (r1 == 0) goto L94
            X.0PtI r0 = new X.0PtI
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
        L94:
            com.bytedance.android.livesdk.common.AnchorPauseTipsView r0 = r7.f
            if (r0 == 0) goto L7b
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIJI(r0)
            return
        L9c:
            if (r6 != 0) goto La3
            if (r1 != 0) goto La3
            com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.base.LayerBackgroundStatus r0 = com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.base.LayerBackgroundStatus.Audio
            goto L59
        La3:
            com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.base.LayerBackgroundStatus r0 = com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.base.LayerBackgroundStatus.Leave
            goto L59
        La6:
            if (r8 == 0) goto Lca
            int r0 = r5.getSilenceStatus()
            if (r0 == 0) goto Lc5
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r5.getUser()
            if (r0 == 0) goto Lb8
            java.lang.String r4 = r0.getIdString()
        Lb8:
            java.lang.String r0 = X.C309430Bxq.LJJJJZI()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 != 0) goto Lc5
        Lc2:
            com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.base.LayerBackgroundStatus r0 = com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.base.LayerBackgroundStatus.Leave
            goto L59
        Lc5:
            if (r1 != 0) goto Lc2
            com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.base.LayerBackgroundStatus r0 = com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.base.LayerBackgroundStatus.Audio
            goto L59
        Lca:
            com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.base.LayerBackgroundStatus r0 = com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.base.LayerBackgroundStatus.Audio
            goto L59
        Lcd:
            r0 = r4
            goto L36
        Ld0:
            r1 = r4
            goto L20
        Ld3:
            r6 = 0
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C663310PtG.LJIJI(boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C663310PtG(MicSeatScene scene, InterfaceC664060PuT linkSeatAbilityProvider) {
        super(scene, linkSeatAbilityProvider);
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
    }

    @Override // X.InterfaceC663840Pu7
    public final void LIZIZ(Object obj, int i) {
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        IRoom iRoom;
        C664550PvG itemData = (C664550PvG) obj;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        boolean z = true;
        if (this.d == null && (iRoom = itemData.LJII) != null) {
            VoiceChatRoomAnchorView voiceChatRoomAnchorView = this.e;
            if (voiceChatRoomAnchorView != null) {
                voiceChatRoomAnchorView.LJI(iRoom);
            }
            VoiceChatRoomAnchorView voiceChatRoomAnchorView2 = this.e;
            if (voiceChatRoomAnchorView2 != null) {
                voiceChatRoomAnchorView2.LJ(1);
            }
        }
        this.d = itemData;
        C0CI6 c0ci6 = itemData.LJIIJ;
        if (c0ci6 == null || (iLinkPlayerInfoBridge = c0ci6.LIZ) == null || !iLinkPlayerInfoBridge.isBackground()) {
            z = false;
        }
        LJIJI(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    @Override // X.InterfaceC663840Pu7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(java.lang.Object r4, int r5, android.os.Bundle r6) {
        /*
            r3 = this;
            X.0PvG r4 = (X.C664550PvG) r4
            java.lang.String r0 = "itemData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "payload"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r3.d = r4
            java.util.Set r0 = r6.keySet()
            java.util.Iterator r2 = r0.iterator()
        L16:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L41
            java.lang.Object r1 = r2.next()
            java.lang.String r0 = "payload_key_background_status_update"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L16
            X.0PvG r0 = r3.d
            if (r0 == 0) goto L3f
            X.0CI6 r0 = r0.LJIIJ
            if (r0 == 0) goto L3f
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r0.LIZ
            if (r0 == 0) goto L3f
            boolean r1 = r0.isBackground()
            r0 = 1
            if (r1 != r0) goto L3f
        L3b:
            r3.LJIJI(r0)
            goto L16
        L3f:
            r0 = 0
            goto L3b
        L41:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C663310PtG.LJIIIZ(java.lang.Object, int, android.os.Bundle):void");
    }
}
