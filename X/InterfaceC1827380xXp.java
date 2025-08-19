package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0xXp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1827380xXp extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "biz_id", required = true)
    Number getBizId();

    @XBridgeParamField(isGetter = true, keyPath = "business_extra", required = true)
    String getBusinessExtra();

    @XBridgeParamField(isGetter = true, keyPath = "im_schema", required = true)
    String getImSchema();

    @XBridgeParamField(isGetter = true, keyPath = "numpad_schema", required = true)
    String getNumpadSchema();
}
