package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0deC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1062530deC extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "configInfo", required = true)
    Map<String, Object> getConfigInfo();

    @XBridgeParamField(isGetter = true, keyPath = "data", required = false)
    Map<String, Object> getData();

    @XBridgeParamField(isGetter = true, keyPath = "openType", required = true)
    Number getOpenType();
}
