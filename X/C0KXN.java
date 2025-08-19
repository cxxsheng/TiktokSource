package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.tt.miniapphost.AppbrandHostConstants;

/* renamed from: X.0KXN, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KXN extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "base64Data", required = false)
    String getBase64Data();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "mediaType", required = true)
    @XBridgeStringEnum(option = {"image", UGCMonitor.TYPE_VIDEO})
    String getMediaType();

    @XBridgeParamField(isGetter = true, keyPath = "mimeType", required = false)
    String getMimeType();

    @XBridgeParamField(isGetter = true, keyPath = AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, required = true)
    String getPath();

    @XBridgeParamField(isGetter = true, keyPath = "size", required = true)
    Number getSize();

    @XBridgeParamField(isGetter = true, keyPath = "tempFilePath", required = true)
    String getTempFilePath();

    @XBridgeParamField(isGetter = false, keyPath = "base64Data", required = false)
    void setBase64Data(String str);

    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "mediaType", required = true)
    @XBridgeStringEnum(option = {"image", UGCMonitor.TYPE_VIDEO})
    void setMediaType(String str);

    @XBridgeParamField(isGetter = false, keyPath = "mimeType", required = false)
    void setMimeType(String str);

    @XBridgeParamField(isGetter = false, keyPath = AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, required = true)
    void setPath(String str);

    @XBridgeParamField(isGetter = false, keyPath = "size", required = true)
    void setSize(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "tempFilePath", required = true)
    void setTempFilePath(String str);
}
