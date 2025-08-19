package X;

import com.ss.ugc.live.sdk.message.data.HistoryMessageFetchParams;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManagerV2;
import com.ss.ugc.live.sdk.message.interfaces.OnFirstRequestMessageListener;
import com.ss.ugc.live.sdk.message.interfaces.OnHistoryMessageListener;
import com.ss.ugc.live.sdk.message.interfaces.OnInterceptListener;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrsc.IWRDSManager;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import com.ss.ugc.live.sdk.message.wrsc.data.RoomDataSync;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rhC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1602550rhC implements IMessageManagerV2, IWRDSManager {
    public final /* synthetic */ IMessageManagerV2 a;
    public final /* synthetic */ IWRDSManager b;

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

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManagerV2
    public final void fetchHistoryMessage(HistoryMessageFetchParams historyMessageFetchParams, OnHistoryMessageListener onHistoryMessageListener) {
        this.a.fetchHistoryMessage(historyMessageFetchParams, onHistoryMessageListener);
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

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManagerV2
    public final C1DHL getMessageConfig() {
        return this.a.getMessageConfig();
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

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManagerV2
    public final boolean isPaused() {
        return this.a.isPaused();
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManagerV2
    public final boolean isReleased() {
        return this.a.isReleased();
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManagerV2
    public final boolean isRunning() {
        return this.a.isRunning();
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

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManagerV2
    public final void sendRequest(long j, C12Z6 c12z6, InterfaceC1626610sK0 interfaceC1626610sK0) {
        this.a.sendRequest(j, c12z6, interfaceC1626610sK0);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void startMessage() {
        this.a.startMessage();
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageManager
    public final void stopMessage(boolean z) {
        this.a.stopMessage(z);
    }

    public C1602550rhC(C1DHJ messageManager, WRDSManager wrdsManager) {
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        Intrinsics.checkNotNullParameter(wrdsManager, "wrdsManager");
        this.a = messageManager;
        this.b = wrdsManager;
    }
}
