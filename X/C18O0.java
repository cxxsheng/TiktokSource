package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.18O0, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C18O0 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "ad_alias_position", required = true)
    String getAdAliasPosition();

    @XBridgeParamField(isGetter = true, keyPath = "ad_rit", required = true)
    Number getAdRit();

    @XBridgeParamField(isGetter = true, keyPath = "need_one_stage_amount", required = false)
    Number getNeedOneStageAmount();

    @XBridgeParamField(isGetter = true, keyPath = "task_key", required = true)
    String getTaskKey();
}
