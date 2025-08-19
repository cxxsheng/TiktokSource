package com.bytedance.android.livesdk.interactivity.publicscreen.repository;

import X.C0ZSO;
import X.C1589640rMN;
import X.C1591730rPk;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.publicscreen.repository.VSLiveShowMessageRepoManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class VSLiveShowMessageRepoManager extends BaseMessageRepoManager {
    public final DataCenter e;
    public final C1591730rPk f;
    public final IMessageManager g;
    public final List<String> h;
    public final IMessageManager i;

    @Override // com.bytedance.android.livesdk.interactivity.publicscreen.repository.BaseMessageRepoManager, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        IMessageManager iMessageManager = this.g;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this.f);
        }
        IMessageManager iMessageManager2 = this.i;
        if (iMessageManager2 != null) {
            iMessageManager2.removeFirstRequestMessageListener(this);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.publicscreen.repository.BaseMessageRepoManager
    public final void dl1(String msgMethod) {
        Intrinsics.checkNotNullParameter(msgMethod, "msgMethod");
        IMessageManager iMessageManager = this.g;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(msgMethod, this.f);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.publicscreen.repository.BaseMessageRepoManager
    public final void el1(IBaseLiveMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (Yk1(msg)) {
            cl1(msg);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.publicscreen.repository.BaseMessageRepoManager
    public final boolean Yk1(IMessage message) {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtWb;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCb;
        Intrinsics.checkNotNullParameter(message, "message");
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null) {
            roomDataContext = iRoomContextService.getRoomDataContext(this.e, 0L);
        } else {
            roomDataContext = null;
        }
        if ((roomDataContext == null || !message.isFromFirstRequest() || (interfaceC1162204ZtWb = roomDataContext.wb()) == null || !interfaceC1162204ZtWb.getValue().booleanValue() || (interfaceC1162204ZtCb = roomDataContext.Cb()) == null || !interfaceC1162204ZtCb.getValue().booleanValue() || !(message instanceof IBaseLiveMessage) || !Intrinsics.areEqual(message.getMessageMethod(), "WebcastRoomMessage")) && (message instanceof IBaseLiveMessage)) {
            if (!((ArrayList) this.h).contains(message.getMessageMethod())) {
                if (!((ArrayList) this.c).contains(message.getMessageMethod())) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0rPk, com.ss.ugc.live.sdk.message.interfaces.OnMessageListener] */
    public VSLiveShowMessageRepoManager(DataCenter dataCenter, C1589640rMN config) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(config, "config");
        this.e = dataCenter;
        ?? r4 = new OnMessageListener() { // from class: X.0rPk
            @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
            public final void onMessage(IMessage iMessage) {
                VSLiveShowMessageRepoManager vSLiveShowMessageRepoManager = this.a;
                Intrinsics.checkNotNull(iMessage);
                vSLiveShowMessageRepoManager.cl1(iMessage);
            }
        };
        this.f = r4;
        IMessageManager iMessageManager = (IMessageManager) dataCenter.get("data_message_manager");
        this.g = iMessageManager;
        IMessageManager iMessageManager2 = (IMessageManager) dataCenter.get("data_message_manager");
        this.i = iMessageManager2;
        ArrayList arrayList = new ArrayList();
        arrayList.add("WebcastChatMessage");
        arrayList.add("WebcastScreenChatMessage");
        arrayList.add("WebcastAudioChatMessage");
        arrayList.add("WebcastAudioChatMessage");
        arrayList.add("WebcastRoomMessage");
        arrayList.add("WebcastMediaRoomNoticeMessage");
        C0ZSO.LIZ(arrayList, "WebcastAnchorBoostMessage", new ALambdaS863S0100000_32(config, 305));
        arrayList.add("WebcastCommonTextMessage");
        arrayList.add("--default--");
        arrayList.add("WebcastImDeleteMessage");
        arrayList.add("WebcastLikeMessage");
        arrayList.add("WebcastSocialMessage");
        arrayList.add("WebcastMemberMessage");
        this.h = arrayList;
        if (iMessageManager != null) {
            C0ZSO.LIZIZ(iMessageManager, arrayList, r4);
        }
        if (iMessageManager2 != null) {
            iMessageManager2.addFirstRequestMessageListener(this);
        }
    }
}
