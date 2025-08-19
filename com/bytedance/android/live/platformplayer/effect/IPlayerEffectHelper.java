package com.bytedance.android.live.platformplayer.effect;

import android.os.Build;
import com.bytedance.android.livesdkapi.roomplayer.PlayerEffectLogLevel;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectCallback;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectInitConfigBuilder;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectMessageListener;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectResourceFinder;

/* loaded from: classes16.dex */
public interface IPlayerEffectHelper {
    String getAbInfo();

    VideoEffectInitConfigBuilder obtainBuilder(String str, boolean z, String str2, String str3, PlayerEffectLogLevel playerEffectLogLevel, VideoEffectMessageListener videoEffectMessageListener, VideoEffectCallback videoEffectCallback, VideoEffectResourceFinder videoEffectResourceFinder);

    void prepare();

    void release();

    public static final class DefaultImpls {
        public static /* synthetic */ VideoEffectInitConfigBuilder obtainBuilder$default(IPlayerEffectHelper iPlayerEffectHelper, String str, boolean z, String str2, String str3, PlayerEffectLogLevel playerEffectLogLevel, VideoEffectMessageListener videoEffectMessageListener, VideoEffectCallback videoEffectCallback, VideoEffectResourceFinder videoEffectResourceFinder, int i, Object obj) {
            VideoEffectCallback videoEffectCallback2 = videoEffectCallback;
            VideoEffectMessageListener videoEffectMessageListener2 = videoEffectMessageListener;
            PlayerEffectLogLevel playerEffectLogLevel2 = playerEffectLogLevel;
            String str4 = str3;
            String str5 = str2;
            boolean z2 = z;
            String str6 = str;
            if (obj == null) {
                if ((i & 1) != 0) {
                    str6 = "live";
                }
                if ((i & 2) != 0) {
                    z2 = true;
                }
                if ((i & 4) != 0) {
                    str5 = Build.MODEL;
                }
                if ((i & 8) != 0) {
                    str4 = "live_player_sdk";
                }
                if ((i & 16) != 0) {
                    playerEffectLogLevel2 = PlayerEffectLogLevel.LevelDebug;
                }
                VideoEffectResourceFinder videoEffectResourceFinder2 = null;
                if ((i & 32) != 0) {
                    videoEffectMessageListener2 = null;
                }
                if ((i & 64) != 0) {
                    videoEffectCallback2 = null;
                }
                if ((i & 128) == 0) {
                    videoEffectResourceFinder2 = videoEffectResourceFinder;
                }
                return iPlayerEffectHelper.obtainBuilder(str6, z2, str5, str4, playerEffectLogLevel2, videoEffectMessageListener2, videoEffectCallback2, videoEffectResourceFinder2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: obtainBuilder");
        }
    }
}
