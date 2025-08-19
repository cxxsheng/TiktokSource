package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0KBn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC517600KBn extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "searchID", required = true)
    String getSearchID();

    @XBridgeParamField(isGetter = true, keyPath = "status", required = true)
    boolean getStatus();
}
