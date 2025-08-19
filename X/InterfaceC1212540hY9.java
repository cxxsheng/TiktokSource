package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0hY9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1212540hY9 extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "searchId", required = false)
    String getSearchId();

    @XBridgeParamField(isGetter = false, keyPath = "searchId", required = false)
    void setSearchId(String str);
}
