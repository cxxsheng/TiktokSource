package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0owL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1496620owL extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "absolutePath", required = true)
    String getAbsolutePath();

    @XBridgeParamField(isGetter = true, keyPath = "fileExist", required = true)
    Boolean getFileExist();

    @XBridgeParamField(isGetter = false, keyPath = "absolutePath", required = true)
    void setAbsolutePath(String str);

    @XBridgeParamField(isGetter = false, keyPath = "fileExist", required = true)
    void setFileExist(Boolean bool);
}
