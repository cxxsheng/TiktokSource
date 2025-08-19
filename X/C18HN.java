package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.18HN, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C18HN extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "chainsInfoList", nestedClassType = C18HQ.class, required = false)
    List<C18HQ> getChainsInfoList();

    @XBridgeParamField(isGetter = true, keyPath = "serverCode", required = false)
    Number getServerCode();

    @XBridgeParamField(isGetter = true, keyPath = "serverMessage", required = false)
    String getServerMessage();

    @XBridgeParamField(isGetter = false, keyPath = "chainsInfoList", nestedClassType = C18HQ.class, required = false)
    void setChainsInfoList(List<? extends C18HQ> list);

    @XBridgeParamField(isGetter = false, keyPath = "serverCode", required = false)
    void setServerCode(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "serverMessage", required = false)
    void setServerMessage(String str);
}
