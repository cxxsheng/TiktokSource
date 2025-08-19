package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0ooA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1491550ooA extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "splitStr", required = true)
    String getSplitStr();

    @XBridgeParamField(isGetter = false, keyPath = "splitStr", required = true)
    void setSplitStr(String str);
}
