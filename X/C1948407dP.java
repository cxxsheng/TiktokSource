package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.TimeUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.config.PlayerTipsFilterConfig;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.strategy.StrategyConvertHelper;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07dP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1948407dP {
    public static C1948507dQ LIZ;

    public static InterfaceC1162704Zy LIZIZ() {
        InterfaceC1591810rPs roomDataContext;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService == null || (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) == null) {
            return null;
        }
        return roomDataContext.Xa();
    }

    public static C1948507dQ LIZ() {
        if (LIZ == null) {
            LIZ = (C1948507dQ) StrategyConvertHelper.getObjectStrategyValue("live_player_resolution_switch_tips", new C1948507dQ(60000L, 10, 2), true, true);
        }
        C1948507dQ c1948507dQ = LIZ;
        Intrinsics.checkNotNull(c1948507dQ);
        return c1948507dQ;
    }

    public static void LIZLLL() {
        ALogger.d("PlayerTipsLog", "PlayerTipsHelper recordCloseTips");
        PluginProperty<PlayerTipsFilterConfig> pluginProperty = LivePluginProperties.LJJIIZI;
        PlayerTipsFilterConfig playerTipsFilterConfigLIZ = pluginProperty.LIZ();
        C289910BHu.LJ(pluginProperty, playerTipsFilterConfigLIZ.copy(playerTipsFilterConfigLIZ.LIZIZ, pluginProperty.LIZ().getCloseTimes() + 1, playerTipsFilterConfigLIZ.LIZ));
    }

    public static boolean LIZJ(C06N3 tips) {
        Intrinsics.checkNotNullParameter(tips, "tips");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerTipsHelper post ");
        sb.append(tips);
        ALogger.d("PlayerTipsLog", StringBuilderCache.release(sb));
        if (tips.LIZ == 1 && !new SSettingKey<Boolean>() { // from class: X.07dR
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            PluginProperty<PlayerTipsFilterConfig> pluginProperty = LivePluginProperties.LJJIIZI;
            long showTimestamp = pluginProperty.LIZ().getShowTimestamp();
            if (TimeUtils.isToday(showTimestamp)) {
                int showTimes = pluginProperty.LIZ().getShowTimes();
                int closeTimes = pluginProperty.LIZ().getCloseTimes();
                long jCurrentTimeMillis = System.currentTimeMillis() - showTimestamp;
                if (showTimes < LIZ().LIZIZ() && closeTimes < LIZ().LIZ()) {
                    if (jCurrentTimeMillis <= LIZ().LIZJ()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("PlayerTipsHelper checkTipsFilter fail by today interval:");
                        sb2.append(jCurrentTimeMillis);
                        ALogger.d("PlayerTipsLog", StringBuilderCache.release(sb2));
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("PlayerTipsHelper checkTipsFilter success by today interval:");
                        sb3.append(jCurrentTimeMillis);
                        sb3.append(",showCount:");
                        sb3.append(showTimes);
                        sb3.append(",closeCount:");
                        sb3.append(closeTimes);
                        ALogger.d("PlayerTipsLog", StringBuilderCache.release(sb3));
                    }
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("PlayerTipsHelper checkTipsFilter fail by today interval:");
                    sb4.append(jCurrentTimeMillis);
                    sb4.append(",showCount:");
                    sb4.append(showTimes);
                    sb4.append(",closeCount:");
                    sb4.append(closeTimes);
                    ALogger.d("PlayerTipsLog", StringBuilderCache.release(sb4));
                }
                ALogger.d("PlayerTipsLog", "PlayerTipsHelper post fail by filter");
                return false;
            }
            ALogger.d("PlayerTipsLog", "PlayerTipsHelper checkTipsFilter success by not today");
            C289910BHu.LJ(pluginProperty, pluginProperty.LIZ().copy(0, 0, 0L));
        }
        if (tips.LIZ == 1 && tips.LIZIZ != 0) {
            PluginProperty<PlayerTipsFilterConfig> pluginProperty2 = LivePluginProperties.LJJIIZI;
            int showTimes2 = pluginProperty2.LIZ().getShowTimes();
            PlayerTipsFilterConfig playerTipsFilterConfigLIZ = pluginProperty2.LIZ();
            C289910BHu.LJ(pluginProperty2, playerTipsFilterConfigLIZ.copy(showTimes2 + 1, playerTipsFilterConfigLIZ.LIZJ, System.currentTimeMillis()));
        }
        InterfaceC1162704Zy interfaceC1162704ZyLIZIZ = LIZIZ();
        if (interfaceC1162704ZyLIZIZ != null) {
            interfaceC1162704ZyLIZIZ.setValue(tips);
        }
        InterfaceC1162704Zy interfaceC1162704ZyLIZIZ2 = LIZIZ();
        if (interfaceC1162704ZyLIZIZ2 == null || interfaceC1162704ZyLIZIZ2.getValue() == 0) {
            return false;
        }
        return true;
    }
}
