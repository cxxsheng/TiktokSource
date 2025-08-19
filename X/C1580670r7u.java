package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.interfaces.ILogger;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import com.ss.ugc.live.sdk.message.wrsc.WRDSMessage;
import com.ss.ugc.live.sdk.message.wrsc.data.RoomDataSync;
import com.ss.ugc.live.sdk.message.wrsc.utils.WrdsUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r7u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1580670r7u implements InterfaceC1580680r7v {
    public final long LIZ;
    public final Map<Long, C930330aCy> LIZIZ = new LinkedHashMap();
    public final CopyOnWriteArrayList<OnRoomDataSyncListener> LIZJ = new CopyOnWriteArrayList<>();

    public C1580670r7u(long j) {
        this.LIZ = j;
    }

    public final C930330aCy LIZIZ(long j) {
        C930330aCy c930330aCy = (C930330aCy) ((LinkedHashMap) this.LIZIZ).get(Long.valueOf(j));
        if (c930330aCy == null) {
            C930330aCy c930330aCy2 = new C930330aCy(this.LIZ, j);
            this.LIZIZ.put(Long.valueOf(j), c930330aCy2);
            return c930330aCy2;
        }
        return c930330aCy;
    }

    @Override // X.InterfaceC1580680r7v
    public final void LIZ(WRDSMessage message, ILogger logger) {
        HashMap<String, Set<OnRoomDataSyncListener>> map;
        Set<OnRoomDataSyncListener> set;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(logger, "logger");
        long channelId = message.getChannelId();
        Map<String, RoomDataSync> roomDataSyncs = message.getRoomDataSyncs();
        if (channelId <= 0) {
            return;
        }
        for (Map.Entry<String, RoomDataSync> entry : roomDataSyncs.entrySet()) {
            String syncKey = entry.getKey();
            RoomDataSync syncData = entry.getValue();
            WrdsUtils.addTimeInfo(message, syncData);
            C930330aCy c930330aCyLIZIZ = LIZIZ(channelId);
            RoomDataSync dataSync = c930330aCyLIZIZ.getDataSync(syncKey);
            if (dataSync == null) {
                Intrinsics.checkNotNullParameter(syncKey, "syncKey");
                Intrinsics.checkNotNullParameter(syncData, "syncData");
                c930330aCyLIZIZ.c.put(syncKey, syncData);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("channel[");
                sb.append(channelId);
                sb.append("], wrds key: ");
                sb.append(syncKey);
                sb.append(" init, update version: ");
                sb.append(syncData.getVersion());
                C1618190s6Q.LIZJ(logger, StringBuilderCache.release(sb));
            } else {
                long version = dataSync.getVersion();
                long version2 = syncData.getVersion();
                if (version2 > version) {
                    Intrinsics.checkNotNullParameter(syncKey, "syncKey");
                    c930330aCyLIZIZ.c.put(syncKey, syncData);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("channel[");
                    sb2.append(channelId);
                    sb2.append("], wrds key: ");
                    sb2.append(syncKey);
                    sb2.append(" update, previous version: ");
                    sb2.append(version);
                    sb2.append(", update version: ");
                    sb2.append(version2);
                    C1618190s6Q.LIZJ(logger, StringBuilderCache.release(sb2));
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("channel[");
                    sb3.append(channelId);
                    sb3.append("], wrds key: ");
                    sb3.append(syncKey);
                    sb3.append(" no need update, previous version: ");
                    sb3.append(version);
                    sb3.append(", update version: ");
                    sb3.append(version2);
                    C1618190s6Q.LIZJ(logger, StringBuilderCache.release(sb3));
                }
            }
            Iterator<OnRoomDataSyncListener> it = this.LIZJ.iterator();
            while (it.hasNext()) {
                it.next().onRoomDataSync(syncData);
            }
            C930330aCy c930330aCy = (C930330aCy) ((LinkedHashMap) this.LIZIZ).get(Long.valueOf(channelId));
            if (c930330aCy != null && (map = c930330aCy.d) != null && (set = map.get(syncKey)) != null) {
                Iterator<T> it2 = set.iterator();
                while (it2.hasNext()) {
                    ((OnRoomDataSyncListener) it2.next()).onRoomDataSync(syncData);
                }
            }
        }
    }
}
