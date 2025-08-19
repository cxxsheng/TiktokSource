package X;

import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkmicBackstageInviteMessageBridge;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.17Ig, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21048317Ig extends WidgetPresenter<InterfaceC21056517Lk> implements Observer<KVData>, OnMessageListener {
    public final Room c;
    public final InterfaceC21050717Je d;
    public final C20991116yQ e;

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public final void detachView() {
        super.detachView();
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void attachView(InterfaceC21056517Lk interfaceC21056517Lk) {
        super.attachView((C21048317Ig) interfaceC21056517Lk);
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            dataCenter.observe("data_interact_update_room_done", this);
        }
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.ANCHOR_LINK_MIC_BACKSTAGE_INVITE_MESSAGE.getIntType(), this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws NumberFormatException {
        if (iMessage != null && (iMessage instanceof IAnchorLinkmicBackstageInviteMessageBridge)) {
            InterfaceC21052617Jx interfaceC21052617Jx = (InterfaceC21052617Jx) iMessage;
            if (interfaceC21052617Jx.getScene() == 17) {
                InterfaceC21050717Je interfaceC21050717Je = this.d;
                int scene = interfaceC21052617Jx.getScene();
                long roomId = this.c.getRoomId();
                long j = Long.parseLong(interfaceC21052617Jx.getToRoomId());
                int inviteType = interfaceC21052617Jx.getInviteType();
                int matchType = interfaceC21052617Jx.getMatchType();
                String toRevUid = interfaceC21052617Jx.getToRevUid();
                Room room = new Room();
                int inviteSource = interfaceC21052617Jx.getInviteSource();
                IAnchorLinkmicBackstageInviteMessageBridge iAnchorLinkmicBackstageInviteMessageBridge = (IAnchorLinkmicBackstageInviteMessageBridge) iMessage;
                Intrinsics.checkNotNullParameter(iAnchorLinkmicBackstageInviteMessageBridge, "<this>");
                interfaceC21050717Je.LJFF(new C20990216yH(scene, roomId, j, inviteType, matchType, toRevUid, "", room, null, null, 0L, inviteSource, StringsKt__StringsKt.split$default((CharSequence) iAnchorLinkmicBackstageInviteMessageBridge.getToRevInviteeFollowedUserIds(), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null), null, null, null, null, 8351488));
            }
        }
    }

    public C21048317Ig(Room mRoom, InterfaceC21050717Je linkManager) {
        Intrinsics.checkNotNullParameter(mRoom, "mRoom");
        Intrinsics.checkNotNullParameter(linkManager, "linkManager");
        this.c = mRoom;
        this.d = linkManager;
        C17I8.LIZ.getClass();
        this.e = C17I5.LIZ();
    }
}
