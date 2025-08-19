package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.12En, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public interface InterfaceC19764612En extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "app_icon", required = false)
    String getAppIcon();

    @XBridgeParamField(isGetter = true, keyPath = "app_name", required = false)
    String getAppName();

    @XBridgeParamField(isGetter = true, keyPath = "can_resume", required = true)
    Boolean getCanResume();

    @XBridgeParamField(isGetter = true, keyPath = "current_bytes", required = false)
    Number getCurrentBytes();

    @XBridgeParamField(isGetter = true, keyPath = "download_start_time", required = false)
    Number getDownloadStartTime();

    @XBridgeParamField(isGetter = true, keyPath = "download_url", required = true)
    String getDownloadUrl();

    @XBridgeParamField(isGetter = true, keyPath = "float_progress", required = true)
    String getFloatProgress();

    @XBridgeParamField(isGetter = true, keyPath = "id", required = true)
    String getId();

    @XBridgeParamField(isGetter = true, keyPath = "installed_time", required = false)
    Number getInstalledTime();

    @XBridgeParamField(isGetter = true, keyPath = "log_extra", required = false)
    String getLogExtra();

    @XBridgeParamField(isGetter = true, keyPath = "monitor_scene", required = true)
    String getMonitorScene();

    @XBridgeParamField(isGetter = true, keyPath = "open_url", required = false)
    String getOpenUrl();

    @XBridgeParamField(isGetter = true, keyPath = Constants.PACKAGE_NAME, required = false)
    String getPackageName();

    @XBridgeParamField(isGetter = true, keyPath = "progress", required = true)
    Number getProgress();

    @XBridgeParamField(isGetter = true, keyPath = "status", required = true)
    Number getStatus();

    @XBridgeParamField(isGetter = true, keyPath = "total_bytes", required = false)
    Number getTotalBytes();

    @XBridgeParamField(isGetter = false, keyPath = "app_icon", required = false)
    void setAppIcon(String str);

    @XBridgeParamField(isGetter = false, keyPath = "app_name", required = false)
    void setAppName(String str);

    @XBridgeParamField(isGetter = false, keyPath = "can_resume", required = true)
    void setCanResume(Boolean bool);

    @XBridgeParamField(isGetter = false, keyPath = "current_bytes", required = false)
    void setCurrentBytes(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "download_start_time", required = false)
    void setDownloadStartTime(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "download_url", required = true)
    void setDownloadUrl(String str);

    @XBridgeParamField(isGetter = false, keyPath = "float_progress", required = true)
    void setFloatProgress(String str);

    @XBridgeParamField(isGetter = false, keyPath = "id", required = true)
    void setId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "installed_time", required = false)
    void setInstalledTime(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "log_extra", required = false)
    void setLogExtra(String str);

    @XBridgeParamField(isGetter = false, keyPath = "monitor_scene", required = true)
    void setMonitorScene(String str);

    @XBridgeParamField(isGetter = false, keyPath = "open_url", required = false)
    void setOpenUrl(String str);

    @XBridgeParamField(isGetter = false, keyPath = Constants.PACKAGE_NAME, required = false)
    void setPackageName(String str);

    @XBridgeParamField(isGetter = false, keyPath = "progress", required = true)
    void setProgress(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "status", required = true)
    void setStatus(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "total_bytes", required = false)
    void setTotalBytes(Number number);
}
