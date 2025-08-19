package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0KiD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC529060KiD extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "apiParams", required = true)
    Map<String, Object> getApiParams();

    @XBridgeParamField(isGetter = false, keyPath = "apiParams", required = true)
    void setApiParams(Map<String, ? extends Object> map);
}
