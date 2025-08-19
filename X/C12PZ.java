package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.DefaultType;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeDefaultValue;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.12PZ, reason: invalid class name */
/* loaded from: classes35.dex */
public interface C12PZ extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "backup_urls", primitiveClassType = String.class, required = false)
    List<String> getBackupUrls();

    @XBridgeParamField(isGetter = true, keyPath = "compliance_info", required = true)
    Map<String, Object> getComplianceInfo();

    @XBridgeParamField(isGetter = true, keyPath = "log_extra", required = false)
    Map<String, Object> getLogExtra();

    @XBridgeParamField(isGetter = true, keyPath = "monitor_scene", required = true)
    String getMonitorScene();

    @XBridgeParamField(isGetter = true, keyPath = "open_url", required = false)
    String getOpenUrl();

    @XBridgeParamField(isGetter = true, keyPath = "url", required = true)
    String getUrl();

    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(boolValue = false, type = DefaultType.BOOL), isGetter = true, keyPath = "use_fake_progress", required = false)
    boolean getUseFakeProgress();
}
