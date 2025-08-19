package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.14XC, reason: invalid class name */
/* loaded from: classes37.dex */
public interface C14XC extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "address", required = true)
    Map<String, Object> getAddress();

    @XBridgeParamField(isGetter = true, keyPath = "source_type", required = true)
    Number getSourceType();

    @XBridgeParamField(isGetter = true, keyPath = "is_session", required = true)
    boolean isSession();
}
