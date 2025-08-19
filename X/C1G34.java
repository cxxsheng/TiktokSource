package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.1G34, reason: invalid class name */
/* loaded from: classes47.dex */
public interface C1G34 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "awemeGid", required = false)
    String getAwemeGid();

    @XBridgeParamField(isGetter = true, keyPath = "enterFrom", required = false)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "extraData", required = false)
    String getExtraData();

    @XBridgeParamField(isGetter = true, keyPath = "logExtra", required = false)
    Map<String, Object> getLogExtra();

    @XBridgeParamField(isGetter = true, keyPath = "questionAuthorId", required = false)
    String getQuestionAuthorId();

    @XBridgeParamField(isGetter = true, keyPath = "questionAuthorNickname", required = false)
    String getQuestionAuthorNickname();

    @XBridgeParamField(isGetter = true, keyPath = "questionComment", required = false)
    String getQuestionComment();

    @XBridgeParamField(isGetter = true, keyPath = "questionId", required = true)
    String getQuestionId();

    @XBridgeParamField(isGetter = true, keyPath = "questionReviewStatus", required = true)
    Number getQuestionReviewStatus();

    @XBridgeParamField(isGetter = true, keyPath = "questionSource", required = false)
    Number getQuestionSource();

    @XBridgeParamField(isGetter = true, keyPath = "questionText", required = true)
    String getQuestionText();

    @XBridgeParamField(isGetter = true, keyPath = "questionType", required = true)
    Number getQuestionType();
}
