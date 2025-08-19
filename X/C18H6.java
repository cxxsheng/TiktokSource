package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.18H6, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C18H6 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "authConfig", nestedClassType = C18M7.class, required = true)
    C18M7 getAuthConfig();

    @XBridgeParamField(isGetter = true, keyPath = "encryptionConfig", nestedClassType = C18H5.class, required = false)
    C18H5 getEncryptionConfig();

    @XBridgeParamField(isGetter = true, keyPath = "filePaths", primitiveClassType = String.class, required = true)
    List<String> getFilePaths();

    @XBridgeStringEnum(option = {"ttnet", "builtIn"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "mainNetworkType", required = false)
    String getMainNetworkType();

    @XBridgeParamField(isGetter = true, keyPath = "uploadConfig", nestedClassType = C18H7.class, required = false)
    C18H7 getUploadConfig();

    @XBridgeStringEnum(option = {"ttnet", "builtIn"})
    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "mainNetworkType", required = false)
    void setMainNetworkType(String str);
}
