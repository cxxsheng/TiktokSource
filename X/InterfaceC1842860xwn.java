package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0xwn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1842860xwn extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "cidList", primitiveClassType = String.class, required = false)
    List<String> getCidList();

    @XBridgeParamField(isGetter = true, keyPath = MiPushCommandMessage.KEY_RESULT_CODE, required = true)
    Number getResultCode();

    @XBridgeParamField(isGetter = true, keyPath = "secUidList", primitiveClassType = String.class, required = false)
    List<String> getSecUidList();

    @XBridgeParamField(isGetter = true, keyPath = "uidList", primitiveClassType = String.class, required = false)
    List<String> getUidList();

    @XBridgeParamField(isGetter = false, keyPath = "cidList", primitiveClassType = String.class, required = false)
    void setCidList(List<String> list);

    @XBridgeParamField(isGetter = false, keyPath = MiPushCommandMessage.KEY_RESULT_CODE, required = true)
    void setResultCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "secUidList", primitiveClassType = String.class, required = false)
    void setSecUidList(List<String> list);

    @XBridgeParamField(isGetter = false, keyPath = "uidList", primitiveClassType = String.class, required = false)
    void setUidList(List<String> list);
}
