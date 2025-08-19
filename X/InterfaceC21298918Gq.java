package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import java.util.Map;

/* renamed from: X.18Gq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21298918Gq extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "encryptionInfo", required = false)
    Map<String, Object> getEncryptionInfo();

    @XBridgeParamField(isGetter = true, keyPath = "metaInfo", required = false)
    Map<String, Object> getMetaInfo();

    @XBridgeParamField(isGetter = true, keyPath = "uri", required = false)
    String getUri();

    @XBridgeParamField(isGetter = false, keyPath = "encryptionInfo", required = false)
    void setEncryptionInfo(Map<String, ? extends Object> map);

    @XBridgeParamField(isGetter = false, keyPath = "metaInfo", required = false)
    void setMetaInfo(Map<String, ? extends Object> map);

    @XBridgeParamField(isGetter = false, keyPath = "uri", required = false)
    void setUri(String str);
}
