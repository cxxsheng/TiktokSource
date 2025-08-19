package X;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.IChatMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.publicscreenpanel.enums.PanelItemSymbol;
import com.bytedance.android.livesdk.interactivity.pin.utils.PinAppLogger;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CFC, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CFC extends C0BVX {
    public final RoomContext LJ;
    public Boolean LJFF;
    public TextView LJI;
    public boolean LJII;

    @Override // X.C0BVX
    public final int LJ() {
        return R.layout.__res_0x7f0d407c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0CFC(RoomContext roomContext) {
        super(PanelItemSymbol.LINK_MIC);
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.LJ = roomContext;
        this.LJII = true;
    }

    @Override // X.InterfaceC300900Bk5
    public final boolean LIZJ(C1578470r4M event) {
        IBaseUser chatUserInfo;
        final User user;
        boolean z;
        String str;
        C0CCE value;
        InterfaceC312270C5u value2;
        int i;
        LiveMode value3;
        boolean z2;
        IInteractService iInteractService;
        IInteractService iInteractService2;
        InterfaceC1162204Zt<Room> room;
        Room value4;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter2;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl1;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epIn1;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epHn1;
        InterfaceC1162204Zt<Room> room2;
        Room value5;
        Map<String, String> map;
        IChatMessage iChatMessage;
        Intrinsics.checkNotNullParameter(event, "event");
        IBaseLiveMessage iBaseLiveMessage = event.LIZ;
        String ownerUserIdString = null;
        if ((iBaseLiveMessage instanceof IChatMessage) && (iChatMessage = (IChatMessage) iBaseLiveMessage) != null) {
            chatUserInfo = iChatMessage.getChatUserInfo();
        } else {
            chatUserInfo = null;
        }
        if (chatUserInfo instanceof User) {
            user = (User) chatUserInfo;
        } else {
            user = null;
        }
        if (user != null) {
            boolean zBooleanValue = this.LJ.isAnchor().getValue().booleanValue();
            if (!zBooleanValue && !((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isTalkRoomAdmin()) {
                z = false;
            } else {
                z = true;
            }
            C04YG c04yg = RoomContext.R9;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL != null && (room2 = roomContextLIZLLL.getRoom()) != null && (value5 = room2.getValue()) != null && (map = value5.anchorAbMap) != null) {
                str = map.get("enable_comment_extension_for_interaction");
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str, "0") && z) {
                RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                if (roomContextLIZLLL2 != null && (interfaceC1702406epHn1 = roomContextLIZLLL2.hn1()) != null) {
                    value = interfaceC1702406epHn1.getValue();
                } else {
                    value = null;
                }
                RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                if (roomContextLIZLLL3 != null && (interfaceC1702406epIn1 = roomContextLIZLLL3.in1()) != null) {
                    value2 = interfaceC1702406epIn1.getValue();
                } else {
                    value2 = null;
                }
                if ((value != null && value.LJJIII().LIZ > 0) || (value2 != null && value2.LJJIII().LIZ > 0)) {
                    i = 1;
                } else {
                    i = 0;
                }
                int iLIZJ = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getControlServiceExternal().LIZJ();
                RoomContext roomContextLIZLLL4 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                if (roomContextLIZLLL4 != null && (interfaceC1702306eoYl1 = roomContextLIZLLL4.Yl1()) != null) {
                    value3 = interfaceC1702306eoYl1.getValue();
                } else {
                    value3 = null;
                }
                if (value3 == LiveMode.VIDEO) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((i != 0 || (iLIZJ == 0 && zBooleanValue && z2)) && (((iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) == null || (linkUserInfoCenter2 = iInteractService.getLinkUserInfoCenter()) == null || !Intrinsics.areEqual(linkUserInfoCenter2.R(), Boolean.TRUE)) && ((iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class)) == null || (linkUserInfoCenter = iInteractService2.getLinkUserInfoCenter()) == null || linkUserInfoCenter.LIZLLL(user.getIdString()) <= 0))) {
                    if (((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isTalkRoomAdmin()) {
                        String idString = user.getIdString();
                        RoomContext roomContextLIZLLL5 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                        if (roomContextLIZLLL5 != null && (room = roomContextLIZLLL5.getRoom()) != null && (value4 = room.getValue()) != null) {
                            ownerUserIdString = value4.getOwnerUserIdString();
                        }
                        if (Intrinsics.areEqual(idString, ownerUserIdString)) {
                            return false;
                        }
                    }
                    int i2 = i ^ 1;
                    IInteractService iInteractService3 = (IInteractService) ServiceManager.getService(IInteractService.class);
                    if (iInteractService3 != null) {
                        iInteractService3.getUserWaitingInfo(user.getIdString(), i2, new ILinkUserInfoCenter.IUserWaitingInfoCallback() { // from class: X.0CFD
                            @Override // com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter.IUserWaitingInfoCallback
                            public final void onGetWaitingInfo(IWaitingListUser iWaitingListUser) {
                                boolean z3 = false;
                                if (Intrinsics.areEqual(user.getIdString(), ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr()) && iWaitingListUser == null) {
                                    this.LJII = false;
                                    return;
                                }
                                C0CFC c0cfc = this;
                                if (iWaitingListUser != null) {
                                    z3 = true;
                                }
                                c0cfc.LJFF = Boolean.valueOf(z3);
                                if (Intrinsics.areEqual(this.LJFF, Boolean.TRUE)) {
                                    TextView textView = this.LJI;
                                    if (textView != null) {
                                        textView.setText(R.string.__res_0x7f1193bf);
                                        return;
                                    }
                                    return;
                                }
                                TextView textView2 = this.LJI;
                                if (textView2 == null) {
                                    return;
                                }
                                textView2.setText(R.string.__res_0x7f1193c8);
                            }
                        });
                        return true;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    @Override // X.C0BVX, X.InterfaceC300900Bk5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(android.view.View r11) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CFC.onClick(android.view.View):void");
    }

    @Override // X.C0BVX, X.InterfaceC300900Bk5
    public final void LIZIZ(C1578470r4M event, C06R7 bridge) {
        IBaseUser chatUserInfo;
        User user;
        IChatMessage iChatMessage;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        super.LIZIZ(event, bridge);
        IBaseLiveMessage iBaseLiveMessage = event.LIZ;
        TextView textView = null;
        if ((iBaseLiveMessage instanceof IChatMessage) && (iChatMessage = (IChatMessage) iBaseLiveMessage) != null) {
            chatUserInfo = iChatMessage.getChatUserInfo();
        } else {
            chatUserInfo = null;
        }
        if ((chatUserInfo instanceof User) && (user = (User) chatUserInfo) != null) {
            String idString = user.getIdString();
            Intrinsics.checkNotNullExpressionValue(idString, "<get-idString>(...)");
            Boolean bool = this.LJFF;
            Boolean bool2 = Boolean.TRUE;
            PinAppLogger.LIZLLL(idString, !Intrinsics.areEqual(bool, bool2));
            View view = getView(event.LIZIZ);
            if (view != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2k4_res_0x7f0ab9cb);
            }
            this.LJI = textView;
            if (Intrinsics.areEqual(this.LJFF, bool2)) {
                TextView textView2 = this.LJI;
                if (textView2 != null) {
                    textView2.setText(R.string.__res_0x7f1193bf);
                    return;
                }
                return;
            }
            TextView textView3 = this.LJI;
            if (textView3 == null) {
                return;
            }
            textView3.setText(R.string.__res_0x7f1193c8);
        }
    }
}
