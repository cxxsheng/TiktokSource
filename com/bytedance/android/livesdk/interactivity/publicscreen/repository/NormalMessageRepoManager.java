package com.bytedance.android.livesdk.interactivity.publicscreen.repository;

import X.C0ZSO;
import X.C1589590rMI;
import X.C1589640rMN;
import X.C1591610rPY;
import X.C1591650rPc;
import X.C1591670rPe;
import X.C1591700rPh;
import X.C1592040rQF;
import X.C1DHK;
import X.C1DHL;
import X.InterfaceC1592060rQH;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.TextMessageTracer;
import com.bytedance.android.livesdk.interactivity.publicscreen.repository.IPSMessageRepoManager;
import com.bytedance.android.livesdk.interactivity.publicscreen.repository.NormalMessageRepoManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManagerV2;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes27.dex */
public final class NormalMessageRepoManager extends BaseMessageRepoManager {
    public final IMessageManager e;
    public final C1591700rPh f;
    public final List<String> g;
    public final List<String> h;
    public final C1591650rPc i;
    public final C1591670rPe j;

    public final void fl1() {
        IMessageManager iMessageManager = this.e;
        if (iMessageManager != null) {
            iMessageManager.addFirstRequestMessageListener(this);
        }
        IMessageManager iMessageManager2 = this.e;
        if (iMessageManager2 != null) {
            C0ZSO.LIZIZ(iMessageManager2, this.g, this.f);
        }
        if (this.e == null) {
            TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
            TextMessageTracer.LJJIFFI("message manger is null");
            SafetyGuard.ensureNotReachHere("NormalMessageRepoManagerInitWithMessageManagerNull");
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.publicscreen.repository.BaseMessageRepoManager, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        IMessageManager iMessageManager = this.e;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this.f);
        }
        IMessageManager iMessageManager2 = this.e;
        if (iMessageManager2 != null) {
            iMessageManager2.removeFirstRequestMessageListener(this);
        }
        C1591650rPc c1591650rPc = this.i;
        if (c1591650rPc != null) {
            IMessageManager iMessageManager3 = c1591650rPc.d;
            if (iMessageManager3 != null) {
                iMessageManager3.removeFirstRequestMessageListener(c1591650rPc);
            }
            IMessageManager iMessageManager4 = c1591650rPc.d;
            if (iMessageManager4 != null) {
                iMessageManager4.removeMessageListener(c1591650rPc);
            }
            DataCenter dataCenter = c1591650rPc.a;
            if (dataCenter != null) {
                dataCenter.removeObserver(c1591650rPc);
            }
            Disposable disposable = c1591650rPc.p;
            if (disposable != null) {
                disposable.dispose();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.publicscreen.repository.BaseMessageRepoManager
    public final void dl1(String msgMethod) {
        Intrinsics.checkNotNullParameter(msgMethod, "msgMethod");
        IMessageManager iMessageManager = this.e;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(msgMethod, this.f);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.publicscreen.repository.BaseMessageRepoManager, com.bytedance.android.livesdk.interactivity.publicscreen.repository.IPSMessageRepoManager
    public final void fk(C1589590rMI listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        super.fk(listener);
    }

    @Override // com.bytedance.android.livesdk.interactivity.publicscreen.repository.BaseMessageRepoManager
    public final void el1(IBaseLiveMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (Yk1(msg)) {
            C1591650rPc c1591650rPc = this.i;
            if (c1591650rPc != null) {
                c1591650rPc.LIZ(msg);
            } else {
                cl1(msg);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.publicscreen.repository.BaseMessageRepoManager
    public final boolean Yk1(IMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg instanceof IBaseLiveMessage) {
            if (!((ArrayList) this.g).contains(msg.getMessageMethod())) {
                if (!((ArrayList) this.c).contains(msg.getMessageMethod())) {
                    if (((ArrayList) this.h).contains(msg.getMessageMethod())) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.interactivity.publicscreen.repository.BaseMessageRepoManager
    public final boolean Zk1(IMessage messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        if (messages instanceof IBaseLiveMessage) {
            if (!((ArrayList) this.g).contains(messages.getMessageMethod())) {
                if (((ArrayList) this.c).contains(messages.getMessageMethod())) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.interactivity.publicscreen.repository.BaseMessageRepoManager, com.bytedance.android.livesdk.interactivity.publicscreen.repository.IPSMessageRepoManager
    public final void bb1(List<? extends IMessage> messages) {
        C1DHK c1dhkLJ;
        List<IInterceptor> interceptors;
        Intrinsics.checkNotNullParameter(messages, "messages");
        ArrayList arrayList = new ArrayList();
        for (Object obj : messages) {
            IMessage iMessage = (IMessage) obj;
            IMessageManager iMessageManager = this.e;
            Intrinsics.checkNotNull(iMessageManager, "null cannot be cast to non-null type com.ss.ugc.live.sdk.message.interfaces.IMessageManagerV2");
            C1DHL messageConfig = ((IMessageManagerV2) iMessageManager).getMessageConfig();
            if (messageConfig != null && (c1dhkLJ = messageConfig.LJ()) != null && (interceptors = c1dhkLJ.getInterceptors()) != null) {
                Iterator<T> it = interceptors.iterator();
                while (it.hasNext()) {
                    if (((IInterceptor) it.next()).onMessage(iMessage)) {
                        break;
                    }
                }
            }
            if (al1(iMessage)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator<IPSMessageRepoManager.Listener> it2 = this.b.iterator();
        while (it2.hasNext()) {
            it2.next().LIZ(arrayList);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.publicscreen.repository.BaseMessageRepoManager, com.ss.ugc.live.sdk.message.interfaces.OnFirstRequestMessageListener
    public final void onFirstMessage(List<IMessage> list, boolean z) throws JSONException {
        C1591670rPe c1591670rPe = this.j;
        if (c1591670rPe != null) {
            c1591670rPe.LIZ();
        }
        super.onFirstMessage(list, z);
    }

    /* JADX WARN: Type inference failed for: r0v45, types: [X.0rPf] */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.0rPh] */
    public NormalMessageRepoManager(DataCenter dataCenter, C1589640rMN config) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(config, "config");
        IMessageManager iMessageManager = (IMessageManager) dataCenter.get("data_message_manager");
        this.e = iMessageManager;
        ?? r9 = new OnMessageListener() { // from class: X.0rPh
            @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
            public final void onMessage(IMessage iMessage) {
                NormalMessageRepoManager normalMessageRepoManager = this.a;
                Intrinsics.checkNotNull(iMessage);
                normalMessageRepoManager.cl1(iMessage);
            }
        };
        this.f = r9;
        ArrayList arrayList = new ArrayList();
        arrayList.add("GiftGroupMessage");
        arrayList.add("WebcastLinkMicSendEmojiMessage");
        C0ZSO.LIZ(arrayList, "WebcastRoomIntroMessage", AFLambdaS328S0000000_30.get$arr$(397));
        this.h = arrayList;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("WebcastChatMessage");
        arrayList2.add("WebcastAudioChatMessage");
        arrayList2.add("WebcastAudioChatMessage");
        arrayList2.add("WebcastGiftMessage");
        arrayList2.add("WebcastMemberMessage");
        arrayList2.add("WebcastDiggMessage");
        arrayList2.add("WebcastRoomMessage");
        arrayList2.add("WebcastSocialMessage");
        arrayList2.add("WebcastControlMessage");
        arrayList2.add("WebcastScreenChatMessage");
        arrayList2.add("WebcastDoodleGiftMessage");
        arrayList2.add("WebcastLotteryEventNewMessage");
        arrayList2.add("WebcastFansclubMessage");
        arrayList2.add("WebcastImDeleteMessage");
        arrayList2.add("WebcastNobleUpgradeMessage");
        arrayList2.add("WebcastExhibitionChatMessage");
        arrayList2.add("WebcastLikeMessage");
        C0ZSO.LIZ(arrayList2, "WebcastRoomIntroMessage", AFLambdaS328S0000000_30.get$arr$(398));
        arrayList2.add("WebcastMediaRoomNoticeMessage");
        arrayList2.add("WebcastLinkMessage");
        arrayList2.add("WebcastCommonTextMessage");
        arrayList2.add("WebcastInteractOpenAppStatusMessage");
        arrayList2.add("WebcastPrivilegeScreenChatMessage");
        arrayList2.add("--default--");
        arrayList2.add("WebcastKtvMessage");
        C0ZSO.LIZ(arrayList2, "WebcastAnchorBoostMessage", new ALambdaS863S0100000_32(config, 299));
        C0ZSO.LIZ(arrayList2, "WebcastLuckyBoxMessage", new ALambdaS863S0100000_32(config, 300));
        C0ZSO.LIZ(arrayList2, "WebcastTopAggregateChatMessage", new ALambdaS863S0100000_32(dataCenter, 301));
        this.g = arrayList2;
        if (C1591610rPY.LIZ()) {
            final C1591650rPc c1591650rPc = new C1591650rPc(dataCenter, DataCenterMiddlewareExKt.middlewareRoom(dataCenter), arrayList2, iMessageManager, this, r9, new ALambdaS863S0100000_32(this, 302));
            this.i = c1591650rPc;
            C1591670rPe c1591670rPe = c1591650rPc.o;
            c1591670rPe.getClass();
            c1591670rPe.LIZLLL = System.currentTimeMillis();
            c1591650rPc.p = C1592040rQF.LIZIZ(c1591650rPc.d, new InterfaceC1592060rQH() { // from class: X.0rPf
                @Override // X.InterfaceC1592060rQH
                public final void LIZ(C1591740rPl data) throws JSONException {
                    Intrinsics.checkNotNullParameter(data, "data");
                    C1591350rP8.LIZ.getClass();
                    C1591350rP8.LJIL();
                    c1591650rPc.LIZIZ(data.LIZ, data.LIZIZ);
                }
            });
            return;
        }
        this.j = new C1591670rPe(DataCenterMiddlewareExKt.middlewareRoom(dataCenter).getId());
        fl1();
    }
}
