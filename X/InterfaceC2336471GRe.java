package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.1GRe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public interface InterfaceC2336471GRe extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "cpu_usage", required = true)
    Number getCpu_usage();

    @XBridgeParamField(isGetter = true, keyPath = "memory_all", required = true)
    Number getMemory_all();

    @XBridgeParamField(isGetter = true, keyPath = "memory_limit", required = true)
    Number getMemory_limit();

    @XBridgeParamField(isGetter = true, keyPath = "memory_rest", required = true)
    Number getMemory_rest();

    @XBridgeParamField(isGetter = true, keyPath = "memory_use", required = true)
    Number getMemory_use();

    @XBridgeParamField(isGetter = true, keyPath = "temperature", required = true)
    Number getTemperature();

    @XBridgeParamField(isGetter = false, keyPath = "cpu_usage", required = true)
    void setCpu_usage(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "memory_all", required = true)
    void setMemory_all(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "memory_limit", required = true)
    void setMemory_limit(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "memory_rest", required = true)
    void setMemory_rest(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "memory_use", required = true)
    void setMemory_use(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "temperature", required = true)
    void setTemperature(Number number);
}
