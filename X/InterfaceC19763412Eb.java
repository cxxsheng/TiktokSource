package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.12Eb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public interface InterfaceC19763412Eb extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "auto_install", required = false)
    Boolean getAutoInstall();

    @XBridgeParamField(isGetter = true, keyPath = "backup_url_retry_count", required = false)
    Number getBackupUrlRetryCount();

    @XBridgeParamField(isGetter = true, keyPath = "backup_urls", required = false)
    String getBackupUrls();

    @XBridgeParamField(isGetter = true, keyPath = "download_setting", required = false)
    String getDownloadSetting();

    @XBridgeParamField(isGetter = true, keyPath = "download_url", required = true)
    String getDownload_url();

    @XBridgeParamField(isGetter = true, keyPath = "fake_start_progress", required = false)
    Number getFakeStartProgress();

    @XBridgeParamField(isGetter = true, keyPath = "head_connection_available", required = false)
    Boolean getHead_connection_available();

    @XBridgeParamField(isGetter = true, keyPath = "https_to_http_retry", required = false)
    Boolean getHttpsToHttpRetry();

    @XBridgeParamField(isGetter = true, keyPath = "icon_url", required = false)
    String getIconUrl();

    @XBridgeParamField(isGetter = true, keyPath = "keep_download_task", required = false)
    Boolean getKeep_download_task();

    @XBridgeParamField(isGetter = true, keyPath = "log_extra", required = false)
    String getLogExtra();

    @XBridgeParamField(isGetter = true, keyPath = "monitor_scene", required = false)
    String getMonitorScene();

    @XBridgeParamField(isGetter = true, keyPath = "name", required = true)
    String getName();

    @XBridgeParamField(isGetter = true, keyPath = "open_url", required = false)
    String getOpenUrl();

    @XBridgeParamField(isGetter = true, keyPath = "pkg_name", required = false)
    String getPkg_name();

    @XBridgeParamField(isGetter = true, keyPath = "show_notification", required = false)
    Boolean getShow_notification();

    @XBridgeParamField(isGetter = true, keyPath = "task_priority", required = false)
    Number getTaskPriority();

    @XBridgeParamField(isGetter = true, keyPath = "ug_route_out_customs_info", required = false)
    Map<String, Object> getUgRouteOutCustomsInfo();

    @XBridgeParamField(isGetter = true, keyPath = "use_fake_progress", required = false)
    Boolean getUseFakeProgress();
}
