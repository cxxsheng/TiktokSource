package com.bytedance.android.live.browser.webview.config;

import com.bytedance.android.live.core.setting.SettingKey;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes25.dex */
public interface LiveHybridSettingKeys {
    public static final SettingKey<Boolean> ARGUS_API_PARAM_JSB_DELETE_TOKEN;
    public static final SettingKey<Boolean> ARGUS_DELETE_GET_XTT_TOKEN_JSB;
    public static final SettingKey<Boolean> ENABLE_AUTO_SHOW_FLOAT_LIVE;
    public static final SettingKey<Boolean> ENABLE_BOE_URL_REPLACE;
    public static final SettingKey<Boolean> ENABLE_HYBRID_CONTAINER_ORIENTATION_BY_SIZE;
    public static final SettingKey<Boolean> ENABLE_SHARE_COOKIE_URL_TO_HTTPS;
    public static final SettingKey<List<String>> HYBRID_SECLINK_WHITE_LIST;
    public static final SettingKey<Boolean> LIVE_LYNX_DYNAMIC_MESSAGE;
    public static final SettingKey<Boolean> LIVE_LYNX_DYNAMIC_MESSAGE_NEW_JUDGE;
    public static final SettingKey<Boolean> LIVE_ROMA_SDK_POLL_CONFIG;
    public static final SettingKey<Long> LIVE_ROMA_SDK_POLL_INTERNAL_CONFIG;
    public static final SettingKey<Boolean> OPEN_HYBRID_SECLINK_CONFIG;
    public static final SettingKey<List<String>> SHARE_COOKIE_URL_TO_HTTPS_LIST;

    static {
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = Boolean.TRUE;
        OPEN_HYBRID_SECLINK_CONFIG = new SettingKey<>("enable_wk_seclink", "开启seclink开关配置", bool, bool2);
        HYBRID_SECLINK_WHITE_LIST = new SettingKey<>("live_hybrid_seclink_allow_list", "seclink通过白名单", new ArrayList(), new ArrayList());
        ENABLE_SHARE_COOKIE_URL_TO_HTTPS = new SettingKey<>("share_cookie_url_to_https_enable", "是否开启拦截可共享cookie的http请求，并转换成https", bool2, bool2);
        SHARE_COOKIE_URL_TO_HTTPS_LIST = new SettingKey<>("share_cookie_url_to_https_list", "HTTP cookie拦截 请求白名单", new ArrayList(), new ArrayList());
        ENABLE_HYBRID_CONTAINER_ORIENTATION_BY_SIZE = new SettingKey<>("hybrid_container_orientation_by_size_enable", "是否开启容器通过尺寸判断横竖屏", bool, bool2);
        ENABLE_BOE_URL_REPLACE = new SettingKey<>("enable_boe_url_replace", "是否开启BOE环境URL替换", bool2, bool2);
        ENABLE_AUTO_SHOW_FLOAT_LIVE = new SettingKey<>("enable_auto_show_float_live", "显示浮窗参数是否生效", bool2, bool2);
        LIVE_ROMA_SDK_POLL_CONFIG = new SettingKey<>("enable_roma_sdk_poll", "Roma重定向轮询开关", bool, bool);
        LIVE_ROMA_SDK_POLL_INTERNAL_CONFIG = new SettingKey<>("roma_sdk_poll_internal", "Roma重定向轮询间隔", 180L, 180L);
        LIVE_LYNX_DYNAMIC_MESSAGE = new SettingKey<>("live_lynx_dynamic_message", "是否支持lynx动态新增消息能力", bool2, bool2);
        LIVE_LYNX_DYNAMIC_MESSAGE_NEW_JUDGE = new SettingKey<>("live_lynx_dynamic_message_new_judget", "lynx动态消息消息名匹配逻辑修改", bool2, bool2);
        ARGUS_DELETE_GET_XTT_TOKEN_JSB = new SettingKey<>("argus_delete_get_xtt_token_jsb", "下线 getXTtToken JSB", bool, bool);
        ARGUS_API_PARAM_JSB_DELETE_TOKEN = new SettingKey<>("argus_api_param_jsb_delete_token", "删除 apiParam JSB 返回的 tt_token 字段", bool, bool);
    }
}
