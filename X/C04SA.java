package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.MULTI_LOAD_REV_IN_P0;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* renamed from: X.04SA, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04SA {
    public static final boolean LIZ(Room room, DataCenter dataCenter) {
        Map<String, Long> map;
        Map<String, Long> map2;
        C04S8 c04s8;
        int i;
        Integer value = MULTI_LOAD_REV_IN_P0.INSTANCE.getValue();
        if (value != null && value.intValue() == 1) {
            ALogger.e("MultiLinkPreloadWidget", "preloadSetting = 1, do preload without check");
            return true;
        }
        if (value != null && value.intValue() == 2 && room != null && (((map = room.linkMap) != null && map.containsKey(ProfileManager.VERSION)) || ((map2 = room.linkMap) != null && map2.containsKey("7")))) {
            if (dataCenter != null && (c04s8 = (C04S8) dataCenter.get("DATA_MULTI_REVENUE_PRELOAD_INFO", (String) null)) != null) {
                if (room.getRoomId() != c04s8.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("preloadSetting = 2, refuse preload for invalid roomID,  preload: ");
                    sb.append(c04s8.LIZ);
                    sb.append(" current: ");
                    sb.append(room.getRoomId());
                    ALogger.e("MultiLinkPreloadWidget", StringBuilderCache.release(sb));
                    return false;
                }
                Map<String, Long> map3 = room.linkMap;
                if (map3 != null) {
                    long j = c04s8.LIZJ;
                    if (j == 2) {
                        i = 1;
                    } else if (j == 6) {
                        i = 7;
                    } else {
                        i = 0;
                    }
                    Long l = map3.get(String.valueOf(i));
                    if (l != null) {
                        long jLongValue = l.longValue();
                        if (jLongValue != c04s8.LIZIZ) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("preloadSetting = 2, refuse preload for invalid channelID: ");
                            sb2.append(jLongValue);
                            sb2.append(", preloadInfo: ");
                            sb2.append(c04s8);
                            ALogger.e("MultiLinkPreloadWidget", StringBuilderCache.release(sb2));
                            return false;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("preloadSetting = 2, and preload for ");
                        sb3.append(c04s8);
                        ALogger.e("MultiLinkPreloadWidget", StringBuilderCache.release(sb3));
                        return true;
                    }
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("preloadSetting = 2, refuse preload for linkMap not contains sei version linkmap: ");
                sb4.append(room.linkMap);
                sb4.append(", preloadInfo: ");
                sb4.append(c04s8);
                sb4.append(' ');
                ALogger.e("MultiLinkPreloadWidget", StringBuilderCache.release(sb4));
                return false;
            }
            ALogger.e("MultiLinkPreloadWidget", "preloadSetting = 2, refuse preload for null preloadInfo");
        }
        return false;
    }
}
