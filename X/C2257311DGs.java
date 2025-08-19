package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import com.ss.ugc.live.sdk.message.interfaces.OnFirstRequestMessageListener;
import com.ss.ugc.live.sdk.message.interfaces.OnInterceptListener;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.interfaces.OnWSPayloadListener;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import com.ss.ugc.live.sdk.message.wrsc.data.RoomDataSync;
import com.ss.ugc.live.sdk.msg.unify.business.UnifyLiveMessageDispatcher;
import com.ss.ugc.live.sdk.platform.MessagePlatform;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1DGs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public class C2257311DGs implements InterfaceC1602890rhk {
    public InterfaceC2257321DGt a;
    public final C1413940mmz b;
    public final C2257331DGu c;
    public final UnifyLiveMessageDispatcher d;
    public final WRDSManager e;

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void addFirstRequestMessageListener(OnFirstRequestMessageListener onFirstRequestMessageListener) {
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void removeFirstRequestMessageListener(OnFirstRequestMessageListener onFirstRequestMessageListener) {
    }

    @Override // com.ss.ugc.live.sdk.message.wrsc.IWRDSManager
    public final long getChannelId() {
        return this.e.getChannelId();
    }

    @Override // com.ss.ugc.live.sdk.message.wrsc.IWRDSManager
    public final long getRoomId() {
        return this.e.getRoomId();
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageWSDelegate
    public final boolean isWSConnected() {
        InterfaceC2257321DGt interfaceC2257321DGt = this.a;
        if (interfaceC2257321DGt != null) {
            return interfaceC2257321DGt.isWSConnected();
        }
        return false;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void startMessage() {
        if (this.a == null) {
            InterfaceC2257321DGt interfaceC2257321DGtLIZ = C1DGQ.LIZIZ.LIZ(this.c);
            this.a = interfaceC2257321DGtLIZ;
            ((C1DJ0) interfaceC2257321DGtLIZ).LIZ(this.d);
            MessagePlatform.LJIIJ.getClass();
            MessagePlatform.LIZLLL().LJJ(this.b);
            C2257081DFv.LIZ("register host ws listener");
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void release() throws JSONException {
        InterfaceC2257321DGt interfaceC2257321DGt = this.a;
        if (interfaceC2257321DGt != null) {
            interfaceC2257321DGt.unregister();
        }
        this.a = null;
        this.d.LJII();
        C2257331DGu c2257331DGu = this.c;
        c2257331DGu.LIZ = null;
        c2257331DGu.LIZIZ = null;
        c2257331DGu.LIZJ = "0";
        MessagePlatform messagePlatform = MessagePlatform.LJIIJ;
        messagePlatform.getClass();
        MessagePlatform.LIZLLL().LJJI(this.b);
        C2257081DFv.LIZ("unregister host ws listener");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("service", this.c.LJFF);
        jSONObject.put("method", this.c.LJI);
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        messagePlatform.getClass();
        MessagePlatform.LIZLLL().LJIIIZ().monitor("ttlive_platform_message_manager_release", jSONObject, jSONObject2, jSONObject3);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void addInterceptor(IInterceptor iInterceptor) {
        if (iInterceptor != null) {
            this.d.LIZJ(iInterceptor);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final IMessage getNewestWRDSMessage(int i) {
        return this.d.getNewestWRDSMessage(i, (String) null);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void insertMessage(IMessage iMessage) {
        this.d.LJI(iMessage, false);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void removeInterceptor(IInterceptor iInterceptor) {
        if (iInterceptor != null) {
            this.d.LIZJ(iInterceptor);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageWSDelegate
    public final void setOnWSPayloadListener(OnWSPayloadListener onWSPayloadListener) {
        InterfaceC2257321DGt interfaceC2257321DGt = this.a;
        if (interfaceC2257321DGt != null) {
            interfaceC2257321DGt.setOnWSPayloadListener(onWSPayloadListener);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void addOnInterceptListener(OnInterceptListener onInterceptListener) {
        if (onInterceptListener != null) {
            UnifyLiveMessageDispatcher unifyLiveMessageDispatcher = this.d;
            unifyLiveMessageDispatcher.getClass();
            ((CopyOnWriteArrayList) unifyLiveMessageDispatcher.c).add(onInterceptListener);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.wrsc.IWRDSManager
    public final RoomDataSync getDataSync(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.e.getRoomDataSync(key);
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final IMessage getNewestWRDSMessage(String str) {
        return this.d.getNewestWRDSMessage(str, (String) null);
    }

    @Override // com.ss.ugc.live.sdk.message.wrsc.IWRDSManager
    public final void removeDataSyncListener(OnRoomDataSyncListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.e.removeDataSyncListener(listener);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void removeOnInterceptListener(OnInterceptListener onInterceptListener) {
        if (onInterceptListener != null) {
            UnifyLiveMessageDispatcher unifyLiveMessageDispatcher = this.d;
            unifyLiveMessageDispatcher.getClass();
            ((CopyOnWriteArrayList) unifyLiveMessageDispatcher.c).remove(onInterceptListener);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageWSDelegate
    public final boolean sendWSPayload(PayloadItem payloadItem) {
        Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
        InterfaceC2257321DGt interfaceC2257321DGt = this.a;
        if (interfaceC2257321DGt != null) {
            return interfaceC2257321DGt.sendWSPayload(payloadItem);
        }
        return false;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void removeMessageListener(OnMessageListener onMessageListener) {
        if (onMessageListener != null) {
            this.d.LJIIIZ(onMessageListener);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void stopMessage(boolean z) {
        InterfaceC2257321DGt interfaceC2257321DGt = this.a;
        if (interfaceC2257321DGt != null) {
            interfaceC2257321DGt.unregister();
        }
        this.a = null;
        UnifyLiveMessageDispatcher unifyLiveMessageDispatcher = this.d;
        QmiHandler.removeCallbacksAndMessages2(unifyLiveMessageDispatcher.p, null);
        if (z) {
            unifyLiveMessageDispatcher.f.clear();
            ((HashMap) unifyLiveMessageDispatcher.o.b).clear();
        }
        C2257331DGu c2257331DGu = this.c;
        c2257331DGu.LIZ = null;
        c2257331DGu.LIZIZ = null;
        c2257331DGu.LIZJ = "0";
        MessagePlatform.LJIIJ.getClass();
        MessagePlatform.LIZLLL().LJJI(this.b);
        C2257081DFv.LIZ("unregister host ws listener");
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void removeMessageListener(int i, OnMessageListener onMessageListener) {
        if (onMessageListener != null) {
            this.d.LJIIIIZZ(i, onMessageListener);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.wrsc.IWRDSManager
    public final void addDataSyncListener(String key, OnRoomDataSyncListener listener) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.e.addDataSyncListener(key, listener);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void addMessageListener(String str, OnMessageListener onMessageListener) {
        if (str != null && str.length() > 0 && onMessageListener != null) {
            this.d.LIZLLL(str, onMessageListener);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void insertMessage(IMessage iMessage, boolean z) {
        this.d.LJI(iMessage, z);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void removeMessageListener(String str, OnMessageListener onMessageListener) {
        if (str != null && str.length() > 0 && onMessageListener != null) {
            this.d.LJIIJ(str, onMessageListener);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void addMessageListener(int i, OnMessageListener onMessageListener) {
        if (onMessageListener != null) {
            this.d.addMessageListener(i, onMessageListener, false, (String) null);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final IMessage getNewestWRDSMessage(String str, String str2) {
        return this.d.getNewestWRDSMessage(str, str2);
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final void addWRDSMessageListener(String str, OnMessageListener onMessageListener) {
        if (onMessageListener != null) {
            this.d.addMessageListener(str, onMessageListener, true, (String) null);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final IMessage getNewestWRDSMessage(int i, String str) {
        return this.d.getNewestWRDSMessage(i, str);
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final void addWRDSMessageListener(int i, OnMessageListener onMessageListener) {
        if (onMessageListener != null) {
            this.d.addMessageListener(i, onMessageListener, true, (String) null);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final void addWRDSMessageListener(String str, OnMessageListener onMessageListener, String str2) {
        if (onMessageListener != null) {
            this.d.addMessageListener(str, onMessageListener, true, str2);
        }
    }

    public C2257311DGs(C2257331DGu unifyBusinessConfig, UnifyLiveMessageDispatcher dispatcher, WRDSManager wrdsManager) {
        Intrinsics.checkNotNullParameter(unifyBusinessConfig, "unifyBusinessConfig");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(wrdsManager, "wrdsManager");
        this.c = unifyBusinessConfig;
        this.d = dispatcher;
        this.e = wrdsManager;
        this.b = new C1413940mmz(this);
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final void addWRDSMessageListener(int i, OnMessageListener onMessageListener, String str) {
        if (onMessageListener != null) {
            this.d.addMessageListener(i, onMessageListener, true, str);
        }
    }
}
