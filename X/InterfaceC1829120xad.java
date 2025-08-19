package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0xad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1829120xad extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "fileURL", required = false)
    String getFileURL();

    @XBridgeParamField(isGetter = false, keyPath = "fileURL", required = false)
    void setFileURL(String str);
}
