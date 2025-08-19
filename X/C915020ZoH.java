package X;

import android.app.Application;
import android.content.Intent;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZoH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C915020ZoH {
    @JvmStatic
    public static final void LIZ(Map<String, Long> map) {
        RoomContext roomContextLIZLLL;
        String str;
        if (map == null || (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) == null) {
            return;
        }
        boolean zBooleanValue = roomContextLIZLLL.isAnchor().getValue().booleanValue();
        C915030ZoI value = new SSettingKey<C915030ZoI>() { // from class: X.0ZoG
            static {
                C914920Zo7.LIZ.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
            }

            {
                new C915030ZoI();
                new C915030ZoI();
            }
        }.getValue();
        if (zBooleanValue) {
            if (!value.LIZ) {
                return;
            }
        } else if (!value.LIZIZ) {
            return;
        }
        Long l = map.get("mem_java_used");
        if (l != null) {
            long jLongValue = l.longValue();
            long jMaxMemory = Runtime.getRuntime().maxMemory();
            if (jLongValue <= 0 || jMaxMemory <= 0 || (jLongValue * 100) / jMaxMemory < value.LIZJ) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            PluginProperty<Long> pluginProperty = LivePluginProperties.LJJIJL;
            Long lLIZ = pluginProperty.LIZ();
            Intrinsics.checkNotNullExpressionValue(lLIZ, "getValue(...)");
            if (jCurrentTimeMillis - lLIZ.longValue() < value.LIZ()) {
                return;
            }
            C289910BHu.LJ(pluginProperty, Long.valueOf(jCurrentTimeMillis));
            Application applicationLIZ = C442650HHg.LIZ();
            if (applicationLIZ == null) {
                return;
            }
            Intent intent = new Intent("com.ss.aweme.hprof.custom_dump");
            if (zBooleanValue) {
                str = "live_kaibo";
            } else {
                str = "live_kanbo";
            }
            intent.putExtra("sub_type", str);
            LocalBroadcastManager.getInstance(applicationLIZ).sendBroadcast(intent);
        }
    }
}
