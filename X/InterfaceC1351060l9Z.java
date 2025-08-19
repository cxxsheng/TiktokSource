package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0l9Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public interface InterfaceC1351060l9Z extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "clipboardTimestamp", required = false)
    Number getClipboardTimestamp();

    @XBridgeParamField(isGetter = true, keyPath = "patterns", primitiveClassType = String.class, required = true)
    List<String> getPatterns();

    @XBridgeParamField(isGetter = false, keyPath = "clipboardTimestamp", required = false)
    void setClipboardTimestamp(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "patterns", primitiveClassType = String.class, required = true)
    void setPatterns(List<String> list);
}
