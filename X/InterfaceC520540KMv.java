package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;

/* renamed from: X.0KMv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC520540KMv extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "duration", required = false)
    Number getDuration();

    @XBridgeParamField(isGetter = true, keyPath = "height", required = false)
    Number getHeight();

    @XBridgeParamField(isGetter = true, keyPath = "mediaId", required = true)
    String getMediaId();

    @XBridgeParamField(isGetter = true, keyPath = "mediaType", required = true)
    Number getMediaType();

    @XBridgeParamField(isGetter = true, keyPath = "mediaUrl", required = true)
    String getMediaUrl();

    @XBridgeParamField(isGetter = true, keyPath = "uri", required = false)
    String getUri();

    @XBridgeParamField(isGetter = true, keyPath = "vid", required = false)
    String getVid();

    @XBridgeParamField(isGetter = true, keyPath = "videoCoverURL", required = false)
    String getVideoCoverURL();

    @XBridgeParamField(isGetter = true, keyPath = "width", required = false)
    Number getWidth();
}
