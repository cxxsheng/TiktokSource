package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.tt.miniapphost.AppbrandHostConstants;

/* renamed from: X.0KN7, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KN7 extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "base64", required = false)
    String getBase64();

    @XBridgeParamField(isGetter = true, keyPath = "contentSource", required = true)
    String getContentSource();

    @XBridgeParamField(isGetter = true, keyPath = "duration", required = false)
    Number getDuration();

    @XBridgeParamField(isGetter = true, keyPath = "height", required = false)
    Number getHeight();

    @XBridgeParamField(isGetter = true, keyPath = "id", required = true)
    String getId();

    @XBridgeParamField(isGetter = true, keyPath = "index", required = true)
    Number getIndex();

    @XBridgeParamField(isGetter = true, keyPath = "latitude", required = false)
    Number getLatitude();

    @XBridgeParamField(isGetter = true, keyPath = "longitude", required = false)
    Number getLongitude();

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

    @XBridgeParamField(isGetter = true, keyPath = "width", required = false)
    Number getWidth();

    @XBridgeParamField(isGetter = false, keyPath = "base64", required = false)
    void setBase64(String str);

    @XBridgeParamField(isGetter = false, keyPath = "contentSource", required = true)
    void setContentSource(String str);

    @XBridgeParamField(isGetter = false, keyPath = "duration", required = false)
    void setDuration(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "height", required = false)
    void setHeight(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "id", required = true)
    void setId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "index", required = true)
    void setIndex(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "latitude", required = false)
    void setLatitude(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "longitude", required = false)
    void setLongitude(Number number);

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

    @XBridgeParamField(isGetter = false, keyPath = "width", required = false)
    void setWidth(Number number);
}
