package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.14Xm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public interface InterfaceC20323514Xm extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "cardKey", required = true)
    String getCardKey();

    @XBridgeParamField(isGetter = false, keyPath = "cardKey", required = true)
    void setCardKey(String str);
}
