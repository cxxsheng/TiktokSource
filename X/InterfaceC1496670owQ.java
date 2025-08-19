package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.DefaultType;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeDefaultValue;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0owQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1496670owQ extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "extraJsonStr", required = false)
    String getExtraJsonStr();

    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(stringValue = "", type = DefaultType.STRING), isGetter = true, keyPath = "genParamsJsonStr", required = true)
    String getGenParamsJsonStr();
}
