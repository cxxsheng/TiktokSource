package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0K5b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC515920K5b extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "isPinned", required = true)
    Boolean isPinned();

    @XBridgeParamField(isGetter = false, keyPath = "isPinned", required = true)
    void setPinned(Boolean bool);
}
