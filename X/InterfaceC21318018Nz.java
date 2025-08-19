package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.18Nz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21318018Nz extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "one_stage_amount", required = false)
    String getOneStageAmount();

    @XBridgeParamField(isGetter = false, keyPath = "one_stage_amount", required = false)
    void setOneStageAmount(String str);
}
