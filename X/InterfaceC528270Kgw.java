package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0Kgw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC528270Kgw extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "recommend_id", required = true)
    String getRecommendId();

    @XBridgeParamField(isGetter = true, keyPath = "update_type", required = true)
    Number getUpdateType();
}
