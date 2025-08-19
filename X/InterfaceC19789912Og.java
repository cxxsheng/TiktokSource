package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeIntEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.12Og, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public interface InterfaceC19789912Og extends XBaseResultModel {
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "code", required = true)
    @XBridgeIntEnum(option = {1, 0, -1, -2})
    Number getCode();

    @XBridgeParamField(isGetter = true, keyPath = "current_bytes", required = false)
    Number getCurrentBytes();

    @XBridgeParamField(isGetter = true, keyPath = "id", required = false)
    String getId();

    @XBridgeParamField(isGetter = true, keyPath = "progress", required = false)
    Number getProgress();

    @XBridgeParamField(isGetter = true, keyPath = "status", required = false)
    Number getStatus();

    @XBridgeParamField(isGetter = true, keyPath = "total_bytes", required = false)
    Number getTotalBytes();

    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "code", required = true)
    @XBridgeIntEnum(option = {1, 0, -1, -2})
    void setCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "current_bytes", required = false)
    void setCurrentBytes(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "id", required = false)
    void setId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "progress", required = false)
    void setProgress(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "status", required = false)
    void setStatus(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "total_bytes", required = false)
    void setTotalBytes(Number number);
}
