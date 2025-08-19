package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0K6s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC516350K6s extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "info", required = false)
    Map<String, Object> getInfo();

    @XBridgeParamField(isGetter = true, keyPath = "rewardStatus", required = true)
    Number getRewardStatus();

    @XBridgeParamField(isGetter = false, keyPath = "info", required = false)
    void setInfo(Map<String, ? extends Object> map);

    @XBridgeParamField(isGetter = false, keyPath = "rewardStatus", required = true)
    void setRewardStatus(Number number);
}
