package com.bytedance.android.livesdk.interactivity.publicscreen.plugin;

import X.AbstractC1586710rHe;
import X.AbstractC1588240rK7;
import X.AnonymousClass0671;
import X.C04Y5;
import X.C1303410jui;
import X.C1586640rHX;
import X.C1586670rHa;
import X.C1586890rHw;
import X.C1586980rI5;
import X.C1586990rI6;
import X.C1587010rI8;
import X.C1587060rID;
import X.C1587530rIy;
import X.C1587540rIz;
import X.C1590890rOO;
import X.C1596190rWw;
import X.C1596210rWy;
import X.InterfaceC1585630rFu;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.live.base.model.data.ShareItemStyle;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.IItemShareMessage;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.base.model.message.ITextPieceUser;
import com.bytedance.android.live.base.model.message.PieceType;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_SUFFIX_CAN_SHOW_ALL_MESSAGE;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.api.entity.DisplayTimeRecorder;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.android.livesdk.interactivity.api.entity.PublicScreenRichTextUtilsKt;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.PublicScreenConfig$MessageModelType;
import com.bytedance.android.livesdk.interactivity.publicscreen.plugin.InteractivitySharePublicScreenPlugin;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes27.dex */
public final class InteractivitySharePublicScreenPlugin extends AbstractC1588240rK7 implements OnMessageListener {
    public static final /* synthetic */ int f = 0;
    public final DataCenter b;
    public final InterfaceC1591810rPs c;
    public C1586670rHa d;
    public final C1587010rI8 e;

    @Override // X.AbstractC1588240rK7
    public final void LJIILLIIL() {
    }

    @Override // X.AbstractC1588240rK7
    public final void LJIILL(InterfaceC1585630rFu publicScreenContext) {
        Intrinsics.checkNotNullParameter(publicScreenContext, "publicScreenContext");
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL = this.c.LJIIL();
        if (interfaceC1702406epLJIIL != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS916S0100000_32(this, 829));
        }
        C1587010rI8 c1587010rI8 = this.e;
        LJIILIIL(c1587010rI8.LIZIZ, c1587010rI8);
    }

    public final boolean LJIIZILJ(String str) {
        Uri uri;
        String host;
        if (str == null) {
            return false;
        }
        String host2 = null;
        try {
            uri = Uri.parse(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.int.pub.plu.int116", "ismicappsc", "java/lang/Throwable", ProfileManager.VERSION);
            uri = null;
        }
        if (uri == null) {
            host = null;
        } else {
            host = uri.getHost();
        }
        if (!Intrinsics.areEqual(host, "microapp")) {
            if (uri != null) {
                host2 = uri.getHost();
            }
            if (!Intrinsics.areEqual(host2, "microgame")) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.0rHa, X.0rKP] */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(final IMessage iMessage) {
        T user;
        if (iMessage instanceof IItemShareMessage) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            IItemShareMessage iItemShareMessage = (IItemShareMessage) iMessage;
            IText shareText = iItemShareMessage.getShareText();
            if (shareText == null) {
                return;
            }
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            C1587540rIz c1587540rIzLIZ = C1590890rOO.LIZ();
            C1586990rI6 c1586990rI6 = new C1586990rI6(0);
            AnonymousClass0671.LIZ.getClass();
            C1596210rWy c1596210rWy = C1596210rWy.LIZIZ;
            final C1586890rHw c1586890rHwLIZIZ = C1596210rWy.LIZIZ(shareText, c1587540rIzLIZ);
            C1586980rI5.LIZ(c1586890rHwLIZIZ, c1586990rI6);
            booleanRef.element = c1586990rI6.LIZ;
            for (RenderPiece renderPiece : c1586890rHwLIZIZ.LIZ) {
                if (renderPiece.getType() == PieceType.USER.getPieceType()) {
                    ITextPieceUser userValue = renderPiece.getUserValue();
                    if (userValue != null) {
                        user = userValue.getUser();
                    } else {
                        user = 0;
                    }
                    objectRef.element = user;
                    renderPiece.setClickAction(C1586640rHX.a);
                    List<RenderPiece> bindUserBadgePieceList = renderPiece.getBindUserBadgePieceList();
                    if (bindUserBadgePieceList != null) {
                        Iterator<T> it = bindUserBadgePieceList.iterator();
                        while (it.hasNext()) {
                            ((RenderPiece) it.next()).setClickAction(C1586640rHX.a);
                        }
                    }
                }
            }
            c1586890rHwLIZIZ.LIZIZ = new C1587530rIy(C1303410jui.LIZJ(), C1303410jui.LIZ());
            if (Intrinsics.areEqual(C04Y5.LIZ, Boolean.TRUE)) {
                c1586890rHwLIZIZ.LIZLLL(C1596190rWw.LJFF("\u200e"));
            }
            if (LiveConfigSettingKeysCollection$LIVE_SUFFIX_CAN_SHOW_ALL_MESSAGE.INSTANCE.getValue().booleanValue()) {
                C1587540rIz c1587540rIzLIZ2 = C1590890rOO.LIZ();
                IPublicAreaCommon publicAreaCommon = iItemShareMessage.getPublicAreaCommon();
                Intrinsics.checkNotNull(c1587540rIzLIZ2);
                c1586890rHwLIZIZ.LIZ(PublicScreenRichTextUtilsKt.LIZJ(publicAreaCommon, c1587540rIzLIZ2));
            }
            ?? r4 = new AbstractC1586710rHe(c1586890rHwLIZIZ, booleanRef, this, objectRef) { // from class: X.0rHa
                public final PublicScreenConfig$MessageModelType LJIIL;
                public final IPublicAreaCommon LJIILIIL;
                public final C1586730rHg LJIILJJIL;
                public final boolean LJIILL;
                public PSMessageAction LJIILLIIL;
                public final C1587010rI8 LJIIZILJ;
                public final /* synthetic */ InteractivitySharePublicScreenPlugin LJIJI;
                public final /* synthetic */ Ref.ObjectRef<IBaseUser> LJIJJ;

                @Override // X.AbstractC1588420rKP
                public final PSMessageAction LIZ() {
                    return this.LJIILLIIL;
                }

                @Override // X.AbstractC1586930rI0, X.AbstractC1588420rKP
                public final InterfaceC1588820rL3<? extends AbstractC1588420rKP, ? extends AbstractC1589150rLa> LIZIZ() {
                    return this.LJIIZILJ;
                }

                @Override // X.AbstractC1588420rKP
                public final IPublicAreaCommon LIZJ() {
                    return this.LJIILIIL;
                }

                @Override // X.AbstractC1588420rKP
                public final PublicScreenConfig$MessageModelType LJFF() {
                    return this.LJIIL;
                }

                @Override // X.AbstractC1588420rKP
                public final boolean LJIIIIZZ() {
                    return this.LJIILL;
                }

                @Override // X.AbstractC1586930rI0
                public final C1586730rHg LJIIJJI() {
                    return this.LJIILJJIL;
                }

                @Override // X.AbstractC1588420rKP
                public final DisplayTimeRecorder LJIIJ() {
                    final IMessage iMessage2 = this.LJIJ;
                    final InteractivitySharePublicScreenPlugin interactivitySharePublicScreenPlugin = this.LJIJI;
                    return new DisplayTimeRecorder((IBaseLiveMessage) iMessage2, new InterfaceC1577550r2s() { // from class: X.0r2K
                        @Override // X.InterfaceC1577550r2s
                        public final void LIZIZ(C1577320r2V record) {
                            Intrinsics.checkNotNullParameter(record, "record");
                        }

                        @Override // X.InterfaceC1577550r2s
                        public final void LIZ(int i) {
                            String str;
                            String str2;
                            IInteractivityInjectService iInteractivityInjectService;
                            IText shareText2;
                            List<ITextPiece> pieces;
                            Object next;
                            ITextPieceUser userValue2;
                            IBaseUser user2;
                            String idString;
                            String str3;
                            if (i == 1) {
                                IItemShareMessage message = (IItemShareMessage) iMessage2;
                                InterfaceC1591810rPs roomContext = interactivitySharePublicScreenPlugin.c;
                                Intrinsics.checkNotNullParameter(message, "message");
                                Intrinsics.checkNotNullParameter(roomContext, "roomContext");
                                C1577220r2L c1577220r2L = C1577220r2L.LIZ;
                                ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(message, 831);
                                c1577220r2L.getClass();
                                C1577000r1z.LIZ("livesdk_room_share_card_show", aLambdaS916S0100000_32);
                                ShareItemStyle itemStyle = message.getItemStyle();
                                IRoom value = null;
                                if (itemStyle != null) {
                                    str = itemStyle.itemType;
                                } else {
                                    str = null;
                                }
                                if (Intrinsics.areEqual(str, "song_sheet") && (shareText2 = message.getShareText()) != null && (pieces = shareText2.getPieces()) != null) {
                                    Iterator<T> it2 = pieces.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            next = it2.next();
                                            if (((ITextPiece) next).getType() == PieceType.USER.getPieceType()) {
                                                break;
                                            }
                                        } else {
                                            next = null;
                                            break;
                                        }
                                    }
                                    ITextPiece iTextPiece = (ITextPiece) next;
                                    if (iTextPiece != null && (userValue2 = iTextPiece.getUserValue()) != null && (user2 = userValue2.getUser()) != null && (idString = user2.getIdString()) != null) {
                                        InterfaceC1162204Zt<IRoom> room = roomContext.getRoom();
                                        if (room != null) {
                                            value = room.getValue();
                                        }
                                        IInteractivityInjectService iInteractivityInjectService2 = (IInteractivityInjectService) ServiceManager.LJIIJ(IInteractivityInjectService.class);
                                        C1577220r2L.LIZ.getClass();
                                        String strLIZJ = C1577220r2L.LIZJ(idString);
                                        if (value != null) {
                                            if (value.isLiveTypeAudio()) {
                                                str3 = "voice_live";
                                            } else {
                                                str3 = "video_live";
                                            }
                                        } else {
                                            str3 = "";
                                        }
                                        iInteractivityInjectService2.logHighScoreSongLabelShow("message", idString, strLIZJ, str3);
                                    }
                                }
                                ShareItemStyle itemStyle2 = ((IItemShareMessage) iMessage2).getItemStyle();
                                if (itemStyle2 != null && (str2 = itemStyle2.schema) != null && interactivitySharePublicScreenPlugin.LJIIZILJ(str2) && (iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class)) != null) {
                                    iInteractivityInjectService.preloadMiniAPPForInteractivityShare(str2);
                                }
                            }
                        }
                    });
                }

                /* JADX WARN: Removed duplicated region for block: B:38:0x00de  */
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
                        com.ss.ugc.live.sdk.message.data.IMessage r0 = r13.LJIJ
                        com.bytedance.android.live.base.model.message.IBaseLiveMessage r0 = (com.bytedance.android.live.base.model.message.IBaseLiveMessage) r0
                        boolean r1 = r0.isFromOtherIntercomRoom()
                        r0 = 0
                        if (r1 == 0) goto L11
                        return r0
                    L11:
                        com.bytedance.android.livesdk.interactivity.publicscreen.plugin.InteractivitySharePublicScreenPlugin r0 = r13.LJIJI
                        X.0rPs r0 = r0.c
                        X.04Zt r0 = r0.getRoom()
                        if (r0 == 0) goto L29
                        java.lang.Object r0 = r0.getValue()
                        com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
                        if (r0 == 0) goto L29
                        java.lang.String r2 = r0.getAnchorId()
                        if (r2 != 0) goto L2f
                    L29:
                        r0 = 0
                        java.lang.Long r2 = java.lang.Long.valueOf(r0)
                    L2f:
                        com.ss.ugc.live.sdk.message.data.IMessage r0 = r13.LJIJ
                        com.bytedance.android.live.base.model.message.IChatMessage r0 = (com.bytedance.android.live.base.model.message.IChatMessage) r0
                        com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getChatUserInfo()
                        r3 = 1
                        if (r0 == 0) goto Le0
                        java.lang.String r0 = r0.getIdString()
                        if (r0 == 0) goto Le0
                        int r0 = r0.length()
                        if (r0 <= 0) goto Le0
                        r0 = 1
                    L47:
                        r12 = 0
                        if (r0 == 0) goto Lde
                        com.ss.ugc.live.sdk.message.data.IMessage r0 = r13.LJIJ
                        com.bytedance.android.live.base.model.message.IChatMessage r0 = (com.bytedance.android.live.base.model.message.IChatMessage) r0
                        com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getChatUserInfo()
                        if (r0 == 0) goto Ldb
                        java.lang.String r1 = r0.getIdString()
                    L58:
                        java.lang.String r0 = r2.toString()
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto Lde
                        r10 = 1
                    L63:
                        com.ss.ugc.live.sdk.message.data.IMessage r0 = r13.LJIJ
                        com.bytedance.android.live.base.model.message.IChatMessage r0 = (com.bytedance.android.live.base.model.message.IChatMessage) r0
                        com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getChatUserInfo()
                        java.lang.String r11 = X.C1587960rJf.LIZ(r0, r10)
                        java.lang.String r0 = "getProperUserName(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r0)
                        X.0qzO r2 = new X.0qzO
                        r2.<init>(r11)
                        com.bytedance.android.livesdk.interactivity.api.comment.event.OpenInputSource r0 = com.bytedance.android.livesdk.interactivity.api.comment.event.OpenInputSource.LongPressMessage
                        r2.LJIIJJI = r0
                        X.0qzS r4 = new X.0qzS
                        java.lang.String r5 = "message"
                        com.ss.ugc.live.sdk.message.data.IMessage r0 = r13.LJIJ
                        com.bytedance.android.live.base.model.message.IChatMessage r0 = (com.bytedance.android.live.base.model.message.IChatMessage) r0
                        com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getChatUserInfo()
                        if (r0 == 0) goto L91
                        java.lang.String r7 = r0.getIdString()
                        if (r7 != 0) goto L93
                    L91:
                        java.lang.String r7 = ""
                    L93:
                        r6 = 2
                        com.ss.ugc.live.sdk.message.data.IMessage r0 = r13.LJIJ
                        long r8 = r0.getMessageId()
                        com.ss.ugc.live.sdk.message.data.IMessage r0 = r13.LJIJ
                        com.bytedance.android.live.base.model.message.IChatMessage r0 = (com.bytedance.android.live.base.model.message.IChatMessage) r0
                        com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getChatUserInfo()
                        if (r0 == 0) goto La8
                        java.lang.String r12 = r0.getWebcastId()
                    La8:
                        r4.<init>(r5, r6, r7, r8, r10, r11, r12)
                        com.ss.ugc.live.sdk.message.data.IMessage r0 = r13.LJIJ
                        com.bytedance.android.live.base.model.message.IBaseLiveMessage r0 = (com.bytedance.android.live.base.model.message.IBaseLiveMessage) r0
                        boolean r0 = r0.isFromOtherIntercomRoom()
                        r4.LJIIJ = r0
                        com.ss.ugc.live.sdk.message.data.IMessage r0 = r13.LJIJ
                        com.bytedance.android.live.base.model.message.IChatMessage r0 = (com.bytedance.android.live.base.model.message.IChatMessage) r0
                        com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getChatUserInfo()
                        r4.LJIIIZ = r0
                        java.lang.String r1 = "is_reply_user_show"
                        java.lang.String r0 = "0"
                        r4.LIZ(r1, r0)
                        com.ss.ugc.live.sdk.message.data.IMessage r0 = r13.LJIJ
                        java.lang.String r1 = r0.getMessageMethod()
                        java.lang.String r0 = "message_type"
                        r4.LIZ(r0, r1)
                        r2.LJ = r4
                        com.bytedance.android.livesdk.rxbus.RxBus r0 = com.bytedance.android.livesdk.rxbus.RxBus.LIZJ()
                        r0.LIZ(r2)
                        return r3
                    Ldb:
                        r1 = r12
                        goto L58
                    Lde:
                        r10 = 0
                        goto L63
                    Le0:
                        r0 = 0
                        goto L47
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1586670rHa.LJIILIIL(android.view.View):boolean");
                }

                @Override // X.AbstractC1586930rI0
                public final boolean LJIILJJIL(View view, InterfaceC1581150r8g interfaceC1581150r8g) {
                    IBaseUser iBaseUser;
                    Intrinsics.checkNotNullParameter(view, "view");
                    if ((interfaceC1581150r8g instanceof C1586640rHX) && (iBaseUser = this.LJIJJ.element) != null) {
                        UserProfileEvent userProfileEvent = new UserProfileEvent(iBaseUser);
                        userProfileEvent.setExtraFollowParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.PROFILE_PUBLIC_SCREEN));
                        userProfileEvent.setReportType("data_card_incomeinfo");
                        InteractivitySharePublicScreenPlugin interactivitySharePublicScreenPlugin = this.LJIJI;
                        IItemShareMessage iItemShareMessage2 = (IItemShareMessage) this.LJIJ;
                        interactivitySharePublicScreenPlugin.getClass();
                        InteractivitySharePublicScreenPlugin.LJIJJ(iItemShareMessage2, "text_user");
                        RxBus.LIZJ().LIZ(userProfileEvent);
                        return true;
                    }
                    return false;
                }

                @Override // X.AbstractC1586930rI0
                public final void LJIIL(View view, InterfaceC1586920rHz interfaceC1586920rHz, InterfaceC1385405Np interfaceC1385405Np) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    InteractivitySharePublicScreenPlugin interactivitySharePublicScreenPlugin = this.LJIJI;
                    IItemShareMessage iItemShareMessage2 = (IItemShareMessage) this.LJIJ;
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    interactivitySharePublicScreenPlugin.LJIJ(iItemShareMessage2, context);
                }

                /* JADX WARN: Illegal instructions before constructor call */
                {
                    PSMessageAction pSMessageAction;
                    this.LJIJI = this;
                    this.LJIJJ = objectRef;
                    IItemShareMessage iItemShareMessage2 = (IItemShareMessage) this.LJIJ;
                    super(iItemShareMessage2);
                    this.LJIIL = PublicScreenConfig$MessageModelType.INTERACTIVITY_SHARE;
                    this.LJIILIIL = iItemShareMessage2.getPublicAreaCommon();
                    this.LJIILJJIL = new C1586730rHg(c1586890rHwLIZIZ, false, booleanRef.element);
                    this.LJIILL = iItemShareMessage2.isInsert();
                    if (iItemShareMessage2.isInsert()) {
                        pSMessageAction = PSMessageAction.SYSTEM;
                    } else {
                        pSMessageAction = PSMessageAction.CHAT;
                    }
                    this.LJIILLIIL = pSMessageAction;
                    this.LJIIZILJ = this.e;
                }
            };
            this.d = r4;
            InterfaceC1585630rFu interfaceC1585630rFuLJIILJJIL = LJIILJJIL();
            if (interfaceC1585630rFuLJIILJJIL != 0) {
                interfaceC1585630rFuLJIILJJIL.Y8(r4);
            }
        }
    }

    public InteractivitySharePublicScreenPlugin(InterfaceC1591810rPs roomContext, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.b = dataCenter;
        this.c = roomContext;
        this.e = new C1587010rI8(new ALambdaS969S0100000_32(this, 88));
    }

    public static void LJIJJ(IItemShareMessage iItemShareMessage, String str) {
        String str2;
        Pair[] pairArr = new Pair[1];
        ShareItemStyle itemStyle = iItemShareMessage.getItemStyle();
        if (itemStyle != null) {
            str2 = itemStyle.itemType;
        } else {
            str2 = null;
        }
        pairArr[0] = TuplesKt.to("item_type", str2);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C1587060rID.LIZ(mapMutableMapOf, iItemShareMessage);
        C1587060rID.LIZIZ(iItemShareMessage.getMessageMethod(), str, mapMutableMapOf);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(final com.bytedance.android.live.base.model.message.IItemShareMessage r8, final android.content.Context r9) {
        /*
            r7 = this;
            java.lang.Class<com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService> r0 = com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            r3 = 0
            if (r0 == 0) goto Lcf
            com.bytedance.android.live.base.model.data.ShareItemStyle r0 = r8.getItemStyle()
            if (r0 == 0) goto Lcc
            java.lang.String r1 = r0.itemType
        L11:
            java.lang.String r0 = "micro_app"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lcf
            java.lang.Class<com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService> r0 = com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService r2 = (com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService) r2
            X.0rHa r1 = r7.d
            X.0rHW r0 = new X.0rHW
            r0.<init>()
            r2.openPSOperatePanel(r8, r9, r1, r0)
        L2b:
            X.0rPs r6 = r7.c
            java.lang.String r5 = "message"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r5)
            java.lang.String r0 = "roomContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0r2L r2 = X.C1577220r2L.LIZ
            kotlin.jvm.internal.ALambdaS916S0100000_32 r1 = new kotlin.jvm.internal.ALambdaS916S0100000_32
            r0 = 830(0x33e, float:1.163E-42)
            r1.<init>(r8, r0)
            r2.getClass()
            java.lang.String r0 = "livesdk_room_share_card_click"
            X.C1577000r1z.LIZ(r0, r1)
            com.bytedance.android.live.base.model.data.ShareItemStyle r0 = r8.getItemStyle()
            if (r0 == 0) goto Lca
            java.lang.String r1 = r0.itemType
        L50:
            java.lang.String r0 = "song_sheet"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lc1
            com.bytedance.android.live.base.model.message.IText r0 = r8.getShareText()
            if (r0 == 0) goto Lc1
            java.util.List r0 = r0.getPieces()
            if (r0 == 0) goto Lc1
            java.util.Iterator r4 = r0.iterator()
        L68:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lc8
            java.lang.Object r2 = r4.next()
            r0 = r2
            com.bytedance.android.live.base.model.message.ITextPiece r0 = (com.bytedance.android.live.base.model.message.ITextPiece) r0
            int r1 = r0.getType()
            com.bytedance.android.live.base.model.message.PieceType r0 = com.bytedance.android.live.base.model.message.PieceType.USER
            int r0 = r0.getPieceType()
            if (r1 != r0) goto L68
        L81:
            com.bytedance.android.live.base.model.message.ITextPiece r2 = (com.bytedance.android.live.base.model.message.ITextPiece) r2
            if (r2 == 0) goto Lc1
            com.bytedance.android.live.base.model.message.ITextPieceUser r0 = r2.getUserValue()
            if (r0 == 0) goto Lc1
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            if (r0 == 0) goto Lc1
            java.lang.String r4 = r0.getIdString()
            if (r4 == 0) goto Lc1
            X.04Zt r0 = r6.getRoom()
            if (r0 == 0) goto La3
            java.lang.Object r3 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r3 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r3
        La3:
            java.lang.Class<com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService> r0 = com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService r2 = (com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService) r2
            X.0r2L r0 = X.C1577220r2L.LIZ
            r0.getClass()
            java.lang.String r1 = X.C1577220r2L.LIZJ(r4)
            if (r3 == 0) goto Lc5
            boolean r0 = r3.isLiveTypeAudio()
            if (r0 == 0) goto Lc2
            java.lang.String r0 = "voice_live"
        Lbe:
            r2.logHighScoreSongLabelClick(r5, r4, r1, r0)
        Lc1:
            return
        Lc2:
            java.lang.String r0 = "video_live"
            goto Lbe
        Lc5:
            java.lang.String r0 = ""
            goto Lbe
        Lc8:
            r2 = r3
            goto L81
        Lca:
            r1 = r3
            goto L50
        Lcc:
            r1 = r3
            goto L11
        Lcf:
            r7.LJIJI(r8, r9)
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.publicscreen.plugin.InteractivitySharePublicScreenPlugin.LJIJ(com.bytedance.android.live.base.model.message.IItemShareMessage, android.content.Context):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:95:0x0168, code lost:
    
        if (r6 == false) goto L96;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJI(com.bytedance.android.live.base.model.message.IItemShareMessage r13, android.content.Context r14) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.publicscreen.plugin.InteractivitySharePublicScreenPlugin.LJIJI(com.bytedance.android.live.base.model.message.IItemShareMessage, android.content.Context):void");
    }
}
