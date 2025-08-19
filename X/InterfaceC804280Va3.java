package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0Va3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public interface InterfaceC804280Va3 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "callbackSchema", required = false)
    String getCallbackSchema();

    @XBridgeParamField(isGetter = true, keyPath = "data", required = false)
    Map<String, Object> getData();

    @XBridgeParamField(isGetter = true, keyPath = "header", required = false)
    Map<String, Object> getHeaders();

    @XBridgeParamField(isGetter = true, keyPath = "host", required = false)
    String getHost();

    @XBridgeStringEnum(option = {"GET", "POST"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "method", required = false)
    String getMethod();

    @XBridgeParamField(isGetter = true, keyPath = "params", required = false)
    Map<String, Object> getParams();

    @XBridgeParamField(isGetter = true, keyPath = AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, required = true)
    String getPath();
}
