package X;

import com.ss.ugc.live.sdk.message.wrsc.IWRDSManager;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import com.ss.ugc.live.sdk.message.wrsc.data.RoomDataSync;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aCy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930330aCy implements IWRDSManager {
    public final long a;
    public final long b;
    public final Map<String, RoomDataSync> c = new LinkedHashMap();
    public final HashMap<String, Set<OnRoomDataSyncListener>> d = new HashMap<>();

    @Override // com.ss.ugc.live.sdk.message.wrsc.IWRDSManager
    public final long getChannelId() {
        return this.b;
    }

    @Override // com.ss.ugc.live.sdk.message.wrsc.IWRDSManager
    public final long getRoomId() {
        return this.a;
    }

    @Override // com.ss.ugc.live.sdk.message.wrsc.IWRDSManager
    public final RoomDataSync getDataSync(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (RoomDataSync) ((LinkedHashMap) this.c).get(key);
    }

    @Override // com.ss.ugc.live.sdk.message.wrsc.IWRDSManager
    public final void removeDataSyncListener(OnRoomDataSyncListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Iterator<Map.Entry<String, Set<OnRoomDataSyncListener>>> it = this.d.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().remove(listener);
        }
    }

    public C930330aCy(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    @Override // com.ss.ugc.live.sdk.message.wrsc.IWRDSManager
    public final void addDataSyncListener(String key, OnRoomDataSyncListener listener) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Set<OnRoomDataSyncListener> copyOnWriteArraySet = this.d.get(key);
        if (copyOnWriteArraySet == null) {
            copyOnWriteArraySet = new CopyOnWriteArraySet<>();
            this.d.put(key, copyOnWriteArraySet);
        }
        copyOnWriteArraySet.add(listener);
    }
}
