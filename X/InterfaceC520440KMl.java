package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.tt.miniapphost.AppbrandHostConstants;

/* renamed from: X.0KMl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC520440KMl extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "base64", required = false)
    String getBase64();

    @XBridgeParamField(isGetter = true, keyPath = "contentSource", required = false)
    String getContentSource();

    @XBridgeParamField(isGetter = true, keyPath = "duration", required = false)
    Number getDuration();

    @XBridgeParamField(isGetter = true, keyPath = "id", required = true)
    String getId();

    @XBridgeParamField(isGetter = true, keyPath = "mediaType", required = true)
    Number getMediaType();

    @XBridgeParamField(isGetter = true, keyPath = AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, required = true)
    String getPath();

    @XBridgeParamField(isGetter = true, keyPath = "uri", required = false)
    String getUri();

    @XBridgeParamField(isGetter = true, keyPath = "vid", required = false)
    String getVid();

    @XBridgeParamField(isGetter = true, keyPath = "videoCoverURL", required = false)
    String getVideoCoverURL();

    @XBridgeParamField(isGetter = false, keyPath = "base64", required = false)
    void setBase64(String str);

    @XBridgeParamField(isGetter = false, keyPath = "contentSource", required = false)
    void setContentSource(String str);

    @XBridgeParamField(isGetter = false, keyPath = "duration", required = false)
    void setDuration(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "id", required = true)
    void setId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "mediaType", required = true)
    void setMediaType(Number number);

    @XBridgeParamField(isGetter = false, keyPath = AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, required = true)
    void setPath(String str);

    @XBridgeParamField(isGetter = false, keyPath = "uri", required = false)
    void setUri(String str);

    @XBridgeParamField(isGetter = false, keyPath = "vid", required = false)
    void setVid(String str);

    @XBridgeParamField(isGetter = false, keyPath = "videoCoverURL", required = false)
    void setVideoCoverURL(String str);
}
