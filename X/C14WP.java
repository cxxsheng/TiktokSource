package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.14WP, reason: invalid class name */
/* loaded from: classes37.dex */
public interface C14WP extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "preciseExpValue", required = true)
    Number getPreciseExpValue();

    @XBridgeParamField(isGetter = true, keyPath = "isSuc", required = true)
    Boolean isSuc();

    @XBridgeParamField(isGetter = false, keyPath = "preciseExpValue", required = true)
    void setPreciseExpValue(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "isSuc", required = true)
    void setSuc(Boolean bool);
}
