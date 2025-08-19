package com.bytedance.android.livesdk.chatroom.publicscreen;

import X.AbstractC1586930rI0;
import X.AbstractC1588240rK7;
import X.AnonymousClass0671;
import X.C04Y5;
import X.C1303410jui;
import X.C1586750rHi;
import X.C1586890rHw;
import X.C1586980rI5;
import X.C1586990rI6;
import X.C1587060rID;
import X.C1587530rIy;
import X.C1587540rIz;
import X.C1590890rOO;
import X.C1596190rWw;
import X.C1596210rWy;
import X.InterfaceC1585630rFu;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.PieceType;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_SUFFIX_CAN_SHOW_ALL_MESSAGE;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.publicscreen.VideoSharePublicScreenPlugin;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.api.entity.DisplayTimeRecorder;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.android.livesdk.interactivity.api.entity.PublicScreenRichTextUtilsKt;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.PublicScreenConfig$MessageModelType;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;
import com.bytedance.android.livesdk.message.model.VideoShareMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS14S0000100_6;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes27.dex */
public final class VideoSharePublicScreenPlugin extends AbstractC1588240rK7 implements OnMessageListener {
    public static final /* synthetic */ int c = 0;
    public final RoomContext b;

    @Override // X.AbstractC1588240rK7
    public final void LJIILLIIL() {
    }

    @Override // X.AbstractC1588240rK7
    public final void LJIILL(InterfaceC1585630rFu publicScreenContext) {
        Intrinsics.checkNotNullParameter(publicScreenContext, "publicScreenContext");
        this.b.LJIIL().LIZ(new ALambdaS916S0100000_32(this, 172));
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(final IMessage iMessage) {
        VideoShareMessage videoShareMessage;
        final User user;
        CommonMessageData commonMessageData;
        Text displayText;
        String idStr;
        if ((iMessage instanceof VideoShareMessage) && (user = (videoShareMessage = (VideoShareMessage) iMessage).userInfo) != null && (commonMessageData = videoShareMessage.baseMessage) != null && (displayText = commonMessageData.getDisplayText()) != null) {
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            C1587540rIz c1587540rIzLIZ = C1590890rOO.LIZ();
            C1586990rI6 c1586990rI6 = new C1586990rI6(0);
            AnonymousClass0671.LIZ.getClass();
            C1596210rWy c1596210rWy = C1596210rWy.LIZIZ;
            final C1586890rHw c1586890rHwLIZIZ = C1596210rWy.LIZIZ(displayText, c1587540rIzLIZ);
            C1586980rI5.LIZ(c1586890rHwLIZIZ, c1586990rI6);
            booleanRef.element = c1586990rI6.LIZ;
            for (RenderPiece renderPiece : c1586890rHwLIZIZ.LIZ) {
                if (renderPiece.getType() == PieceType.USER.getPieceType()) {
                    renderPiece.setClickAction(C1586750rHi.a);
                    List<RenderPiece> bindUserBadgePieceList = renderPiece.getBindUserBadgePieceList();
                    if (bindUserBadgePieceList != null) {
                        Iterator<T> it = bindUserBadgePieceList.iterator();
                        while (it.hasNext()) {
                            ((RenderPiece) it.next()).setClickAction(C1586750rHi.a);
                        }
                    }
                }
            }
            if (Intrinsics.areEqual(C04Y5.LIZ, Boolean.TRUE)) {
                c1586890rHwLIZIZ.LIZLLL(C1596190rWw.LJFF("\u200e"));
            }
            c1586890rHwLIZIZ.LIZIZ = new C1587530rIy(C1303410jui.LIZJ(), C1303410jui.LIZ());
            if (LiveConfigSettingKeysCollection$LIVE_SUFFIX_CAN_SHOW_ALL_MESSAGE.INSTANCE.getValue().booleanValue()) {
                C1587540rIz c1587540rIzLIZ2 = C1590890rOO.LIZ();
                PublicAreaCommon publicAreaCommon = videoShareMessage.publicAreaCommon;
                Intrinsics.checkNotNull(c1587540rIzLIZ2);
                c1586890rHwLIZIZ.LIZ(PublicScreenRichTextUtilsKt.LIZJ(publicAreaCommon, c1587540rIzLIZ2));
            }
            String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
            User user2 = videoShareMessage.userInfo;
            if (user2 != null) {
                idStr = user2.getIdStr();
            } else {
                idStr = null;
            }
            final boolean zAreEqual = Intrinsics.areEqual(currentUserIdStr, idStr);
            AbstractC1586930rI0 abstractC1586930rI0 = new AbstractC1586930rI0(c1586890rHwLIZIZ, booleanRef, zAreEqual, user, this) { // from class: X.0rHZ
                public final PublicScreenConfig$MessageModelType LJIIJJI;
                public final PublicAreaCommon LJIIL;
                public final C1586730rHg LJIILIIL;
                public final boolean LJIILJJIL;
                public PSMessageAction LJIILL;
                public final /* synthetic */ User LJIIZILJ;
                public final /* synthetic */ VideoSharePublicScreenPlugin LJIJ;

                @Override // X.AbstractC1588420rKP
                public final PSMessageAction LIZ() {
                    return this.LJIILL;
                }

                @Override // X.AbstractC1588420rKP
                public final IPublicAreaCommon LIZJ() {
                    return this.LJIIL;
                }

                @Override // X.AbstractC1588420rKP
                public final PublicScreenConfig$MessageModelType LJFF() {
                    return this.LJIIJJI;
                }

                @Override // X.AbstractC1588420rKP
                public final boolean LJIIIIZZ() {
                    return this.LJIILJJIL;
                }

                @Override // X.AbstractC1586930rI0
                public final C1586730rHg LJIIJJI() {
                    return this.LJIILIIL;
                }

                @Override // X.AbstractC1588420rKP
                public final IBaseUser LJI() {
                    return ((VideoShareMessage) this.LJIILLIIL).getUserInMessage();
                }

                @Override // X.AbstractC1588420rKP
                public final DisplayTimeRecorder LJIIJ() {
                    final IMessage iMessage2 = this.LJIILLIIL;
                    return new DisplayTimeRecorder((IBaseLiveMessage) iMessage2, new InterfaceC1577550r2s() { // from class: X.0r4N
                        @Override // X.InterfaceC1577550r2s
                        public final void LIZIZ(C1577320r2V record) {
                            Intrinsics.checkNotNullParameter(record, "record");
                        }

                        @Override // X.InterfaceC1577550r2s
                        public final void LIZ(int i) {
                            InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
                            if (i == 1) {
                                long j = ((VideoShareMessage) iMessage2).itemId;
                                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                                if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null) {
                                    interfaceC1702306eoIsAnchor.getValue().booleanValue();
                                }
                                C04SS.LIZ("livesdk_video_comment_show", new ALambdaS14S0000100_6(j, 17));
                            }
                        }
                    });
                }

                /* JADX WARN: Removed duplicated region for block: B:40:0x00f0  */
                @Override // X.AbstractC1586930rI0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean LJIILIIL(android.view.View r14) {
                    /*
                        r13 = this;
                        java.lang.String r0 = "view"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                        com.ss.ugc.live.sdk.message.data.IMessage r0 = r13.LJIILLIIL
                        X.0rhu r0 = (X.AbstractC1602990rhu) r0
                        boolean r1 = r0.isFromOtherIntercomRoom()
                        r0 = 0
                        if (r1 == 0) goto L11
                        return r0
                    L11:
                        X.04YG r2 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
                        com.ss.ugc.live.sdk.message.data.IMessage r0 = r13.LJIILLIIL
                        X.0rhu r0 = (X.AbstractC1602990rhu) r0
                        com.bytedance.android.livesdkapi.message.CommonMessageData r0 = r0.baseMessage
                        r3 = 0
                        if (r0 == 0) goto Lf2
                        long r0 = r0.roomId
                    L1f:
                        r2.getClass()
                        r12 = 0
                        com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZ(r0, r12)
                        if (r0 == 0) goto L3d
                        X.04Zt r0 = r0.getRoom()
                        if (r0 == 0) goto L3d
                        java.lang.Object r0 = r0.getValue()
                        com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
                        if (r0 == 0) goto L3d
                        java.lang.String r2 = r0.getAnchorId()
                        if (r2 != 0) goto L41
                    L3d:
                        java.lang.Long r2 = java.lang.Long.valueOf(r3)
                    L41:
                        com.ss.ugc.live.sdk.message.data.IMessage r0 = r13.LJIILLIIL
                        com.bytedance.android.livesdk.message.model.VideoShareMessage r0 = (com.bytedance.android.livesdk.message.model.VideoShareMessage) r0
                        com.bytedance.android.live.base.model.user.User r0 = r0.getChatUserInfo()
                        r3 = 1
                        if (r0 == 0) goto Lf0
                        java.lang.String r0 = r0.getIdString()
                        if (r0 == 0) goto Lf0
                        int r0 = r0.length()
                        if (r0 <= 0) goto Lf0
                        com.ss.ugc.live.sdk.message.data.IMessage r0 = r13.LJIILLIIL
                        com.bytedance.android.livesdk.message.model.VideoShareMessage r0 = (com.bytedance.android.livesdk.message.model.VideoShareMessage) r0
                        com.bytedance.android.live.base.model.user.User r0 = r0.getChatUserInfo()
                        if (r0 == 0) goto Led
                        java.lang.String r1 = r0.getIdString()
                    L66:
                        java.lang.String r0 = r2.toString()
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto Lf0
                        r10 = 1
                    L71:
                        com.ss.ugc.live.sdk.message.data.IMessage r0 = r13.LJIILLIIL
                        com.bytedance.android.livesdk.message.model.VideoShareMessage r0 = (com.bytedance.android.livesdk.message.model.VideoShareMessage) r0
                        com.bytedance.android.live.base.model.user.User r0 = r0.getChatUserInfo()
                        java.lang.String r11 = X.C1587960rJf.LIZ(r0, r10)
                        java.lang.String r0 = "getProperUserName(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r0)
                        X.0qzO r2 = new X.0qzO
                        r2.<init>(r11)
                        com.bytedance.android.livesdk.interactivity.api.comment.event.OpenInputSource r0 = com.bytedance.android.livesdk.interactivity.api.comment.event.OpenInputSource.LongPressMessage
                        r2.LJIIJJI = r0
                        X.0qzS r4 = new X.0qzS
                        java.lang.String r5 = "message"
                        com.ss.ugc.live.sdk.message.data.IMessage r0 = r13.LJIILLIIL
                        com.bytedance.android.livesdk.message.model.VideoShareMessage r0 = (com.bytedance.android.livesdk.message.model.VideoShareMessage) r0
                        com.bytedance.android.live.base.model.user.User r0 = r0.getChatUserInfo()
                        if (r0 == 0) goto L9f
                        java.lang.String r7 = r0.getIdString()
                        if (r7 != 0) goto La1
                    L9f:
                        java.lang.String r7 = ""
                    La1:
                        r6 = 2
                        com.ss.ugc.live.sdk.message.data.IMessage r0 = r13.LJIILLIIL
                        X.0rhu r0 = (X.AbstractC1602990rhu) r0
                        long r8 = r0.getMessageId()
                        com.ss.ugc.live.sdk.message.data.IMessage r0 = r13.LJIILLIIL
                        com.bytedance.android.livesdk.message.model.VideoShareMessage r0 = (com.bytedance.android.livesdk.message.model.VideoShareMessage) r0
                        com.bytedance.android.live.base.model.user.User r0 = r0.getChatUserInfo()
                        if (r0 == 0) goto Lb8
                        java.lang.String r12 = r0.getWebcastId()
                    Lb8:
                        r4.<init>(r5, r6, r7, r8, r10, r11, r12)
                        com.ss.ugc.live.sdk.message.data.IMessage r0 = r13.LJIILLIIL
                        X.0rhu r0 = (X.AbstractC1602990rhu) r0
                        boolean r0 = r0.isFromOtherIntercomRoom()
                        r4.LJIIJ = r0
                        com.ss.ugc.live.sdk.message.data.IMessage r0 = r13.LJIILLIIL
                        com.bytedance.android.livesdk.message.model.VideoShareMessage r0 = (com.bytedance.android.livesdk.message.model.VideoShareMessage) r0
                        com.bytedance.android.live.base.model.user.User r0 = r0.getChatUserInfo()
                        r4.LJIIIZ = r0
                        java.lang.String r1 = "is_reply_user_show"
                        java.lang.String r0 = "0"
                        r4.LIZ(r1, r0)
                        com.ss.ugc.live.sdk.message.data.IMessage r0 = r13.LJIILLIIL
                        X.0rhu r0 = (X.AbstractC1602990rhu) r0
                        java.lang.String r1 = r0.getMessageMethod()
                        java.lang.String r0 = "message_type"
                        r4.LIZ(r0, r1)
                        r2.LJ = r4
                        com.bytedance.android.livesdk.rxbus.RxBus r0 = com.bytedance.android.livesdk.rxbus.RxBus.LIZJ()
                        r0.LIZ(r2)
                        return r3
                    Led:
                        r1 = r12
                        goto L66
                    Lf0:
                        r10 = 0
                        goto L71
                    Lf2:
                        r0 = 0
                        goto L1f
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1586660rHZ.LJIILIIL(android.view.View):boolean");
                }

                @Override // X.AbstractC1586930rI0
                public final boolean LJIILJJIL(View view, InterfaceC1581150r8g interfaceC1581150r8g) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (interfaceC1581150r8g instanceof C1586750rHi) {
                        UserProfileEvent userProfileEvent = new UserProfileEvent(this.LJIIZILJ);
                        userProfileEvent.setExtraFollowParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.PROFILE_PUBLIC_SCREEN));
                        RxBus.LIZJ().LIZ(userProfileEvent);
                        return true;
                    }
                    return false;
                }

                @Override // X.AbstractC1586930rI0
                public final void LJIIL(View view, InterfaceC1586920rHz interfaceC1586920rHz, InterfaceC1385405Np interfaceC1385405Np) {
                    InterfaceC1162204Zt<String> interfaceC1162204ZtFn1;
                    InterfaceC1162204Zt<Long> interfaceC1162204ZtWm1;
                    InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
                    Intrinsics.checkNotNullParameter(view, "view");
                    long j = ((VideoShareMessage) this.LJIILLIIL).itemId;
                    C04YG c04yg = RoomContext.R9;
                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
                    if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null) {
                        interfaceC1702306eoIsAnchor.getValue().booleanValue();
                    }
                    C04SS.LIZ("livesdk_video_comment_click", new ALambdaS14S0000100_6(j, 16));
                    if (ServiceManager.getService(IInteractivityInjectService.class) != null) {
                        IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.LJIIJ(IInteractivityInjectService.class);
                        IBaseLiveMessage iBaseLiveMessage = (IBaseLiveMessage) this.LJIILLIIL;
                        Context context = view.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        final VideoSharePublicScreenPlugin videoSharePublicScreenPlugin = this.LJIJ;
                        final IMessage iMessage2 = this.LJIILLIIL;
                        iInteractivityInjectService.openPSOperatePanel(iBaseLiveMessage, context, this, new InterfaceC1578460r4L() { // from class: X.0rHY
                            @Override // X.InterfaceC1578460r4L
                            public final void onSuccess() {
                                VideoSharePublicScreenPlugin videoSharePublicScreenPlugin2 = videoSharePublicScreenPlugin;
                                VideoShareMessage videoShareMessage2 = (VideoShareMessage) iMessage2;
                                videoSharePublicScreenPlugin2.getClass();
                                VideoSharePublicScreenPlugin.LJIIZILJ(videoShareMessage2, "action_sheet");
                            }

                            @Override // X.InterfaceC1578460r4L
                            public final void onFailed() {
                                InterfaceC1162204Zt<String> interfaceC1162204ZtFn12;
                                InterfaceC1162204Zt<Long> interfaceC1162204ZtWm12;
                                C04YG c04yg2 = RoomContext.R9;
                                RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg2, null, 0L, 3);
                                if (roomContextLIZLLL2 != null && (interfaceC1162204ZtWm12 = roomContextLIZLLL2.wm1()) != null) {
                                    interfaceC1162204ZtWm12.setValue(Long.valueOf(((VideoShareMessage) iMessage2).itemId));
                                }
                                RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg2, null, 0L, 3);
                                if (roomContextLIZLLL3 != null && (interfaceC1162204ZtFn12 = roomContextLIZLLL3.fn1()) != null) {
                                    interfaceC1162204ZtFn12.setValue("comment_area");
                                }
                                VideoSharePublicScreenPlugin videoSharePublicScreenPlugin2 = videoSharePublicScreenPlugin;
                                VideoShareMessage videoShareMessage2 = (VideoShareMessage) iMessage2;
                                videoSharePublicScreenPlugin2.getClass();
                                VideoSharePublicScreenPlugin.LJIIZILJ(videoShareMessage2, "business");
                            }
                        });
                        return;
                    }
                    RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                    if (roomContextLIZLLL2 != null && (interfaceC1162204ZtWm1 = roomContextLIZLLL2.wm1()) != null) {
                        interfaceC1162204ZtWm1.setValue(Long.valueOf(((VideoShareMessage) this.LJIILLIIL).itemId));
                    }
                    RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                    if (roomContextLIZLLL3 != null && (interfaceC1162204ZtFn1 = roomContextLIZLLL3.fn1()) != null) {
                        interfaceC1162204ZtFn1.setValue("comment_area");
                    }
                    VideoSharePublicScreenPlugin videoSharePublicScreenPlugin2 = this.LJIJ;
                    VideoShareMessage videoShareMessage2 = (VideoShareMessage) this.LJIILLIIL;
                    videoSharePublicScreenPlugin2.getClass();
                    VideoSharePublicScreenPlugin.LJIIZILJ(videoShareMessage2, "business");
                }

                {
                    PSMessageAction pSMessageAction;
                    this.LJIIZILJ = user;
                    this.LJIJ = this;
                    VideoShareMessage videoShareMessage2 = (VideoShareMessage) this.LJIILLIIL;
                    this.LJ = Long.valueOf(videoShareMessage2.getMessageId());
                    this.LJFF = videoShareMessage2.getMessageMethod();
                    this.LJI = Long.valueOf(videoShareMessage2.timestamp);
                    this.LJIIJJI = PublicScreenConfig$MessageModelType.VIDEO_SHARE;
                    this.LJIIL = videoShareMessage2.publicAreaCommon;
                    this.LJIILIIL = new C1586730rHg(c1586890rHwLIZIZ, false, booleanRef.element);
                    this.LJIILJJIL = zAreEqual;
                    if (zAreEqual) {
                        pSMessageAction = PSMessageAction.SYSTEM;
                    } else {
                        pSMessageAction = PSMessageAction.CHAT;
                    }
                    this.LJIILL = pSMessageAction;
                }
            };
            InterfaceC1585630rFu interfaceC1585630rFuLJIILJJIL = LJIILJJIL();
            if (interfaceC1585630rFuLJIILJJIL != null) {
                interfaceC1585630rFuLJIILJJIL.Y8(abstractC1586930rI0);
            }
        }
    }

    public VideoSharePublicScreenPlugin(DataCenter dataCenter, RoomContext roomContext) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.b = roomContext;
    }

    public static void LJIIZILJ(VideoShareMessage videoShareMessage, String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1587060rID.LIZ(linkedHashMap, videoShareMessage);
        C1587060rID.LIZIZ(videoShareMessage.getMessageMethod(), str, linkedHashMap);
    }
}
