package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.DefaultType;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeDefaultValue;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0KT3, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KT3 extends XBaseParamModel {
    @XBridgeStringEnum(option = {"back", "front"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "cameraType", required = false)
    String getCameraType();

    @XBridgeParamField(isGetter = true, keyPath = "header", required = false)
    Map<String, Object> getHeader();

    @XBridgeParamField(isGetter = true, keyPath = "imageParams", nestedClassType = InterfaceC522120KSx.class, required = false)
    InterfaceC522120KSx getImageParams();

    @XBridgeParamField(isGetter = true, keyPath = "maxCount", required = true)
    Number getMaxCount();

    @XBridgeStringEnum(option = {"image", UGCMonitor.TYPE_VIDEO})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "mediaType", primitiveClassType = String.class, required = true)
    List<String> getMediaType();

    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(boolValue = false, type = DefaultType.BOOL), isGetter = true, keyPath = "needBase64Data", required = false)
    boolean getNeedBase64Data();

    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(boolValue = true, type = DefaultType.BOOL), isGetter = true, keyPath = "needCommonParams", required = false)
    boolean getNeedCommonParams();

    @XBridgeParamField(isGetter = true, keyPath = "params", required = false)
    Map<String, Object> getParams();

    @XBridgeParamField(defaultValue = @XBridgeDefaultValue(boolValue = false, type = DefaultType.BOOL), isGetter = true, keyPath = "saveToPhotoAlbum", required = false)
    boolean getSaveToPhotoAlbum();

    @XBridgeStringEnum(option = {"album", "camera"})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "sourceType", required = true)
    String getSourceType();

    @XBridgeParamField(isGetter = true, keyPath = "url", required = true)
    String getUrl();

    @XBridgeParamField(isGetter = true, keyPath = "videoParams", nestedClassType = InterfaceC522110KSw.class, required = false)
    InterfaceC522110KSw getVideoParams();
}
