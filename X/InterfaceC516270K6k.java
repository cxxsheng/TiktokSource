package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0K6k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC516270K6k extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "albumConfig", nestedClassType = InterfaceC516290K6m.class, required = false)
    InterfaceC516290K6m getAlbumConfig();

    @XBridgeParamField(isGetter = true, keyPath = "cameraPosition", required = true)
    Number getCameraPosition();

    @XBridgeParamField(isGetter = true, keyPath = "editConfig", nestedClassType = C0K6A.class, required = false)
    C0K6A getEditConfig();

    @XBridgeParamField(isGetter = true, keyPath = "enableBeauty", required = true)
    boolean getEnableBeauty();

    @XBridgeParamField(isGetter = true, keyPath = "enableEffect", required = true)
    boolean getEnableEffect();

    @XBridgeParamField(isGetter = true, keyPath = "enableFilter", required = true)
    boolean getEnableFilter();

    @XBridgeParamField(isGetter = true, keyPath = "maxVideoDuration", required = false)
    Number getMaxVideoDuration();

    @XBridgeParamField(isGetter = true, keyPath = "minVideoDuration", required = false)
    Number getMinVideoDuration();

    @XBridgeParamField(isGetter = true, keyPath = "supportVideo", required = true)
    boolean getSupportVideo();

    @XBridgeParamField(isGetter = true, keyPath = "videoToken", nestedClassType = InterfaceC520890KOe.class, required = false)
    InterfaceC520890KOe getVideoToken();
}
