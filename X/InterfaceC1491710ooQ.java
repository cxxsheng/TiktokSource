package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.Map;

@XBridgeResultModel
/* renamed from: X.0ooQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1491710ooQ extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "msgContent", required = true)
    Map<String, Object> getMsgContent();

    @XBridgeParamField(isGetter = true, keyPath = "msgType", required = true)
    Number getMsgType();

    @XBridgeParamField(isGetter = false, keyPath = "msgContent", required = true)
    void setMsgContent(Map<String, ? extends Object> map);

    @XBridgeParamField(isGetter = false, keyPath = "msgType", required = true)
    void setMsgType(Number number);
}
