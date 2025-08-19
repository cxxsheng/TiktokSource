package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0Kql, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC534360Kql extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "userInfo", required = true)
    Map<String, Object> getUserInfo();

    @XBridgeParamField(isGetter = false, keyPath = "userInfo", required = true)
    void setUserInfo(Map<String, ? extends Object> map);
}
