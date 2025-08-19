package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0cBL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1006200cBL extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "channelsInfo", nestedClassType = InterfaceC1006230cBO.class, required = true)
    List<InterfaceC1006230cBO> getChannelsInfo();

    @XBridgeParamField(isGetter = true, keyPath = "currentSceneL1", required = true)
    String getCurrentSceneL1();

    @XBridgeParamField(isGetter = true, keyPath = "nearbyTabName", required = true)
    String getNearbyTabName();

    @XBridgeParamField(isGetter = true, keyPath = "popUpCanShow", required = false)
    Boolean getPopUpCanShow();

    @XBridgeParamField(isGetter = true, keyPath = "isGrouponSinglePageVisible", required = false)
    Boolean isGrouponSinglePageVisible();

    @XBridgeParamField(isGetter = true, keyPath = "isGrouponTabVisible", required = false)
    Boolean isGrouponTabVisible();

    @XBridgeParamField(isGetter = true, keyPath = "isInSearch", required = true)
    Boolean isInSearch();

    @XBridgeParamField(isGetter = true, keyPath = "isNearbyDual", required = true)
    Boolean isNearbyDual();

    @XBridgeParamField(isGetter = true, keyPath = "isNearbyTabShow", required = true)
    Boolean isNearbyTabShow();

    @XBridgeParamField(isGetter = false, keyPath = "channelsInfo", nestedClassType = InterfaceC1006230cBO.class, required = true)
    void setChannelsInfo(List<? extends InterfaceC1006230cBO> list);

    @XBridgeParamField(isGetter = false, keyPath = "currentSceneL1", required = true)
    void setCurrentSceneL1(String str);

    @XBridgeParamField(isGetter = false, keyPath = "isGrouponSinglePageVisible", required = false)
    void setGrouponSinglePageVisible(Boolean bool);

    @XBridgeParamField(isGetter = false, keyPath = "isGrouponTabVisible", required = false)
    void setGrouponTabVisible(Boolean bool);

    @XBridgeParamField(isGetter = false, keyPath = "isInSearch", required = true)
    void setInSearch(Boolean bool);

    @XBridgeParamField(isGetter = false, keyPath = "isNearbyDual", required = true)
    void setNearbyDual(Boolean bool);

    @XBridgeParamField(isGetter = false, keyPath = "nearbyTabName", required = true)
    void setNearbyTabName(String str);

    @XBridgeParamField(isGetter = false, keyPath = "isNearbyTabShow", required = true)
    void setNearbyTabShow(Boolean bool);

    @XBridgeParamField(isGetter = false, keyPath = "popUpCanShow", required = false)
    void setPopUpCanShow(Boolean bool);
}
