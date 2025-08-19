package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0oyx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1498240oyx extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "fileName", required = false)
    String getFileName();

    @XBridgeParamField(isGetter = true, keyPath = "key", required = false)
    String getKey();

    @XBridgeParamField(isGetter = true, keyPath = "type", required = false)
    String getType();
}
