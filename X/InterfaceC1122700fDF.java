package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0fDF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1122700fDF extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "last_predict_hand", required = false)
    String getLastPredictHand();

    @XBridgeParamField(isGetter = true, keyPath = "last_session_most_use_hand", required = false)
    String getLastSessionMostUseHand();

    @XBridgeParamField(isGetter = true, keyPath = "most_used_hand", required = false)
    String getMostUsedHand();

    @XBridgeParamField(isGetter = true, keyPath = "recently_used_hand", required = false)
    String getRecentlyUsedHand();

    @XBridgeParamField(isGetter = false, keyPath = "last_predict_hand", required = false)
    void setLastPredictHand(String str);

    @XBridgeParamField(isGetter = false, keyPath = "last_session_most_use_hand", required = false)
    void setLastSessionMostUseHand(String str);

    @XBridgeParamField(isGetter = false, keyPath = "most_used_hand", required = false)
    void setMostUsedHand(String str);

    @XBridgeParamField(isGetter = false, keyPath = "recently_used_hand", required = false)
    void setRecentlyUsedHand(String str);
}
