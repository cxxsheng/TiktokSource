package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0K5U, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0K5U extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "fileType", required = false)
    Number getFileType();

    @XBridgeParamField(isGetter = true, keyPath = "url", required = false)
    String getUrl();

    @XBridgeParamField(isGetter = true, keyPath = "isLocal", required = false)
    Boolean isLocal();

    @XBridgeParamField(isGetter = false, keyPath = "fileType", required = false)
    void setFileType(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "isLocal", required = false)
    void setLocal(Boolean bool);

    @XBridgeParamField(isGetter = false, keyPath = "url", required = false)
    void setUrl(String str);
}
