package com.bytedance.android.livesdk.interactivity.publicscreen.repository;

import X.C06XZ;
import X.C07YZ;
import X.C0ZSO;
import X.C1589640rMN;
import X.C1591660rPd;
import X.C1591710rPi;
import X.C1591720rPj;
import X.C1716606h7;
import X.C1718006hL;
import X.C902560ZMd;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.InterfaceC902620ZMj;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.publicscreen.repository.IPSMessageRepoManager;
import com.bytedance.android.livesdk.interactivity.publicscreen.repository.VSFirstShowMessageRepoManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class VSFirstShowMessageRepoManager extends BaseMessageRepoManager {
    public static final List<String> n = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"WebcastChatMessage", "WebcastScreenChatMessage", "WebcastAudioChatMessage", "WebcastAudioChatMessage", "WebcastLikeMessage", "WebcastSocialMessage", "WebcastMemberMessage"});
    public static final List<String> o = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"WebcastChatMessage", "WebcastScreenChatMessage", "WebcastAudioChatMessage", "WebcastAudioChatMessage"});
    public final DataCenter e;
    public int f;
    public final IMessageManager g;
    public final Set<String> h;
    public final Set<String> i;
    public final C1591720rPj j;
    public final C1591710rPi k;
    public final IMessageManager l;

    /* renamed from: m, reason: collision with root package name */
    public final C1591660rPd f6650m;

    public final IMessageManager hl1() {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLa;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(this.e, 0L)) != null && (interfaceC1702406epLa = roomDataContext.La()) != null) {
            return interfaceC1702406epLa.getValue();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.interactivity.publicscreen.repository.BaseMessageRepoManager, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        IMessageManager iMessageManager = this.g;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this.j);
        }
        IMessageManager iMessageManagerHl1 = hl1();
        if (iMessageManagerHl1 != null) {
            iMessageManagerHl1.removeMessageListener(this.k);
        }
        C07YZ.LIZIZ(this.f6650m);
        IMessageManager iMessageManager2 = this.l;
        if (iMessageManager2 != null) {
            iMessageManager2.removeFirstRequestMessageListener(this);
        }
    }

    public final void fl1() {
        if (this.f != 2) {
            this.h.removeAll(n);
            this.i.addAll(o);
            IMessageManager iMessageManager = this.g;
            if (iMessageManager != null) {
                iMessageManager.removeMessageListener(this.j);
            }
            IMessageManager iMessageManager2 = this.g;
            if (iMessageManager2 != null) {
                C0ZSO.LIZIZ(iMessageManager2, this.h, this.j);
            }
            IMessageManager iMessageManagerHl1 = hl1();
            if (iMessageManagerHl1 != null) {
                iMessageManagerHl1.removeMessageListener(this.k);
            }
            IMessageManager iMessageManagerHl12 = hl1();
            if (iMessageManagerHl12 != null) {
                C0ZSO.LIZIZ(iMessageManagerHl12, this.i, this.k);
            }
        }
        this.f = 2;
    }

    public final void gl1() {
        if (this.f != 1) {
            this.h.addAll(n);
            this.i.removeAll(o);
            IMessageManager iMessageManager = this.g;
            if (iMessageManager != null) {
                iMessageManager.removeMessageListener(this.j);
            }
            IMessageManager iMessageManager2 = this.g;
            if (iMessageManager2 != null) {
                C0ZSO.LIZIZ(iMessageManager2, this.h, this.j);
            }
            IMessageManager iMessageManagerHl1 = hl1();
            if (iMessageManagerHl1 != null) {
                iMessageManagerHl1.removeMessageListener(this.k);
            }
            IMessageManager iMessageManagerHl12 = hl1();
            if (iMessageManagerHl12 != null) {
                C0ZSO.LIZIZ(iMessageManagerHl12, this.i, this.k);
            }
        }
        this.f = 1;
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
        Intrinsics.checkNotNullParameter(message, "message");
        if (message instanceof IBaseLiveMessage) {
            if (this.h.contains(message.getMessageMethod()) || this.i.contains(message.getMessageMethod())) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0rPj] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0rPi] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0ZMj, X.0rPd] */
    public VSFirstShowMessageRepoManager(DataCenter dataCenter, C1589640rMN config) {
        InterfaceC1162704Zy<C1716606h7> interfaceC1162704ZyGl1;
        C1716606h7 value;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(config, "config");
        this.e = dataCenter;
        this.g = (IMessageManager) dataCenter.get("data_message_manager");
        this.j = new OnMessageListener() { // from class: X.0rPj
            @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
            public final void onMessage(IMessage iMessage) {
                VSFirstShowMessageRepoManager vSFirstShowMessageRepoManager = this.a;
                Intrinsics.checkNotNull(iMessage);
                vSFirstShowMessageRepoManager.cl1(iMessage);
            }
        };
        this.k = new OnMessageListener() { // from class: X.0rPi
            @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
            public final void onMessage(IMessage iMessage) {
                VSFirstShowMessageRepoManager vSFirstShowMessageRepoManager = this.a;
                Intrinsics.checkNotNull(iMessage);
                vSFirstShowMessageRepoManager.cl1(iMessage);
            }
        };
        IMessageManager iMessageManager = (IMessageManager) dataCenter.get("data_message_manager");
        this.l = iMessageManager;
        ?? r3 = new InterfaceC902620ZMj() { // from class: X.0rPd
            @Override // X.InterfaceC902620ZMj
            public final /* synthetic */ void LIZJ(long j) {
            }

            @Override // X.InterfaceC902620ZMj
            public final void LIZLLL(long j) {
                ALogger.i("VS_Public_Screen", "onSeekStart");
            }

            @Override // X.InterfaceC902620ZMj
            public final void LJFF(long j) {
                ALogger.i("VS_Public_Screen", "onBackToLatestSuccess");
            }

            @Override // X.InterfaceC902620ZMj
            public final void LIZ(long j) {
                ALogger.i("VS_Public_Screen", "onPlayResume");
                this.LIZ.bl1(IPSMessageRepoManager.Listener.Event.RESUME);
            }

            @Override // X.InterfaceC902620ZMj
            public final void LIZIZ(long j) {
                ALogger.i("VS_Public_Screen", "onPlayPause");
                this.LIZ.bl1(IPSMessageRepoManager.Listener.Event.PAUSE);
            }

            @Override // X.InterfaceC902620ZMj
            public final void LJ(long j) {
                ALogger.i("VS_Public_Screen", "onSeekSuccess");
                this.LIZ.bl1(IPSMessageRepoManager.Listener.Event.UPDATE);
            }

            @Override // X.InterfaceC902620ZMj
            public final void LJI(long j) {
                ALogger.i("VS_Public_Screen", "onBackToLatestStart");
                this.LIZ.bl1(IPSMessageRepoManager.Listener.Event.UPDATE);
            }

            @Override // X.InterfaceC902620ZMj
            public final void LJII(boolean z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onMessageFetchModeSwitch(");
                sb.append(z);
                sb.append(')');
                ALogger.i("VS_Public_Screen", StringBuilderCache.release(sb));
                if (z) {
                    this.LIZ.fl1();
                } else {
                    this.LIZ.gl1();
                }
                this.LIZ.bl1(IPSMessageRepoManager.Listener.Event.UPDATE);
            }
        };
        this.f6650m = r3;
        this.i = new LinkedHashSet();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add("WebcastChatMessage");
        linkedHashSet.add("WebcastScreenChatMessage");
        linkedHashSet.add("WebcastAudioChatMessage");
        linkedHashSet.add("WebcastAudioChatMessage");
        linkedHashSet.add("WebcastRoomMessage");
        linkedHashSet.add("WebcastMediaRoomNoticeMessage");
        C0ZSO.LIZ(linkedHashSet, "WebcastAnchorBoostMessage", new ALambdaS863S0100000_32(config, 303));
        C0ZSO.LIZ(linkedHashSet, "WebcastSocialMessage", new ALambdaS863S0100000_32(this, 304));
        linkedHashSet.add("WebcastCommonTextMessage");
        linkedHashSet.add("--default--");
        linkedHashSet.add("WebcastImDeleteMessage");
        this.h = linkedHashSet;
        C07YZ.LIZ(r3);
        if (iMessageManager != null) {
            iMessageManager.addFirstRequestMessageListener(this);
        }
        C1718006hL.E.getClass();
        C1718006hL c1718006hLLIZ = C06XZ.LIZ(dataCenter);
        if (c1718006hLLIZ != null && (interfaceC1162704ZyGl1 = c1718006hLLIZ.gl1()) != null && (value = interfaceC1162704ZyGl1.getValue()) != null && value.LIZIZ - value.LIZ > C902560ZMd.LIZ.getValue().intValue() * 1000) {
            fl1();
        } else {
            gl1();
        }
    }
}
