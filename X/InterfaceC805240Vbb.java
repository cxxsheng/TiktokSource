package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0Vbb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public interface InterfaceC805240Vbb extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "callbackSchema", required = false)
    String getCallbackSchema();

    @XBridgeParamField(isGetter = true, keyPath = "data", required = false)
    Map<String, Object> getData();

    @XBridgeParamField(isGetter = true, keyPath = "header", nestedClassType = InterfaceC805290Vbg.class, required = false)
    InterfaceC805290Vbg getHeader();

    @XBridgeStringEnum(option = {"GET", "POST"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "methodName", required = true)
    String getMethodName();

    @XBridgeParamField(isGetter = true, keyPath = "needUpdateUserInfo", required = false)
    Boolean getNeedUpdateUserInfo();

    @XBridgeParamField(isGetter = true, keyPath = "params", required = false)
    Map<String, Object> getParams();

    @XBridgeParamField(isGetter = true, keyPath = "url", required = true)
    String getUrl();
}
