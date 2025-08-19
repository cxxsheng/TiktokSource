package X;

import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManagerV2;
import com.ss.ugc.live.sdk.message.interfaces.IMessageWSDelegate;
import com.ss.ugc.live.sdk.message.interfaces.OnFirstRequestMessageListener;
import com.ss.ugc.live.sdk.message.interfaces.OnInterceptListener;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.interfaces.OnWSPayloadListener;
import com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager;
import com.ss.ugc.live.sdk.message.wrsc.IWRDSManager;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import com.ss.ugc.live.sdk.message.wrsc.data.RoomDataSync;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rhj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1602880rhj implements InterfaceC1602890rhk, IMessageManager, IWRDSManager {
    public final IMessageManagerV2 a;
    public final IWRDSManager b;

    @Override // com.ss.ugc.live.sdk.message.wrsc.IWRDSManager
    public final void addDataSyncListener(String key, OnRoomDataSyncListener listener) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b.addDataSyncListener(key, listener);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void addFirstRequestMessageListener(OnFirstRequestMessageListener onFirstRequestMessageListener) {
        this.a.addFirstRequestMessageListener(onFirstRequestMessageListener);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void addInterceptor(IInterceptor iInterceptor) {
        this.a.addInterceptor(iInterceptor);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void addMessageListener(int i, OnMessageListener onMessageListener) {
        this.a.addMessageListener(i, onMessageListener);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void addMessageListener(String str, OnMessageListener onMessageListener) {
        this.a.addMessageListener(str, onMessageListener);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void addOnInterceptListener(OnInterceptListener onInterceptListener) {
        this.a.addOnInterceptListener(onInterceptListener);
    }

    @Override // com.ss.ugc.live.sdk.message.wrsc.IWRDSManager
    public final long getChannelId() {
        return this.b.getChannelId();
    }

    @Override // com.ss.ugc.live.sdk.message.wrsc.IWRDSManager
    public final RoomDataSync getDataSync(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.b.getDataSync(key);
    }

    @Override // com.ss.ugc.live.sdk.message.wrsc.IWRDSManager
    public final long getRoomId() {
        return this.b.getRoomId();
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void insertMessage(IMessage iMessage) {
        this.a.insertMessage(iMessage);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void insertMessage(IMessage iMessage, boolean z) {
        this.a.insertMessage(iMessage, z);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void release() {
        this.a.release();
    }

    @Override // com.ss.ugc.live.sdk.message.wrsc.IWRDSManager
    public final void removeDataSyncListener(OnRoomDataSyncListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b.removeDataSyncListener(listener);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void removeFirstRequestMessageListener(OnFirstRequestMessageListener onFirstRequestMessageListener) {
        this.a.removeFirstRequestMessageListener(onFirstRequestMessageListener);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void removeInterceptor(IInterceptor iInterceptor) {
        this.a.removeInterceptor(iInterceptor);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void removeMessageListener(int i, OnMessageListener onMessageListener) {
        this.a.removeMessageListener(i, onMessageListener);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void removeMessageListener(OnMessageListener onMessageListener) {
        this.a.removeMessageListener(onMessageListener);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void removeMessageListener(String str, OnMessageListener onMessageListener) {
        this.a.removeMessageListener(str, onMessageListener);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void removeOnInterceptListener(OnInterceptListener onInterceptListener) {
        this.a.removeOnInterceptListener(onInterceptListener);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void startMessage() {
        this.a.startMessage();
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void stopMessage(boolean z) {
        this.a.stopMessage(z);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageWSDelegate
    public final boolean isWSConnected() {
        IMessageManagerV2 iMessageManagerV2 = this.a;
        if (!(iMessageManagerV2 instanceof IMessageWSDelegate)) {
            iMessageManagerV2 = null;
        }
        IMessageWSDelegate iMessageWSDelegate = (IMessageWSDelegate) iMessageManagerV2;
        if (iMessageWSDelegate != null) {
            return iMessageWSDelegate.isWSConnected();
        }
        return false;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageWSDelegate
    public final void setOnWSPayloadListener(OnWSPayloadListener onWSPayloadListener) {
        IMessageManagerV2 iMessageManagerV2 = this.a;
        if (!(iMessageManagerV2 instanceof IMessageWSDelegate)) {
            iMessageManagerV2 = null;
        }
        IMessageWSDelegate iMessageWSDelegate = (IMessageWSDelegate) iMessageManagerV2;
        if (iMessageWSDelegate != null) {
            iMessageWSDelegate.setOnWSPayloadListener(onWSPayloadListener);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final IMessage getNewestWRDSMessage(int i) {
        IMessageManagerV2 iMessageManagerV2 = this.a;
        if (!(iMessageManagerV2 instanceof IWRDSMessageManager)) {
            iMessageManagerV2 = null;
        }
        IWRDSMessageManager iWRDSMessageManager = (IWRDSMessageManager) iMessageManagerV2;
        if (iWRDSMessageManager == null) {
            return null;
        }
        return iWRDSMessageManager.getNewestWRDSMessage(i);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageWSDelegate
    public final boolean sendWSPayload(PayloadItem payloadItem) {
        Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
        IMessageManagerV2 iMessageManagerV2 = this.a;
        if (!(iMessageManagerV2 instanceof IMessageWSDelegate)) {
            iMessageManagerV2 = null;
        }
        IMessageWSDelegate iMessageWSDelegate = (IMessageWSDelegate) iMessageManagerV2;
        if (iMessageWSDelegate != null) {
            return iMessageWSDelegate.sendWSPayload(payloadItem);
        }
        return false;
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final IMessage getNewestWRDSMessage(String str) {
        IMessageManagerV2 iMessageManagerV2 = this.a;
        if (!(iMessageManagerV2 instanceof IWRDSMessageManager)) {
            iMessageManagerV2 = null;
        }
        IWRDSMessageManager iWRDSMessageManager = (IWRDSMessageManager) iMessageManagerV2;
        if (iWRDSMessageManager == null) {
            return null;
        }
        return iWRDSMessageManager.getNewestWRDSMessage(str);
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final void addWRDSMessageListener(String str, OnMessageListener onMessageListener) {
        IMessageManagerV2 iMessageManagerV2 = this.a;
        if (!(iMessageManagerV2 instanceof IWRDSMessageManager)) {
            iMessageManagerV2 = null;
        }
        IWRDSMessageManager iWRDSMessageManager = (IWRDSMessageManager) iMessageManagerV2;
        if (iWRDSMessageManager != null) {
            iWRDSMessageManager.addWRDSMessageListener(str, onMessageListener);
        }
    }

    public C1602880rhj(C1DHJ messageManager, WRDSManager wrdsManager) {
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        Intrinsics.checkNotNullParameter(wrdsManager, "wrdsManager");
        this.a = messageManager;
        this.b = wrdsManager;
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final void addWRDSMessageListener(int i, OnMessageListener onMessageListener) {
        IMessageManagerV2 iMessageManagerV2 = this.a;
        if (!(iMessageManagerV2 instanceof IWRDSMessageManager)) {
            iMessageManagerV2 = null;
        }
        IWRDSMessageManager iWRDSMessageManager = (IWRDSMessageManager) iMessageManagerV2;
        if (iWRDSMessageManager != null) {
            iWRDSMessageManager.addWRDSMessageListener(i, onMessageListener);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final IMessage getNewestWRDSMessage(int i, String str) {
        IMessageManagerV2 iMessageManagerV2 = this.a;
        if (!(iMessageManagerV2 instanceof IWRDSMessageManager)) {
            iMessageManagerV2 = null;
        }
        IWRDSMessageManager iWRDSMessageManager = (IWRDSMessageManager) iMessageManagerV2;
        if (iWRDSMessageManager == null) {
            return null;
        }
        return iWRDSMessageManager.getNewestWRDSMessage(i, str);
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final IMessage getNewestWRDSMessage(String str, String str2) {
        IMessageManagerV2 iMessageManagerV2 = this.a;
        if (!(iMessageManagerV2 instanceof IWRDSMessageManager)) {
            iMessageManagerV2 = null;
        }
        IWRDSMessageManager iWRDSMessageManager = (IWRDSMessageManager) iMessageManagerV2;
        if (iWRDSMessageManager == null) {
            return null;
        }
        return iWRDSMessageManager.getNewestWRDSMessage(str, str2);
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final void addWRDSMessageListener(String str, OnMessageListener onMessageListener, String str2) {
        IMessageManagerV2 iMessageManagerV2 = this.a;
        if (!(iMessageManagerV2 instanceof IWRDSMessageManager)) {
            iMessageManagerV2 = null;
        }
        IWRDSMessageManager iWRDSMessageManager = (IWRDSMessageManager) iMessageManagerV2;
        if (iWRDSMessageManager != null) {
            iWRDSMessageManager.addWRDSMessageListener(str, onMessageListener, str2);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final void addWRDSMessageListener(int i, OnMessageListener onMessageListener, String str) {
        IMessageManagerV2 iMessageManagerV2 = this.a;
        if (!(iMessageManagerV2 instanceof IWRDSMessageManager)) {
            iMessageManagerV2 = null;
        }
        IWRDSMessageManager iWRDSMessageManager = (IWRDSMessageManager) iMessageManagerV2;
        if (iWRDSMessageManager != null) {
            iWRDSMessageManager.addWRDSMessageListener(i, onMessageListener, str);
        }
    }
}
