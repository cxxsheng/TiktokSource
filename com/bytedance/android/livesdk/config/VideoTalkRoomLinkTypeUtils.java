package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.livesdk.config.link.VideoCameraABUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class VideoTalkRoomLinkTypeUtils {
    static {
        new VideoTalkRoomLinkTypeUtils();
    }

    @JvmStatic
    public static final boolean checkScene(int i) {
        return i == 1 || i == 8 || i == 12 || i == 16;
    }

    @JvmStatic
    public static final boolean checkSetting() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0C5y
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    @JvmStatic
    public static final boolean checkAll(int i, boolean z) {
        if (!checkSetting() || !z || !checkScene(i)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final int getLinkMode(int i, int i2, boolean z) {
        if (checkAll(i2, z)) {
            if (LiveInfraPluginProperties.LIVE_BIG_PARTY_AUDIENCE_DEFAULT_OPEN_VIDEO.LIZ().booleanValue() && LiveInfraPluginProperties.LINK_MIC_SUPPORT_CAMERA.LIZ().booleanValue() && VideoCameraABUtils.isSupportCamera(false, true)) {
                return 1;
            }
            if (i != 1) {
                return i;
            }
            return 2;
        }
        return i;
    }
}
