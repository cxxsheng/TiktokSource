package com.bytedance.android.gamecp.downloadad.api.constant;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes30.dex */
public interface AdBaseConstants {
    public static final int LIZ = Runtime.getRuntime().availableProcessors() + 1;

    public @interface SlardarMonitorUrls {
        public static final List<String> SLARDAR_DEFAULT_CONFIG_URLS = Arrays.asList("https://mon.snssdk.com/monitor/appmonitor/v2/settings", "https://monsetting.toutiao.com/monitor/appmonitor/v2/settings");
        public static final List<String> SLARDAR_DEFAULT_REPORT_URLS = Arrays.asList("https://mon.snssdk.com/monitor/collect/", "https://mon.toutiao.com/monitor/collect/", "https://mon.toutiaocloud.com/monitor/collect/", "https://mon.toutiaocloud.net/monitor/collect/");
    }
}
