package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0KTZ, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KTZ extends XBaseParamModel {
    @XBridgeStringEnum(option = {"back", "front"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "cameraType", required = false)
    String getCameraType();

    @XBridgeParamField(isGetter = true, keyPath = "compressHeight", required = false)
    Number getCompressHeight();

    @XBridgeParamField(isGetter = true, keyPath = "compressImage", required = false)
    Boolean getCompressImage();

    @XBridgeParamField(isGetter = true, keyPath = "compressWidth", required = false)
    Number getCompressWidth();

    @XBridgeParamField(isGetter = true, keyPath = "copyToPrivateDirection", required = false)
    Boolean getCopyToPrivateDirection();

    @XBridgeParamField(isGetter = true, keyPath = "cropRatioHeight", required = false)
    Number getCropRatioHeight();

    @XBridgeParamField(isGetter = true, keyPath = "cropRatioWidth", required = false)
    Number getCropRatioWidth();

    @XBridgeParamField(isGetter = true, keyPath = "ignoreUserCancel", required = false)
    Boolean getIgnoreUserCancel();

    @XBridgeParamField(isGetter = true, keyPath = "imageParams", nestedClassType = C0KTX.class, required = false)
    C0KTX getImageParams();

    @XBridgeParamField(isGetter = true, keyPath = "inAppStyle", required = false)
    Boolean getInAppStyle();

    @XBridgeParamField(isGetter = true, keyPath = "maxCount", required = false)
    Number getMaxCount();

    @XBridgeStringEnum(option = {"image", UGCMonitor.TYPE_VIDEO})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "mediaType", primitiveClassType = String.class, required = false)
    List<String> getMediaType();

    @XBridgeStringEnum(option = {"image", UGCMonitor.TYPE_VIDEO})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "mediaTypes", primitiveClassType = String.class, required = false)
    List<String> getMediaTypes();

    @XBridgeParamField(isGetter = true, keyPath = "needBase64Data", required = false)
    Boolean getNeedBase64Data();

    @XBridgeParamField(isGetter = true, keyPath = "needBinaryData", required = false)
    Boolean getNeedBinaryData();

    @XBridgeParamField(isGetter = true, keyPath = "saveToPhotoAlbum", required = false)
    Boolean getSaveToPhotoAlbum();

    @XBridgeStringEnum(option = {"album", "camera"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "sourceType", required = true)
    String getSourceType();

    @XBridgeParamField(isGetter = true, keyPath = "videoParams", nestedClassType = InterfaceC522160KTb.class, required = false)
    InterfaceC522160KTb getVideoParams();

    @XBridgeParamField(isGetter = true, keyPath = "isNeedCut", required = false)
    Boolean isNeedCut();
}
