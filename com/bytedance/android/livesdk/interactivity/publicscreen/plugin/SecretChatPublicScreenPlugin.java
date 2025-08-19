package com.bytedance.android.livesdk.interactivity.publicscreen.plugin;

import X.AbstractC1586760rHj;
import X.AbstractC1588240rK7;
import X.AnonymousClass0671;
import X.C04Y5;
import X.C1303410jui;
import X.C1586840rHr;
import X.C1586890rHw;
import X.C1586910rHy;
import X.C1586980rI5;
import X.C1586990rI6;
import X.C1587030rIA;
import X.C1587530rIy;
import X.C1587540rIz;
import X.C1590890rOO;
import X.C1596190rWw;
import X.C1596210rWy;
import X.InterfaceC1585630rFu;
import X.InterfaceC1586800rHn;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.IPublicScreenMessageKt;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.api.comment.event.OpenInputSource;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.android.livesdk.interactivity.api.entity.PublicScreenRichTextUtilsKt;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.PublicScreenConfig$MessageModelType;
import com.bytedance.android.livesdk.interactivity.publicscreen.plugin.SecretChatPublicScreenPlugin;
import com.bytedance.android.livesdk.interactivity.publicscreen.widget.TextMessageWidget;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class SecretChatPublicScreenPlugin extends AbstractC1588240rK7 implements OnMessageListener {
    public static final /* synthetic */ int g = 0;
    public final DataCenter b;
    public final InterfaceC1591810rPs c;
    public final String d;
    public final C1586840rHr e;
    public final C1587030rIA f;

    @Override // X.AbstractC1588240rK7
    public final void LJIILLIIL() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL = this.c.LJIIL();
        if (interfaceC1702406epLJIIL != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS916S0100000_32(this, 834));
        }
    }

    public final IBaseUser LJIIZILJ() {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            return iMiddlewareUserCenterUser.getCurrentUser();
        }
        return null;
    }

    @Override // X.AbstractC1588240rK7
    public final void LJIILL(InterfaceC1585630rFu publicScreenContext) {
        Intrinsics.checkNotNullParameter(publicScreenContext, "publicScreenContext");
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL = this.c.LJIIL();
        if (interfaceC1702406epLJIIL != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS916S0100000_32(this, 833));
        }
        this.f.getClass();
        LJIILIIL(C1587030rIA.LIZIZ, this.f);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(final IMessage iMessage) {
        InterfaceC1586800rHn interfaceC1586800rHn;
        IText displayText;
        String str;
        String userId;
        IText suffixText;
        Room room;
        Map<String, String> map;
        if (!(iMessage instanceof InterfaceC1586800rHn) || (displayText = (interfaceC1586800rHn = (InterfaceC1586800rHn) iMessage).getDisplayText()) == null) {
            return;
        }
        C1587540rIz c1587540rIzLIZ = C1590890rOO.LIZ();
        C1586990rI6 c1586990rI6 = new C1586990rI6(0);
        AnonymousClass0671.LIZ.getClass();
        C1596210rWy c1596210rWy = C1596210rWy.LIZIZ;
        final C1586890rHw c1586890rHwLIZIZ = C1596210rWy.LIZIZ(displayText, c1587540rIzLIZ);
        C1586980rI5.LIZ(c1586890rHwLIZIZ, c1586990rI6);
        c1586890rHwLIZIZ.LIZIZ = new C1587530rIy(C1303410jui.LIZJ(), C1303410jui.LIZ());
        Boolean bool = C04Y5.LIZ;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            c1586890rHwLIZIZ.LIZLLL(C1596190rWw.LJFF("\u200e"));
        }
        C1587540rIz c1587540rIzLIZ2 = C1590890rOO.LIZ();
        IPublicAreaCommon publicAreaCommon = IPublicScreenMessageKt.getPublicAreaCommon(iMessage);
        Intrinsics.checkNotNull(c1587540rIzLIZ2);
        c1586890rHwLIZIZ.LIZ(PublicScreenRichTextUtilsKt.LIZJ(publicAreaCommon, c1587540rIzLIZ2));
        IRoom iRoom = (IRoom) this.b.get("data_room");
        if (iRoom != null) {
            Object obj = this.b.get("data_is_anchor");
            String idString = null;
            if ((iRoom instanceof Room) && (room = (Room) iRoom) != null && (map = room.anchorAbMap) != null) {
                str = map.get("anchor_secret_chat_v2_ab_value");
            } else {
                str = null;
            }
            IBaseUser iBaseUserLJIIZILJ = LJIIZILJ();
            if (iBaseUserLJIIZILJ != null && (userId = iBaseUserLJIIZILJ.getUserId()) != null) {
                IBaseUser sender = interfaceC1586800rHn.getSender();
                if (sender != null) {
                    idString = sender.getIdString();
                }
                if (!userId.equals(idString) && (((Intrinsics.areEqual(obj, Boolean.FALSE) && this.e.LIZIZ()) || (Intrinsics.areEqual(obj, bool2) && (this.e.LIZ() || Intrinsics.areEqual(str, ProfileManager.VERSION)))) && (suffixText = interfaceC1586800rHn.getSuffixText()) != null)) {
                    C1586890rHw c1586890rHwLIZIZ2 = C1596210rWy.LIZIZ(suffixText, c1587540rIzLIZ2);
                    RenderPiece renderPiece = (RenderPiece) CollectionsKt___CollectionsKt.firstOrNull((List) c1586890rHwLIZIZ2.LIZ);
                    if (renderPiece != null) {
                        renderPiece.setClickAction(C1586910rHy.a);
                    }
                    c1586890rHwLIZIZ.LIZJ(c1586890rHwLIZIZ2.LIZ);
                }
            }
        }
        AbstractC1586760rHj abstractC1586760rHj = new AbstractC1586760rHj(c1586890rHwLIZIZ, iMessage, this) { // from class: X.0rHm
            public final C1586730rHg LJIIL;
            public final PublicScreenConfig$MessageModelType LJIILIIL;
            public final IPublicAreaCommon LJIILJJIL;
            public final IBaseUser LJIILL;
            public PSMessageAction LJIILLIIL;
            public final C1587030rIA LJIIZILJ;
            public final boolean LJIJ;
            public final /* synthetic */ IMessage LJIJI;
            public final /* synthetic */ SecretChatPublicScreenPlugin LJIJJ;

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
                return this.LJIILJJIL;
            }

            @Override // X.AbstractC1588420rKP
            public final boolean LJ() {
                return this.LJIJ;
            }

            @Override // X.AbstractC1588420rKP
            public final PublicScreenConfig$MessageModelType LJFF() {
                return this.LJIILIIL;
            }

            @Override // X.AbstractC1588420rKP
            public final IBaseUser LJI() {
                return this.LJIILL;
            }

            @Override // X.AbstractC1586930rI0
            public final C1586730rHg LJIIJJI() {
                return this.LJIIL;
            }

            @Override // X.AbstractC1586930rI0
            public final boolean LJIILIIL(View view) {
                String idString2;
                String anchorId;
                String idString3;
                IRoom value;
                Intrinsics.checkNotNullParameter(view, "view");
                SecretChatPublicScreenPlugin secretChatPublicScreenPlugin = this.LJIJJ;
                InterfaceC1586800rHn interfaceC1586800rHn2 = (InterfaceC1586800rHn) this.LJIJI;
                secretChatPublicScreenPlugin.getClass();
                String strLIZ = C1587960rJf.LIZ(interfaceC1586800rHn2.I(), Intrinsics.areEqual(secretChatPublicScreenPlugin.c.isAnchor(), Boolean.TRUE));
                Intrinsics.checkNotNullExpressionValue(strLIZ, "getProperUserName(...)");
                long messageId = interfaceC1586800rHn2.getMessageId();
                C1575390qzO c1575390qzO = new C1575390qzO(strLIZ);
                c1575390qzO.LJIIJJI = OpenInputSource.LongPressMessage;
                c1575390qzO.LJI = System.currentTimeMillis();
                User userI = interfaceC1586800rHn2.I();
                String webcastUid = null;
                if (userI != null) {
                    idString2 = userI.getIdString();
                } else {
                    idString2 = null;
                }
                InterfaceC1162204Zt<IRoom> room2 = secretChatPublicScreenPlugin.c.getRoom();
                if (room2 != null && (value = room2.getValue()) != null) {
                    anchorId = value.getAnchorId();
                } else {
                    anchorId = null;
                }
                boolean zEquals = TextUtils.equals(idString2, anchorId);
                User userI2 = interfaceC1586800rHn2.I();
                if (userI2 != null) {
                    idString3 = userI2.getIdString();
                } else {
                    idString3 = null;
                }
                User userI3 = interfaceC1586800rHn2.I();
                if (userI3 != null) {
                    webcastUid = userI3.getWebcastUid();
                }
                C1575430qzS c1575430qzS = new C1575430qzS("message", 2, idString3, messageId, zEquals, strLIZ, webcastUid);
                c1575430qzS.LJIIIZ = interfaceC1586800rHn2.I();
                c1575430qzS.LIZ(PushMessageHelper.MESSAGE_TYPE, interfaceC1586800rHn2.getMessageMethod());
                c1575390qzO.LJ = c1575430qzS;
                RxBus.LIZJ().LIZ(c1575390qzO);
                return true;
            }

            @Override // X.AbstractC1586930rI0
            public final boolean LJIILJJIL(View view, InterfaceC1581150r8g interfaceC1581150r8g) {
                String userId2;
                Intrinsics.checkNotNullParameter(view, "view");
                boolean z = false;
                if (interfaceC1581150r8g instanceof C1586910rHy) {
                    SecretChatPublicScreenPlugin secretChatPublicScreenPlugin = this.LJIJJ;
                    IMessage iMessage2 = this.LJIJI;
                    String str2 = secretChatPublicScreenPlugin.d;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C1587060rID.LIZ(linkedHashMap, iMessage2);
                    C1587060rID.LIZIZ(iMessage2.getMessageMethod(), str2, linkedHashMap);
                    IBaseUser iBaseUserLJIIZILJ2 = this.LJIJJ.LJIIZILJ();
                    if (iBaseUserLJIIZILJ2 == null || (userId2 = iBaseUserLJIIZILJ2.getUserId()) == null) {
                        userId2 = "";
                    }
                    IBaseUser sender2 = ((InterfaceC1586800rHn) this.LJIJI).getSender();
                    if (sender2 == null) {
                        return false;
                    }
                    String userId3 = sender2.getUserId();
                    Intrinsics.checkNotNullExpressionValue(userId3, "getUserId(...)");
                    z = true;
                    if (C1576730r1Y.LIZ(userId2, userId3)) {
                        return true;
                    }
                    C1576730r1Y.LIZJ(sender2, OpenInputSource.ReplySecretChat, Long.valueOf(this.LJIJI.getMessageId()), 3);
                }
                return z;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                String userId2;
                String idString2;
                this.LJIJI = iMessage;
                this.LJIJJ = this;
                InterfaceC1586800rHn interfaceC1586800rHn2 = (InterfaceC1586800rHn) iMessage;
                super(interfaceC1586800rHn2);
                boolean z = false;
                this.LJIIL = new C1586730rHg(c1586890rHwLIZIZ, false, false);
                this.LJIILIIL = PublicScreenConfig$MessageModelType.SECRET_CHAT;
                this.LJIILJJIL = IPublicScreenMessageKt.getPublicAreaCommon(iMessage);
                IBaseUser sender2 = interfaceC1586800rHn2.getSender();
                this.LJIILL = sender2;
                this.LJIILLIIL = PSMessageAction.CHAT;
                this.LJIIZILJ = this.f;
                IBaseUser iBaseUserLJIIZILJ2 = this.LJIIZILJ();
                if (iBaseUserLJIIZILJ2 != null && (userId2 = iBaseUserLJIIZILJ2.getUserId()) != null) {
                    if (sender2 != null) {
                        idString2 = sender2.getIdString();
                    } else {
                        idString2 = null;
                    }
                    if (userId2.equals(idString2)) {
                        z = true;
                    }
                }
                this.LJIJ = z;
            }

            @Override // X.AbstractC1586930rI0
            public final void LJIIL(View view, final InterfaceC1586920rHz interfaceC1586920rHz, InterfaceC1385405Np interfaceC1385405Np) {
                InterfaceC1587000rI7 interfaceC1587000rI7LIZ;
                String userId2;
                String userId3;
                Intrinsics.checkNotNullParameter(view, "view");
                IBaseUser sender2 = ((InterfaceC1586800rHn) this.LJIJI).getSender();
                if (sender2 != null && (userId2 = sender2.getUserId()) != null) {
                    IBaseUser iBaseUserLJIIZILJ2 = this.LJIJJ.LJIIZILJ();
                    if (iBaseUserLJIIZILJ2 != null) {
                        userId3 = iBaseUserLJIIZILJ2.getUserId();
                    } else {
                        userId3 = null;
                    }
                    if (userId2.equals(userId3)) {
                        UserProfileEvent userProfileEvent = new UserProfileEvent(this.LJIJJ.LJIIZILJ());
                        userProfileEvent.setClickUserPosition("comment_area");
                        RxBus.LIZJ().LIZ(userProfileEvent);
                        return;
                    }
                }
                if (C1587820rJR.LIZJ()) {
                    SecretChatPublicScreenPlugin secretChatPublicScreenPlugin = this.LJIJJ;
                    IMessage iMessage2 = this.LJIJI;
                    Intrinsics.checkNotNull(iMessage2, "null cannot be cast to non-null type com.bytedance.android.livesdk.message.model.SecretChatMessage");
                    AbstractC1602990rhu abstractC1602990rhu = (AbstractC1602990rhu) iMessage2;
                    secretChatPublicScreenPlugin.getClass();
                    if (C1587820rJR.LIZIZ(abstractC1602990rhu) && (interfaceC1587000rI7LIZ = C1578090r3k.LIZ()) != null) {
                        if (interfaceC1587000rI7LIZ.LIZLLL(abstractC1602990rhu, view, new InterfaceC1588210rK4() { // from class: X.0rHo
                            @Override // X.InterfaceC1588210rK4
                            public final void LIZ() {
                                this.LJIIIIZZ = false;
                                InterfaceC1586920rHz interfaceC1586920rHz2 = interfaceC1586920rHz;
                                if (interfaceC1586920rHz2 != null) {
                                    interfaceC1586920rHz2.updateBackground();
                                }
                            }
                        })) {
                            this.LJIIIIZZ = true;
                            if (interfaceC1385405Np != null) {
                                ((TextMessageWidget) interfaceC1385405Np).th();
                                return;
                            }
                            return;
                        }
                        this.LJIIIIZZ = false;
                        if (interfaceC1586920rHz == null) {
                            return;
                        }
                        interfaceC1586920rHz.updateBackground();
                        return;
                    }
                    return;
                }
                SecretChatPublicScreenPlugin secretChatPublicScreenPlugin2 = this.LJIJJ;
                IBaseLiveMessage iBaseLiveMessage = (IBaseLiveMessage) this.LJIJI;
                secretChatPublicScreenPlugin2.getClass();
                IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
                if (iInteractivityInjectService == null) {
                    return;
                }
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                iInteractivityInjectService.openPSOperatePanel(iBaseLiveMessage, context, this, new InterfaceC1578460r4L() { // from class: X.0rHx
                    @Override // X.InterfaceC1578460r4L
                    public final void onFailed() {
                    }

                    @Override // X.InterfaceC1578460r4L
                    public final void onSuccess() {
                    }
                });
            }
        };
        InterfaceC1585630rFu interfaceC1585630rFuLJIILJJIL = LJIILJJIL();
        if (interfaceC1585630rFuLJIILJJIL != null) {
            interfaceC1585630rFuLJIILJJIL.Y8(abstractC1586760rHj);
        }
    }

    public SecretChatPublicScreenPlugin(InterfaceC1591810rPs roomContext, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.b = dataCenter;
        this.c = roomContext;
        this.d = "reply";
        this.e = new SettingKey<C1586840rHr>() { // from class: X.0rHp
            {
                new C1586840rHr();
                new C1586840rHr();
            }
        }.getValue();
        this.f = C1587030rIA.LIZ;
    }
}
