package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0KXQ, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KXQ extends XBaseParamModel {
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "cameraType", required = false)
    @XBridgeStringEnum(option = {"back", "front"})
    String getCameraType();

    @XBridgeParamField(isGetter = true, keyPath = "compressHeight", required = false)
    Number getCompressHeight();

    @XBridgeParamField(isGetter = true, keyPath = "compressImage", required = false)
    Boolean getCompressImage();

    @XBridgeParamField(isGetter = true, keyPath = "compressWidth", required = false)
    Number getCompressWidth();

    @XBridgeParamField(isGetter = true, keyPath = "cropRatioHeight", required = false)
    Number getCropRatioHeight();

    @XBridgeParamField(isGetter = true, keyPath = "cropRatioWidth", required = false)
    Number getCropRatioWidth();

    @XBridgeParamField(isGetter = true, keyPath = "imageParams", nestedClassType = C0KXW.class, required = false)
    C0KXW getImageParams();

    @XBridgeParamField(isGetter = true, keyPath = "maxCount", required = false)
    Number getMaxCount();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "mediaType", primitiveClassType = String.class, required = false)
    @XBridgeStringEnum(option = {"image", UGCMonitor.TYPE_VIDEO})
    List<String> getMediaType();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "mediaTypes", primitiveClassType = String.class, required = false)
    @XBridgeStringEnum(option = {"image", UGCMonitor.TYPE_VIDEO})
    List<String> getMediaTypes();

    @XBridgeParamField(isGetter = true, keyPath = "needBase64Data", required = false)
    Boolean getNeedBase64Data();

    @XBridgeParamField(isGetter = true, keyPath = "needBinaryData", required = false)
    Boolean getNeedBinaryData();

    @XBridgeParamField(isGetter = true, keyPath = "saveToPhotoAlbum", required = false)
    Boolean getSaveToPhotoAlbum();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "sourceType", required = true)
    @XBridgeStringEnum(option = {"album", "camera"})
    String getSourceType();

    @XBridgeParamField(isGetter = true, keyPath = "videoParams", nestedClassType = C0KXZ.class, required = false)
    C0KXZ getVideoParams();

    @XBridgeParamField(isGetter = true, keyPath = "isNeedCut", required = false)
    Boolean isNeedCut();
}
