package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import java.util.Map;

/* renamed from: X.0ow5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1496460ow5 extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "methodName", required = true)
    String getMethodName();

    @XBridgeParamField(isGetter = true, keyPath = "params", required = true)
    Map<String, Object> getParams();
}
