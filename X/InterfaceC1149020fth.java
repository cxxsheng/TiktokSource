package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0fth, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1149020fth extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "ad_from", required = true)
    String getAdFrom();

    @XBridgeParamField(isGetter = true, keyPath = "creator_id", required = true)
    String getCreatorId();

    @XBridgeParamField(isGetter = true, keyPath = "inspire_modal_add_modal_manage", required = false)
    Boolean getInspireModalAddModalManage();

    @XBridgeParamField(isGetter = true, keyPath = "modal_title", required = false)
    String getModalTitle();

    @XBridgeParamField(isGetter = true, keyPath = "reward_amount", required = true)
    Number getRewardAmount();

    @XBridgeParamField(isGetter = true, keyPath = "reward_type", required = true)
    String getRewardType();

    @XBridgeParamField(isGetter = true, keyPath = "rit_identity", required = true)
    Number getRitIdentity();

    @XBridgeParamField(isGetter = true, keyPath = "task_key", required = true)
    String getTaskKey();
}
