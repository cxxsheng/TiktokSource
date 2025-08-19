package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.12OI, reason: invalid class name */
/* loaded from: classes35.dex */
public interface C12OI extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "backup_urls", primitiveClassType = String.class, required = false)
    List<String> getBackupUrls();

    @XBridgeParamField(isGetter = true, keyPath = "compliance_info", required = true)
    Map<String, Object> getComplianceInfo();

    @XBridgeParamField(isGetter = true, keyPath = "download_url", required = true)
    String getDownloadUrl();

    @XBridgeParamField(isGetter = true, keyPath = "log_extra", required = false)
    Map<String, Object> getLogExtra();

    @XBridgeParamField(isGetter = true, keyPath = "monitor_scene", required = true)
    String getMonitorScene();
}
