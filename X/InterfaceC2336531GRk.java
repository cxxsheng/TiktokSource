package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.1GRk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public interface InterfaceC2336531GRk extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "adFrom", required = true)
    String getAdFrom();

    @XBridgeParamField(isGetter = true, keyPath = "creatorId", required = true)
    String getCreatorId();

    @XBridgeParamField(isGetter = true, keyPath = "reqFrom", required = true)
    String getReqFrom();

    @XBridgeParamField(isGetter = true, keyPath = "rewardInfo", required = false)
    Map<String, Object> getRewardInfo();

    @XBridgeParamField(isGetter = true, keyPath = "token", required = true)
    String getToken();
}
