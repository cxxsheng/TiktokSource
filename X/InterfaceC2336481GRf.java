package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.1GRf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public interface InterfaceC2336481GRf extends XBaseParamModel {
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
