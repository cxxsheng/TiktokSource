package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0oy8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1497730oy8 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "card_type", required = false)
    String getCardType();

    @XBridgeParamField(isGetter = true, keyPath = "poi_id", required = false)
    String getPoiId();

    @XBridgeParamField(isGetter = true, keyPath = "product_id", required = false)
    String getProductId();

    @XBridgeParamField(isGetter = true, keyPath = "schema", required = false)
    String getSchema();
}
