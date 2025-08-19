package com.bytedance.android.live.core.setting;

import X.C773610UGe;
import X.C939360aRX;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes16.dex */
public interface CoreSettingKeys {
    public static final SettingKey<Boolean> APPLOG_CORE_V3_ONLY;
    public static final SettingKey<C773610UGe[]> COUNTRY_CODE_LIST;
    public static final SettingKey<Integer> ENABLE_ALOG;
    public static final SettingKey<Integer> ENABLE_CUSTOM_TTPLAYER;
    public static final SettingKey<Boolean> ENABLE_IMAGE_DEFAULT_565 = new SettingKey<>("enable_image_default_565", Boolean.TRUE, "是否默认开启565");
    public static final SettingKey<Integer> ENABLE_MONITOR_TO_ALOG;
    public static final SettingKey<Integer> ENABLE_NEW_CHAT_NAME;
    public static final SettingKey<Integer> IMAGE_DOWNLOAD_THREAD_SIZE;
    public static final SettingKey<Boolean> LIFT_CHAT_RESTRICTION;
    public static final SettingKey<C939360aRX> LIVE_FEED_PRELOAD;
    public static final SettingKey<Integer> MAX_CACHE_ASHM_ENTRIES;
    public static final SettingKey<Integer> MAX_CACHE_ENTRIES;
    public static final SettingKey<Integer> MAX_CACHE_EVICTION_ENTRIES;
    public static final SettingKey<Integer> PROFILE_DOWNLOAD_STYLE;
    public static final SettingKey<String> REGION;
    public static final SettingKey<String> SHARE_DESC_SUFFIX;
    public static final SettingKey<String> SHARE_DESC_SUFFIX_URL;
    public static final SettingKey<Integer> TEST_FAKE_REGION;
    public static final SettingKey<String> TRACKING_CUSTOM_UA;

    static {
        Boolean bool = Boolean.FALSE;
        APPLOG_CORE_V3_ONLY = new SettingKey<>("applog_core_v3_only", bool, "推荐用核心埋点只发V3", "false:双发", "true:只发V3");
        PROFILE_DOWNLOAD_STYLE = new SettingKey<>("profile_download_style", 0, "我的 tab 是否显示下载任务", "0: 不显示", "1: 显示");
        ENABLE_NEW_CHAT_NAME = new SettingKey<>("enable_im_new_name", 0, "私信改名为聊天", "0:私信", "1:聊天");
        LIFT_CHAT_RESTRICTION = new SettingKey<>("ichat_restrict_range", bool, "是否放开私信开关", "true:表示放开限制，关注就能发私信", "false:表示互关才能发私信");
        COUNTRY_CODE_LIST = new SettingKey<>("country_code_maps", C773610UGe[].class, "国家码下发");
        REGION = new SettingKey<>("region", "");
        IMAGE_DOWNLOAD_THREAD_SIZE = new SettingKey<>("image_download_thread_size", 8);
        ENABLE_ALOG = new SettingKey<>("enable_alog", 0, "是否开启ALOG回捞", "0:不开启", "1:开启");
        ENABLE_MONITOR_TO_ALOG = new SettingKey<>("enable_monitor_to_alog", 0, "是否开启monitor日志输出到ALog", "0:默认开启", "1:不开启");
        ENABLE_CUSTOM_TTPLAYER = new SettingKey<>("enable_custom_ttplayer", 1, "选择礼物播放器的实现方式", "0:使用TTVideoEngine", "1:使用自定义的TTMediaPlayer");
        MAX_CACHE_EVICTION_ENTRIES = new SettingKey<>("fresco_mem", 100);
        MAX_CACHE_ASHM_ENTRIES = new SettingKey<>("MAX_CACHE_ASHM_ENTRIES", 128);
        MAX_CACHE_ENTRIES = new SettingKey<>("MAX_CACHE_ENTRIES", Integer.valueOf(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
        SHARE_DESC_SUFFIX = new SettingKey<>("share_desc_suffix", "");
        SHARE_DESC_SUFFIX_URL = new SettingKey<>("share_desc_suffix_url", "");
        TRACKING_CUSTOM_UA = new SettingKey<>("tracking_custom_ua_format", "", "自定义 UA");
        SettingKey<Integer> settingKey = new SettingKey<>("fake_regions", 0, "local_test fake国家", "0:中国", "1:摩洛哥", "2:沙特阿拉伯", "3:法国", "4:阿联酋");
        settingKey.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
        TEST_FAKE_REGION = settingKey;
        LIVE_FEED_PRELOAD = new SettingKey<>("live_feed_preload", "feed load more配置", new C939360aRX(), new C939360aRX());
    }
}
