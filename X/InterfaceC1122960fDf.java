package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0fDf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1122960fDf extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "commerce_challenge_id", required = true)
    String getCommerceChallengeId();

    @XBridgeParamField(isGetter = true, keyPath = "enter_from", required = true)
    String getEnterFrom();
}
