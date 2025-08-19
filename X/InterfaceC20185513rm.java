package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.13rm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public interface InterfaceC20185513rm extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "animation", required = false)
    String getAnimation();

    @XBridgeParamField(isGetter = true, keyPath = "awemeidlist", primitiveClassType = String.class, required = false)
    List<String> getAwemeidlist();

    @XBridgeParamField(isGetter = true, keyPath = "componentId", required = true)
    String getComponentId();

    @XBridgeParamField(isGetter = true, keyPath = "detailType", required = true)
    String getDetailType();

    @XBridgeParamField(isGetter = true, keyPath = "enterMethod", required = false)
    String getEnterMethod();

    @XBridgeParamField(isGetter = true, keyPath = "enterScene", required = false)
    Number getEnterScene();

    @XBridgeParamField(isGetter = true, keyPath = "feedType", required = false)
    String getFeedType();

    @XBridgeParamField(isGetter = true, keyPath = "loadmore", required = false)
    Boolean getLoadmore();

    @XBridgeParamField(isGetter = true, keyPath = "logExtra", required = false)
    Map<String, Object> getLogExtra();

    @XBridgeParamField(isGetter = true, keyPath = "openSelectionPanel", required = false)
    String getOpenSelectionPanel();

    @XBridgeParamField(isGetter = true, keyPath = "previousPage", required = false)
    String getPreviousPage();

    @XBridgeParamField(isGetter = true, keyPath = "targetAlbumId", required = false)
    String getTargetAlbumId();

    @XBridgeParamField(isGetter = true, keyPath = "targetCursor", required = false)
    Number getTargetCursor();

    @XBridgeParamField(isGetter = true, keyPath = "targetawemeId", required = false)
    String getTargetawemeId();
}
