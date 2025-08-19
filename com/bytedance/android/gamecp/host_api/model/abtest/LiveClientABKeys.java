package com.bytedance.android.gamecp.host_api.model.abtest;

/* loaded from: classes25.dex */
public interface LiveClientABKeys {
    public static final ClientABTestKey<Boolean> LIVE_CLOUD_GAME_INIT_PRELOAD_ENABLE;

    static {
        Boolean bool = Boolean.TRUE;
        new ClientABTestKey("live_background_download_live_resource_plugin", Boolean.class, bool, "是否开启LiveResource插件改后台下载");
        new ClientABTestKey("live_base_performance_degrade_config", ClientDegradeConfig.class, new ClientDegradeConfig(), "技术侧客户端降级实验开关");
        new ClientABTestKey("live_certification_setting_face_identify", String.class, "ali_cloud", "人脸认证开关，当前默认是阿里云");
        new ClientABTestKey("live_video_pad_opt", Boolean.class, bool, "VS录播Pad适配");
        Boolean bool2 = Boolean.FALSE;
        new ClientABTestKey("live_gift_resource_delay_download_threshold_value", Boolean.class, bool2, "超低存储资源下载优化");
        LIVE_CLOUD_GAME_INIT_PRELOAD_ENABLE = new ClientABTestKey<>("cloud_game_init_preload_enable", Boolean.class, bool2, "是否允许init接口预连");
    }
}
