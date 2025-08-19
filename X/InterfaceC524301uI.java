package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeIntEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.01uI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC524301uI extends XBaseResultModel {
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "code", required = true)
    @XBridgeIntEnum(option = {1, 0, -1, -2})
    Number getCode();

    @XBridgeParamField(isGetter = true, keyPath = "data", required = true)
    Map<String, Object> getData();

    @XBridgeParamField(isGetter = true, keyPath = "msg", required = false)
    String getMsg();

    @XBridgeParamField(isGetter = true, keyPath = "type", required = false)
    String getType();

    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "code", required = true)
    @XBridgeIntEnum(option = {1, 0, -1, -2})
    void setCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "data", required = true)
    void setData(Map<String, ? extends Object> map);

    @XBridgeParamField(isGetter = false, keyPath = "msg", required = false)
    void setMsg(String str);

    @XBridgeParamField(isGetter = false, keyPath = "type", required = false)
    void setType(String str);
}
