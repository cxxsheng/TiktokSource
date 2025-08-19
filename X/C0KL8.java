package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0KL8, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KL8 extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "assetId", required = false)
    String getAssetId();

    @XBridgeParamField(isGetter = true, keyPath = "cover", required = false)
    String getCover();

    @XBridgeParamField(isGetter = true, keyPath = "duration", required = false)
    Number getDuration();

    @XBridgeParamField(isGetter = true, keyPath = "fileType", required = false)
    Number getFileType();

    @XBridgeParamField(isGetter = true, keyPath = "latitude", required = false)
    String getLatitude();

    @XBridgeParamField(isGetter = true, keyPath = "longitude", required = false)
    String getLongitude();

    @XBridgeParamField(isGetter = true, keyPath = "url", required = false)
    String getUrl();

    @XBridgeParamField(isGetter = false, keyPath = "assetId", required = false)
    void setAssetId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "cover", required = false)
    void setCover(String str);

    @XBridgeParamField(isGetter = false, keyPath = "duration", required = false)
    void setDuration(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "fileType", required = false)
    void setFileType(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "latitude", required = false)
    void setLatitude(String str);

    @XBridgeParamField(isGetter = false, keyPath = "longitude", required = false)
    void setLongitude(String str);

    @XBridgeParamField(isGetter = false, keyPath = "url", required = false)
    void setUrl(String str);
}
