package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.02Ta, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC635102Ta extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "existsResult", required = true)
    Map<String, Object> getExistsResult();

    @XBridgeParamField(isGetter = false, keyPath = "existsResult", required = true)
    void setExistsResult(Map<String, ? extends Object> map);
}
