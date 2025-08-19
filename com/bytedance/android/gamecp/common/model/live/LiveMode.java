package com.bytedance.android.gamecp.common.model.live;

import android.text.TextUtils;
import com.bytedance.android.gamecp.host_api.GameCpTargetUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public enum LiveMode {
    VIDEO("general", false, true),
    AUDIO("general", false, false),
    THIRD_PARTY("thirdparty", true, false),
    SCREEN_RECORD("game", true, false),
    MEDIA("media", isStreamingBackgroundForMedia(), isUserCameraForMedia()),
    OFFICIAL_ACTIVITY("official_activity", false, false),
    ACQUAINTANCE("acquaintance", false, false),
    UNDEFINED("undefined", false, false);


    @SerializedName("isStreamingBackground")
    public final boolean isStreamingBackground;

    @SerializedName("isUsingCamera")
    public final boolean isUsingCamera;

    @SerializedName("logStreamingType")
    public final String logStreamingType;

    public static boolean isStreamingBackgroundForMedia() {
        return GameCpTargetUtils.isXT();
    }

    public static boolean isUserCameraForMedia() {
        return !GameCpTargetUtils.isXT();
    }

    public static LiveMode createBySchemeStartSource(String str) {
        if (str == null || str.isEmpty() || !TextUtils.equals(str, ProfileManager.VERSION)) {
            return null;
        }
        return AUDIO;
    }

    public static LiveMode valueOf(int i) {
        if (i >= 0 && i < values().length) {
            return values()[i];
        }
        return UNDEFINED;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static LiveMode createBySchemeLiveScene(String str) {
        if (str != null && !str.isEmpty()) {
            switch (str.hashCode()) {
                case -1820761141:
                    if (str.equals("external")) {
                        return THIRD_PARTY;
                    }
                    break;
                case 3165170:
                    if (str.equals("game")) {
                        return SCREEN_RECORD;
                    }
                    break;
                case 93166550:
                    if (str.equals("audio")) {
                        return AUDIO;
                    }
                    break;
                case 112202875:
                    if (str.equals(UGCMonitor.TYPE_VIDEO)) {
                        return VIDEO;
                    }
                    break;
            }
        }
        return null;
    }

    LiveMode(String str, boolean z, boolean z2) {
        this.logStreamingType = str;
        this.isStreamingBackground = z;
        this.isUsingCamera = z2;
    }
}
