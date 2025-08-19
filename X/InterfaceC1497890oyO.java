package X;

import com.bytedance.scene.Scene;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0oyO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1497890oyO extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "checkLogin", required = false)
    Boolean getCheckLogin();

    @XBridgeParamField(isGetter = true, keyPath = "item_id", required = false)
    String getItemId();

    @XBridgeParamField(isGetter = true, keyPath = "item_type", required = false)
    Number getItemType();

    @XBridgeParamField(isGetter = true, keyPath = "log_extra", required = true)
    Map<String, Object> getLogExtra();

    @XBridgeParamField(isGetter = true, keyPath = "offer", required = false)
    Map<String, Object> getOffer();

    @XBridgeParamField(isGetter = true, keyPath = "offer_v2", required = false)
    Map<String, Object> getOfferV2();

    @XBridgeParamField(isGetter = true, keyPath = "quantity", required = false)
    Number getQuantity();

    @XBridgeParamField(isGetter = true, keyPath = Scene.SCENE_SERVICE, required = false)
    String getScene();
}
