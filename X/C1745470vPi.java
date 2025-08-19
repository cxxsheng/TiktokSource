package X;

import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.CheckMessage;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.CheckMessageContent;
import com.ss.android.ugc.aweme.im.compatible.ChatRoomExternalServiceImpl;
import com.ss.android.ugc.aweme.im.external.IChatRoomExternalService;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LiveMatrixInvitationContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.callbacks.ISimpleCallback;
import com.ss.android.ugc.aweme.im.service.model.SendEmojiRequest;
import com.ss.android.ugc.aweme.im.service.service.IImMessageService;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vPi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1745470vPi implements IImMessageService {
    public final IChatRoomExternalService LIZ = ChatRoomExternalServiceImpl.LIZIZ();

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMessageService
    public final int LJJI() {
        return this.LIZ.LJIJJ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMessageService
    public final void LJJ() {
        C1730050v0q.LIZ().getClass();
        SDKManager.LJIILJJIL("live_room_stable_mode");
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMessageService
    public final void LJIILJJIL() {
        C1730050v0q.LIZ().getClass();
        SDKManager sDKManager = SDKManager.a;
        if (C395901Za.LIZ("live_room_stable_mode")) {
            SDKManager.g = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("receive msg ability close from: ");
            sb.append("live_room_stable_mode");
            sb.append(" closeReceiveMsg: ");
            sb.append(SDKManager.g);
            C1754610veS.LIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMessageService
    public final void LJIIJ(Message message) {
        if (message != null) {
            C1745320vPT.LIZ().LJIIL(message, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMessageService
    public final void LJIILLIIL(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        C1736770vBg.LJIL(message);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMessageService
    public final void LIZJ(SendEmojiRequest sendEmojiRequest, Function1<? super C1835810xlQ, Unit> function1) {
        C1736770vBg.LJIJJ(sendEmojiRequest, function1);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMessageService
    public final void LJIILL(Message message, final C1831420xeL c1831420xeL) {
        Intrinsics.checkNotNullParameter(message, "message");
        C1736770vBg.LJJI(message, null, new IRequestListener<Message>() { // from class: X.0vPl
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Message message2) {
                InterfaceC1745520vPn interfaceC1745520vPn = c1831420xeL;
                if (interfaceC1745520vPn != null) {
                    interfaceC1745520vPn.onSuccess();
                }
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                InterfaceC1745520vPn interfaceC1745520vPn = c1831420xeL;
                if (interfaceC1745520vPn != null) {
                    interfaceC1745520vPn.onFailure(error.getCheckMsg(), error.getStatusMsg());
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMessageService
    public final void LJIIZILJ(String str, String str2) {
        C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
        c1743650vMmLIZIZ.LIZJ(str);
        TextContent textContent = new TextContent();
        textContent.setText(str2);
        c1743650vMmLIZIZ.LJIIJ(textContent);
        c1743650vMmLIZIZ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMessageService
    public final void LJIIJJI(String str, String str2) {
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
            c1743650vMmLIZIZ.LIZ.LIZIZ = str;
            TextContent textContent = new TextContent();
            textContent.setText(str2);
            c1743650vMmLIZIZ.LJIIJ(textContent);
            c1743650vMmLIZIZ.LJII();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMessageService
    public final void LJIJI(String str, String str2, final C1831070xdm c1831070xdm) {
        C1724660us9 c1724660us9 = new C1724660us9();
        c1724660us9.LIZ = "message";
        c1724660us9.LIZIZ = "click_follow_ask";
        C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
        c1743650vMmLIZIZ.LIZ.LJIIIIZZ = c1724660us9;
        c1743650vMmLIZIZ.LIZJ(str);
        c1743650vMmLIZIZ.LJIIJ(TextContent.obtain(str2, 705));
        c1743650vMmLIZIZ.LJFF(new InterfaceC1709990uUU() { // from class: X.0vPj
            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
            }

            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
            }

            @Override // X.InterfaceC1709990uUU
            public final /* synthetic */ void LJ(Conversation conversation, List list, Map map) {
            }

            @Override // X.InterfaceC1709990uUU
            public final void LIZ(Conversation conversation, Message msg) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(msg, "msg");
                InterfaceC1745510vPm interfaceC1745510vPm = c1831070xdm;
                if (interfaceC1745510vPm != null) {
                    interfaceC1745510vPm.onSendSuccess();
                }
            }

            @Override // X.InterfaceC1709990uUU
            public final void LIZIZ(Conversation conversation, Message msg, IMError error) {
                int i;
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(error, "error");
                String checkMsg = error.getCheckMsg();
                if (checkMsg != null) {
                    CheckMessage checkMessage = (CheckMessage) GsonUtil.LJ(CheckMessage.class, checkMsg);
                    CheckMessageContent content = CheckMessage.getContent(checkMessage);
                    if (checkMessage != null && content != null && ((i = checkMessage.status_code) == 7283 || i == 7173 || i == 7271)) {
                        InterfaceC1745510vPm interfaceC1745510vPm = c1831070xdm;
                        if (interfaceC1745510vPm != null) {
                            interfaceC1745510vPm.LIZ(C1740710vI2.LIZJ().getString(R.string.__res_0x7f11494b));
                            return;
                        }
                        return;
                    }
                }
                InterfaceC1745510vPm interfaceC1745510vPm2 = c1831070xdm;
                if (interfaceC1745510vPm2 != null) {
                    interfaceC1745510vPm2.LIZ("");
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMessageService
    public final void LJJIFFI(String str, String str2, final InterfaceC1745510vPm interfaceC1745510vPm) {
        if (interfaceC1745510vPm == null) {
            LJIIZILJ(str, str2);
            return;
        }
        TextContent textContent = new TextContent();
        textContent.setText(str2);
        C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
        c1743650vMmLIZIZ.LIZJ(str);
        c1743650vMmLIZIZ.LJIIJ(textContent);
        c1743650vMmLIZIZ.LJFF(new InterfaceC1709990uUU() { // from class: X.0vPk
            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
            }

            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
            }

            @Override // X.InterfaceC1709990uUU
            public final /* synthetic */ void LJ(Conversation conversation, List list, Map map) {
            }

            @Override // X.InterfaceC1709990uUU
            public final void LIZ(Conversation conversation, Message msg) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(msg, "msg");
                interfaceC1745510vPm.onSendSuccess();
            }

            @Override // X.InterfaceC1709990uUU
            public final void LIZIZ(Conversation conversation, Message msg, IMError error) {
                CheckMessage checkMessage;
                int i;
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(error, "error");
                String checkMsg = error.getCheckMsg();
                if (checkMsg != null && (checkMessage = (CheckMessage) GsonUtil.LJ(CheckMessage.class, checkMsg)) != null && CheckMessage.getContent(checkMessage) != null && ((i = checkMessage.status_code) == 7283 || i == 7173 || i == 7271)) {
                    interfaceC1745510vPm.LIZ(C1740710vI2.LIZJ().getString(R.string.__res_0x7f11494b));
                } else {
                    interfaceC1745510vPm.LIZ("");
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMessageService
    public final boolean LJIILIIL(String conversationId, String str, String str2, List contactList) {
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C1838840xqJ.LIZIZ.join().LJIILL(conversationId, str, str2, contactList);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMessageService
    public final void LJIIL(String toUid, String bodyText, String inviteToken, final C1414250mnU c1414250mnU) {
        Intrinsics.checkNotNullParameter(toUid, "toUid");
        Intrinsics.checkNotNullParameter(bodyText, "bodyText");
        Intrinsics.checkNotNullParameter(inviteToken, "inviteToken");
        C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
        c1743650vMmLIZIZ.LIZJ(toUid);
        LiveMatrixInvitationContent liveMatrixInvitationContentObtain = LiveMatrixInvitationContent.Companion.obtain(bodyText, inviteToken);
        C1744080vNT.LJIIIIZZ(liveMatrixInvitationContentObtain);
        c1743650vMmLIZIZ.LJIIJ(liveMatrixInvitationContentObtain);
        c1743650vMmLIZIZ.LJFF(new InterfaceC1709990uUU() { // from class: X.0vPh
            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
            }

            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
            }

            @Override // X.InterfaceC1709990uUU
            public final /* synthetic */ void LJ(Conversation conversation, List list, Map map) {
            }

            @Override // X.InterfaceC1709990uUU
            public final void LIZ(Conversation conversation, Message msg) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(msg, "msg");
                ISimpleCallback<Boolean> iSimpleCallback = c1414250mnU;
                if (iSimpleCallback != null) {
                    iSimpleCallback.callback(Boolean.TRUE);
                }
            }

            @Override // X.InterfaceC1709990uUU
            public final void LIZIZ(Conversation conversation, Message msg, IMError error) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(error, "error");
                ISimpleCallback<Boolean> iSimpleCallback = c1414250mnU;
                if (iSimpleCallback != null) {
                    iSimpleCallback.callback(Boolean.FALSE);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMessageService
    public final void LJFF(int i, String str, String str2, int i2, String str3, Map<String, String> map, Function1<? super C1835810xlQ, Unit> function1) {
        LIZIZ(i, str, "", str2, i2, str3, map, function1);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMessageService
    public final void LIZIZ(int i, String str, String str2, String str3, int i2, String str4, Map<String, String> map, Function1<? super C1835810xlQ, Unit> function1) {
        C1736770vBg.LJIJJLI(i, str, str2, str3, i2, str4, map, null, function1);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMessageService
    public final void LJ(int i, String str, String str2, String str3, int i2, String str4, Map<String, String> map, Map<String, String> map2, Function1<? super C1835810xlQ, Unit> function1) {
        C1736770vBg.LJIJJLI(i, str, str2, str3, i2, str4, map, map2, function1);
    }
}
