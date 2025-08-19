package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.wrsc.IWRDSManager;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import com.ss.ugc.live.sdk.message.wrsc.data.RoomDataSync;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r7r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1580640r7r extends ViewModel {
    public final Map<String, WRDSSettingItem<?>> a = new HashMap();
    public IWRDSManager b;

    public final void release() {
        IWRDSManager iWRDSManager = this.b;
        if (iWRDSManager == null) {
            return;
        }
        Iterator it = ((HashMap) this.a).entrySet().iterator();
        while (it.hasNext()) {
            OnRoomDataSyncListener onRoomDataSyncListener = ((WRDSSettingItem) ((Map.Entry) it.next()).getValue()).LIZLLL;
            if (onRoomDataSyncListener != null) {
                iWRDSManager.removeDataSyncListener(onRoomDataSyncListener);
            }
        }
    }

    public final void Yk1(IWRDSManager wrdsManager) {
        Intrinsics.checkNotNullParameter(wrdsManager, "wrdsManager");
        this.b = wrdsManager;
        for (Map.Entry entry : ((HashMap) this.a).entrySet()) {
            final String str = (String) entry.getKey();
            final WRDSSettingItem wRDSSettingItem = (WRDSSettingItem) entry.getValue();
            wRDSSettingItem.LIZJ = wrdsManager.getRoomId();
            RoomDataSync dataSync = wrdsManager.getDataSync(str);
            if (dataSync != null) {
                wRDSSettingItem.onRoomDataSync(dataSync);
            }
            OnRoomDataSyncListener onRoomDataSyncListener = new OnRoomDataSyncListener() { // from class: X.0QCn
                @Override // com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener
                public final void onClear() {
                    wRDSSettingItem.onClear();
                }

                @Override // com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener
                public final void onRoomDataSync(RoomDataSync roomDataSync) {
                    Intrinsics.checkNotNullParameter(roomDataSync, "roomDataSync");
                    LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("wrds key: ");
                    sb.append(str);
                    sb.append(" notify update, version: ");
                    sb.append(roomDataSync.getVersion());
                    sb.append(", bizLogId: ");
                    sb.append(roomDataSync.getBizLogId());
                    String strRelease = StringBuilderCache.release(sb);
                    liveTraceLoggerInst.getClass();
                    AbstractC212611182c.LJIIJ("LiveMessageTracer", strRelease);
                    wRDSSettingItem.onRoomDataSync(roomDataSync);
                }
            };
            wRDSSettingItem.LIZLLL = onRoomDataSyncListener;
            wrdsManager.addDataSyncListener(str, onRoomDataSyncListener);
        }
    }

    public final <T> WRDSSettingItem<T> Zk1(Class<T> type, String key) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(key, "key");
        WRDSSettingItem<T> wRDSSettingItem = new WRDSSettingItem<>(key);
        ((HashMap) this.a).put(key, wRDSSettingItem);
        C924920a4F.LIZ(key, type);
        return wRDSSettingItem;
    }
}
