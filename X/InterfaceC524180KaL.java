package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0KaL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC524180KaL extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "filePath", required = false)
    String getFilePath();

    @XBridgeParamField(isGetter = false, keyPath = "filePath", required = false)
    void setFilePath(String str);
}
