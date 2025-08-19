package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeIntEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0KC5, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KC5 extends XBaseResultModel {
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "code", required = true)
    @XBridgeIntEnum(option = {1, 0})
    Number getCode();

    @XBridgeParamField(isGetter = true, keyPath = "data", required = false)
    Map<String, Object> getData();

    @XBridgeParamField(isGetter = true, keyPath = "msg", required = false)
    String getMsg();

    @XBridgeParamField(isGetter = true, keyPath = "type", required = true)
    String getType();

    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "code", required = true)
    @XBridgeIntEnum(option = {1, 0})
    void setCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "data", required = false)
    void setData(Map<String, ? extends Object> map);

    @XBridgeParamField(isGetter = false, keyPath = "msg", required = false)
    void setMsg(String str);

    @XBridgeParamField(isGetter = false, keyPath = "type", required = true)
    void setType(String str);
}
