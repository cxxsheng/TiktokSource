package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_UPDATE_SINGER_ON_SONGE_CHANGE extends SSettingKey<Boolean> {
    public static final LIVE_UPDATE_SINGER_ON_SONGE_CHANGE INSTANCE = new LIVE_UPDATE_SINGER_ON_SONGE_CHANGE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_UPDATE_SINGER_ON_SONGE_CHANGE() {
        Boolean bool = Boolean.TRUE;
        super("ktv_update_singer_on_song_change", "歌曲变化是否更新isSinger标记", bool, bool);
    }
}
