package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0p8K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1504050p8K extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "challenge_id", required = false)
    String getChallengeId();

    @XBridgeParamField(isGetter = true, keyPath = "open_share_panel", required = false)
    Boolean getOpenSharePanel();

    @XBridgeParamField(isGetter = true, keyPath = "register_long_link", required = false)
    Boolean getRegisterLongLink();

    @XBridgeParamField(isGetter = true, keyPath = "task_id", required = false)
    String getTaskId();
}
