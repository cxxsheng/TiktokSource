package com.bytedance.android.livesdk.config.link;

import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.VIDEO_TALK_REMEMBER_CAMERA;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.DeviceScoreHelper;

/* loaded from: classes52.dex */
public final class VideoCameraABUtils {
    public static boolean canOpenEffect() {
        float score = DeviceScoreHelper.getScore(false);
        if (score > 0.0f && score < new SSettingKey<Float>() { // from class: X.0CAs
            {
                Float.valueOf(5.5f);
            }
        }.getValue().floatValue()) {
            return false;
        }
        return true;
    }

    public static boolean isSupportCamera(boolean z, boolean z2) {
        if (z) {
            return z2;
        }
        if (z2 && new SSettingKey<Integer>() { // from class: X.0CAt
        }.getValue().intValue() == 2) {
            return true;
        }
        return false;
    }

    public static int getLinkMode(int i, boolean z) {
        if (VIDEO_TALK_REMEMBER_CAMERA.INSTANCE.getValue().booleanValue()) {
            PluginProperty<Integer> pluginProperty = LiveInfraPluginProperties.VIDEO_TALK_OPENED_CAMERA;
            if (pluginProperty.LIZ().intValue() > 0 && isSupportCamera(false, z)) {
                return pluginProperty.LIZ().intValue();
            }
            return i;
        }
        return i;
    }
}
