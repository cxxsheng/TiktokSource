package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0K5T, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0K5T extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "filePath", required = false)
    String getFilePath();

    @XBridgeParamField(isGetter = true, keyPath = "imageBase64", required = false)
    String getImageBase64();

    @XBridgeParamField(isGetter = true, keyPath = "mediaType", required = true)
    Number getMediaType();

    @XBridgeParamField(isGetter = true, keyPath = "vid", required = false)
    String getVid();

    @XBridgeParamField(isGetter = false, keyPath = "filePath", required = false)
    void setFilePath(String str);

    @XBridgeParamField(isGetter = false, keyPath = "imageBase64", required = false)
    void setImageBase64(String str);

    @XBridgeParamField(isGetter = false, keyPath = "mediaType", required = true)
    void setMediaType(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "vid", required = false)
    void setVid(String str);
}
