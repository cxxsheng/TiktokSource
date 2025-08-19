package X;

import com.bytedance.android.live.anchorlink.usercenter.AnchorLinkUserCenter;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.bytedance.android.livesdk.message.linker.LinkerCloseContent;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.message.model.LinkMicSignalMessage;
import com.bytedance.android.livesdk.message.model.LinkerMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLeaveContent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Ie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21048117Ie extends WidgetPresenter<InterfaceC21054117Km> implements OnMessageListener {
    public boolean c;
    public Room d;
    public final C21048917Im e = new IInterceptor() { // from class: X.17Im
        @Override // com.ss.ugc.live.sdk.message.interfaces.IInterceptor
        public final boolean onMessage(IMessage iMessage) {
            AnchorLinkUserCenter linkUserCenter;
            List<AnchorLinkUser> list;
            String idString;
            User owner;
            if (iMessage instanceof LinkerMessage) {
                LinkerMessage linkerMessage = (LinkerMessage) iMessage;
                if (linkerMessage.mType == 7) {
                    C21048117Ie c21048117Ie = this.a;
                    c21048117Ie.getClass();
                    InterfaceC1456630ntq.f2.getClass();
                    InterfaceC1456630ntq interfaceC1456630ntqLIZ = C1456640ntr.LIZ();
                    String idString2 = null;
                    if (interfaceC1456630ntqLIZ != null && (linkUserCenter = interfaceC1456630ntqLIZ.getLinkUserCenter()) != null && (list = linkUserCenter.c) != null) {
                        Iterator<AnchorLinkUser> it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            AnchorLinkUser next = it.next();
                            UserIdCompat.Companion companion = UserIdCompat.Companion;
                            User user = next.getUser();
                            if (user != null) {
                                idString = user.getIdString();
                            } else {
                                idString = null;
                            }
                            if (companion.compareEqual(idString, linkerMessage.mLeave.getUserIdStr())) {
                                User user2 = (User) ModelXCastToKt.getFlexOriginInstance(next.getUser());
                                if (user2 != null) {
                                    String idStr = user2.getIdStr();
                                    Room room = c21048117Ie.d;
                                    if (room != null && (owner = room.getOwner()) != null) {
                                        idString2 = owner.getIdString();
                                    }
                                    if (!Intrinsics.areEqual(idStr, idString2)) {
                                        ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11913e, user2.getNickName()));
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
    };

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public final void detachView() {
        this.mMessageManager.removeMessageListener(MessageType.LINKER.getIntType(), this);
        this.mMessageManager.removeMessageListener(MessageType.LINK_MIC_SIGNAL.getIntType(), this);
        this.mMessageManager.removeMessageListener(MessageType.LINK_MIC_BATTLE.getIntType(), this);
        this.mMessageManager.removeInterceptor(this.e);
        super.detachView();
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void attachView(InterfaceC21054117Km interfaceC21054117Km) {
        super.attachView((C21048117Ie) interfaceC21054117Km);
        Object obj = this.mDataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        this.c = ((Boolean) obj).booleanValue();
        this.d = (Room) this.mDataCenter.get("data_room");
        this.mMessageManager.addMessageListener(MessageType.LINKER.getIntType(), this);
        this.mMessageManager.addMessageListener(MessageType.LINK_MIC_SIGNAL.getIntType(), this);
        this.mMessageManager.addMessageListener(MessageType.LINK_MIC_BATTLE.getIntType(), this);
        this.mMessageManager.addInterceptor(this.e);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        InterfaceC21054117Km interfaceC21054117Km;
        LinkerCloseContent linkerCloseContent;
        LinkerLeaveContent linkerLeaveContent;
        String ownerUserIdString;
        InterfaceC21054117Km interfaceC21054117Km2;
        InterfaceC21054117Km interfaceC21054117Km3;
        if (iMessage instanceof LinkerMessage) {
            LinkerMessage linkerMessage = (LinkerMessage) iMessage;
            int i = linkerMessage.mType;
            if (i != 2) {
                if (i != 7) {
                    if (i == 13) {
                        int i2 = linkerMessage.mScene;
                        if ((i2 == 7 || i2 == 2) && linkerMessage.mLinkerId == C17J1.LIZ() && this.c && (interfaceC21054117Km3 = (InterfaceC21054117Km) getViewInterface()) != null) {
                            interfaceC21054117Km3.ES0(null, "receive_link_message_13");
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (this.c || (linkerLeaveContent = linkerMessage.mLeave) == null) {
                    return;
                }
                String userIdStr = linkerLeaveContent.getUserIdStr();
                Room room = this.d;
                if (room != null) {
                    ownerUserIdString = room.getOwnerUserIdString();
                } else {
                    ownerUserIdString = null;
                }
                if (!Intrinsics.areEqual(userIdStr, ownerUserIdString) || (interfaceC21054117Km2 = (InterfaceC21054117Km) getViewInterface()) == null) {
                    return;
                }
                interfaceC21054117Km2.ES0(null, "");
                return;
            }
            if (linkerMessage.mScene != 14 || linkerMessage.mLinkerId != C17J1.LIZ()) {
                return;
            }
            if ((this.c && (linkerCloseContent = linkerMessage.mClose) != null && linkerCloseContent.source == 1) || (interfaceC21054117Km = (InterfaceC21054117Km) getViewInterface()) == null) {
                return;
            }
            interfaceC21054117Km.ES0(null, "receive_link_message_2");
            return;
        }
        if (!(iMessage instanceof LinkMicSignalMessage) || !this.c) {
            return;
        }
        LinkMicSignalMessage linkMicSignalMessage = (LinkMicSignalMessage) iMessage;
        if (linkMicSignalMessage.getLinkMicSignal() == null) {
            return;
        }
        C0CIQ linkMicSignal = linkMicSignalMessage.getLinkMicSignal();
        try {
            int i3 = linkMicSignal.LJIIIIZZ;
            if (i3 == 100102) {
                String str = linkMicSignal.LJI;
                if (str == null) {
                    str = linkMicSignal.LJFF;
                }
                ((InterfaceC21054117Km) getViewInterface()).LLLZLL(str, true);
                return;
            }
            if (i3 != 100101) {
                return;
            }
            String str2 = linkMicSignal.LJI;
            if (str2 == null) {
                str2 = linkMicSignal.LJFF;
            }
            ((InterfaceC21054117Km) getViewInterface()).LLLZLL(str2, false);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.lin.pre.scr58", "ome", "java/lang/NumberFormatException", ProfileManager.VERSION);
        }
    }
}
