package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0Kdm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC526310Kdm extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "chinese_name", required = false)
    String getChineseName();

    @XBridgeParamField(isGetter = true, keyPath = "eng_name", required = false)
    String getEngName();

    @XBridgeParamField(isGetter = true, keyPath = "image_base64", required = false)
    String getImageBase64();

    @XBridgeParamField(isGetter = true, keyPath = "image_md5", required = false)
    String getImageMd5();

    @XBridgeParamField(isGetter = true, keyPath = "image_url", required = false)
    String getImageUrl();

    @XBridgeParamField(isGetter = true, keyPath = "key", required = true)
    String getKey();

    @XBridgeParamField(isGetter = false, keyPath = "chinese_name", required = false)
    void setChineseName(String str);

    @XBridgeParamField(isGetter = false, keyPath = "eng_name", required = false)
    void setEngName(String str);

    @XBridgeParamField(isGetter = false, keyPath = "image_base64", required = false)
    void setImageBase64(String str);

    @XBridgeParamField(isGetter = false, keyPath = "image_md5", required = false)
    void setImageMd5(String str);

    @XBridgeParamField(isGetter = false, keyPath = "image_url", required = false)
    void setImageUrl(String str);

    @XBridgeParamField(isGetter = false, keyPath = "key", required = true)
    void setKey(String str);
}
