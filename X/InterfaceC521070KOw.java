package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import java.util.Map;

/* renamed from: X.0KOw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC521070KOw extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "coverBase64", required = false)
    String getCoverBase64();

    @XBridgeParamField(isGetter = true, keyPath = "exifInfo", required = false)
    Map<String, Object> getExifInfo();

    @XBridgeParamField(isGetter = true, keyPath = "fileType", required = true)
    Number getFileType();

    @XBridgeParamField(isGetter = true, keyPath = "height", required = true)
    Number getHeight();

    @XBridgeParamField(isGetter = true, keyPath = "url", required = true)
    String getUrl();

    @XBridgeParamField(isGetter = true, keyPath = "width", required = true)
    Number getWidth();

    @XBridgeParamField(isGetter = false, keyPath = "coverBase64", required = false)
    void setCoverBase64(String str);

    @XBridgeParamField(isGetter = false, keyPath = "exifInfo", required = false)
    void setExifInfo(Map<String, ? extends Object> map);

    @XBridgeParamField(isGetter = false, keyPath = "fileType", required = true)
    void setFileType(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "height", required = true)
    void setHeight(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "url", required = true)
    void setUrl(String str);

    @XBridgeParamField(isGetter = false, keyPath = "width", required = true)
    void setWidth(Number number);
}
