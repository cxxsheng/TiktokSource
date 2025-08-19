package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;

/* loaded from: classes8.dex */
public final class LIVE_AUDIO_LIVE_WEBP extends SSettingKey<String> {
    public static final LIVE_AUDIO_LIVE_WEBP INSTANCE = new LIVE_AUDIO_LIVE_WEBP();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_AUDIO_LIVE_WEBP() {
        boolean z;
        Boolean bool = Boolean.FALSE;
        Object objThen = ThenKt.then(bool, "https://p3-webcast.huoshanimg.com/img/webcast/audio_bg_default_normal_avatar.webp~tplv-obj.image");
        Object objThen2 = ThenKt.then(bool, "https://p3-webcast.bdxiguaimg.com/img/webcast/audio_bg_default_normal_avatar.webp~tplv-obj.image");
        Object objThen3 = ThenKt.then(bool, "https://p3-webcast.toutiaoimg.com/img/webcast/audio_bg_default_normal_avatar.webp~tplv-obj.image");
        if (!LiveFlavorUtils.isDouyin && !LiveFlavorUtils.isDylite) {
            z = false;
        } else {
            z = true;
        }
        super("live_audio_live_webp", OtherwiseKt.otherwise(objThen, OtherwiseKt.otherwise(objThen2, OtherwiseKt.otherwise(objThen3, OtherwiseKt.otherwise(ThenKt.then(Boolean.valueOf(z), "https://p3-webcast.douyinpic.com/img/webcast/audio_bg_default_normal_avatar.webp~tplv-obj.image"), "https://p3-webcast.douyinpic.com/img/webcast/audio_bg_default_normal_avatar.webp~tplv-obj.image")))), "语音直播间动效资源");
    }
}
