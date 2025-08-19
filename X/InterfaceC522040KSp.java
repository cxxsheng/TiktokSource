package X;

import com.bytedance.ies.xbridge.annotation.DefaultType;
import com.bytedance.ies.xbridge.annotation.XBridgeDefaultValue;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0KSp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC522040KSp extends XBaseParamModel {
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "cameraType", required = false)
    @XBridgeStringEnum(option = {"back", "front"})
    String getCameraType();

    @XBridgeParamField(isGetter = true, keyPath = "header", required = false)
    Map<String, Object> getHeader();

    @XBridgeParamField(isGetter = true, keyPath = "imageParams", nestedClassType = InterfaceC522060KSr.class, required = false)
    InterfaceC522060KSr getImageParams();

    @XBridgeParamField(isGetter = true, keyPath = "maxCount", required = true)
    Number getMaxCount();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "mediaType", primitiveClassType = String.class, required = true)
    @XBridgeStringEnum(option = {"image", UGCMonitor.TYPE_VIDEO})
    List<String> getMediaType();

    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(boolValue = false, type = DefaultType.BOOL), isGetter = true, keyPath = "needBase64Data", required = false)
    boolean getNeedBase64Data();

    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(boolValue = true, type = DefaultType.BOOL), isGetter = true, keyPath = "needCommonParams", required = false)
    boolean getNeedCommonParams();

    @XBridgeParamField(isGetter = true, keyPath = "params", required = false)
    Map<String, Object> getParams();

    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(boolValue = false, type = DefaultType.BOOL), isGetter = true, keyPath = "saveToPhotoAlbum", required = false)
    boolean getSaveToPhotoAlbum();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "sourceType", required = true)
    @XBridgeStringEnum(option = {"album", "camera"})
    String getSourceType();

    @XBridgeParamField(isGetter = true, keyPath = "url", required = true)
    String getUrl();

    @XBridgeParamField(isGetter = true, keyPath = "videoParams", nestedClassType = InterfaceC522070KSs.class, required = false)
    InterfaceC522070KSs getVideoParams();
}
