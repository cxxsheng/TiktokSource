package com.bytedance.android.live.liveinteract.theme;

import X.C289910BHu;
import android.text.TextUtils;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class ThemeRedDotUtilKt {
    public static final String LIZ(int i, String scene, String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append("13");
        sb.append(scene);
        sb.append("13");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static final void increaseThemeRedDotCount(String scene, int i, String str, double d) {
        double dDoubleValue;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        PluginProperty<Map<String, Double>> pluginProperty = LiveInfraPluginProperties.LIVE_THEME_REDDOT_SHOW_TIMES;
        Map<String, Double> mapLIZ = pluginProperty.LIZ();
        String strLIZ = LIZ(i, scene, str);
        Intrinsics.checkNotNull(mapLIZ);
        Double d2 = mapLIZ.get(strLIZ);
        if (d2 != null) {
            dDoubleValue = d2.doubleValue();
        } else {
            dDoubleValue = 0.0d;
        }
        mapLIZ.put(strLIZ, Double.valueOf(dDoubleValue + d));
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, mapLIZ);
    }

    public static final boolean shouldShowThemeRedDot(String scene, int i, String str, double d) {
        double dDoubleValue;
        Double d2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Map<String, Double> mapLIZ = LiveInfraPluginProperties.LIVE_THEME_REDDOT_SHOW_TIMES.LIZ();
        if (mapLIZ != null && (d2 = mapLIZ.get(LIZ(i, scene, str))) != null) {
            dDoubleValue = d2.doubleValue();
        } else {
            dDoubleValue = 0.0d;
        }
        if (dDoubleValue >= d) {
            return false;
        }
        return true;
    }
}
