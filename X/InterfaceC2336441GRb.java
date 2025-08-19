package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.1GRb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public interface InterfaceC2336441GRb extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "cpu_usage", required = false)
    Boolean getCpu_usage();

    @XBridgeParamField(isGetter = true, keyPath = "memory_all", required = false)
    Boolean getMemory_all();

    @XBridgeParamField(isGetter = true, keyPath = "memory_limit", required = false)
    Boolean getMemory_limit();

    @XBridgeParamField(isGetter = true, keyPath = "memory_rest", required = false)
    Boolean getMemory_rest();

    @XBridgeParamField(isGetter = true, keyPath = "memory_use", required = false)
    Boolean getMemory_use();

    @XBridgeParamField(isGetter = true, keyPath = "temperature", required = false)
    Boolean getTemperature();
}
