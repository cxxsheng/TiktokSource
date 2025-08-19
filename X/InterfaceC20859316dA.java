package X;

import com.bytedance.ies.xbridge.annotation.XBridgeIntEnum;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.16dA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20859316dA extends XBaseParamModel {
    @XBridgeIntEnum(option = {1, 2, 3})
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "action", required = true)
    Number getAction();

    @XBridgeParamField(isGetter = true, keyPath = "answer", required = true)
    String getAnswer();

    @XBridgeParamField(isGetter = true, keyPath = "answer_req_id", required = false)
    String getAnswerReqId();

    @XBridgeParamField(isGetter = true, keyPath = "answer_uuid", required = true)
    String getAnswerUuid();

    @XBridgeParamField(isGetter = true, keyPath = "bg_color", required = false)
    String getBgColor();

    @XBridgeParamField(isGetter = true, keyPath = "bg_id", required = false)
    String getBgId();

    @XBridgeParamField(isGetter = true, keyPath = "enter_from", required = true)
    String getEnterFrom();

    @XBridgeParamField(isGetter = true, keyPath = "enter_method", required = false)
    String getEnterMethod();

    @XBridgeParamField(isGetter = true, keyPath = "entrance", required = true)
    String getEntrance();

    @XBridgeParamField(isGetter = true, keyPath = "ext", required = false)
    Map<String, Object> getExt();

    @XBridgeParamField(isGetter = true, keyPath = "question", required = true)
    String getQuestion();

    @XBridgeParamField(isGetter = true, keyPath = "send_conversations", nestedClassType = InterfaceC20860116dI.class, required = false)
    List<InterfaceC20860116dI> getSendConversations();

    @XBridgeParamField(isGetter = true, keyPath = "send_users", primitiveClassType = String.class, required = false)
    List<String> getSendUsers();
}
