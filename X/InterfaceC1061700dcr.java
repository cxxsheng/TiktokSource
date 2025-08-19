package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0dcr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1061700dcr extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "commentData", required = false)
    String getCommentData();

    @XBridgeParamField(isGetter = true, keyPath = "hLocatePosition", required = false)
    Number getHLocatePosition();

    @XBridgeParamField(isGetter = true, keyPath = "imageData", required = false)
    Map<String, Object> getImageData();

    @XBridgeParamField(isGetter = true, keyPath = "locatePosition", required = false)
    Number getLocatePosition();

    @XBridgeParamField(isGetter = true, keyPath = "longPressPanelConfig", nestedClassType = InterfaceC1061830dd4.class, required = false)
    InterfaceC1061830dd4 getLongPressPanelConfig();

    @XBridgeParamField(isGetter = true, keyPath = "mediaData", nestedClassType = InterfaceC1061790dd0.class, required = false)
    List<InterfaceC1061790dd0> getMediaData();

    @XBridgeParamField(isGetter = true, keyPath = "trackParams", nestedClassType = InterfaceC1061850dd6.class, required = true)
    InterfaceC1061850dd6 getTrackParams();
}
