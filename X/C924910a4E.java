package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.message.wrds.IPreviewSyncDataType;
import com.bytedance.android.livesdkapi.message.IPreviewMessageManager;
import com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.stream.IStreamMessageListener;
import com.ss.ugc.live.sdk.message.stream.IStreamMessageManager;
import com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import com.ss.ugc.live.sdk.message.wrsc.data.RoomDataSync;
import com.ss.ugc.live.sdk.msg.stream.MessageStreamManager;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a4E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C924910a4E implements IPreviewMessageManager, IWRDSMessageManager {
    public final IMessageManager a;
    public final IStreamMessageManager b;
    public final WRDSManager c;
    public final String d;
    public final Map<String, OnRoomDataSyncListener> e;
    public final Map<String, Set<OnWRDSDataUpdateListener>> f;
    public final boolean g;

    @Override // com.bytedance.android.livesdkapi.message.IPreviewMessageManager
    public final IMessageManager getInnerMessageManager() {
        return this.a;
    }

    @Override // com.bytedance.android.livesdkapi.message.IPreviewMessageManager
    public final void LIZIZ() {
        this.a.stopMessage(true);
    }

    @Override // com.bytedance.android.livesdkapi.message.IPreviewMessageManager
    public final void startMessage() {
        this.a.startMessage();
    }

    @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessageManager
    public final void release() {
        this.b.release();
        this.a.release();
    }

    @Override // com.bytedance.android.livesdkapi.message.IPreviewMessageManager
    public final void LIZ() {
        Iterator it = ((HashMap) this.e).entrySet().iterator();
        while (it.hasNext()) {
            ((OnRoomDataSyncListener) ((Map.Entry) it.next()).getValue()).onClear();
        }
        ((HashMap) this.e).clear();
        Iterator it2 = ((HashMap) this.f).entrySet().iterator();
        while (it2.hasNext()) {
            ((Set) ((Map.Entry) it2.next()).getValue()).clear();
        }
        ((HashMap) this.f).clear();
        this.c.release();
    }

    @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessageManager
    public final void updateStreamDelay(long j) {
        this.b.updateStreamDelay(j);
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final IMessage getNewestWRDSMessage(String str) {
        IWRDSMessageManager iWRDSMessageManager;
        IMessageManager iMessageManager = this.a;
        if (!(iMessageManager instanceof IWRDSMessageManager) || (iWRDSMessageManager = (IWRDSMessageManager) iMessageManager) == null) {
            return null;
        }
        return iWRDSMessageManager.getNewestWRDSMessage(str);
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final IMessage getNewestWRDSMessage(int i) {
        IWRDSMessageManager iWRDSMessageManager;
        IMessageManager iMessageManager = this.a;
        if (!(iMessageManager instanceof IWRDSMessageManager) || (iWRDSMessageManager = (IWRDSMessageManager) iMessageManager) == null) {
            return null;
        }
        return iWRDSMessageManager.getNewestWRDSMessage(i);
    }

    @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessageManager
    public final void addMessageListener(int i, IStreamMessageListener iStreamMessageListener) {
        this.b.addMessageListener(i, iStreamMessageListener);
    }

    @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessageManager
    public final void removeMessageListener(int i, IStreamMessageListener iStreamMessageListener) {
        this.b.removeMessageListener(i, iStreamMessageListener);
    }

    @Override // com.bytedance.android.livesdkapi.message.IPreviewMessageManager
    public final void addMessageListener(String method, OnMessageListener onMessageListener) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.a.addMessageListener(method, onMessageListener);
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final IMessage getNewestWRDSMessage(String str, String str2) {
        IWRDSMessageManager iWRDSMessageManager;
        IMessageManager iMessageManager = this.a;
        if (!(iMessageManager instanceof IWRDSMessageManager) || (iWRDSMessageManager = (IWRDSMessageManager) iMessageManager) == null) {
            return null;
        }
        return iWRDSMessageManager.getNewestWRDSMessage(str, str2);
    }

    @Override // com.bytedance.android.livesdkapi.message.IPreviewMessageManager
    public final void removeMessageListener(String method, OnMessageListener onMessageListener) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.a.removeMessageListener(method, onMessageListener);
    }

    @Override // com.bytedance.android.livesdkapi.message.IPreviewMessageManager
    public final void addMessageListener(int i, OnMessageListener onMessageListener) {
        this.a.addMessageListener(i, onMessageListener);
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final void addWRDSMessageListener(int i, OnMessageListener onMessageListener) {
        if (onMessageListener == null) {
            return;
        }
        this.a.addMessageListener(i, onMessageListener);
        IMessage newestWRDSMessage = getNewestWRDSMessage(i, (String) null);
        if (newestWRDSMessage != null) {
            onMessageListener.onMessage(newestWRDSMessage);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final IMessage getNewestWRDSMessage(int i, String str) {
        IWRDSMessageManager iWRDSMessageManager;
        IMessageManager iMessageManager = this.a;
        if (!(iMessageManager instanceof IWRDSMessageManager) || (iWRDSMessageManager = (IWRDSMessageManager) iMessageManager) == null) {
            return null;
        }
        return iWRDSMessageManager.getNewestWRDSMessage(i, str);
    }

    @Override // com.bytedance.android.livesdkapi.message.IPreviewMessageManager
    public final void removeMessageListener(int i, OnMessageListener onMessageListener) {
        this.a.removeMessageListener(i, onMessageListener);
    }

    @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessageManager
    public final void addMessageListener(String str, IStreamMessageListener iStreamMessageListener) {
        if (str == null) {
            return;
        }
        this.b.addMessageListener(str, iStreamMessageListener);
    }

    @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessageManager
    public final void removeMessageListener(String str, IStreamMessageListener iStreamMessageListener) {
        if (str == null) {
            return;
        }
        this.b.removeMessageListener(str, iStreamMessageListener);
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final void addWRDSMessageListener(String str, OnMessageListener onMessageListener) {
        IWRDSMessageManager iWRDSMessageManager;
        IMessageManager iMessageManager = this.a;
        if ((iMessageManager instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) iMessageManager) != null) {
            iWRDSMessageManager.addWRDSMessageListener(str, onMessageListener);
        }
    }

    @Override // com.bytedance.android.livesdkapi.message.IPreviewMessageManager
    public final void removeWRDSListener(IPreviewSyncDataType type, OnWRDSDataUpdateListener listener) {
        OnRoomDataSyncListener onRoomDataSyncListener;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String syncKey = type.getSyncKey();
        if (((HashMap) this.f).containsKey(syncKey) || ((HashMap) this.e).containsKey(syncKey)) {
            Set set = (Set) ((HashMap) this.f).get(syncKey);
            if (set != null) {
                set.remove(listener);
            }
            Collection collection = (Collection) ((HashMap) this.f).get(syncKey);
            if ((collection == null || collection.isEmpty()) && (onRoomDataSyncListener = (OnRoomDataSyncListener) ((HashMap) this.e).get(syncKey)) != null) {
                this.c.removeRoomDataSyncListener(onRoomDataSyncListener);
                ((HashMap) this.e).remove(syncKey);
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final void addWRDSMessageListener(String str, OnMessageListener onMessageListener, String str2) {
        IWRDSMessageManager iWRDSMessageManager;
        IMessageManager iMessageManager = this.a;
        if ((iMessageManager instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) iMessageManager) != null) {
            iWRDSMessageManager.addWRDSMessageListener(str, onMessageListener, str2);
        }
    }

    public C924910a4E(IMessageManager messageManager, MessageStreamManager messageStreamManager, WRDSManager wrdsManager) {
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        Intrinsics.checkNotNullParameter(messageStreamManager, "messageStreamManager");
        Intrinsics.checkNotNullParameter(wrdsManager, "wrdsManager");
        this.a = messageManager;
        this.b = messageStreamManager;
        this.c = wrdsManager;
        this.d = "PreviewMessageManager";
        this.e = new HashMap();
        this.f = new HashMap();
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0OmR
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.g = value.booleanValue();
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager
    public final void addWRDSMessageListener(int i, OnMessageListener onMessageListener, String str) {
        if (onMessageListener == null) {
            return;
        }
        this.a.addMessageListener(i, onMessageListener);
        IMessage newestWRDSMessage = getNewestWRDSMessage(i, str);
        if (newestWRDSMessage != null) {
            onMessageListener.onMessage(newestWRDSMessage);
        }
    }

    @Override // com.bytedance.android.livesdkapi.message.IPreviewMessageManager
    public final void addWRDSListener(IPreviewSyncDataType type, OnWRDSDataUpdateListener listener, boolean z) {
        Long lValueOf;
        Set<OnWRDSDataUpdateListener> set;
        AbstractCollection linkedHashSet;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
        final String syncKey = type.getSyncKey();
        C924920a4F.LIZ(syncKey, type.getDataClass());
        if (!((HashMap) this.f).containsKey(syncKey)) {
            Map<String, Set<OnWRDSDataUpdateListener>> map = this.f;
            if (this.g) {
                linkedHashSet = new CopyOnWriteArraySet();
            } else {
                linkedHashSet = new LinkedHashSet();
            }
            ((HashMap) map).put(syncKey, linkedHashSet);
        }
        Set set2 = (Set) ((HashMap) this.f).get(syncKey);
        if (set2 != null) {
            set2.add(listener);
        }
        if (z) {
            RoomDataSync dataSync = this.c.getDataSync(syncKey);
            String str = this.d;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("wrds key: ");
            sb.append(syncKey);
            sb.append(" get dataSync, version: ");
            String bizLogId = null;
            if (dataSync != null) {
                lValueOf = Long.valueOf(dataSync.getVersion());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            sb.append(", bizLogId: ");
            if (dataSync != null) {
                bizLogId = dataSync.getBizLogId();
            }
            sb.append(bizLogId);
            ALogger.i(str, StringBuilderCache.release(sb));
            if (dataSync != null && (set = (Set) ((HashMap) this.f).get(syncKey)) != null) {
                for (OnWRDSDataUpdateListener onWRDSDataUpdateListener : set) {
                    OnRoomDataSyncListener dataSyncListener = onWRDSDataUpdateListener.getDataSyncListener();
                    if (dataSyncListener != null) {
                        dataSyncListener.onRoomDataSync(dataSync);
                    }
                    onWRDSDataUpdateListener.LIZLLL(dataSync.getDecodeValue(), dataSync.getKey());
                }
            }
        }
        if (!((HashMap) this.e).containsKey(syncKey)) {
            OnRoomDataSyncListener onRoomDataSyncListener = new OnRoomDataSyncListener() { // from class: X.0Zew
                @Override // com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener
                public final void onClear() {
                }

                @Override // com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener
                public final void onRoomDataSync(RoomDataSync roomDataSync) {
                    Intrinsics.checkNotNullParameter(roomDataSync, "roomDataSync");
                    Set<OnWRDSDataUpdateListener> set3 = (Set) ((HashMap) this.LIZ.f).get(syncKey);
                    if (set3 != null) {
                        for (OnWRDSDataUpdateListener onWRDSDataUpdateListener2 : set3) {
                            OnRoomDataSyncListener dataSyncListener2 = onWRDSDataUpdateListener2.getDataSyncListener();
                            if (dataSyncListener2 != null) {
                                dataSyncListener2.onRoomDataSync(roomDataSync);
                            }
                            onWRDSDataUpdateListener2.LIZLLL(roomDataSync.getDecodeValue(), roomDataSync.getKey());
                        }
                    }
                }
            };
            this.c.addRoomDataSyncListener(syncKey, onRoomDataSyncListener);
            ((HashMap) this.e).put(syncKey, onRoomDataSyncListener);
        }
    }
}
