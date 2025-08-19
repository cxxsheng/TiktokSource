package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0KMm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC520450KMm extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "challengeID", required = false)
    String getChallengeID();

    @XBridgeParamField(isGetter = true, keyPath = "logParams", required = true)
    Map<String, Object> getLogParams();

    @XBridgeParamField(isGetter = true, keyPath = "noDefaultLanding", required = false)
    Boolean getNoDefaultLanding();

    @XBridgeParamField(isGetter = true, keyPath = "rateContent", required = true)
    String getRateContent();

    @XBridgeParamField(isGetter = true, keyPath = "rateGrade", required = true)
    Number getRateGrade();

    @XBridgeParamField(isGetter = true, keyPath = "rateId", required = true)
    String getRateId();

    @XBridgeParamField(isGetter = true, keyPath = "selfPageShow", required = false)
    Number getSelfPageShow();

    @XBridgeParamField(isGetter = true, keyPath = "tabId", required = false)
    Number getTabId();

    @XBridgeParamField(isGetter = true, keyPath = "toCommentID", required = false)
    String getToCommentID();

    @XBridgeParamField(isGetter = true, keyPath = "useOpenCreation", required = false)
    Boolean getUseOpenCreation();
}
