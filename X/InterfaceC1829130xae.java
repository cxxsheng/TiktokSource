package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.DefaultType;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeDefaultValue;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeIntEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0xae, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1829130xae extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "fileURL", required = false)
    String getFileURL();

    @XBridgeParamField(isGetter = true, keyPath = "identifier", required = true)
    String getIdentifier();

    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(stringValue = "30", type = DefaultType.STRING), isGetter = true, keyPath = "maxDuration", required = false)
    Number getMaxDuration();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "recordStatus", required = true)
    @XBridgeIntEnum(option = {0, 1, 2})
    Number getRecordStatus();
}
