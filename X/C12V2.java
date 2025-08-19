package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.DefaultType;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeDefaultValue;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.12V2, reason: invalid class name */
/* loaded from: classes35.dex */
public interface C12V2 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "miniId", required = true)
    String getMiniId();

    @XBridgeParamField(isGetter = true, keyPath = "miniPath", required = true)
    String getMiniPath();

    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(stringValue = "0", type = DefaultType.STRING), isGetter = true, keyPath = "miniProgramType", required = true)
    Number getMiniProgramType();

    @XBridgeParamField(isGetter = true, keyPath = "platform", required = true)
    Number getPlatform();
}
