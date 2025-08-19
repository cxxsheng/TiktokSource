package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0N4j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public interface InterfaceC592180N4j extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "session_id", required = true)
    String getSessionId();

    @XBridgeParamField(isGetter = true, keyPath = "stage", required = true)
    String getStage();

    @XBridgeParamField(isGetter = true, keyPath = "stage_data", required = true)
    Map<String, Object> getStageData();

    @XBridgeParamField(isGetter = true, keyPath = "stage_type", required = false)
    String getStageType();

    @XBridgeParamField(isGetter = true, keyPath = "timestamp", required = false)
    String getTimestamp();
}
